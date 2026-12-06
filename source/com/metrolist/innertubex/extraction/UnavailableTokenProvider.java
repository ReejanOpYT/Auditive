package com.metrolist.innertubex.extraction;

import defpackage.cy0;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class UnavailableTokenProvider implements TokenProvider {
    public static final UnavailableTokenProvider INSTANCE = new UnavailableTokenProvider();

    private UnavailableTokenProvider() {
    }

    @Override // com.metrolist.innertubex.extraction.TokenProvider
    public /* bridge */ Object close(cy0<? super Unit> cy0Var) {
        return super.close(cy0Var);
    }

    @Override // com.metrolist.innertubex.extraction.TokenProvider
    public /* bridge */ TokenProviderCapabilities getCapabilities() {
        return super.getCapabilities();
    }

    @Override // com.metrolist.innertubex.extraction.TokenProvider
    public Object getPoToken(String str, String str2, String str3, cy0<? super PoTokenResult> cy0Var) {
        return null;
    }

    @Override // com.metrolist.innertubex.extraction.TokenProvider
    public /* bridge */ Object invalidateAttestation(cy0<? super Unit> cy0Var) {
        return super.invalidateAttestation(cy0Var);
    }

    @Override // com.metrolist.innertubex.extraction.TokenProvider
    public /* bridge */ Object prewarm(String str, cy0<? super Unit> cy0Var) {
        return super.prewarm(str, cy0Var);
    }
}
