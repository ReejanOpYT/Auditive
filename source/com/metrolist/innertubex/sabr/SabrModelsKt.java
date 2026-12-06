package com.metrolist.innertubex.sabr;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class SabrModelsKt {
    public static final SabrProtocolException findSabrProtocolException(Throwable th) {
        th.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (th != null && linkedHashSet.add(th)) {
            if (th instanceof SabrProtocolException) {
                return (SabrProtocolException) th;
            }
            th = th.getCause();
        }
        return null;
    }

    public static final SabrRecoveryAction sabrRecoveryAction(SabrFailureKind sabrFailureKind, boolean z) {
        return (sabrFailureKind != SabrFailureKind.ATTESTATION_REQUIRED || z) ? SabrRecoveryAction.EXCLUDE_PROFILE : SabrRecoveryAction.REFRESH_ATTESTATION;
    }
}
