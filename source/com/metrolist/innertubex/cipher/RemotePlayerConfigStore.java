package com.metrolist.innertubex.cipher;

import com.metrolist.innertubex.InnerTubeLogger;
import com.metrolist.innertubex.InnerTubeLoggerKt;
import defpackage.an4;
import defpackage.ba5;
import defpackage.cn4;
import defpackage.cy0;
import defpackage.dj6;
import defpackage.dq0;
import defpackage.dt5;
import defpackage.dw6;
import defpackage.dx5;
import defpackage.dy0;
import defpackage.e51;
import defpackage.ed0;
import defpackage.g21;
import defpackage.gn4;
import defpackage.kt;
import defpackage.ky2;
import defpackage.mt;
import defpackage.nw2;
import defpackage.on0;
import defpackage.q73;
import defpackage.qt1;
import defpackage.qt4;
import defpackage.qz2;
import defpackage.ua3;
import defpackage.vz0;
import defpackage.wv6;
import defpackage.xi6;
import io.ktor.http.Url;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.mozilla.javascript.Context;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class RemotePlayerConfigStore {
    private static final Companion Companion = new Companion(null);
    private static final long FAILURE_REFRESH_COOLDOWN_MS = 300000;
    private static final long FAILURE_RETRY_MS = 60000;
    private static final String LEGACY_FARADAY_CONFIG_URL = "https://github.com/MetrolistGroup/faraday/releases/download/{playerTag}/{playerHash}.json";
    private static final int MAX_CONFIG_RESPONSE_BYTES = 4194304;
    private static final int MAX_LEGACY_TIMESTAMP_CACHE_ENTRIES = 16;
    private static final String OKHTTP_USER_AGENT = "okhttp/5.4.0";
    private static final long REFRESH_TTL_MS = 21600000;
    private static final long REQUEST_TIMEOUT_MS = 5000;
    private static final String TAG = "RemotePlayerConfigStore";
    private volatile long configEpoch;
    private volatile String configSourceUrl;
    private volatile Map<String, RemotePlayerConfigParser.HardcodedPlayerConfig> configs;
    private final nw2 httpClient;
    private volatile long lastRefreshAttemptAtMs;
    private volatile String lastRefreshAttemptSourceUrl;
    private volatile long lastStreamRejectionRefreshAtMs;
    private volatile String lastStreamRejectionRefreshSourceUrl;
    private volatile long lastUnknownHashRefreshAtMs;
    private volatile String lastUnknownHashRefreshSourceUrl;
    private final LinkedHashMap<String, CachedLegacyTimestamp> legacyTimestampCache;
    private final InnerTubeLogger logger;
    private final an4 mutex;
    private final an4 refreshMutex;
    private final PlayerConfigRepository repository;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class CachedLegacyTimestamp {
        private final long fetchedAtMs;
        private final Integer value;

        public CachedLegacyTimestamp(Integer num, long j) {
            this.value = num;
            this.fetchedAtMs = j;
        }

        public static /* synthetic */ CachedLegacyTimestamp copy$default(CachedLegacyTimestamp cachedLegacyTimestamp, Integer num, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                num = cachedLegacyTimestamp.value;
            }
            if ((i & 2) != 0) {
                j = cachedLegacyTimestamp.fetchedAtMs;
            }
            return cachedLegacyTimestamp.copy(num, j);
        }

        public final Integer component1() {
            return this.value;
        }

        public final long component2() {
            return this.fetchedAtMs;
        }

        public final CachedLegacyTimestamp copy(Integer num, long j) {
            return new CachedLegacyTimestamp(num, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CachedLegacyTimestamp)) {
                return false;
            }
            CachedLegacyTimestamp cachedLegacyTimestamp = (CachedLegacyTimestamp) obj;
            return ua3.m(this.value, cachedLegacyTimestamp.value) && this.fetchedAtMs == cachedLegacyTimestamp.fetchedAtMs;
        }

        public final long getFetchedAtMs() {
            return this.fetchedAtMs;
        }

        public final Integer getValue() {
            return this.value;
        }

        public int hashCode() {
            Integer num = this.value;
            return Long.hashCode(this.fetchedAtMs) + ((num == null ? 0 : num.hashCode()) * 31);
        }

        public String toString() {
            return "CachedLegacyTimestamp(value=" + this.value + ", fetchedAtMs=" + this.fetchedAtMs + ")";
        }
    }

    /* JADX INFO: renamed from: com.metrolist.innertubex.cipher.RemotePlayerConfigStore$getLegacySignatureTimestamp$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    @e51(c = "com.metrolist.innertubex.cipher.RemotePlayerConfigStore", f = "RemotePlayerConfigStore.kt", l = {428, 355, 438}, m = "getLegacySignatureTimestamp", v = 2)
    public static final class AnonymousClass1 extends dy0 {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(cy0<? super AnonymousClass1> cy0Var) {
            super(cy0Var);
        }

        @Override // defpackage.s20
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemotePlayerConfigStore.this.getLegacySignatureTimestamp(null, this);
        }
    }

    /* JADX INFO: renamed from: com.metrolist.innertubex.cipher.RemotePlayerConfigStore$getSignatureTimestamp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    @e51(c = "com.metrolist.innertubex.cipher.RemotePlayerConfigStore", f = "RemotePlayerConfigStore.kt", l = {268, 268}, m = "getSignatureTimestamp", v = 2)
    public static final class C00541 extends dy0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00541(cy0<? super C00541> cy0Var) {
            super(cy0Var);
        }

        @Override // defpackage.s20
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemotePlayerConfigStore.this.getSignatureTimestamp(null, this);
        }
    }

    /* JADX INFO: renamed from: com.metrolist.innertubex.cipher.RemotePlayerConfigStore$isKnownHash$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    @e51(c = "com.metrolist.innertubex.cipher.RemotePlayerConfigStore", f = "RemotePlayerConfigStore.kt", l = {428}, m = "isKnownHash", v = 2)
    public static final class C00551 extends dy0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C00551(cy0<? super C00551> cy0Var) {
            super(cy0Var);
        }

        @Override // defpackage.s20
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemotePlayerConfigStore.this.isKnownHash(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.metrolist.innertubex.cipher.RemotePlayerConfigStore$refresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    @e51(c = "com.metrolist.innertubex.cipher.RemotePlayerConfigStore", f = "RemotePlayerConfigStore.kt", l = {428, 435, 445, Context.VERSION_ES6, 456}, m = "refresh", v = 2)
    public static final class C00561 extends dy0 {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C00561(cy0<? super C00561> cy0Var) {
            super(cy0Var);
        }

        @Override // defpackage.s20
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemotePlayerConfigStore.this.refresh(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.metrolist.innertubex.cipher.RemotePlayerConfigStore$releaseStreamRejectionRefresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    @e51(c = "com.metrolist.innertubex.cipher.RemotePlayerConfigStore", f = "RemotePlayerConfigStore.kt", l = {428}, m = "releaseStreamRejectionRefresh", v = 2)
    public static final class C00571 extends dy0 {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00571(cy0<? super C00571> cy0Var) {
            super(cy0Var);
        }

        @Override // defpackage.s20
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemotePlayerConfigStore.this.releaseStreamRejectionRefresh(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.metrolist.innertubex.cipher.RemotePlayerConfigStore$releaseUnknownHashRefresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    @e51(c = "com.metrolist.innertubex.cipher.RemotePlayerConfigStore", f = "RemotePlayerConfigStore.kt", l = {428}, m = "releaseUnknownHashRefresh", v = 2)
    public static final class C00581 extends dy0 {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00581(cy0<? super C00581> cy0Var) {
            super(cy0Var);
        }

        @Override // defpackage.s20
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemotePlayerConfigStore.this.releaseUnknownHashRefresh(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.metrolist.innertubex.cipher.RemotePlayerConfigStore$reserveStreamRejectionRefresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    @e51(c = "com.metrolist.innertubex.cipher.RemotePlayerConfigStore", f = "RemotePlayerConfigStore.kt", l = {428}, m = "reserveStreamRejectionRefresh", v = 2)
    public static final class C00591 extends dy0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00591(cy0<? super C00591> cy0Var) {
            super(cy0Var);
        }

        @Override // defpackage.s20
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemotePlayerConfigStore.this.reserveStreamRejectionRefresh(null, this);
        }
    }

    /* JADX INFO: renamed from: com.metrolist.innertubex.cipher.RemotePlayerConfigStore$reserveUnknownHashRefresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    @e51(c = "com.metrolist.innertubex.cipher.RemotePlayerConfigStore", f = "RemotePlayerConfigStore.kt", l = {428}, m = "reserveUnknownHashRefresh", v = 2)
    public static final class C00601 extends dy0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00601(cy0<? super C00601> cy0Var) {
            super(cy0Var);
        }

        @Override // defpackage.s20
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemotePlayerConfigStore.this.reserveUnknownHashRefresh(null, this);
        }
    }

    public RemotePlayerConfigStore(nw2 nw2Var, PlayerConfigRepository playerConfigRepository, InnerTubeLogger innerTubeLogger) {
        nw2Var.getClass();
        playerConfigRepository.getClass();
        innerTubeLogger.getClass();
        this.httpClient = nw2Var;
        this.repository = playerConfigRepository;
        this.logger = innerTubeLogger;
        this.mutex = new cn4();
        this.refreshMutex = new cn4();
        this.legacyTimestampCache = new LinkedHashMap<>();
        this.configs = qt1.i;
    }

    private final boolean applyConfigs(String str, Map<String, RemotePlayerConfigParser.HardcodedPlayerConfig> map) {
        boolean z = (ua3.m(this.configSourceUrl, str) && ua3.m(this.configs, map)) ? false : true;
        this.configs = map;
        this.configSourceUrl = str;
        if (z) {
            this.configEpoch++;
        }
        return z;
    }

    private final String configuredUrl() {
        String string = wv6.I0(this.repository.getSourceUrl()).toString();
        if (wv6.f0(string)) {
            string = null;
        }
        if (string != null) {
            if (string.equals(LEGACY_FARADAY_CONFIG_URL)) {
                string = this.repository.getDefaultSourceUrl();
            } else if (!dw6.B(wv6.C0(string, '?'), "/player_configs.json", false)) {
                string = null;
            }
            if (string != null && validatedSourceUrlOrNull$com_github_MetrolistGroup_innertubex(string) != null) {
                return string;
            }
        }
        return null;
    }

    private final void ensureLoadedFromCache(String str) {
        if ((!ua3.m(this.configSourceUrl, str) || this.configs.isEmpty()) && ua3.m(this.repository.getCachedSourceUrl(), str)) {
            String cachedJson = this.repository.getCachedJson();
            if (wv6.f0(cachedJson)) {
                return;
            }
            RemotePlayerConfigParser.ParseResult parseResult = RemotePlayerConfigParser.INSTANCE.parse(cachedJson);
            if (parseResult instanceof RemotePlayerConfigParser.ParseResult.Success) {
                applyConfigs(str, ((RemotePlayerConfigParser.ParseResult.Success) parseResult).getConfigs());
            } else if (parseResult instanceof RemotePlayerConfigParser.ParseResult.Failure) {
                InnerTubeLoggerKt.w$default(this.logger, TAG, gn4.p("Cached remote player configs rejected: ", ((RemotePlayerConfigParser.ParseResult.Failure) parseResult).getReason()), null, null, 12, null);
            } else {
                ed0.b();
            }
        }
    }

    public static /* synthetic */ Object forceRefresh$com_github_MetrolistGroup_innertubex$default(RemotePlayerConfigStore remotePlayerConfigStore, String str, cy0 cy0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return remotePlayerConfigStore.forceRefresh$com_github_MetrolistGroup_innertubex(str, cy0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:54:0x011d A[Catch: Exception -> 0x0062, CancellationException -> 0x0195, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x0195, blocks: (B:17:0x005d, B:52:0x0115, B:54:0x011d, B:48:0x00ee), top: B:88:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0143 A[PHI: r3 r5
      0x0143: PHI (r3v6 java.lang.String) = (r3v4 java.lang.String), (r3v9 java.lang.String) binds: [B:58:0x012a, B:53:0x011b] A[DONT_GENERATE, DONT_INLINE]
      0x0143: PHI (r5v6 long) = (r5v4 long), (r5v9 long) binds: [B:58:0x012a, B:53:0x011b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x015b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0173 A[Catch: all -> 0x018b, TryCatch #1 {all -> 0x018b, blocks: (B:64:0x015f, B:65:0x0169, B:67:0x0173, B:70:0x0187), top: B:84:0x015f }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0187 A[Catch: all -> 0x018b, TRY_LEAVE, TryCatch #1 {all -> 0x018b, blocks: (B:64:0x015f, B:65:0x0169, B:67:0x0173, B:70:0x0187), top: B:84:0x015f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:92:0x0186 A[SYNTHETIC] */
    public final Object getLegacySignatureTimestamp(String str, cy0<? super Integer> cy0Var) {
        AnonymousClass1 anonymousClass1;
        String strExtractPlayerHash;
        String strLegacyConfigUrl;
        long jB;
        an4 an4Var;
        String str2;
        String str3;
        long j;
        Integer legacySignatureTimestamp$com_github_MetrolistGroup_innertubex;
        an4 an4Var2;
        String str4;
        long j2;
        an4 an4Var3;
        Integer num;
        String body;
        LinkedHashMap<String, CachedLegacyTimestamp> linkedHashMap;
        String str5;
        if (cy0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cy0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cy0Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cy0Var);
        }
        Object textWithoutRedirects = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        vz0 vz0Var = vz0.i;
        try {
            try {
                try {
                    if (i2 == 0) {
                        mt.R(textWithoutRedirects);
                        if (!this.repository.getEnabled() || (strExtractPlayerHash = RemotePlayerConfigParser.INSTANCE.extractPlayerHash(str)) == null || (strLegacyConfigUrl = legacyConfigUrl(strExtractPlayerHash)) == null) {
                            return null;
                        }
                        jB = q73.a.h().b();
                        an4Var = this.mutex;
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = strExtractPlayerHash;
                        anonymousClass1.L$2 = strLegacyConfigUrl;
                        anonymousClass1.L$3 = an4Var;
                        anonymousClass1.J$0 = jB;
                        anonymousClass1.label = 1;
                        if (an4Var.c(anonymousClass1) != vz0Var) {
                            str2 = strExtractPlayerHash;
                        }
                        return vz0Var;
                    }
                    if (i2 == 1) {
                        jB = anonymousClass1.J$0;
                        an4 an4Var4 = (an4) anonymousClass1.L$3;
                        String str6 = (String) anonymousClass1.L$2;
                        String str7 = (String) anonymousClass1.L$1;
                        mt.R(textWithoutRedirects);
                        an4Var = an4Var4;
                        strLegacyConfigUrl = str6;
                        str2 = str7;
                    } else {
                        if (i2 == 2) {
                            j = anonymousClass1.J$0;
                            strLegacyConfigUrl = (String) anonymousClass1.L$2;
                            str3 = (String) anonymousClass1.L$1;
                            try {
                                mt.R(textWithoutRedirects);
                                body = ((RestrictedTextResponse) textWithoutRedirects).getBody();
                                if (body != null) {
                                    legacySignatureTimestamp$com_github_MetrolistGroup_innertubex = RemotePlayerConfigParser.INSTANCE.parseLegacySignatureTimestamp$com_github_MetrolistGroup_innertubex(body, str3);
                                } else {
                                    legacySignatureTimestamp$com_github_MetrolistGroup_innertubex = null;
                                }
                            } catch (Exception e) {
                                e = e;
                                InnerTubeLoggerKt.d$default(this.logger, TAG, g21.p("Legacy player config timestamp unavailable hash=", str3, " type=", logType(e)), null, null, 12, null);
                            }
                            an4Var2 = this.mutex;
                            anonymousClass1.L$0 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = strLegacyConfigUrl;
                            anonymousClass1.L$3 = legacySignatureTimestamp$com_github_MetrolistGroup_innertubex;
                            anonymousClass1.L$4 = an4Var2;
                            anonymousClass1.J$0 = j;
                            anonymousClass1.label = 3;
                            if (an4Var2.c(anonymousClass1) != vz0Var) {
                                str4 = strLegacyConfigUrl;
                                j2 = j;
                                an4Var3 = an4Var2;
                                num = legacySignatureTimestamp$com_github_MetrolistGroup_innertubex;
                            }
                            return vz0Var;
                        }
                        if (i2 != 3) {
                            ed0.l("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j2 = anonymousClass1.J$0;
                        an4Var3 = (an4) anonymousClass1.L$4;
                        num = (Integer) anonymousClass1.L$3;
                        str4 = (String) anonymousClass1.L$2;
                        mt.R(textWithoutRedirects);
                    }
                    try {
                        this.legacyTimestampCache.put(str4, new CachedLegacyTimestamp(num, j2));
                        while (this.legacyTimestampCache.size() > 16) {
                            linkedHashMap = this.legacyTimestampCache;
                            Set<String> setKeySet = linkedHashMap.keySet();
                            setKeySet.getClass();
                            str5 = (String) on0.l0(setKeySet);
                            if (str5 == null) {
                                break;
                            }
                            linkedHashMap.remove(str5);
                        }
                        an4Var3.e(null);
                        return num;
                    } catch (Throwable th) {
                        an4Var3.e(null);
                        throw th;
                    }
                    nw2 nw2Var = this.httpClient;
                    Url urlC = dj6.c(strLegacyConfigUrl);
                    ba5 ba5Var = new ba5((byte) 26);
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = str2;
                    anonymousClass1.L$2 = strLegacyConfigUrl;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.J$0 = jB;
                    anonymousClass1.label = 2;
                    textWithoutRedirects = RestrictedHttpFetchKt.getTextWithoutRedirects(nw2Var, urlC, MAX_CONFIG_RESPONSE_BYTES, ba5Var, anonymousClass1);
                    if (textWithoutRedirects != vz0Var) {
                        long j3 = jB;
                        str3 = str2;
                        j = j3;
                        body = ((RestrictedTextResponse) textWithoutRedirects).getBody();
                        if (body != null) {
                            legacySignatureTimestamp$com_github_MetrolistGroup_innertubex = RemotePlayerConfigParser.INSTANCE.parseLegacySignatureTimestamp$com_github_MetrolistGroup_innertubex(body, str3);
                        } else {
                            legacySignatureTimestamp$com_github_MetrolistGroup_innertubex = null;
                        }
                        an4Var2 = this.mutex;
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = strLegacyConfigUrl;
                        anonymousClass1.L$3 = legacySignatureTimestamp$com_github_MetrolistGroup_innertubex;
                        anonymousClass1.L$4 = an4Var2;
                        anonymousClass1.J$0 = j;
                        anonymousClass1.label = 3;
                        if (an4Var2.c(anonymousClass1) != vz0Var) {
                            str4 = strLegacyConfigUrl;
                            j2 = j;
                            an4Var3 = an4Var2;
                            num = legacySignatureTimestamp$com_github_MetrolistGroup_innertubex;
                            this.legacyTimestampCache.put(str4, new CachedLegacyTimestamp(num, j2));
                            while (this.legacyTimestampCache.size() > 16) {
                                linkedHashMap = this.legacyTimestampCache;
                                Set<String> setKeySet2 = linkedHashMap.keySet();
                                setKeySet2.getClass();
                                str5 = (String) on0.l0(setKeySet2);
                                if (str5 == null) {
                                    break;
                                    break;
                                }
                                linkedHashMap.remove(str5);
                            }
                            an4Var3.e(null);
                            return num;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    long j4 = jB;
                    str3 = str2;
                    j = j4;
                    InnerTubeLoggerKt.d$default(this.logger, TAG, g21.p("Legacy player config timestamp unavailable hash=", str3, " type=", logType(e)), null, null, 12, null);
                }
                CachedLegacyTimestamp cachedLegacyTimestampRemove = this.legacyTimestampCache.remove(strLegacyConfigUrl);
                if (cachedLegacyTimestampRemove != null) {
                    if (jB - cachedLegacyTimestampRemove.getFetchedAtMs() >= REFRESH_TTL_MS) {
                        cachedLegacyTimestampRemove = null;
                    }
                    if (cachedLegacyTimestampRemove != null) {
                        this.legacyTimestampCache.put(strLegacyConfigUrl, cachedLegacyTimestampRemove);
                        Integer value = cachedLegacyTimestampRemove.getValue();
                        an4Var.e(null);
                        return value;
                    }
                }
                an4Var.e(null);
                return vz0Var;
            } catch (Throwable th2) {
                an4Var.e(null);
                throw th2;
            }
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getLegacySignatureTimestamp$lambda$1(ky2 ky2Var) {
        ky2Var.getClass();
        xi6.m(ky2Var, "User-Agent", OKHTTP_USER_AGENT);
        xi6.m(ky2Var, "Accept", "application/json");
        qz2 qz2Var = new qz2();
        getLegacySignatureTimestamp$lambda$1$0(qz2Var);
        ky2Var.b(qz2Var);
        return Unit.a;
    }

    private static final Unit getLegacySignatureTimestamp$lambda$1$0(qz2 qz2Var) {
        qz2Var.getClass();
        qz2Var.c(5000L);
        qz2Var.b(5000L);
        qz2Var.d(5000L);
        return Unit.a;
    }

    private final boolean hasFreshCache(String str, long j) {
        return !wv6.f0(this.repository.getCachedJson()) && ua3.m(this.repository.getCachedSourceUrl(), str) && j - this.repository.getCachedAtMs() < REFRESH_TTL_MS;
    }

    private final boolean hasRecentRefreshAttempt(String str, long j) {
        if (!ua3.m(this.lastRefreshAttemptSourceUrl, str)) {
            return false;
        }
        long j2 = j - this.lastRefreshAttemptAtMs;
        return 0 <= j2 && j2 < 60000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object isKnownHash(String str, String str2, cy0<? super Boolean> cy0Var) {
        C00551 c00551;
        String str3;
        an4 an4Var;
        if (cy0Var instanceof C00551) {
            c00551 = (C00551) cy0Var;
            int i = c00551.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00551.label = i - Integer.MIN_VALUE;
            } else {
                c00551 = new C00551(cy0Var);
            }
        } else {
            c00551 = new C00551(cy0Var);
        }
        Object obj = c00551.result;
        vz0 vz0Var = vz0.i;
        int i2 = c00551.label;
        if (i2 == 0) {
            mt.R(obj);
            an4 an4Var2 = this.mutex;
            c00551.L$0 = str;
            c00551.L$1 = str2;
            c00551.L$2 = an4Var2;
            c00551.label = 1;
            if (an4Var2.c(c00551) == vz0Var) {
                return vz0Var;
            }
            str3 = str;
            an4Var = an4Var2;
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            an4Var = (an4) c00551.L$2;
            str2 = (String) c00551.L$1;
            str3 = (String) c00551.L$0;
            mt.R(obj);
        }
        try {
            ensureLoadedFromCache(str2);
            an4Var.e(null);
            Map<String, RemotePlayerConfigParser.HardcodedPlayerConfig> map = ua3.m(this.configSourceUrl, str2) ? this.configs : null;
            return Boolean.valueOf(map != null && map.containsKey(str3));
        } catch (Throwable th) {
            an4Var.e(null);
            throw th;
        }
    }

    private final String legacyConfigUrl(String str) {
        String string = wv6.I0(this.repository.getSourceUrl()).toString();
        if (wv6.f0(string) || string.equals(LEGACY_FARADAY_CONFIG_URL) || dw6.B(wv6.C0(string, '?'), "/player_configs.json", false)) {
            return null;
        }
        String strH = dw6.H(dw6.H(string, "{playerHash}", str), "{playerTag}", "player-".concat(str));
        if (validatedSourceUrlOrNull$com_github_MetrolistGroup_innertubex(strH) != null) {
            return strH;
        }
        return null;
    }

    private final String logType(Throwable th) {
        String strC = dt5.a(th.getClass()).c();
        return strC == null ? "Exception" : strC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:111:0x021f  */
    /* JADX WARN: Code duplicated, block: B:114:0x022b  */
    /* JADX WARN: Code duplicated, block: B:115:0x022f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0231 A[Catch: all -> 0x0235, TryCatch #9 {all -> 0x0235, blocks: (B:112:0x0221, B:116:0x0231, B:119:0x0239, B:121:0x024d, B:123:0x025e, B:126:0x0265, B:127:0x026a, B:132:0x0284, B:135:0x028b, B:137:0x0295, B:139:0x02bb, B:140:0x02c0, B:141:0x02fb, B:143:0x02ff, B:144:0x0322, B:145:0x0327, B:146:0x0328), top: B:165:0x0221, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0239 A[Catch: all -> 0x0235, TryCatch #9 {all -> 0x0235, blocks: (B:112:0x0221, B:116:0x0231, B:119:0x0239, B:121:0x024d, B:123:0x025e, B:126:0x0265, B:127:0x026a, B:132:0x0284, B:135:0x028b, B:137:0x0295, B:139:0x02bb, B:140:0x02c0, B:141:0x02fb, B:143:0x02ff, B:144:0x0322, B:145:0x0327, B:146:0x0328), top: B:165:0x0221, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x024d A[Catch: all -> 0x0235, TryCatch #9 {all -> 0x0235, blocks: (B:112:0x0221, B:116:0x0231, B:119:0x0239, B:121:0x024d, B:123:0x025e, B:126:0x0265, B:127:0x026a, B:132:0x0284, B:135:0x028b, B:137:0x0295, B:139:0x02bb, B:140:0x02c0, B:141:0x02fb, B:143:0x02ff, B:144:0x0322, B:145:0x0327, B:146:0x0328), top: B:165:0x0221, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x025e A[Catch: all -> 0x0235, TryCatch #9 {all -> 0x0235, blocks: (B:112:0x0221, B:116:0x0231, B:119:0x0239, B:121:0x024d, B:123:0x025e, B:126:0x0265, B:127:0x026a, B:132:0x0284, B:135:0x028b, B:137:0x0295, B:139:0x02bb, B:140:0x02c0, B:141:0x02fb, B:143:0x02ff, B:144:0x0322, B:145:0x0327, B:146:0x0328), top: B:165:0x0221, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x027c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0280  */
    /* JADX WARN: Code duplicated, block: B:146:0x0328 A[Catch: all -> 0x0235, TRY_LEAVE, TryCatch #9 {all -> 0x0235, blocks: (B:112:0x0221, B:116:0x0231, B:119:0x0239, B:121:0x024d, B:123:0x025e, B:126:0x0265, B:127:0x026a, B:132:0x0284, B:135:0x028b, B:137:0x0295, B:139:0x02bb, B:140:0x02c0, B:141:0x02fb, B:143:0x02ff, B:144:0x0322, B:145:0x0327, B:146:0x0328), top: B:165:0x0221, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0132  */
    /* JADX WARN: Code duplicated, block: B:73:0x0160 A[Catch: all -> 0x01bc, TRY_ENTER, TRY_LEAVE, TryCatch #13 {all -> 0x01bc, blocks: (B:42:0x00e7, B:46:0x00f6, B:73:0x0160, B:82:0x017e, B:85:0x0186, B:87:0x018e), top: B:168:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0173  */
    /* JADX WARN: Code duplicated, block: B:78:0x0176 A[Catch: all -> 0x012e, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x012e, blocks: (B:48:0x0102, B:50:0x0108, B:62:0x0134, B:64:0x013a, B:78:0x0176), top: B:161:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:81:0x017d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0184  */
    /* JADX WARN: Code duplicated, block: B:85:0x0186 A[Catch: all -> 0x01bc, CancellationException -> 0x01c5, Exception -> 0x01c9, TRY_LEAVE, TryCatch #1 {Exception -> 0x01c9, blocks: (B:82:0x017e, B:85:0x0186), top: B:157:0x017e }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01ab  */
    /* JADX WARN: Instruction removed from duplicated block: B:146:0x0328, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v23, types: [an4] */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v4, types: [an4] */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v48 */
    /* JADX WARN: Type inference failed for: r8v49 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v50 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final Object refresh(String str, boolean z, cy0<? super Boolean> cy0Var) throws Throwable {
        C00561 c00561;
        Object obj;
        ?? r8;
        String str2;
        boolean z2;
        an4 an4Var;
        an4 an4Var2;
        String str3;
        String cachedEtag;
        String str4;
        boolean z3;
        long j;
        an4 an4Var3;
        String str5;
        Url urlValidatedSourceUrlOrNull$com_github_MetrolistGroup_innertubex;
        an4 an4Var4;
        String str6;
        ?? r9;
        Object obj2;
        boolean zApplyConfigs;
        RestrictedTextResponse restrictedTextResponse;
        an4 an4Var5;
        an4 an4Var6;
        an4 an4Var7;
        String str7;
        ?? r10;
        int i;
        String strF;
        if (cy0Var instanceof C00561) {
            c00561 = (C00561) cy0Var;
            int i2 = c00561.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00561.label = i2 - Integer.MIN_VALUE;
            } else {
                c00561 = new C00561(cy0Var);
            }
        } else {
            c00561 = new C00561(cy0Var);
        }
        Object textWithoutRedirects = c00561.result;
        vz0 vz0Var = vz0.i;
        ?? r11 = c00561.label;
        try {
            try {
                try {
                    if (r11 == 0) {
                        mt.R(textWithoutRedirects);
                        an4 an4Var8 = this.refreshMutex;
                        c00561.L$0 = str;
                        c00561.L$1 = an4Var8;
                        c00561.Z$0 = z;
                        c00561.label = 1;
                        if (an4Var8.c(c00561) != vz0Var) {
                            str2 = str;
                            z2 = z;
                            an4Var = an4Var8;
                        }
                        return vz0Var;
                    }
                    if (r11 != 1) {
                        if (r11 == 2) {
                            an4Var2 = (an4) c00561.L$2;
                            an4 an4Var9 = (an4) c00561.L$1;
                            str3 = (String) c00561.L$0;
                            mt.R(textWithoutRedirects);
                            r11 = an4Var9;
                            try {
                                ensureLoadedFromCache(str3);
                                an4Var2.e(null);
                                r9 = r11;
                                obj2 = null;
                                zApplyConfigs = false;
                                r10 = r9;
                                Boolean boolValueOf = Boolean.valueOf(zApplyConfigs);
                                r10.e(obj2);
                                return boolValueOf;
                            } catch (Throwable th) {
                                an4Var2.e(null);
                                throw th;
                            }
                        }
                        if (r11 == 3) {
                            an4Var4 = (an4) c00561.L$2;
                            an4 an4Var10 = (an4) c00561.L$1;
                            str6 = (String) c00561.L$0;
                            mt.R(textWithoutRedirects);
                            r11 = an4Var10;
                            try {
                                ensureLoadedFromCache(str6);
                                an4Var4.e(null);
                                r9 = r11;
                                obj2 = null;
                                zApplyConfigs = false;
                                r10 = r9;
                                Boolean boolValueOf2 = Boolean.valueOf(zApplyConfigs);
                                r10.e(obj2);
                                return boolValueOf2;
                            } catch (Throwable th2) {
                                an4Var4.e(null);
                                throw th2;
                            }
                        }
                        if (r11 == 4) {
                            j = c00561.J$0;
                            boolean z4 = c00561.Z$0;
                            an4 an4Var11 = (an4) c00561.L$1;
                            str5 = (String) c00561.L$0;
                            try {
                                mt.R(textWithoutRedirects);
                                str4 = "Remote player configs HTTP ";
                                z3 = z4;
                                an4Var3 = an4Var11;
                                try {
                                    restrictedTextResponse = (RestrictedTextResponse) textWithoutRedirects;
                                    an4Var5 = an4Var3;
                                } catch (CancellationException e) {
                                    throw e;
                                } catch (Exception e2) {
                                    e = e2;
                                    InnerTubeLoggerKt.w$default(this.logger, TAG, "Remote player config refresh failed (" + logType(e) + ")", null, null, 12, null);
                                    restrictedTextResponse = null;
                                    an4Var5 = an4Var3;
                                }
                            } catch (CancellationException e3) {
                                throw e3;
                            } catch (Exception e4) {
                                e = e4;
                                str4 = "Remote player configs HTTP ";
                                z3 = z4;
                                an4Var3 = an4Var11;
                            } catch (Throwable th3) {
                                th = th3;
                                r11 = an4Var11;
                                obj = null;
                                r8 = r11;
                                r8.e(obj);
                                throw th;
                            }
                            this.lastRefreshAttemptSourceUrl = str5;
                            this.lastRefreshAttemptAtMs = q73.a.h().b();
                            an4Var6 = this.mutex;
                            c00561.L$0 = str5;
                            c00561.L$1 = an4Var5;
                            c00561.L$2 = null;
                            c00561.L$3 = an4Var6;
                            c00561.L$4 = restrictedTextResponse;
                            c00561.L$5 = null;
                            c00561.Z$0 = z3;
                            c00561.J$0 = j;
                            c00561.label = 5;
                            if (an4Var6.c(c00561) != vz0Var) {
                                an4Var7 = an4Var6;
                                str7 = str5;
                                r11 = an4Var5;
                            }
                            return vz0Var;
                        }
                        if (r11 != 5) {
                            ed0.l("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        restrictedTextResponse = (RestrictedTextResponse) c00561.L$4;
                        an4Var7 = (an4) c00561.L$3;
                        an4 an4Var12 = (an4) c00561.L$1;
                        str7 = (String) c00561.L$0;
                        mt.R(textWithoutRedirects);
                        str4 = "Remote player configs HTTP ";
                        r11 = an4Var12;
                        try {
                            if (ua3.m(configuredUrl(), str7)) {
                                if (restrictedTextResponse == null) {
                                    ensureLoadedFromCache(str7);
                                } else {
                                    i = restrictedTextResponse.getStatus().i;
                                    strF = restrictedTextResponse.getHeaders().f("ETag");
                                    if (i == 304) {
                                        this.repository.setCachedAtMs(q73.a.h().b());
                                        if (strF != null && !wv6.f0(strF)) {
                                            this.repository.setCachedEtag(strF);
                                        }
                                        ensureLoadedFromCache(str7);
                                        InnerTubeLoggerKt.d$default(this.logger, TAG, "Remote player configs unchanged (304)", null, null, 12, null);
                                    } else if (200 <= i || i >= 300) {
                                        InnerTubeLoggerKt.w$default(this.logger, TAG, str4 + i, null, null, 12, null);
                                        ensureLoadedFromCache(str7);
                                    } else {
                                        String body = restrictedTextResponse.getBody();
                                        if (body != null) {
                                            RemotePlayerConfigParser.ParseResult parseResult = RemotePlayerConfigParser.INSTANCE.parse(body);
                                            if (parseResult instanceof RemotePlayerConfigParser.ParseResult.Success) {
                                                zApplyConfigs = applyConfigs(str7, ((RemotePlayerConfigParser.ParseResult.Success) parseResult).getConfigs());
                                                this.repository.setCachedJson(body);
                                                this.repository.setCachedAtMs(q73.a.h().b());
                                                this.repository.setCachedSourceUrl(str7);
                                                if (strF != null) {
                                                    this.repository.setCachedEtag(strF);
                                                }
                                                InnerTubeLoggerKt.d$default(this.logger, TAG, "Remote player configs applied (" + ((RemotePlayerConfigParser.ParseResult.Success) parseResult).getConfigs().size() + " entries) changed=" + zApplyConfigs + " epoch=" + this.configEpoch, null, null, 12, null);
                                                obj2 = null;
                                            } else {
                                                if (!(parseResult instanceof RemotePlayerConfigParser.ParseResult.Failure)) {
                                                    throw new dq0();
                                                }
                                                InnerTubeLoggerKt.w$default(this.logger, TAG, "Remote player configs rejected: " + ((RemotePlayerConfigParser.ParseResult.Failure) parseResult).getReason(), null, null, 12, null);
                                                ensureLoadedFromCache(str7);
                                            }
                                        }
                                    }
                                }
                                obj2 = null;
                                zApplyConfigs = false;
                            } else {
                                obj2 = null;
                                zApplyConfigs = false;
                            }
                            an4Var7.e(obj2);
                            r10 = r11;
                            Boolean boolValueOf3 = Boolean.valueOf(zApplyConfigs);
                            r10.e(obj2);
                            return boolValueOf3;
                        } catch (Throwable th4) {
                            an4Var7.e(null);
                            throw th4;
                        }
                    }
                    z2 = c00561.Z$0;
                    an4Var = (an4) c00561.L$1;
                    str2 = (String) c00561.L$0;
                    mt.R(textWithoutRedirects);
                    if (ua3.m(configuredUrl(), str2)) {
                        long jB = q73.a.h().b();
                        if (!z2) {
                            try {
                                if (hasFreshCache(str2, jB)) {
                                    an4Var2 = this.mutex;
                                    c00561.L$0 = str2;
                                    c00561.L$1 = an4Var;
                                    c00561.L$2 = an4Var2;
                                    c00561.L$3 = null;
                                    c00561.Z$0 = z2;
                                    c00561.J$0 = jB;
                                    c00561.label = 2;
                                    if (an4Var2.c(c00561) != vz0Var) {
                                        r11 = an4Var;
                                        str3 = str2;
                                        ensureLoadedFromCache(str3);
                                        an4Var2.e(null);
                                        r9 = r11;
                                        obj2 = null;
                                        zApplyConfigs = false;
                                        r10 = r9;
                                        Boolean boolValueOf4 = Boolean.valueOf(zApplyConfigs);
                                        r10.e(obj2);
                                        return boolValueOf4;
                                    }
                                } else if (z2 && hasRecentRefreshAttempt(str2, jB)) {
                                    an4Var4 = this.mutex;
                                    c00561.L$0 = str2;
                                    c00561.L$1 = an4Var;
                                    c00561.L$2 = an4Var4;
                                    c00561.L$3 = null;
                                    c00561.Z$0 = z2;
                                    c00561.J$0 = jB;
                                    c00561.label = 3;
                                    if (an4Var4.c(c00561) != vz0Var) {
                                        r11 = an4Var;
                                        str6 = str2;
                                        ensureLoadedFromCache(str6);
                                        an4Var4.e(null);
                                        r9 = r11;
                                        obj2 = null;
                                        zApplyConfigs = false;
                                        r10 = r9;
                                        Boolean boolValueOf5 = Boolean.valueOf(zApplyConfigs);
                                        r10.e(obj2);
                                        return boolValueOf5;
                                    }
                                } else {
                                    cachedEtag = this.repository.getCachedEtag();
                                    if (!ua3.m(this.repository.getCachedSourceUrl(), str2)) {
                                        cachedEtag = null;
                                    }
                                    if (cachedEtag != null || wv6.f0(cachedEtag)) {
                                        cachedEtag = null;
                                    }
                                    try {
                                        try {
                                            urlValidatedSourceUrlOrNull$com_github_MetrolistGroup_innertubex = validatedSourceUrlOrNull$com_github_MetrolistGroup_innertubex(str2);
                                            if (urlValidatedSourceUrlOrNull$com_github_MetrolistGroup_innertubex != null) {
                                                nw2 nw2Var = this.httpClient;
                                                str4 = "Remote player configs HTTP ";
                                                try {
                                                    kt ktVar = new kt(cachedEtag, (byte) 21);
                                                    c00561.L$0 = str2;
                                                    c00561.L$1 = an4Var;
                                                    c00561.L$2 = null;
                                                    c00561.L$3 = null;
                                                    c00561.Z$0 = z2;
                                                    c00561.J$0 = jB;
                                                    c00561.label = 4;
                                                    textWithoutRedirects = RestrictedHttpFetchKt.getTextWithoutRedirects(nw2Var, urlValidatedSourceUrlOrNull$com_github_MetrolistGroup_innertubex, MAX_CONFIG_RESPONSE_BYTES, ktVar, c00561);
                                                    if (textWithoutRedirects != vz0Var) {
                                                        z3 = z2;
                                                        j = jB;
                                                        an4Var3 = an4Var;
                                                        str5 = str2;
                                                        restrictedTextResponse = (RestrictedTextResponse) textWithoutRedirects;
                                                        an4Var5 = an4Var3;
                                                        this.lastRefreshAttemptSourceUrl = str5;
                                                        this.lastRefreshAttemptAtMs = q73.a.h().b();
                                                        an4Var6 = this.mutex;
                                                        c00561.L$0 = str5;
                                                        c00561.L$1 = an4Var5;
                                                        c00561.L$2 = null;
                                                        c00561.L$3 = an4Var6;
                                                        c00561.L$4 = restrictedTextResponse;
                                                        c00561.L$5 = null;
                                                        c00561.Z$0 = z3;
                                                        c00561.J$0 = j;
                                                        c00561.label = 5;
                                                        if (an4Var6.c(c00561) != vz0Var) {
                                                            an4Var7 = an4Var6;
                                                            str7 = str5;
                                                            r11 = an4Var5;
                                                            if (ua3.m(configuredUrl(), str7)) {
                                                                if (restrictedTextResponse == null) {
                                                                    ensureLoadedFromCache(str7);
                                                                } else {
                                                                    i = restrictedTextResponse.getStatus().i;
                                                                    strF = restrictedTextResponse.getHeaders().f("ETag");
                                                                    if (i == 304) {
                                                                        this.repository.setCachedAtMs(q73.a.h().b());
                                                                        if (strF != null) {
                                                                            this.repository.setCachedEtag(strF);
                                                                        }
                                                                        ensureLoadedFromCache(str7);
                                                                        InnerTubeLoggerKt.d$default(this.logger, TAG, "Remote player configs unchanged (304)", null, null, 12, null);
                                                                    } else if (200 <= i) {
                                                                        InnerTubeLoggerKt.w$default(this.logger, TAG, str4 + i, null, null, 12, null);
                                                                        ensureLoadedFromCache(str7);
                                                                    } else {
                                                                        InnerTubeLoggerKt.w$default(this.logger, TAG, str4 + i, null, null, 12, null);
                                                                        ensureLoadedFromCache(str7);
                                                                    }
                                                                }
                                                                obj2 = null;
                                                                zApplyConfigs = false;
                                                            } else {
                                                                obj2 = null;
                                                                zApplyConfigs = false;
                                                            }
                                                            an4Var7.e(obj2);
                                                            r10 = r11;
                                                            Boolean boolValueOf6 = Boolean.valueOf(zApplyConfigs);
                                                            r10.e(obj2);
                                                            return boolValueOf6;
                                                        }
                                                    }
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    z3 = z2;
                                                    j = jB;
                                                    an4Var3 = an4Var;
                                                    str5 = str2;
                                                }
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            str4 = "Remote player configs HTTP ";
                                        }
                                        this.lastRefreshAttemptSourceUrl = str5;
                                        this.lastRefreshAttemptAtMs = q73.a.h().b();
                                        an4Var6 = this.mutex;
                                        c00561.L$0 = str5;
                                        c00561.L$1 = an4Var5;
                                        c00561.L$2 = null;
                                        c00561.L$3 = an4Var6;
                                        c00561.L$4 = restrictedTextResponse;
                                        c00561.L$5 = null;
                                        c00561.Z$0 = z3;
                                        c00561.J$0 = j;
                                        c00561.label = 5;
                                        if (an4Var6.c(c00561) != vz0Var) {
                                            an4Var7 = an4Var6;
                                            str7 = str5;
                                            r11 = an4Var5;
                                            if (ua3.m(configuredUrl(), str7)) {
                                                if (restrictedTextResponse == null) {
                                                    ensureLoadedFromCache(str7);
                                                } else {
                                                    i = restrictedTextResponse.getStatus().i;
                                                    strF = restrictedTextResponse.getHeaders().f("ETag");
                                                    if (i == 304) {
                                                        this.repository.setCachedAtMs(q73.a.h().b());
                                                        if (strF != null) {
                                                            this.repository.setCachedEtag(strF);
                                                        }
                                                        ensureLoadedFromCache(str7);
                                                        InnerTubeLoggerKt.d$default(this.logger, TAG, "Remote player configs unchanged (304)", null, null, 12, null);
                                                    } else if (200 <= i) {
                                                        InnerTubeLoggerKt.w$default(this.logger, TAG, str4 + i, null, null, 12, null);
                                                        ensureLoadedFromCache(str7);
                                                    } else {
                                                        InnerTubeLoggerKt.w$default(this.logger, TAG, str4 + i, null, null, 12, null);
                                                        ensureLoadedFromCache(str7);
                                                    }
                                                }
                                                obj2 = null;
                                                zApplyConfigs = false;
                                            } else {
                                                obj2 = null;
                                                zApplyConfigs = false;
                                            }
                                            an4Var7.e(obj2);
                                            r10 = r11;
                                            Boolean boolValueOf7 = Boolean.valueOf(zApplyConfigs);
                                            r10.e(obj2);
                                            return boolValueOf7;
                                        }
                                    } catch (CancellationException e7) {
                                        throw e7;
                                    }
                                    z3 = z2;
                                    j = jB;
                                    an4Var3 = an4Var;
                                    str5 = str2;
                                    InnerTubeLoggerKt.w$default(this.logger, TAG, "Remote player config refresh failed (" + logType(e) + ")", null, null, 12, null);
                                    restrictedTextResponse = null;
                                    an4Var5 = an4Var3;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                r11 = an4Var;
                                obj = null;
                                r8 = r11;
                                r8.e(obj);
                                throw th;
                            }
                        } else if (z2) {
                            cachedEtag = this.repository.getCachedEtag();
                            if (!ua3.m(this.repository.getCachedSourceUrl(), str2)) {
                                cachedEtag = null;
                            }
                            if (cachedEtag != null) {
                                cachedEtag = null;
                            } else {
                                cachedEtag = null;
                            }
                            urlValidatedSourceUrlOrNull$com_github_MetrolistGroup_innertubex = validatedSourceUrlOrNull$com_github_MetrolistGroup_innertubex(str2);
                            if (urlValidatedSourceUrlOrNull$com_github_MetrolistGroup_innertubex != null) {
                                nw2 nw2Var2 = this.httpClient;
                                str4 = "Remote player configs HTTP ";
                                kt ktVar2 = new kt(cachedEtag, (byte) 21);
                                c00561.L$0 = str2;
                                c00561.L$1 = an4Var;
                                c00561.L$2 = null;
                                c00561.L$3 = null;
                                c00561.Z$0 = z2;
                                c00561.J$0 = jB;
                                c00561.label = 4;
                                textWithoutRedirects = RestrictedHttpFetchKt.getTextWithoutRedirects(nw2Var2, urlValidatedSourceUrlOrNull$com_github_MetrolistGroup_innertubex, MAX_CONFIG_RESPONSE_BYTES, ktVar2, c00561);
                                if (textWithoutRedirects != vz0Var) {
                                    z3 = z2;
                                    j = jB;
                                    an4Var3 = an4Var;
                                    str5 = str2;
                                    restrictedTextResponse = (RestrictedTextResponse) textWithoutRedirects;
                                    an4Var5 = an4Var3;
                                    this.lastRefreshAttemptSourceUrl = str5;
                                    this.lastRefreshAttemptAtMs = q73.a.h().b();
                                    an4Var6 = this.mutex;
                                    c00561.L$0 = str5;
                                    c00561.L$1 = an4Var5;
                                    c00561.L$2 = null;
                                    c00561.L$3 = an4Var6;
                                    c00561.L$4 = restrictedTextResponse;
                                    c00561.L$5 = null;
                                    c00561.Z$0 = z3;
                                    c00561.J$0 = j;
                                    c00561.label = 5;
                                    if (an4Var6.c(c00561) != vz0Var) {
                                        an4Var7 = an4Var6;
                                        str7 = str5;
                                        r11 = an4Var5;
                                        if (ua3.m(configuredUrl(), str7)) {
                                            if (restrictedTextResponse == null) {
                                                ensureLoadedFromCache(str7);
                                            } else {
                                                i = restrictedTextResponse.getStatus().i;
                                                strF = restrictedTextResponse.getHeaders().f("ETag");
                                                if (i == 304) {
                                                    this.repository.setCachedAtMs(q73.a.h().b());
                                                    if (strF != null) {
                                                        this.repository.setCachedEtag(strF);
                                                    }
                                                    ensureLoadedFromCache(str7);
                                                    InnerTubeLoggerKt.d$default(this.logger, TAG, "Remote player configs unchanged (304)", null, null, 12, null);
                                                } else if (200 <= i) {
                                                    InnerTubeLoggerKt.w$default(this.logger, TAG, str4 + i, null, null, 12, null);
                                                    ensureLoadedFromCache(str7);
                                                } else {
                                                    InnerTubeLoggerKt.w$default(this.logger, TAG, str4 + i, null, null, 12, null);
                                                    ensureLoadedFromCache(str7);
                                                }
                                            }
                                            obj2 = null;
                                            zApplyConfigs = false;
                                        } else {
                                            obj2 = null;
                                            zApplyConfigs = false;
                                        }
                                        an4Var7.e(obj2);
                                        r10 = r11;
                                        Boolean boolValueOf8 = Boolean.valueOf(zApplyConfigs);
                                        r10.e(obj2);
                                        return boolValueOf8;
                                    }
                                }
                            }
                            z3 = z2;
                            j = jB;
                            an4Var3 = an4Var;
                            str5 = str2;
                            InnerTubeLoggerKt.w$default(this.logger, TAG, "Remote player config refresh failed (" + logType(e) + ")", null, null, 12, null);
                            restrictedTextResponse = null;
                            an4Var5 = an4Var3;
                            this.lastRefreshAttemptSourceUrl = str5;
                            this.lastRefreshAttemptAtMs = q73.a.h().b();
                            an4Var6 = this.mutex;
                            c00561.L$0 = str5;
                            c00561.L$1 = an4Var5;
                            c00561.L$2 = null;
                            c00561.L$3 = an4Var6;
                            c00561.L$4 = restrictedTextResponse;
                            c00561.L$5 = null;
                            c00561.Z$0 = z3;
                            c00561.J$0 = j;
                            c00561.label = 5;
                            if (an4Var6.c(c00561) != vz0Var) {
                                an4Var7 = an4Var6;
                                str7 = str5;
                                r11 = an4Var5;
                                if (ua3.m(configuredUrl(), str7)) {
                                    if (restrictedTextResponse == null) {
                                        ensureLoadedFromCache(str7);
                                    } else {
                                        i = restrictedTextResponse.getStatus().i;
                                        strF = restrictedTextResponse.getHeaders().f("ETag");
                                        if (i == 304) {
                                            this.repository.setCachedAtMs(q73.a.h().b());
                                            if (strF != null) {
                                                this.repository.setCachedEtag(strF);
                                            }
                                            ensureLoadedFromCache(str7);
                                            InnerTubeLoggerKt.d$default(this.logger, TAG, "Remote player configs unchanged (304)", null, null, 12, null);
                                        } else if (200 <= i) {
                                            InnerTubeLoggerKt.w$default(this.logger, TAG, str4 + i, null, null, 12, null);
                                            ensureLoadedFromCache(str7);
                                        } else {
                                            InnerTubeLoggerKt.w$default(this.logger, TAG, str4 + i, null, null, 12, null);
                                            ensureLoadedFromCache(str7);
                                        }
                                    }
                                    obj2 = null;
                                    zApplyConfigs = false;
                                } else {
                                    obj2 = null;
                                    zApplyConfigs = false;
                                }
                                an4Var7.e(obj2);
                                r10 = r11;
                                Boolean boolValueOf9 = Boolean.valueOf(zApplyConfigs);
                                r10.e(obj2);
                                return boolValueOf9;
                            }
                        } else {
                            cachedEtag = this.repository.getCachedEtag();
                            if (!ua3.m(this.repository.getCachedSourceUrl(), str2)) {
                                cachedEtag = null;
                            }
                            if (cachedEtag != null) {
                                cachedEtag = null;
                            } else {
                                cachedEtag = null;
                            }
                            urlValidatedSourceUrlOrNull$com_github_MetrolistGroup_innertubex = validatedSourceUrlOrNull$com_github_MetrolistGroup_innertubex(str2);
                            if (urlValidatedSourceUrlOrNull$com_github_MetrolistGroup_innertubex != null) {
                                nw2 nw2Var3 = this.httpClient;
                                str4 = "Remote player configs HTTP ";
                                kt ktVar3 = new kt(cachedEtag, (byte) 21);
                                c00561.L$0 = str2;
                                c00561.L$1 = an4Var;
                                c00561.L$2 = null;
                                c00561.L$3 = null;
                                c00561.Z$0 = z2;
                                c00561.J$0 = jB;
                                c00561.label = 4;
                                textWithoutRedirects = RestrictedHttpFetchKt.getTextWithoutRedirects(nw2Var3, urlValidatedSourceUrlOrNull$com_github_MetrolistGroup_innertubex, MAX_CONFIG_RESPONSE_BYTES, ktVar3, c00561);
                                if (textWithoutRedirects != vz0Var) {
                                    z3 = z2;
                                    j = jB;
                                    an4Var3 = an4Var;
                                    str5 = str2;
                                    restrictedTextResponse = (RestrictedTextResponse) textWithoutRedirects;
                                    an4Var5 = an4Var3;
                                    this.lastRefreshAttemptSourceUrl = str5;
                                    this.lastRefreshAttemptAtMs = q73.a.h().b();
                                    an4Var6 = this.mutex;
                                    c00561.L$0 = str5;
                                    c00561.L$1 = an4Var5;
                                    c00561.L$2 = null;
                                    c00561.L$3 = an4Var6;
                                    c00561.L$4 = restrictedTextResponse;
                                    c00561.L$5 = null;
                                    c00561.Z$0 = z3;
                                    c00561.J$0 = j;
                                    c00561.label = 5;
                                    if (an4Var6.c(c00561) != vz0Var) {
                                        an4Var7 = an4Var6;
                                        str7 = str5;
                                        r11 = an4Var5;
                                        if (ua3.m(configuredUrl(), str7)) {
                                            if (restrictedTextResponse == null) {
                                                ensureLoadedFromCache(str7);
                                            } else {
                                                i = restrictedTextResponse.getStatus().i;
                                                strF = restrictedTextResponse.getHeaders().f("ETag");
                                                if (i == 304) {
                                                    this.repository.setCachedAtMs(q73.a.h().b());
                                                    if (strF != null) {
                                                        this.repository.setCachedEtag(strF);
                                                    }
                                                    ensureLoadedFromCache(str7);
                                                    InnerTubeLoggerKt.d$default(this.logger, TAG, "Remote player configs unchanged (304)", null, null, 12, null);
                                                } else if (200 <= i) {
                                                    InnerTubeLoggerKt.w$default(this.logger, TAG, str4 + i, null, null, 12, null);
                                                    ensureLoadedFromCache(str7);
                                                } else {
                                                    InnerTubeLoggerKt.w$default(this.logger, TAG, str4 + i, null, null, 12, null);
                                                    ensureLoadedFromCache(str7);
                                                }
                                            }
                                            obj2 = null;
                                            zApplyConfigs = false;
                                        } else {
                                            obj2 = null;
                                            zApplyConfigs = false;
                                        }
                                        an4Var7.e(obj2);
                                        r10 = r11;
                                        Boolean boolValueOf10 = Boolean.valueOf(zApplyConfigs);
                                        r10.e(obj2);
                                        return boolValueOf10;
                                    }
                                }
                            }
                            z3 = z2;
                            j = jB;
                            an4Var3 = an4Var;
                            str5 = str2;
                            InnerTubeLoggerKt.w$default(this.logger, TAG, "Remote player config refresh failed (" + logType(e) + ")", null, null, 12, null);
                            restrictedTextResponse = null;
                            an4Var5 = an4Var3;
                            this.lastRefreshAttemptSourceUrl = str5;
                            this.lastRefreshAttemptAtMs = q73.a.h().b();
                            an4Var6 = this.mutex;
                            c00561.L$0 = str5;
                            c00561.L$1 = an4Var5;
                            c00561.L$2 = null;
                            c00561.L$3 = an4Var6;
                            c00561.L$4 = restrictedTextResponse;
                            c00561.L$5 = null;
                            c00561.Z$0 = z3;
                            c00561.J$0 = j;
                            c00561.label = 5;
                            if (an4Var6.c(c00561) != vz0Var) {
                                an4Var7 = an4Var6;
                                str7 = str5;
                                r11 = an4Var5;
                                if (ua3.m(configuredUrl(), str7)) {
                                    if (restrictedTextResponse == null) {
                                        ensureLoadedFromCache(str7);
                                    } else {
                                        i = restrictedTextResponse.getStatus().i;
                                        strF = restrictedTextResponse.getHeaders().f("ETag");
                                        if (i == 304) {
                                            this.repository.setCachedAtMs(q73.a.h().b());
                                            if (strF != null) {
                                                this.repository.setCachedEtag(strF);
                                            }
                                            ensureLoadedFromCache(str7);
                                            InnerTubeLoggerKt.d$default(this.logger, TAG, "Remote player configs unchanged (304)", null, null, 12, null);
                                        } else if (200 <= i) {
                                            InnerTubeLoggerKt.w$default(this.logger, TAG, str4 + i, null, null, 12, null);
                                            ensureLoadedFromCache(str7);
                                        } else {
                                            InnerTubeLoggerKt.w$default(this.logger, TAG, str4 + i, null, null, 12, null);
                                            ensureLoadedFromCache(str7);
                                        }
                                    }
                                    obj2 = null;
                                    zApplyConfigs = false;
                                } else {
                                    obj2 = null;
                                    zApplyConfigs = false;
                                }
                                an4Var7.e(obj2);
                                r10 = r11;
                                Boolean boolValueOf11 = Boolean.valueOf(zApplyConfigs);
                                r10.e(obj2);
                                return boolValueOf11;
                            }
                        }
                        return vz0Var;
                    }
                    r9 = an4Var;
                    obj2 = null;
                    zApplyConfigs = false;
                    r10 = r9;
                    Boolean boolValueOf12 = Boolean.valueOf(zApplyConfigs);
                    r10.e(obj2);
                    return boolValueOf12;
                } catch (Throwable th6) {
                    th = th6;
                    r11 = an4Var;
                    obj = null;
                    r8 = r11;
                    r8.e(obj);
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
            obj = null;
            r8 = r11;
            r8.e(obj);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit refresh$lambda$0$4(String str, ky2 ky2Var) {
        ky2Var.getClass();
        xi6.m(ky2Var, "User-Agent", OKHTTP_USER_AGENT);
        xi6.m(ky2Var, "Accept", "application/json");
        if (str != null) {
            xi6.m(ky2Var, "If-None-Match", str);
        }
        qz2 qz2Var = new qz2();
        refresh$lambda$0$4$1(qz2Var);
        ky2Var.b(qz2Var);
        return Unit.a;
    }

    private static final Unit refresh$lambda$0$4$1(qz2 qz2Var) {
        qz2Var.getClass();
        qz2Var.c(5000L);
        qz2Var.b(5000L);
        qz2Var.d(5000L);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object releaseStreamRejectionRefresh(String str, long j, cy0<? super Unit> cy0Var) {
        C00571 c00571;
        an4 an4Var;
        if (cy0Var instanceof C00571) {
            c00571 = (C00571) cy0Var;
            int i = c00571.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00571.label = i - Integer.MIN_VALUE;
            } else {
                c00571 = new C00571(cy0Var);
            }
        } else {
            c00571 = new C00571(cy0Var);
        }
        Object obj = c00571.result;
        vz0 vz0Var = vz0.i;
        int i2 = c00571.label;
        if (i2 == 0) {
            mt.R(obj);
            an4Var = this.mutex;
            c00571.L$0 = str;
            c00571.L$1 = an4Var;
            c00571.J$0 = j;
            c00571.label = 1;
            if (an4Var.c(c00571) == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = c00571.J$0;
            an4 an4Var2 = (an4) c00571.L$1;
            String str2 = (String) c00571.L$0;
            mt.R(obj);
            an4Var = an4Var2;
            str = str2;
        }
        try {
            if (ua3.m(this.lastStreamRejectionRefreshSourceUrl, str) && this.lastStreamRejectionRefreshAtMs == j) {
                this.lastStreamRejectionRefreshSourceUrl = null;
                this.lastStreamRejectionRefreshAtMs = 0L;
            }
            return Unit.a;
        } finally {
            an4Var.e(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object releaseUnknownHashRefresh(String str, long j, cy0<? super Unit> cy0Var) {
        C00581 c00581;
        an4 an4Var;
        if (cy0Var instanceof C00581) {
            c00581 = (C00581) cy0Var;
            int i = c00581.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00581.label = i - Integer.MIN_VALUE;
            } else {
                c00581 = new C00581(cy0Var);
            }
        } else {
            c00581 = new C00581(cy0Var);
        }
        Object obj = c00581.result;
        vz0 vz0Var = vz0.i;
        int i2 = c00581.label;
        if (i2 == 0) {
            mt.R(obj);
            an4Var = this.mutex;
            c00581.L$0 = str;
            c00581.L$1 = an4Var;
            c00581.J$0 = j;
            c00581.label = 1;
            if (an4Var.c(c00581) == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = c00581.J$0;
            an4 an4Var2 = (an4) c00581.L$1;
            String str2 = (String) c00581.L$0;
            mt.R(obj);
            an4Var = an4Var2;
            str = str2;
        }
        try {
            if (ua3.m(this.lastUnknownHashRefreshSourceUrl, str) && this.lastUnknownHashRefreshAtMs == j) {
                this.lastUnknownHashRefreshSourceUrl = null;
                this.lastUnknownHashRefreshAtMs = 0L;
            }
            return Unit.a;
        } finally {
            an4Var.e(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object reserveStreamRejectionRefresh(String str, cy0<? super Long> cy0Var) {
        C00591 c00591;
        String str2;
        an4 an4Var;
        Long l;
        if (cy0Var instanceof C00591) {
            c00591 = (C00591) cy0Var;
            int i = c00591.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00591.label = i - Integer.MIN_VALUE;
            } else {
                c00591 = new C00591(cy0Var);
            }
        } else {
            c00591 = new C00591(cy0Var);
        }
        Object obj = c00591.result;
        vz0 vz0Var = vz0.i;
        int i2 = c00591.label;
        if (i2 == 0) {
            mt.R(obj);
            an4 an4Var2 = this.mutex;
            c00591.L$0 = str;
            c00591.L$1 = an4Var2;
            c00591.label = 1;
            if (an4Var2.c(c00591) == vz0Var) {
                return vz0Var;
            }
            str2 = str;
            an4Var = an4Var2;
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            an4Var = (an4) c00591.L$1;
            String str3 = (String) c00591.L$0;
            mt.R(obj);
            str2 = str3;
        }
        try {
            long jB = q73.a.h().b();
            if (withinCooldown(this.lastStreamRejectionRefreshSourceUrl, this.lastStreamRejectionRefreshAtMs, str2, jB)) {
                l = null;
            } else {
                this.lastStreamRejectionRefreshSourceUrl = str2;
                this.lastStreamRejectionRefreshAtMs = jB;
                l = new Long(jB);
            }
            return l;
        } finally {
            an4Var.e(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object reserveUnknownHashRefresh(String str, cy0<? super Long> cy0Var) {
        C00601 c00601;
        String str2;
        an4 an4Var;
        Long l;
        if (cy0Var instanceof C00601) {
            c00601 = (C00601) cy0Var;
            int i = c00601.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00601.label = i - Integer.MIN_VALUE;
            } else {
                c00601 = new C00601(cy0Var);
            }
        } else {
            c00601 = new C00601(cy0Var);
        }
        Object obj = c00601.result;
        vz0 vz0Var = vz0.i;
        int i2 = c00601.label;
        if (i2 == 0) {
            mt.R(obj);
            an4 an4Var2 = this.mutex;
            c00601.L$0 = str;
            c00601.L$1 = an4Var2;
            c00601.label = 1;
            if (an4Var2.c(c00601) == vz0Var) {
                return vz0Var;
            }
            str2 = str;
            an4Var = an4Var2;
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            an4Var = (an4) c00601.L$1;
            String str3 = (String) c00601.L$0;
            mt.R(obj);
            str2 = str3;
        }
        try {
            long jB = q73.a.h().b();
            if (withinCooldown(this.lastUnknownHashRefreshSourceUrl, this.lastUnknownHashRefreshAtMs, str2, jB)) {
                l = null;
            } else {
                this.lastUnknownHashRefreshSourceUrl = str2;
                this.lastUnknownHashRefreshAtMs = jB;
                l = new Long(jB);
            }
            return l;
        } finally {
            an4Var.e(null);
        }
    }

    private final boolean withinCooldown(String str, long j, String str2, long j2) {
        if (ua3.m(str, str2)) {
            return j2 <= j || j2 - j < 300000;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object forceRefresh$com_github_MetrolistGroup_innertubex(String str, cy0<? super Boolean> cy0Var) throws Throwable {
        RemotePlayerConfigStore$forceRefresh$1 remotePlayerConfigStore$forceRefresh$1;
        String strConfiguredUrl;
        String str2;
        Object objReserveUnknownHashRefresh;
        String str3;
        Long l;
        long jLongValue;
        CancellationException cancellationException;
        long j;
        Object objRefresh;
        qt4 qt4Var;
        RemotePlayerConfigStore$forceRefresh$2 remotePlayerConfigStore$forceRefresh$2;
        if (cy0Var instanceof RemotePlayerConfigStore$forceRefresh$1) {
            remotePlayerConfigStore$forceRefresh$1 = (RemotePlayerConfigStore$forceRefresh$1) cy0Var;
            int i = remotePlayerConfigStore$forceRefresh$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                remotePlayerConfigStore$forceRefresh$1.label = i - Integer.MIN_VALUE;
            } else {
                remotePlayerConfigStore$forceRefresh$1 = new RemotePlayerConfigStore$forceRefresh$1(this, cy0Var);
            }
        } else {
            remotePlayerConfigStore$forceRefresh$1 = new RemotePlayerConfigStore$forceRefresh$1(this, cy0Var);
        }
        RemotePlayerConfigStore$forceRefresh$1 remotePlayerConfigStore$forceRefresh$3 = remotePlayerConfigStore$forceRefresh$1;
        Object obj = remotePlayerConfigStore$forceRefresh$3.result;
        int i2 = remotePlayerConfigStore$forceRefresh$3.label;
        Object obj2 = vz0.i;
        if (i2 == 0) {
            mt.R(obj);
            if (!this.repository.getEnabled()) {
                return Boolean.FALSE;
            }
            strConfiguredUrl = configuredUrl();
            if (strConfiguredUrl == null) {
                return Boolean.FALSE;
            }
            if (str != null) {
                remotePlayerConfigStore$forceRefresh$3.L$0 = null;
                remotePlayerConfigStore$forceRefresh$3.L$1 = strConfiguredUrl;
                remotePlayerConfigStore$forceRefresh$3.label = 1;
                Object objIsKnownHash = isKnownHash(str, strConfiguredUrl, remotePlayerConfigStore$forceRefresh$3);
                if (objIsKnownHash != obj2) {
                    obj = objIsKnownHash;
                    str2 = strConfiguredUrl;
                }
            } else {
                remotePlayerConfigStore$forceRefresh$3.L$0 = null;
                remotePlayerConfigStore$forceRefresh$3.L$1 = strConfiguredUrl;
                remotePlayerConfigStore$forceRefresh$3.label = 2;
                objReserveUnknownHashRefresh = reserveUnknownHashRefresh(strConfiguredUrl, remotePlayerConfigStore$forceRefresh$3);
                if (objReserveUnknownHashRefresh != obj2) {
                    str3 = strConfiguredUrl;
                    obj = objReserveUnknownHashRefresh;
                    l = (Long) obj;
                    if (l == null) {
                        return Boolean.FALSE;
                    }
                    jLongValue = l.longValue();
                    remotePlayerConfigStore$forceRefresh$3.L$0 = null;
                    remotePlayerConfigStore$forceRefresh$3.L$1 = str3;
                    remotePlayerConfigStore$forceRefresh$3.J$0 = jLongValue;
                    remotePlayerConfigStore$forceRefresh$3.label = 3;
                    objRefresh = refresh(str3, true, remotePlayerConfigStore$forceRefresh$3);
                    if (objRefresh != obj2) {
                        j = jLongValue;
                        obj = objRefresh;
                        return Boolean.valueOf(((Boolean) obj).booleanValue());
                    }
                }
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    CancellationException cancellationException2 = (CancellationException) remotePlayerConfigStore$forceRefresh$3.L$2;
                    mt.R(obj);
                    throw cancellationException2;
                }
                j = remotePlayerConfigStore$forceRefresh$3.J$0;
                str3 = (String) remotePlayerConfigStore$forceRefresh$3.L$1;
                try {
                    mt.R(obj);
                    return Boolean.valueOf(((Boolean) obj).booleanValue());
                } catch (CancellationException e) {
                    cancellationException = e;
                    String str4 = str3;
                    qt4Var = qt4.m;
                    remotePlayerConfigStore$forceRefresh$2 = new RemotePlayerConfigStore$forceRefresh$2(this, str4, j, null);
                    remotePlayerConfigStore$forceRefresh$3.L$0 = null;
                    remotePlayerConfigStore$forceRefresh$3.L$1 = null;
                    remotePlayerConfigStore$forceRefresh$3.L$2 = cancellationException;
                    remotePlayerConfigStore$forceRefresh$3.J$0 = j;
                    remotePlayerConfigStore$forceRefresh$3.label = 4;
                    if (ua3.x0(qt4Var, remotePlayerConfigStore$forceRefresh$2, remotePlayerConfigStore$forceRefresh$3) != obj2) {
                        throw cancellationException;
                    }
                    return obj2;
                }
            }
            String str5 = (String) remotePlayerConfigStore$forceRefresh$3.L$1;
            mt.R(obj);
            str3 = str5;
            l = (Long) obj;
            if (l == null) {
                return Boolean.FALSE;
            }
            jLongValue = l.longValue();
            try {
                remotePlayerConfigStore$forceRefresh$3.L$0 = null;
                remotePlayerConfigStore$forceRefresh$3.L$1 = str3;
                remotePlayerConfigStore$forceRefresh$3.J$0 = jLongValue;
                remotePlayerConfigStore$forceRefresh$3.label = 3;
                objRefresh = refresh(str3, true, remotePlayerConfigStore$forceRefresh$3);
                if (objRefresh != obj2) {
                    j = jLongValue;
                    obj = objRefresh;
                    return Boolean.valueOf(((Boolean) obj).booleanValue());
                }
            } catch (CancellationException e2) {
                cancellationException = e2;
                j = jLongValue;
                String str6 = str3;
                qt4Var = qt4.m;
                remotePlayerConfigStore$forceRefresh$2 = new RemotePlayerConfigStore$forceRefresh$2(this, str6, j, null);
                remotePlayerConfigStore$forceRefresh$3.L$0 = null;
                remotePlayerConfigStore$forceRefresh$3.L$1 = null;
                remotePlayerConfigStore$forceRefresh$3.L$2 = cancellationException;
                remotePlayerConfigStore$forceRefresh$3.J$0 = j;
                remotePlayerConfigStore$forceRefresh$3.label = 4;
                if (ua3.x0(qt4Var, remotePlayerConfigStore$forceRefresh$2, remotePlayerConfigStore$forceRefresh$3) != obj2) {
                    throw cancellationException;
                }
            }
            return obj2;
        }
        str2 = (String) remotePlayerConfigStore$forceRefresh$3.L$1;
        mt.R(obj);
        if (((Boolean) obj).booleanValue()) {
            return Boolean.FALSE;
        }
        strConfiguredUrl = str2;
        remotePlayerConfigStore$forceRefresh$3.L$0 = null;
        remotePlayerConfigStore$forceRefresh$3.L$1 = strConfiguredUrl;
        remotePlayerConfigStore$forceRefresh$3.label = 2;
        objReserveUnknownHashRefresh = reserveUnknownHashRefresh(strConfiguredUrl, remotePlayerConfigStore$forceRefresh$3);
        if (objReserveUnknownHashRefresh != obj2) {
            str3 = strConfiguredUrl;
            obj = objReserveUnknownHashRefresh;
            l = (Long) obj;
            if (l == null) {
                return Boolean.FALSE;
            }
            jLongValue = l.longValue();
            remotePlayerConfigStore$forceRefresh$3.L$0 = null;
            remotePlayerConfigStore$forceRefresh$3.L$1 = str3;
            remotePlayerConfigStore$forceRefresh$3.J$0 = jLongValue;
            remotePlayerConfigStore$forceRefresh$3.label = 3;
            objRefresh = refresh(str3, true, remotePlayerConfigStore$forceRefresh$3);
            if (objRefresh != obj2) {
                j = jLongValue;
                obj = objRefresh;
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getConfig$com_github_MetrolistGroup_innertubex(String str, cy0<? super RemotePlayerConfigParser.HardcodedPlayerConfig> cy0Var) {
        RemotePlayerConfigStore$getConfig$1 remotePlayerConfigStore$getConfig$1;
        String strExtractPlayerHash;
        String strConfiguredUrl;
        String str2;
        String str3;
        if (cy0Var instanceof RemotePlayerConfigStore$getConfig$1) {
            remotePlayerConfigStore$getConfig$1 = (RemotePlayerConfigStore$getConfig$1) cy0Var;
            int i = remotePlayerConfigStore$getConfig$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                remotePlayerConfigStore$getConfig$1.label = i - Integer.MIN_VALUE;
            } else {
                remotePlayerConfigStore$getConfig$1 = new RemotePlayerConfigStore$getConfig$1(this, cy0Var);
            }
        } else {
            remotePlayerConfigStore$getConfig$1 = new RemotePlayerConfigStore$getConfig$1(this, cy0Var);
        }
        Object obj = remotePlayerConfigStore$getConfig$1.result;
        Object obj2 = vz0.i;
        int i2 = remotePlayerConfigStore$getConfig$1.label;
        if (i2 == 0) {
            mt.R(obj);
            if (!this.repository.getEnabled() || (strExtractPlayerHash = RemotePlayerConfigParser.INSTANCE.extractPlayerHash(str)) == null || (strConfiguredUrl = configuredUrl()) == null) {
                return null;
            }
            remotePlayerConfigStore$getConfig$1.L$0 = null;
            remotePlayerConfigStore$getConfig$1.L$1 = strExtractPlayerHash;
            remotePlayerConfigStore$getConfig$1.L$2 = strConfiguredUrl;
            remotePlayerConfigStore$getConfig$1.label = 1;
            if (refreshIfStale$com_github_MetrolistGroup_innertubex(remotePlayerConfigStore$getConfig$1) == obj2) {
                return obj2;
            }
            str2 = strExtractPlayerHash;
            str3 = strConfiguredUrl;
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str3 = (String) remotePlayerConfigStore$getConfig$1.L$2;
            str2 = (String) remotePlayerConfigStore$getConfig$1.L$1;
            mt.R(obj);
        }
        Map<String, RemotePlayerConfigParser.HardcodedPlayerConfig> map = this.configs;
        if (!ua3.m(this.configSourceUrl, str3)) {
            map = null;
        }
        if (map != null) {
            return map.get(str2);
        }
        return null;
    }

    public final long getConfigEpoch$com_github_MetrolistGroup_innertubex() {
        return this.configEpoch;
    }

    public final PlayerConfigRepository getRepository$com_github_MetrolistGroup_innertubex() {
        return this.repository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getSignatureTimestamp(String str, cy0<? super Integer> cy0Var) {
        C00541 c00541;
        if (cy0Var instanceof C00541) {
            c00541 = (C00541) cy0Var;
            int i = c00541.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00541.label = i - Integer.MIN_VALUE;
            } else {
                c00541 = new C00541(cy0Var);
            }
        } else {
            c00541 = new C00541(cy0Var);
        }
        Object config$com_github_MetrolistGroup_innertubex = c00541.result;
        int i2 = c00541.label;
        Object obj = vz0.i;
        if (i2 == 0) {
            mt.R(config$com_github_MetrolistGroup_innertubex);
            c00541.L$0 = str;
            c00541.label = 1;
            config$com_github_MetrolistGroup_innertubex = getConfig$com_github_MetrolistGroup_innertubex(str, c00541);
            if (config$com_github_MetrolistGroup_innertubex != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(config$com_github_MetrolistGroup_innertubex);
            return config$com_github_MetrolistGroup_innertubex;
        }
        str = (String) c00541.L$0;
        mt.R(config$com_github_MetrolistGroup_innertubex);
        RemotePlayerConfigParser.HardcodedPlayerConfig hardcodedPlayerConfig = (RemotePlayerConfigParser.HardcodedPlayerConfig) config$com_github_MetrolistGroup_innertubex;
        if (hardcodedPlayerConfig != null) {
            return new Integer(hardcodedPlayerConfig.getSignatureTimestamp());
        }
        c00541.L$0 = null;
        c00541.label = 2;
        Object legacySignatureTimestamp = getLegacySignatureTimestamp(str, c00541);
        return legacySignatureTimestamp == obj ? obj : legacySignatureTimestamp;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object refreshAfterStreamRejection$com_github_MetrolistGroup_innertubex(cy0<? super Boolean> cy0Var) throws Throwable {
        RemotePlayerConfigStore$refreshAfterStreamRejection$1 remotePlayerConfigStore$refreshAfterStreamRejection$1;
        String str;
        String str2;
        long j;
        long j2;
        qt4 qt4Var;
        RemotePlayerConfigStore$refreshAfterStreamRejection$2 remotePlayerConfigStore$refreshAfterStreamRejection$2;
        if (cy0Var instanceof RemotePlayerConfigStore$refreshAfterStreamRejection$1) {
            remotePlayerConfigStore$refreshAfterStreamRejection$1 = (RemotePlayerConfigStore$refreshAfterStreamRejection$1) cy0Var;
            int i = remotePlayerConfigStore$refreshAfterStreamRejection$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                remotePlayerConfigStore$refreshAfterStreamRejection$1.label = i - Integer.MIN_VALUE;
            } else {
                remotePlayerConfigStore$refreshAfterStreamRejection$1 = new RemotePlayerConfigStore$refreshAfterStreamRejection$1(this, cy0Var);
            }
        } else {
            remotePlayerConfigStore$refreshAfterStreamRejection$1 = new RemotePlayerConfigStore$refreshAfterStreamRejection$1(this, cy0Var);
        }
        RemotePlayerConfigStore$refreshAfterStreamRejection$1 remotePlayerConfigStore$refreshAfterStreamRejection$3 = remotePlayerConfigStore$refreshAfterStreamRejection$1;
        Object objRefresh = remotePlayerConfigStore$refreshAfterStreamRejection$3.result;
        int i2 = remotePlayerConfigStore$refreshAfterStreamRejection$3.label;
        Object obj = vz0.i;
        if (i2 == 0) {
            mt.R(objRefresh);
            if (!this.repository.getEnabled()) {
                return Boolean.FALSE;
            }
            String strConfiguredUrl = configuredUrl();
            if (strConfiguredUrl == null) {
                return Boolean.FALSE;
            }
            remotePlayerConfigStore$refreshAfterStreamRejection$3.L$0 = strConfiguredUrl;
            remotePlayerConfigStore$refreshAfterStreamRejection$3.label = 1;
            Object objReserveStreamRejectionRefresh = reserveStreamRejectionRefresh(strConfiguredUrl, remotePlayerConfigStore$refreshAfterStreamRejection$3);
            if (objReserveStreamRejectionRefresh != obj) {
                str = strConfiguredUrl;
                objRefresh = objReserveStreamRejectionRefresh;
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                CancellationException cancellationException = (CancellationException) remotePlayerConfigStore$refreshAfterStreamRejection$3.L$1;
                mt.R(objRefresh);
                throw cancellationException;
            }
            j2 = remotePlayerConfigStore$refreshAfterStreamRejection$3.J$0;
            str = (String) remotePlayerConfigStore$refreshAfterStreamRejection$3.L$0;
            try {
                mt.R(objRefresh);
                return Boolean.valueOf(((Boolean) objRefresh).booleanValue());
            } catch (CancellationException e) {
                e = e;
                str2 = str;
                j = j2;
                qt4Var = qt4.m;
                remotePlayerConfigStore$refreshAfterStreamRejection$2 = new RemotePlayerConfigStore$refreshAfterStreamRejection$2(this, str2, j, null);
                remotePlayerConfigStore$refreshAfterStreamRejection$3.L$0 = null;
                remotePlayerConfigStore$refreshAfterStreamRejection$3.L$1 = e;
                remotePlayerConfigStore$refreshAfterStreamRejection$3.J$0 = j;
                remotePlayerConfigStore$refreshAfterStreamRejection$3.label = 3;
                if (ua3.x0(qt4Var, remotePlayerConfigStore$refreshAfterStreamRejection$2, remotePlayerConfigStore$refreshAfterStreamRejection$3) != obj) {
                    throw e;
                }
                return obj;
            }
        }
        str = (String) remotePlayerConfigStore$refreshAfterStreamRejection$3.L$0;
        mt.R(objRefresh);
        Long l = (Long) objRefresh;
        if (l == null) {
            return Boolean.FALSE;
        }
        long jLongValue = l.longValue();
        try {
            remotePlayerConfigStore$refreshAfterStreamRejection$3.L$0 = str;
            remotePlayerConfigStore$refreshAfterStreamRejection$3.J$0 = jLongValue;
            remotePlayerConfigStore$refreshAfterStreamRejection$3.label = 2;
            objRefresh = refresh(str, true, remotePlayerConfigStore$refreshAfterStreamRejection$3);
            if (objRefresh != obj) {
                j2 = jLongValue;
                return Boolean.valueOf(((Boolean) objRefresh).booleanValue());
            }
        } catch (CancellationException e2) {
            e = e2;
            str2 = str;
            j = jLongValue;
            qt4Var = qt4.m;
            remotePlayerConfigStore$refreshAfterStreamRejection$2 = new RemotePlayerConfigStore$refreshAfterStreamRejection$2(this, str2, j, null);
            remotePlayerConfigStore$refreshAfterStreamRejection$3.L$0 = null;
            remotePlayerConfigStore$refreshAfterStreamRejection$3.L$1 = e;
            remotePlayerConfigStore$refreshAfterStreamRejection$3.J$0 = j;
            remotePlayerConfigStore$refreshAfterStreamRejection$3.label = 3;
            if (ua3.x0(qt4Var, remotePlayerConfigStore$refreshAfterStreamRejection$2, remotePlayerConfigStore$refreshAfterStreamRejection$3) != obj) {
                throw e;
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object refreshIfStale$com_github_MetrolistGroup_innertubex(cy0<? super Unit> cy0Var) {
        RemotePlayerConfigStore$refreshIfStale$1 remotePlayerConfigStore$refreshIfStale$1;
        an4 an4Var;
        String str;
        an4 an4Var2;
        String str2;
        if (cy0Var instanceof RemotePlayerConfigStore$refreshIfStale$1) {
            remotePlayerConfigStore$refreshIfStale$1 = (RemotePlayerConfigStore$refreshIfStale$1) cy0Var;
            int i = remotePlayerConfigStore$refreshIfStale$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                remotePlayerConfigStore$refreshIfStale$1.label = i - Integer.MIN_VALUE;
            } else {
                remotePlayerConfigStore$refreshIfStale$1 = new RemotePlayerConfigStore$refreshIfStale$1(this, cy0Var);
            }
        } else {
            remotePlayerConfigStore$refreshIfStale$1 = new RemotePlayerConfigStore$refreshIfStale$1(this, cy0Var);
        }
        Object obj = remotePlayerConfigStore$refreshIfStale$1.result;
        int i2 = remotePlayerConfigStore$refreshIfStale$1.label;
        Unit unit = Unit.a;
        if (i2 != 0) {
            if (i2 == 1) {
                an4Var2 = (an4) remotePlayerConfigStore$refreshIfStale$1.L$1;
                str2 = (String) remotePlayerConfigStore$refreshIfStale$1.L$0;
                mt.R(obj);
                try {
                    ensureLoadedFromCache(str2);
                    return unit;
                } finally {
                    an4Var2.e(null);
                }
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(obj);
                return unit;
            }
            an4Var = (an4) remotePlayerConfigStore$refreshIfStale$1.L$1;
            str = (String) remotePlayerConfigStore$refreshIfStale$1.L$0;
            mt.R(obj);
            try {
                ensureLoadedFromCache(str);
                return unit;
            } finally {
                an4Var.e(null);
            }
        }
        mt.R(obj);
        if (this.repository.getEnabled()) {
            long jB = q73.a.h().b();
            String strConfiguredUrl = configuredUrl();
            if (strConfiguredUrl != null) {
                boolean zHasFreshCache = hasFreshCache(strConfiguredUrl, jB);
                Object obj2 = vz0.i;
                if (zHasFreshCache) {
                    an4Var2 = this.mutex;
                    remotePlayerConfigStore$refreshIfStale$1.L$0 = strConfiguredUrl;
                    remotePlayerConfigStore$refreshIfStale$1.L$1 = an4Var2;
                    remotePlayerConfigStore$refreshIfStale$1.J$0 = jB;
                    remotePlayerConfigStore$refreshIfStale$1.label = 1;
                    if (an4Var2.c(remotePlayerConfigStore$refreshIfStale$1) != obj2) {
                        str2 = strConfiguredUrl;
                        ensureLoadedFromCache(str2);
                        return unit;
                    }
                } else if (hasRecentRefreshAttempt(strConfiguredUrl, jB)) {
                    an4Var = this.mutex;
                    remotePlayerConfigStore$refreshIfStale$1.L$0 = strConfiguredUrl;
                    remotePlayerConfigStore$refreshIfStale$1.L$1 = an4Var;
                    remotePlayerConfigStore$refreshIfStale$1.J$0 = jB;
                    remotePlayerConfigStore$refreshIfStale$1.label = 2;
                    if (an4Var.c(remotePlayerConfigStore$refreshIfStale$1) != obj2) {
                        str = strConfiguredUrl;
                        ensureLoadedFromCache(str);
                        return unit;
                    }
                } else {
                    remotePlayerConfigStore$refreshIfStale$1.L$0 = null;
                    remotePlayerConfigStore$refreshIfStale$1.J$0 = jB;
                    remotePlayerConfigStore$refreshIfStale$1.label = 3;
                    if (refresh(strConfiguredUrl, false, remotePlayerConfigStore$refreshIfStale$1) == obj2) {
                    }
                }
                return obj2;
            }
        }
        return unit;
    }

    public final Url validatedSourceUrlOrNull$com_github_MetrolistGroup_innertubex(String str) {
        Object dx5Var;
        str.getClass();
        try {
            dx5Var = dj6.b(str).b();
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        if (dx5Var instanceof dx5) {
            dx5Var = null;
        }
        Url url = (Url) dx5Var;
        if (url == null || !url.getProtocol().i.equals("https")) {
            return null;
        }
        String host = url.getHost();
        int iHashCode = host.hashCode();
        boolean zK = false;
        if (iHashCode != -1860764461) {
            if (iHashCode != 1367311960) {
                if (iHashCode == 1985010934 && host.equals("github.com")) {
                    zK = dw6.K(url.getEncodedPath(), "/MetrolistGroup/faraday/releases/download/", false);
                }
            } else if (host.equals("raw.githubusercontent.com")) {
                zK = dw6.K(url.getEncodedPath(), "/MetrolistGroup/faraday/", false);
            }
        } else if (host.equals("cdn.jsdelivr.net")) {
            zK = dw6.K(url.getEncodedPath(), "/gh/MetrolistGroup/faraday@", false);
        }
        if (zK) {
            return url;
        }
        return null;
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ RemotePlayerConfigStore(nw2 nw2Var, PlayerConfigRepository playerConfigRepository, InnerTubeLogger innerTubeLogger, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(nw2Var, playerConfigRepository, (i & 4) != 0 ? InnerTubeLogger.Companion.getNONE() : innerTubeLogger);
    }
}
