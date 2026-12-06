package com.auditive.app.data.lyrics;

import defpackage.cy0;
import defpackage.gg2;
import defpackage.gg3;
import defpackage.uv3;
import defpackage.uy6;
import defpackage.uz0;
import defpackage.wv3;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends uy6 implements gg2 {
    public String i;
    public String m;
    public String n;
    public byte o;
    public final /* synthetic */ String p;
    public final /* synthetic */ String q;
    public final /* synthetic */ Integer r;
    public final /* synthetic */ gg3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, String str2, Integer num, gg3 gg3Var, cy0 cy0Var) {
        super(2, cy0Var);
        this.p = str;
        this.q = str2;
        this.r = num;
        this.s = gg3Var;
    }

    public static final long k(Integer num, KugouCandidate kugouCandidate) {
        if (num == null || num.intValue() <= 0 || kugouCandidate.getDuration() <= 0) {
            return 0L;
        }
        return Math.abs(kugouCandidate.getDuration() - (((long) num.intValue()) * 1000));
    }

    public static final boolean l(String str, String str2, String str3, String str4, KugouCandidate kugouCandidate) {
        uv3 uv3Var = wv3.Companion;
        String song = kugouCandidate.getSong();
        uv3Var.getClass();
        if (!uv3.e(str, song)) {
            return false;
        }
        String strB = uv3.b(kugouCandidate.getSinger());
        String strC = uv3.c(kugouCandidate.getSong());
        if (uv3.a(strB, str2)) {
            return uv3.g(strC, str3) || uv3.g(strC, str4);
        }
        return false;
    }

    @Override // defpackage.s20
    public final cy0 create(Object obj, cy0 cy0Var) {
        return new h(this.p, this.q, this.r, this.s, cy0Var);
    }

    @Override // defpackage.gg2
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((uz0) obj, (cy0) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x01a4 A[PHI: r9
      0x01a4: PHI (r9v9 com.auditive.app.data.lyrics.KugouCandidate) = 
      (r9v8 com.auditive.app.data.lyrics.KugouCandidate)
      (r9v13 com.auditive.app.data.lyrics.KugouCandidate)
      (r9v15 com.auditive.app.data.lyrics.KugouCandidate)
     binds: [B:61:0x0176, B:70:0x0197, B:72:0x01a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x01b7 A[Catch: Exception -> 0x023c, CancellationException -> 0x023e, TRY_ENTER, TryCatch #5 {CancellationException -> 0x023e, Exception -> 0x023c, blocks: (B:6:0x0021, B:82:0x0211, B:85:0x0217, B:88:0x022f, B:91:0x0237, B:11:0x0034, B:41:0x0105, B:44:0x010d, B:47:0x0128, B:48:0x0135, B:50:0x013b, B:52:0x0148, B:53:0x014c, B:54:0x015b, B:56:0x0161, B:60:0x0174, B:62:0x0178, B:63:0x017c, B:65:0x0182, B:69:0x0195, B:71:0x0199, B:75:0x01a6, B:79:0x01b7, B:18:0x0054, B:23:0x0071, B:25:0x0079, B:30:0x0086, B:33:0x00b8, B:35:0x00be, B:37:0x00ca), top: B:105:0x001b }] */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x020e, code lost:
    
        if (r0 == r15) goto L81;
     */
    @Override // defpackage.s20
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.auditive.app.data.lyrics.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
