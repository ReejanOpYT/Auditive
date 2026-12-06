package com.metrolist.innertubex.extraction;

import defpackage.cy0;
import defpackage.ed0;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface TokenProvider {

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class DefaultImpls {
        @Deprecated
        public static Object close(TokenProvider tokenProvider, cy0<? super Unit> cy0Var) {
            return TokenProvider.super.close(cy0Var);
        }

        @Deprecated
        public static TokenProviderCapabilities getCapabilities(TokenProvider tokenProvider) {
            return TokenProvider.super.getCapabilities();
        }

        @Deprecated
        public static Object invalidateAttestation(TokenProvider tokenProvider, cy0<? super Unit> cy0Var) {
            return TokenProvider.super.invalidateAttestation(cy0Var);
        }

        @Deprecated
        public static Object prewarm(TokenProvider tokenProvider, String str, cy0<? super Unit> cy0Var) {
            return TokenProvider.super.prewarm(str, cy0Var);
        }
    }

    static /* synthetic */ Object close$suspendImpl(TokenProvider tokenProvider, cy0<? super Unit> cy0Var) {
        return Unit.a;
    }

    static /* synthetic */ Object getPoToken$default(TokenProvider tokenProvider, String str, String str2, String str3, cy0 cy0Var, int i, Object obj) {
        if (obj != null) {
            ed0.h("Super calls with default arguments not supported in this target, function: getPoToken");
            return null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return tokenProvider.getPoToken(str, str2, str3, cy0Var);
    }

    static /* synthetic */ Object invalidateAttestation$suspendImpl(TokenProvider tokenProvider, cy0<? super Unit> cy0Var) {
        return Unit.a;
    }

    static /* synthetic */ Object prewarm$default(TokenProvider tokenProvider, String str, cy0 cy0Var, int i, Object obj) {
        if (obj != null) {
            ed0.h("Super calls with default arguments not supported in this target, function: prewarm");
            return null;
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return tokenProvider.prewarm(str, cy0Var);
    }

    static /* synthetic */ Object prewarm$suspendImpl(TokenProvider tokenProvider, String str, cy0<? super Unit> cy0Var) {
        return Unit.a;
    }

    default Object close(cy0<? super Unit> cy0Var) {
        return close$suspendImpl(this, cy0Var);
    }

    default TokenProviderCapabilities getCapabilities() {
        return new TokenProviderCapabilities(null, false, 3, null);
    }

    Object getPoToken(String str, String str2, String str3, cy0<? super PoTokenResult> cy0Var);

    default Object invalidateAttestation(cy0<? super Unit> cy0Var) {
        return invalidateAttestation$suspendImpl(this, cy0Var);
    }

    default Object prewarm(String str, cy0<? super Unit> cy0Var) {
        return prewarm$suspendImpl(this, str, cy0Var);
    }
}
