package com.metrolist.innertubex.cipher;

import defpackage.g21;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ZemerCipherSolverKt {
    public static final String faradayCipherPlayerUrl(String str) {
        str.getClass();
        String strExtractPlayerHash = RemotePlayerConfigParser.INSTANCE.extractPlayerHash(str);
        if (strExtractPlayerHash != null) {
            return g21.o("https://www.youtube.com/s/player/", strExtractPlayerHash, "/player_ias.vflset/en_GB/base.js");
        }
        return null;
    }
}
