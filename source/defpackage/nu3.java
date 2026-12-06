package defpackage;

import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nu3 extends a75 implements yf4, s05, f24 {
    public static final rg3 D = new rg3(18);
    public static final rg3 E = new rg3(19);
    public final ou3 A = new ou3(this, 0);
    public bn B;
    public jm4 C;
    public lu3 q;
    public sf2 r;
    public gg2 s;
    public sf2 t;
    public c75 u;
    public jm4 v;
    public boolean w;
    public jm4 x;
    public boolean y;
    public boolean z;

    public static void A0(kt4 kt4Var) {
        li3 li3Var;
        kt4 kt4Var2 = kt4Var.G;
        ki3 ki3Var = kt4Var.F;
        if (!ua3.m(kt4Var2 != null ? kt4Var2.F : null, ki3Var)) {
            ki3Var.R.p.J.f();
            return;
        }
        na naVarE = ki3Var.R.p.e();
        if (naVarE == null || (li3Var = ((c24) naVarE).J) == null) {
            return;
        }
        li3Var.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B0(km4 km4Var) {
        ki3 ki3Var;
        Object[] objArr = km4Var.b;
        long[] jArr = km4Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128 && (ki3Var = (ki3) ((sq7) objArr[(i << 3) + i3]).get()) != null) {
                        if (M()) {
                            ki3Var.U(false);
                        } else {
                            ki3Var.W(false);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.yf4
    public final void C(boolean z) {
        nu3 nu3VarX0 = x0();
        ki3 ki3VarV0 = nu3VarX0 != null ? nu3VarX0.v0() : null;
        if (ua3.m(ki3VarV0, v0())) {
            this.w = z;
            return;
        }
        if ((ki3VarV0 != null ? ki3VarV0.R.d : null) != gi3.n) {
            if ((ki3VarV0 != null ? ki3VarV0.R.d : null) != gi3.o) {
                return;
            }
        }
        this.w = z;
    }

    public abstract void C0();

    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x006a A[LOOP:1: B:14:0x0033->B:24:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d A[EDGE_INSN: B:29:0x006d->B:25:0x006d BREAK  A[LOOP:1: B:14:0x0033->B:24:0x006a], SYNTHETIC] */
    public final void D0() {
        bn bnVar = this.B;
        if (bnVar != null) {
            int i = bnVar.b;
            for (int i2 = 0; i2 < i; i2++) {
                ((ru2[]) bnVar.c)[i2] = null;
                ((float[]) bnVar.d)[i2] = Float.NaN;
                ((byte[]) bnVar.e)[i2] = 0;
            }
            bnVar.b = 0;
        }
        jm4 jm4Var = this.C;
        if (jm4Var == null) {
            return;
        }
        Object[] objArr = jm4Var.c;
        long[] jArr = jm4Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            B0((km4) objArr[(i3 << 3) + i5]);
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        jm4Var.a();
    }

    @Override // defpackage.ma3
    public boolean M() {
        return false;
    }

    @Override // defpackage.f24
    public final e24 V(int i, int i2, Map map, sf2 sf2Var, sf2 sf2Var2) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            c43.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new mu3(i, i2, map, sf2Var, sf2Var2, this);
    }

    @Override // defpackage.a75
    public final int d0(ja jaVar) {
        int iP0;
        if (!u0() || (iP0 = p0(jaVar)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        boolean z = jaVar instanceof un7;
        long j = this.p;
        return iP0 + ((int) (z ? j >> 32 : 4294967295L & j));
    }

    public boolean m() {
        return v0().J();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0108  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void o0(ki3 ki3Var, ru2 ru2Var) {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        char c2;
        long j5;
        long j6;
        int i2;
        int i3;
        int i4;
        jm4 jm4Var = this.C;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i5 = 8;
        if (jm4Var != null) {
            Object[] objArr = jm4Var.c;
            long[] jArr3 = jm4Var.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 0;
                long j8 = 128;
                while (true) {
                    long j9 = jArr3[i6];
                    j2 = 255;
                    if ((((~j9) << c3) & j9 & j7) != j7) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j9 & 255) < j8) {
                                c2 = c3;
                                km4 km4Var = (km4) objArr[(i6 << 3) + i8];
                                j5 = j7;
                                Object[] objArr2 = km4Var.b;
                                long[] jArr4 = km4Var.a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j6 = j8;
                                    int i9 = 0;
                                    int i10 = i5;
                                    while (true) {
                                        int i11 = length2;
                                        long j10 = jArr4[i9];
                                        jArr2 = jArr3;
                                        j4 = j9;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i12 = 8 - ((~(i9 - i11)) >>> 31);
                                            int i13 = 0;
                                            while (i13 < i12) {
                                                if ((j10 & 255) < j6) {
                                                    int i14 = (i9 << 3) + i13;
                                                    ki3 ki3Var2 = (ki3) ((sq7) objArr2[i14]).get();
                                                    i3 = i13;
                                                    if (ki3Var2 != null) {
                                                        boolean zJ = ki3Var2.J();
                                                        i4 = i8;
                                                        if (zJ) {
                                                        }
                                                    } else {
                                                        i4 = i8;
                                                    }
                                                    km4Var.m(i14);
                                                } else {
                                                    i3 = i13;
                                                    i4 = i8;
                                                }
                                                j10 >>= i10;
                                                i13 = i3 + 1;
                                                i8 = i4;
                                            }
                                            i = i8;
                                            if (i12 != i10) {
                                                break;
                                            }
                                        } else {
                                            i = i8;
                                        }
                                        length2 = i11;
                                        if (i9 == length2) {
                                            break;
                                        }
                                        i9++;
                                        jArr3 = jArr2;
                                        j9 = j4;
                                        i8 = i;
                                        i10 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j4 = j9;
                                    i = i8;
                                    j6 = j8;
                                }
                                i2 = 8;
                            } else {
                                jArr2 = jArr3;
                                j4 = j9;
                                i = i8;
                                c2 = c3;
                                j5 = j7;
                                j6 = j8;
                                i2 = i5;
                            }
                            i5 = i2;
                            j9 = j4 >> i2;
                            c3 = c2;
                            j7 = j5;
                            j8 = j6;
                            i8 = i + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        j3 = j8;
                        if (i7 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        j3 = j8;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    c3 = c;
                    j7 = j;
                    j8 = j3;
                    jArr3 = jArr;
                    i5 = 8;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                j2 = 255;
                j3 = 128;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 255;
            j3 = 128;
        }
        jm4 jm4Var2 = this.C;
        if (jm4Var2 != null) {
            long[] jArr5 = jm4Var2.a;
            int length3 = jArr5.length - 2;
            if (length3 >= 0) {
                int i15 = 0;
                while (true) {
                    long j11 = jArr5[i15];
                    if ((((~j11) << c) & j11 & j) != j) {
                        int i16 = 8 - ((~(i15 - length3)) >>> 31);
                        for (int i17 = 0; i17 < i16; i17++) {
                            if ((j11 & j2) < j3) {
                                int i18 = (i15 << 3) + i17;
                                if (((km4) jm4Var2.c[i18]).g()) {
                                    jm4Var2.l(i18);
                                }
                            }
                            j11 >>= 8;
                        }
                        if (i16 != 8) {
                            break;
                        }
                    }
                    if (i15 == length3) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
        }
        jm4 jm4Var3 = this.C;
        if (jm4Var3 == null) {
            jm4Var3 = new jm4();
            this.C = jm4Var3;
        }
        Object objG = jm4Var3.g(ru2Var);
        if (objG == null) {
            objG = new km4();
            jm4Var3.m(ru2Var, objG);
        }
        ((km4) objG).k(new sq7(ki3Var));
    }

    public abstract int p0(ja jaVar);

    /* JADX WARN: Multi-variable type inference failed */
    public final void q0(final c75 c75Var, final long j, final long j2) {
        boolean z;
        char c;
        long j3;
        long j4;
        long j5;
        ki3 ki3Var;
        boolean z2;
        int i;
        char c2;
        long j6;
        t05 snapshotObserver;
        jm4 jm4Var = this.C;
        bn bnVar = this.B;
        if (bnVar == null) {
            bnVar = new bn();
            this.B = bnVar;
        }
        bn bnVar2 = bnVar;
        r05 r05Var = v0().y;
        if (r05Var != null && (snapshotObserver = ((ae) r05Var).getSnapshotObserver()) != null) {
            snapshotObserver.a.c(c75Var, D, new qf2() { // from class: ku3
                @Override // defpackage.qf2
                public final Object b() {
                    nu3 nu3Var = this.i;
                    nu3Var.z0().i = false;
                    nu3Var.z0().m = j;
                    nu3Var.z0().n = j2;
                    sf2 sf2VarG = c75Var.i.g();
                    if (sf2VarG != null) {
                        sf2VarG.invoke(nu3Var.z0());
                    }
                    return Unit.a;
                }
            });
        }
        boolean zM = M();
        km4 km4Var = (km4) bnVar2.f;
        km4 km4Var2 = (km4) bnVar2.g;
        int i2 = bnVar2.b;
        for (int i3 = 0; i3 < i2; i3++) {
            byte b = ((byte[]) bnVar2.e)[i3];
            if (b == 3) {
                ru2 ru2Var = ((ru2[]) bnVar2.c)[i3];
                ru2Var.getClass();
                km4Var2.k(ru2Var);
            } else if (b != 0 && jm4Var != null) {
                ru2 ru2Var2 = ((ru2[]) bnVar2.c)[i3];
                ru2Var2.getClass();
                km4 km4Var3 = (km4) jm4Var.k(ru2Var2);
                if (km4Var3 != null) {
                    km4Var.j(km4Var3);
                }
            }
        }
        int i4 = bnVar2.b;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            byte[] bArr = (byte[]) bnVar2.e;
            if (bArr[i6] == 2) {
                i5++;
            } else if (i5 > 0) {
                ru2[] ru2VarArr = (ru2[]) bnVar2.c;
                ru2VarArr[i6 - i5] = ru2VarArr[i6];
            }
            bArr[i6] = 2;
        }
        int i7 = bnVar2.b;
        for (int i8 = i7 - i5; i8 < i7; i8++) {
            ((ru2[]) bnVar2.c)[i8] = null;
        }
        bnVar2.b -= i5;
        nu3 nu3VarX0 = x0();
        Object[] objArr = km4Var2.b;
        long[] jArr = km4Var2.a;
        int length = jArr.length - 2;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i9 = 8;
        if (length >= 0) {
            j4 = 128;
            int i10 = 0;
            while (true) {
                long j8 = jArr[i10];
                j5 = 255;
                if ((((~j8) << c3) & j8 & j7) != j7) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j8 & 255) < 128) {
                            c2 = c3;
                            ru2 ru2Var3 = (ru2) objArr[(i10 << 3) + i12];
                            j6 = j7;
                            nu3 nu3Var = nu3VarX0 == null ? this : nu3VarX0;
                            i = i9;
                            nu3 nu3Var2 = nu3Var;
                            while (true) {
                                bn bnVar3 = nu3Var2.B;
                                if (bnVar3 != null) {
                                    z2 = zM;
                                    if (qr.I(ru2Var3, (ru2[]) bnVar3.c)) {
                                        break;
                                    } else {
                                        break;
                                    }
                                }
                                z2 = zM;
                                nu3 nu3VarX1 = nu3Var2.x0();
                                if (nu3VarX1 == null) {
                                    break;
                                }
                                nu3Var2 = nu3VarX1;
                                zM = z2;
                            }
                            jm4 jm4Var2 = nu3Var2.C;
                            km4 km4Var4 = jm4Var2 != null ? (km4) jm4Var2.k(ru2Var3) : null;
                            if (km4Var4 != null) {
                                nu3Var.B0(km4Var4);
                            }
                        } else {
                            z2 = zM;
                            i = i9;
                            c2 = c3;
                            j6 = j7;
                        }
                        j8 >>= i;
                        i12++;
                        c3 = c2;
                        j7 = j6;
                        i9 = i;
                        zM = z2;
                    }
                    z = zM;
                    c = c3;
                    j3 = j7;
                    if (i11 != i9) {
                        break;
                    }
                } else {
                    z = zM;
                    c = c3;
                    j3 = j7;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                c3 = c;
                j7 = j3;
                zM = z;
                i9 = 8;
            }
        } else {
            z = zM;
            c = 7;
            j3 = -9187201950435737472L;
            j4 = 128;
            j5 = 255;
        }
        km4Var2.b();
        Object[] objArr2 = km4Var.b;
        long[] jArr2 = km4Var.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i13 = 0;
            while (true) {
                long j9 = jArr2[i13];
                if ((((~j9) << c) & j9 & j3) != j3) {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j9 & j5) < j4 && (ki3Var = (ki3) ((sq7) objArr2[(i13 << 3) + i15]).get()) != null) {
                            if (z) {
                                ki3Var.U(false);
                            } else {
                                ki3Var.W(false);
                            }
                        }
                        j9 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    }
                }
                if (i13 == length2) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        km4Var.b();
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x011f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0123  */
    /* JADX WARN: Code duplicated, block: B:69:0x012a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0132  */
    /* JADX WARN: Code duplicated, block: B:72:0x0135  */
    public final void r0(e24 e24Var) {
        long j;
        char c;
        long j2;
        long j3;
        lu3 lu3Var;
        jm4 jm4Var;
        long[] jArr;
        Object[] objArr;
        int i;
        long[] jArr2;
        Object[] objArr2;
        int i2;
        boolean z;
        bn bnVar;
        jm4 jm4Var2;
        km4 km4Var;
        lu3 lu3Var2;
        long j4;
        if (this.z) {
            return;
        }
        sf2 sf2VarG = e24Var.g();
        gg2 gg2VarF = e24Var.f();
        sf2 sf2VarD = e24Var.d();
        long jN = 0;
        if (gg2VarF == null) {
            long jR = 9223372034707292159L;
            if (sf2VarG == null) {
                D0();
                this.r = null;
                this.s = null;
                this.t = null;
                lu3 lu3Var3 = this.q;
                if (lu3Var3 != null) {
                    lu3Var3.i = false;
                }
                if (lu3Var3 != null) {
                    lu3Var3.m = 9223372034707292159L;
                    return;
                }
                return;
            }
            this.s = null;
            this.t = null;
            boolean z2 = this.r != sf2VarG;
            if (!z2 && z0().i) {
                sh3 sh3VarT0 = t0();
                jR = ac1.R(sh3VarT0.s(0L));
                jN = sh3VarT0.n();
                z2 = (c83.b(jR, z0().m) && j83.a(jN, z0().n)) ? false : true;
            }
            if (z2) {
                c75 c75Var = this.u;
                if (c75Var != null) {
                    c75Var.i = e24Var;
                } else {
                    c75Var = new c75(e24Var, this, null);
                    this.u = c75Var;
                }
                q0(c75Var, jR, jN);
                this.r = e24Var.g();
                return;
            }
            return;
        }
        if (gg2VarF != this.s || sf2VarD != this.t) {
            this.s = gg2VarF;
            this.t = sf2VarD;
            D0();
            return;
        }
        jm4 jm4Var3 = this.x;
        long j5 = -9187201950435737472L;
        int i3 = 8;
        if (jm4Var3 != null) {
            Object[] objArr3 = jm4Var3.c;
            long[] jArr3 = jm4Var3.a;
            j2 = 128;
            int length = jArr3.length - 2;
            if (length >= 0) {
                c = 7;
                int i4 = 0;
                lu3Var2 = null;
                while (true) {
                    long j6 = jArr3[i4];
                    j3 = 255;
                    if ((((~j6) << 7) & j6 & j5) != j5) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j6 & 255) < 128) {
                                j4 = j5;
                                lu3 lu3Var4 = (lu3) objArr3[(i4 << 3) + i6];
                                if (lu3Var4.i) {
                                    lu3Var2 = lu3Var4;
                                }
                            } else {
                                j4 = j5;
                            }
                            j6 >>= 8;
                            i6++;
                            j5 = j4;
                        }
                        j = j5;
                        if (i5 != 8) {
                            break;
                        }
                    } else {
                        j = j5;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    j5 = j;
                }
            } else {
                j = -9187201950435737472L;
                c = 7;
                j3 = 255;
                lu3Var2 = null;
            }
            lu3Var = lu3Var2;
        } else {
            j = -9187201950435737472L;
            c = 7;
            j2 = 128;
            j3 = 255;
            lu3Var = null;
        }
        if (lu3Var == null) {
            return;
        }
        sh3 sh3VarT1 = t0();
        long jR2 = ac1.R(sh3VarT1.s(0L));
        long jN2 = sh3VarT1.n();
        if ((c83.b(jR2, lu3Var.m) && j83.a(jN2, lu3Var.n)) || (jm4Var = this.x) == null) {
            return;
        }
        Object[] objArr4 = jm4Var.b;
        Object[] objArr5 = jm4Var.c;
        long[] jArr4 = jm4Var.a;
        int length2 = jArr4.length - 2;
        if (length2 < 0) {
            return;
        }
        int i7 = 0;
        while (true) {
            long j7 = jArr4[i7];
            int i8 = length2;
            if ((((~j7) << c) & j7 & j) != j) {
                int i9 = 8 - ((~(i7 - i8)) >>> 31);
                int i10 = 0;
                while (i10 < i9) {
                    if ((j7 & j3) < j2) {
                        int i11 = (i7 << 3) + i10;
                        Object obj = objArr4[i11];
                        lu3 lu3Var5 = (lu3) objArr5[i11];
                        i2 = i3;
                        ru2 ru2Var = (ru2) obj;
                        jArr2 = jArr4;
                        if (lu3Var5.i) {
                            objArr2 = objArr4;
                            z = (j83.a(lu3Var5.n, jN2) && c83.b(lu3Var5.m, jR2)) ? false : true;
                            lu3Var5.n = jN2;
                            lu3Var5.m = jR2;
                            lu3Var5.i = false;
                            if (!z) {
                                bnVar = this.B;
                                if (bnVar != null) {
                                    bnVar.z(ru2Var);
                                }
                                jm4Var2 = this.C;
                                if (jm4Var2 != null) {
                                    km4Var = (km4) jm4Var2.g(ru2Var);
                                } else {
                                    km4Var = null;
                                }
                                if (km4Var != null) {
                                    B0(km4Var);
                                    km4Var.b();
                                }
                            }
                        } else {
                            objArr2 = objArr4;
                        }
                        lu3Var5.n = jN2;
                        lu3Var5.m = jR2;
                        lu3Var5.i = false;
                        if (!z) {
                            bnVar = this.B;
                            if (bnVar != null) {
                                bnVar.z(ru2Var);
                            }
                            jm4Var2 = this.C;
                            if (jm4Var2 != null) {
                                km4Var = (km4) jm4Var2.g(ru2Var);
                            } else {
                                km4Var = null;
                            }
                            if (km4Var != null) {
                                B0(km4Var);
                                km4Var.b();
                            }
                        }
                    } else {
                        jArr2 = jArr4;
                        objArr2 = objArr4;
                        i2 = i3;
                    }
                    j7 >>= i2;
                    i10++;
                    objArr4 = objArr2;
                    i3 = i2;
                    jArr4 = jArr2;
                }
                jArr = jArr4;
                objArr = objArr4;
                i = i3;
                if (i9 != i) {
                    return;
                }
            } else {
                jArr = jArr4;
                objArr = objArr4;
                i = i3;
            }
            length2 = i8;
            if (i7 == length2) {
                return;
            }
            i7++;
            i3 = i;
            objArr4 = objArr;
            jArr4 = jArr;
        }
    }

    public abstract nu3 s0();

    public abstract sh3 t0();

    public abstract boolean u0();

    public abstract ki3 v0();

    public abstract e24 w0();

    public abstract nu3 x0();

    public abstract long y0();

    public final lu3 z0() {
        lu3 lu3Var = this.q;
        if (lu3Var != null) {
            return lu3Var;
        }
        lu3 lu3Var2 = new lu3(this);
        this.q = lu3Var2;
        return lu3Var2;
    }
}
