package com.metrolist.innertubex.cipher;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface PlayerConfigRepository {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final PlayerConfigRepository disabled() {
            return new PlayerConfigRepository() { // from class: com.metrolist.innertubex.cipher.PlayerConfigRepository$Companion$disabled$1
                private long cachedAtMs;
                private final boolean enabled;
                private final String sourceUrl = VideoStream.RESOLUTION_UNKNOWN;
                private final String defaultSourceUrl = VideoStream.RESOLUTION_UNKNOWN;
                private String cachedJson = VideoStream.RESOLUTION_UNKNOWN;
                private String cachedSourceUrl = VideoStream.RESOLUTION_UNKNOWN;
                private String cachedEtag = VideoStream.RESOLUTION_UNKNOWN;

                @Override // com.metrolist.innertubex.cipher.PlayerConfigRepository
                public long getCachedAtMs() {
                    return this.cachedAtMs;
                }

                @Override // com.metrolist.innertubex.cipher.PlayerConfigRepository
                public String getCachedEtag() {
                    return this.cachedEtag;
                }

                @Override // com.metrolist.innertubex.cipher.PlayerConfigRepository
                public String getCachedJson() {
                    return this.cachedJson;
                }

                @Override // com.metrolist.innertubex.cipher.PlayerConfigRepository
                public String getCachedSourceUrl() {
                    return this.cachedSourceUrl;
                }

                @Override // com.metrolist.innertubex.cipher.PlayerConfigRepository
                public String getDefaultSourceUrl() {
                    return this.defaultSourceUrl;
                }

                @Override // com.metrolist.innertubex.cipher.PlayerConfigRepository
                public boolean getEnabled() {
                    return this.enabled;
                }

                @Override // com.metrolist.innertubex.cipher.PlayerConfigRepository
                public String getSourceUrl() {
                    return this.sourceUrl;
                }

                @Override // com.metrolist.innertubex.cipher.PlayerConfigRepository
                public void setCachedAtMs(long j) {
                    this.cachedAtMs = j;
                }

                @Override // com.metrolist.innertubex.cipher.PlayerConfigRepository
                public void setCachedEtag(String str) {
                    str.getClass();
                    this.cachedEtag = str;
                }

                @Override // com.metrolist.innertubex.cipher.PlayerConfigRepository
                public void setCachedJson(String str) {
                    str.getClass();
                    this.cachedJson = str;
                }

                @Override // com.metrolist.innertubex.cipher.PlayerConfigRepository
                public void setCachedSourceUrl(String str) {
                    str.getClass();
                    this.cachedSourceUrl = str;
                }
            };
        }
    }

    long getCachedAtMs();

    String getCachedEtag();

    String getCachedJson();

    String getCachedSourceUrl();

    String getDefaultSourceUrl();

    boolean getEnabled();

    String getSourceUrl();

    void setCachedAtMs(long j);

    void setCachedEtag(String str);

    void setCachedJson(String str);

    void setCachedSourceUrl(String str);
}
