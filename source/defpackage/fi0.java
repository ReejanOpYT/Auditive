package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fi0 implements s72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    public fi0(at5 at5Var, s72 s72Var, String[] strArr, int[] iArr) {
        this.i = (byte) 4;
        this.m = at5Var;
        this.p = s72Var;
        this.n = strArr;
        this.o = iArr;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        if (r4.emit(r2, r5) == r10) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00aa, code lost:
    
        if (r4.emit(r2, r5) == r10) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ac, code lost:
    
        return r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(int[] r18, defpackage.cy0 r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            java.lang.Object r3 = r0.n
            java.lang.String[] r3 = (java.lang.String[]) r3
            java.lang.Object r4 = r0.p
            s72 r4 = (defpackage.s72) r4
            boolean r5 = r2 instanceof defpackage.fg7
            if (r5 == 0) goto L21
            r5 = r2
            fg7 r5 = (defpackage.fg7) r5
            int r6 = r5.p
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L21
            int r6 = r6 - r7
            r5.p = r6
            goto L26
        L21:
            fg7 r5 = new fg7
            r5.<init>(r0, r2)
        L26:
            java.lang.Object r2 = r5.n
            int r6 = r5.p
            r7 = 0
            r8 = 2
            r9 = 1
            if (r6 == 0) goto L47
            if (r6 == r9) goto L3a
            if (r6 != r8) goto L34
            goto L3a
        L34:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r0)
            return r7
        L3a:
            int[] r0 = r5.m
            fi0 r1 = r5.i
            defpackage.mt.R(r2)
            r16 = r1
            r1 = r0
            r0 = r16
            goto Lad
        L47:
            defpackage.mt.R(r2)
            java.lang.Object r2 = r0.m
            at5 r2 = (defpackage.at5) r2
            java.lang.Object r6 = r2.i
            vz0 r10 = defpackage.vz0.i
            if (r6 != 0) goto L65
            java.util.Set r2 = defpackage.qr.m0(r3)
            r5.i = r0
            r5.m = r1
            r5.p = r9
            java.lang.Object r2 = r4.emit(r2, r5)
            if (r2 != r10) goto Lad
            goto Lac
        L65:
            java.lang.Object r6 = r0.o
            int[] r6 = (int[]) r6
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            int r11 = r3.length
            r12 = 0
            r13 = r12
        L71:
            if (r12 >= r11) goto L96
            r14 = r3[r12]
            int r15 = r13 + 1
            r19 = r7
            java.lang.Object r7 = r2.i
            if (r7 == 0) goto L90
            int[] r7 = (int[]) r7
            r13 = r6[r13]
            r7 = r7[r13]
            r13 = r1[r13]
            if (r7 == r13) goto L8a
            r9.add(r14)
        L8a:
            int r12 = r12 + 1
            r7 = r19
            r13 = r15
            goto L71
        L90:
            java.lang.String r0 = "Required value was null."
            defpackage.ed0.l(r0)
            return r19
        L96:
            boolean r2 = r9.isEmpty()
            if (r2 != 0) goto Lad
            java.util.Set r2 = defpackage.on0.W0(r9)
            r5.i = r0
            r5.m = r1
            r5.p = r8
            java.lang.Object r2 = r4.emit(r2, r5)
            if (r2 != r10) goto Lad
        Lac:
            return r10
        Lad:
            java.lang.Object r0 = r0.m
            at5 r0 = (defpackage.at5) r0
            r0.i = r1
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi0.a(int[], cy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:69:0x010a  */
    @Override // defpackage.s72
    public final Object emit(Object obj, cy0 cy0Var) {
        ei0 ei0Var;
        byte b = this.i;
        boolean z = true;
        Unit unit = Unit.a;
        Object obj2 = this.m;
        Object obj3 = this.o;
        Object obj4 = this.p;
        Object obj5 = this.n;
        switch (b) {
            case 0:
                at5 at5Var = (at5) obj2;
                if (cy0Var instanceof ei0) {
                    ei0Var = (ei0) cy0Var;
                    int i = ei0Var.o;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        ei0Var.o = i - Integer.MIN_VALUE;
                    } else {
                        ei0Var = new ei0(this, cy0Var);
                    }
                } else {
                    ei0Var = new ei0(this, cy0Var);
                }
                Object obj6 = ei0Var.m;
                int i2 = ei0Var.o;
                if (i2 == 0) {
                    mt.R(obj6);
                    fc3 fc3Var = (fc3) at5Var.i;
                    if (fc3Var != null) {
                        fc3Var.e(new lj0("Child of the scoped flow was cancelled"));
                        ei0Var.i = obj;
                        ei0Var.o = 1;
                        Object objD0 = fc3Var.d0(ei0Var);
                        vz0 vz0Var = vz0.i;
                        if (objD0 == vz0Var) {
                            return vz0Var;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = ei0Var.i;
                    mt.R(obj6);
                }
                at5Var.i = ua3.Y((uz0) obj5, null, xz0.o, new di0((gi0) obj3, (s72) obj4, obj, null), 1);
                return unit;
            case 1:
                s57 s57Var = (s57) obj3;
                hm3 hm3Var = (hm3) obj2;
                if (((Boolean) obj).booleanValue() && hm3Var.b()) {
                    fu4.f0((h67) obj5, hm3Var, s57Var.l(), (d23) obj4, s57Var.b);
                } else {
                    fu4.T(hm3Var);
                }
                return unit;
            case 2:
                m83 m83Var = (m83) obj;
                ys5 ys5Var = (ys5) obj3;
                ys5 ys5Var2 = (ys5) obj5;
                ys5 ys5Var3 = (ys5) obj2;
                if (m83Var instanceof ck5) {
                    ys5Var3.i++;
                } else if ((m83Var instanceof dk5) || (m83Var instanceof bk5)) {
                    ys5Var3.i--;
                } else if (m83Var instanceof wu2) {
                    ys5Var2.i++;
                } else if (m83Var instanceof xu2) {
                    ys5Var2.i--;
                } else if (m83Var instanceof u92) {
                    ys5Var.i++;
                } else if (m83Var instanceof v92) {
                    ys5Var.i--;
                }
                boolean z2 = false;
                boolean z3 = ys5Var3.i > 0;
                boolean z4 = ys5Var2.i > 0;
                boolean z5 = ys5Var.i > 0;
                x61 x61Var = (x61) obj4;
                if (x61Var.m != z3) {
                    x61Var.m = z3;
                    z2 = true;
                }
                if (x61Var.n != z4) {
                    x61Var.n = z4;
                    z2 = true;
                }
                if (x61Var.o != z5) {
                    x61Var.o = z5;
                } else {
                    z = z2;
                }
                if (z) {
                    y91.H(x61Var);
                }
                return unit;
            case 3:
                f10 f10Var = (f10) obj;
                ((o35) obj5).l(f10Var.d);
                ml4 ml4Var = (ml4) obj4;
                float f = f10Var.b;
                float fK = ((n35) ((ml4) obj3)).k();
                if (fK < 1.0f) {
                    fK = 1.0f;
                }
                ((n35) ml4Var).l(zc1.l(f / fK, 0.0f, 1.0f));
                return ((uj) obj2).f(cy0Var, new Float(f10Var.c));
            default:
                return a((int[]) obj, cy0Var);
        }
    }

    public /* synthetic */ fi0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.i = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
        this.p = obj4;
    }
}
