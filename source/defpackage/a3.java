package defpackage;

import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class a3 implements gs1 {
    public final /* synthetic */ byte a;
    public final hh0 b;
    public final y35 c;
    public final String d;
    public String e;
    public ae7 f;
    public byte g;
    public int h;
    public boolean i;
    public long j;
    public pc2 k;
    public int l;
    public long m;

    public a3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                hh0 hh0Var = new hh0(16, new byte[16]);
                this.b = hh0Var;
                this.c = new y35(hh0Var.b);
                this.g = (byte) 0;
                this.h = 0;
                this.i = false;
                this.m = -9223372036854775807L;
                this.d = str;
                break;
            default:
                hh0 hh0Var2 = new hh0(Token.CASE, new byte[Token.CASE]);
                this.b = hh0Var2;
                this.c = new y35(hh0Var2.b);
                this.g = (byte) 0;
                this.m = -9223372036854775807L;
                this.d = str;
                break;
        }
    }

    private final void b(boolean z) {
    }

    private final void g(boolean z) {
    }

    /* JADX WARN: Code duplicated, block: B:181:0x0337  */
    /* JADX WARN: Code duplicated, block: B:184:0x0345  */
    /* JADX WARN: Code duplicated, block: B:186:0x034d  */
    /* JADX WARN: Code duplicated, block: B:193:0x0361  */
    /* JADX WARN: Code duplicated, block: B:195:0x0365  */
    /* JADX WARN: Code duplicated, block: B:196:0x036a  */
    /* JADX WARN: Code duplicated, block: B:198:0x036d  */
    /* JADX WARN: Code duplicated, block: B:200:0x0373  */
    /* JADX WARN: Code duplicated, block: B:202:0x037c  */
    /* JADX WARN: Code duplicated, block: B:335:0x0377 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.gs1
    public final void a(y35 y35Var) {
        int i;
        int i2;
        int i3;
        int i4;
        String str;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        y35Var = y35Var;
        byte b = this.a;
        String str2 = this.d;
        hh0 hh0Var = this.b;
        long j = -9223372036854775807L;
        byte b2 = 0;
        int i19 = 1;
        int i20 = 2;
        y35 y35Var2 = this.c;
        int i21 = 16;
        switch (b) {
            case 0:
                l5.k(this.f);
                while (y35Var.a() > 0) {
                    int i22 = this.g;
                    if (i22 == 0) {
                        while (true) {
                            if (y35Var.a() <= 0) {
                                j = -9223372036854775807L;
                                b2 = 0;
                                i19 = 1;
                                i20 = 2;
                            } else if (this.i) {
                                int iU = y35Var.u();
                                if (iU == 119) {
                                    this.i = false;
                                    this.g = (byte) 1;
                                    byte[] bArr = y35Var2.a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.h = 2;
                                    i20 = 2;
                                    b2 = 0;
                                    i19 = 1;
                                    j = -9223372036854775807L;
                                } else {
                                    this.i = iU == 11;
                                }
                            } else {
                                this.i = y35Var.u() == 11;
                            }
                        }
                    } else if (i22 == i19) {
                        byte[] bArr2 = y35Var2.a;
                        int iMin = Math.min(y35Var.a(), 128 - this.h);
                        y35Var.e(this.h, bArr2, iMin);
                        int i23 = this.h + iMin;
                        this.h = i23;
                        if (i23 == 128) {
                            hh0Var.p(b2);
                            int[] iArr = l13.d;
                            int[] iArr2 = l13.b;
                            int iG = hh0Var.g();
                            hh0Var.s(40);
                            int i24 = hh0Var.i(5) > 10 ? i19 : b2;
                            hh0Var.p(iG);
                            if (i24 != 0) {
                                hh0Var.s(i21);
                                int i25 = hh0Var.i(i20);
                                if (i25 == 0) {
                                    i7 = 0;
                                } else if (i25 != i19) {
                                    i7 = i25 != i20 ? -1 : i20;
                                } else {
                                    i7 = i19;
                                }
                                hh0Var.s(3);
                                i5 = (hh0Var.i(11) + i19) * i20;
                                int i26 = hh0Var.i(i20);
                                if (i26 == 3) {
                                    i6 = l13.c[hh0Var.i(i20)];
                                    i8 = 3;
                                    i9 = 6;
                                } else {
                                    int i27 = hh0Var.i(i20);
                                    int i28 = l13.a[i27];
                                    i6 = iArr2[i26];
                                    i8 = i27;
                                    i9 = i28;
                                }
                                i4 = i9 * 256;
                                int i29 = (i5 * i6) / (i9 * 32);
                                int i30 = hh0Var.i(3);
                                boolean zH = hh0Var.h();
                                i3 = iArr[i30] + (zH ? 1 : 0);
                                hh0Var.s(10);
                                if (hh0Var.h()) {
                                    i10 = 8;
                                    hh0Var.s(8);
                                } else {
                                    i10 = 8;
                                }
                                if (i30 == 0) {
                                    hh0Var.s(5);
                                    if (hh0Var.h()) {
                                        hh0Var.s(i10);
                                    }
                                }
                                if (i7 == 1 && hh0Var.h()) {
                                    hh0Var.s(16);
                                }
                                if (hh0Var.h()) {
                                    if (i30 > 2) {
                                        hh0Var.s(2);
                                    }
                                    if ((i30 & 1) == 0 || i30 <= 2) {
                                        i14 = 6;
                                    } else {
                                        i14 = 6;
                                        hh0Var.s(6);
                                    }
                                    if ((i30 & 4) != 0) {
                                        hh0Var.s(i14);
                                    }
                                    if (zH && hh0Var.h()) {
                                        hh0Var.s(5);
                                    }
                                    if (i7 != 0) {
                                        i11 = i8;
                                    } else {
                                        if (hh0Var.h()) {
                                            i15 = 6;
                                            hh0Var.s(6);
                                        } else {
                                            i15 = 6;
                                        }
                                        if (i30 == 0 && hh0Var.h()) {
                                            hh0Var.s(i15);
                                        }
                                        if (hh0Var.h()) {
                                            hh0Var.s(i15);
                                        }
                                        int i31 = hh0Var.i(2);
                                        if (i31 == 1) {
                                            hh0Var.s(5);
                                        } else if (i31 == 2) {
                                            hh0Var.s(12);
                                        } else {
                                            if (i31 == 3) {
                                                int i32 = hh0Var.i(5);
                                                if (hh0Var.h()) {
                                                    hh0Var.s(5);
                                                    if (hh0Var.h()) {
                                                        i17 = 4;
                                                        hh0Var.s(4);
                                                    } else {
                                                        i17 = 4;
                                                    }
                                                    if (hh0Var.h()) {
                                                        hh0Var.s(i17);
                                                    }
                                                    if (hh0Var.h()) {
                                                        hh0Var.s(i17);
                                                    }
                                                    if (hh0Var.h()) {
                                                        hh0Var.s(i17);
                                                    }
                                                    if (hh0Var.h()) {
                                                        hh0Var.s(i17);
                                                    }
                                                    if (hh0Var.h()) {
                                                        hh0Var.s(i17);
                                                    }
                                                    if (hh0Var.h()) {
                                                        hh0Var.s(i17);
                                                    }
                                                    if (hh0Var.h()) {
                                                        if (hh0Var.h()) {
                                                            hh0Var.s(i17);
                                                        }
                                                        if (hh0Var.h()) {
                                                            hh0Var.s(i17);
                                                        }
                                                    }
                                                }
                                                if (hh0Var.h()) {
                                                    hh0Var.s(5);
                                                    if (hh0Var.h()) {
                                                        hh0Var.s(7);
                                                        if (hh0Var.h()) {
                                                            hh0Var.s(8);
                                                            i16 = 2;
                                                        } else {
                                                            i16 = 2;
                                                        }
                                                    } else {
                                                        i16 = 2;
                                                    }
                                                } else {
                                                    i16 = 2;
                                                }
                                                hh0Var.s((i32 + i16) * 8);
                                                hh0Var.c();
                                            }
                                            if (i30 < i16) {
                                                if (hh0Var.h()) {
                                                    hh0Var.s(14);
                                                }
                                                if (i30 == 0 && hh0Var.h()) {
                                                    hh0Var.s(14);
                                                }
                                            }
                                            if (hh0Var.h()) {
                                                i11 = i8;
                                                if (i11 == 0) {
                                                    hh0Var.s(5);
                                                } else {
                                                    for (i18 = 0; i18 < i9; i18++) {
                                                        if (hh0Var.h()) {
                                                            hh0Var.s(5);
                                                        }
                                                    }
                                                }
                                            } else {
                                                i11 = i8;
                                            }
                                        }
                                        i16 = 2;
                                        if (i30 < i16) {
                                            if (hh0Var.h()) {
                                                hh0Var.s(14);
                                            }
                                            if (i30 == 0) {
                                                hh0Var.s(14);
                                            }
                                        }
                                        if (hh0Var.h()) {
                                            i11 = i8;
                                            if (i11 == 0) {
                                                hh0Var.s(5);
                                            } else {
                                                while (i18 < i9) {
                                                    if (hh0Var.h()) {
                                                        hh0Var.s(5);
                                                    }
                                                }
                                            }
                                        } else {
                                            i11 = i8;
                                        }
                                    }
                                } else {
                                    i11 = i8;
                                }
                                if (hh0Var.h()) {
                                    hh0Var.s(5);
                                    if (i30 == 2) {
                                        hh0Var.s(4);
                                    }
                                    if (i30 >= 6) {
                                        hh0Var.s(2);
                                    }
                                    if (hh0Var.h()) {
                                        hh0Var.s(8);
                                    }
                                    if (i30 == 0 && hh0Var.h()) {
                                        hh0Var.s(8);
                                    }
                                    i12 = 3;
                                    if (i26 < 3) {
                                        hh0Var.r();
                                    }
                                } else {
                                    i12 = 3;
                                }
                                if (i7 == 0 && i11 != i12) {
                                    hh0Var.r();
                                }
                                if (i7 == 2 && (i11 == i12 || hh0Var.h())) {
                                    i13 = 6;
                                    hh0Var.s(6);
                                } else {
                                    i13 = 6;
                                }
                                str = (hh0Var.h() && hh0Var.i(i13) == 1 && hh0Var.i(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
                                i = i29;
                            } else {
                                hh0Var.s(32);
                                int i33 = hh0Var.i(2);
                                String str3 = i33 == 3 ? null : "audio/ac3";
                                int i34 = hh0Var.i(6);
                                i = l13.e[i34 / 2] * 1000;
                                int iX = l13.x(i33, i34);
                                hh0Var.s(8);
                                int i35 = hh0Var.i(3);
                                if ((i35 & 1) == 0 || i35 == 1) {
                                    i2 = 2;
                                } else {
                                    i2 = 2;
                                    hh0Var.s(2);
                                }
                                if ((i35 & 4) != 0) {
                                    hh0Var.s(i2);
                                }
                                if (i35 == i2) {
                                    hh0Var.s(i2);
                                }
                                int i36 = i33 < 3 ? iArr2[i33] : -1;
                                i3 = iArr[i35] + (hh0Var.h() ? 1 : 0);
                                i4 = 1536;
                                str = str3;
                                i5 = iX;
                                i6 = i36;
                            }
                            pc2 pc2Var = this.k;
                            if (pc2Var == null || i3 != pc2Var.J || i6 != pc2Var.K || !nl7.a(str, pc2Var.w)) {
                                oc2 oc2Var = new oc2();
                                oc2Var.a = this.e;
                                oc2Var.k = str;
                                oc2Var.x = i3;
                                oc2Var.y = i6;
                                oc2Var.c = str2;
                                oc2Var.g = i;
                                if ("audio/ac3".equals(str)) {
                                    oc2Var.f = i;
                                }
                                pc2 pc2Var2 = new pc2(oc2Var);
                                this.k = pc2Var2;
                                this.f.d(pc2Var2);
                            }
                            this.l = i5;
                            this.j = (((long) i4) * 1000000) / ((long) this.k.K);
                            y35Var2.F(0);
                            this.f.b(y35Var2, Token.CASE, 0);
                            this.g = (byte) 2;
                            i20 = 2;
                            j = -9223372036854775807L;
                            b2 = 0;
                            i19 = 1;
                        } else {
                            y35Var = y35Var;
                        }
                    } else if (i22 == i20) {
                        int iMin2 = Math.min(y35Var.a(), this.l - this.h);
                        this.f.b(y35Var, iMin2, b2);
                        int i37 = this.h + iMin2;
                        this.h = i37;
                        int i38 = this.l;
                        if (i37 == i38) {
                            long j2 = this.m;
                            if (j2 != j) {
                                this.f.a(j2, 1, i38, 0, null);
                                this.m += this.j;
                            }
                            this.g = b2;
                        }
                    }
                    i21 = 16;
                }
                break;
            default:
                l5.k(this.f);
                while (y35Var.a() > 0) {
                    byte b3 = this.g;
                    if (b3 == 0) {
                        while (y35Var.a() > 0) {
                            if (this.i) {
                                int iU2 = y35Var.u();
                                this.i = iU2 == 172;
                                if (iU2 == 64 || iU2 == 65) {
                                    Object[] objArr = iU2 == 65;
                                    this.g = (byte) 1;
                                    byte[] bArr3 = y35Var2.a;
                                    bArr3[0] = -84;
                                    bArr3[1] = (byte) (objArr == true ? 65 : 64);
                                    this.h = 2;
                                }
                            } else {
                                this.i = y35Var.u() == 172;
                            }
                            break;
                        }
                    } else if (b3 == 1) {
                        byte[] bArr4 = y35Var2.a;
                        int iMin3 = Math.min(y35Var.a(), 16 - this.h);
                        y35Var.e(this.h, bArr4, iMin3);
                        int i39 = this.h + iMin3;
                        this.h = i39;
                        if (i39 == 16) {
                            hh0Var.p(0);
                            c3 c3VarK = l5.K(hh0Var);
                            int i40 = c3VarK.a;
                            pc2 pc2Var3 = this.k;
                            if (pc2Var3 == null || 2 != pc2Var3.J || i40 != pc2Var3.K || !"audio/ac4".equals(pc2Var3.w)) {
                                oc2 oc2Var2 = new oc2();
                                oc2Var2.a = this.e;
                                oc2Var2.k = "audio/ac4";
                                oc2Var2.x = 2;
                                oc2Var2.y = i40;
                                oc2Var2.c = str2;
                                pc2 pc2Var4 = new pc2(oc2Var2);
                                this.k = pc2Var4;
                                this.f.d(pc2Var4);
                            }
                            this.l = c3VarK.b;
                            this.j = (((long) c3VarK.c) * 1000000) / ((long) this.k.K);
                            y35Var2.F(0);
                            this.f.b(y35Var2, 16, 0);
                            this.g = (byte) 2;
                        }
                    } else if (b3 == 2) {
                        int iMin4 = Math.min(y35Var.a(), this.l - this.h);
                        this.f.b(y35Var, iMin4, 0);
                        int i41 = this.h + iMin4;
                        this.h = i41;
                        int i42 = this.l;
                        if (i41 == i42) {
                            long j3 = this.m;
                            if (j3 != -9223372036854775807L) {
                                this.f.a(j3, 1, i42, 0, null);
                                this.m += this.j;
                            }
                            this.g = (byte) 0;
                        }
                    }
                }
                break;
        }
    }

    @Override // defpackage.gs1
    public final void c() {
        switch (this.a) {
            case 0:
                this.g = (byte) 0;
                this.h = 0;
                this.i = false;
                this.m = -9223372036854775807L;
                break;
            default:
                this.g = (byte) 0;
                this.h = 0;
                this.i = false;
                this.m = -9223372036854775807L;
                break;
        }
    }

    @Override // defpackage.gs1
    public final void d(boolean z) {
        byte b = this.a;
    }

    @Override // defpackage.gs1
    public final void e(int i, long j) {
        switch (this.a) {
            case 0:
                if (j != -9223372036854775807L) {
                    this.m = j;
                }
                break;
            default:
                if (j != -9223372036854775807L) {
                    this.m = j;
                }
                break;
        }
    }

    @Override // defpackage.gs1
    public final void f(l02 l02Var, sg7 sg7Var) {
        switch (this.a) {
            case 0:
                sg7Var.a();
                sg7Var.b();
                this.e = sg7Var.e;
                sg7Var.b();
                this.f = l02Var.F(sg7Var.d, 1);
                break;
            default:
                sg7Var.a();
                sg7Var.b();
                this.e = sg7Var.e;
                sg7Var.b();
                this.f = l02Var.F(sg7Var.d, 1);
                break;
        }
    }
}
