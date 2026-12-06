package com.metrolist.innertubex.sabr;

import defpackage.jb1;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public enum SabrFailureKind {
    PROTOCOL,
    ATTESTATION_REQUIRED,
    RELOAD_PLAYER;

    private static final /* synthetic */ EnumEntries $ENTRIES = jb1.u(values());

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
