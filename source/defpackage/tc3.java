package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tc3 implements j02 {
    public l02 b;
    public byte c;
    public int d;
    public int e;
    public xf4 g;
    public k02 h;
    public pj0 i;
    public ng4 j;
    public final y35 a = new y35(6);
    public long f = -1;

    @Override // defpackage.j02
    public final void a() {
        ng4 ng4Var = this.j;
        if (ng4Var != null) {
            ng4Var.getClass();
        }
    }

    public final void b() {
        c(new nb4[0]);
        l02 l02Var = this.b;
        l02Var.getClass();
        l02Var.v();
        this.b.H(new v00(-9223372036854775807L));
        this.c = (byte) 6;
    }

    public final void c(nb4... nb4VarArr) {
        l02 l02Var = this.b;
        l02Var.getClass();
        ae7 ae7VarF = l02Var.F(1024, 4);
        oc2 oc2Var = new oc2();
        oc2Var.j = "image/jpeg";
        oc2Var.i = new ob4(nb4VarArr);
        ae7VarF.d(new pc2(oc2Var));
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e0  */
    @Override // defpackage.j02
    public final int d(k02 k02Var, y62 y62Var) throws c45 {
        String strP;
        pj0 pj0VarB;
        rt5 rt5Var;
        int i;
        xf4 xf4Var;
        long j;
        byte b = this.c;
        y35 y35Var = this.a;
        if (b == 0) {
            y35Var.C(2);
            k02Var.readFully(y35Var.a, 0, 2);
            int iZ = y35Var.z();
            this.d = iZ;
            if (iZ == 65498) {
                if (this.f != -1) {
                    this.c = (byte) 4;
                    return 0;
                }
                b();
                return 0;
            }
            if ((iZ < 65488 || iZ > 65497) && iZ != 65281) {
                this.c = (byte) 1;
            }
            return 0;
        }
        if (b == 1) {
            y35Var.C(2);
            k02Var.readFully(y35Var.a, 0, 2);
            this.e = y35Var.z() - 2;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    lo0.i();
                    return 0;
                }
                if (this.i == null || k02Var != this.h) {
                    this.h = k02Var;
                    this.i = new pj0(k02Var, this.f);
                }
                ng4 ng4Var = this.j;
                ng4Var.getClass();
                int iD = ng4Var.d(this.i, y62Var);
                if (iD == 1) {
                    y62Var.a += this.f;
                }
                return iD;
            }
            long position = k02Var.getPosition();
            long j2 = this.f;
            if (position != j2) {
                y62Var.a = j2;
                return 1;
            }
            if (!k02Var.g(y35Var.a, 0, 1, true)) {
                b();
                return 0;
            }
            k02Var.p();
            if (this.j == null) {
                this.j = new ng4(8);
            }
            pj0 pj0Var = new pj0(k02Var, this.f);
            this.i = pj0Var;
            this.j.getClass();
            if (!l13.G(pj0Var, false, false)) {
                b();
                return 0;
            }
            ng4 ng4Var2 = this.j;
            long j3 = this.f;
            l02 l02Var = this.b;
            l02Var.getClass();
            ng4Var2.s = new pj0(j3, l02Var, (byte) 7);
            xf4 xf4Var2 = this.g;
            xf4Var2.getClass();
            c(xf4Var2);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            y35 y35Var2 = new y35(this.e);
            k02Var.readFully(y35Var2.a, 0, this.e);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(y35Var2.p()) && (strP = y35Var2.p()) != null) {
                long length = k02Var.getLength();
                if (length == -1) {
                    xf4Var = null;
                } else {
                    try {
                        pj0VarB = d18.B(strP);
                    } catch (c45 | NumberFormatException | XmlPullParserException unused) {
                        dr7.F("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        pj0VarB = null;
                    }
                    if (pj0VarB != null && (i = (rt5Var = (rt5) pj0VarB.n).o) >= 2) {
                        int i2 = i - 1;
                        long j4 = -1;
                        long j5 = -1;
                        long j6 = -1;
                        long j7 = -1;
                        boolean z = false;
                        while (i2 >= 0) {
                            wf4 wf4Var = (wf4) rt5Var.get(i2);
                            boolean zEquals = "video/mp4".equals(wf4Var.a) | z;
                            if (i2 == 0) {
                                length -= wf4Var.c;
                                j = 0;
                            } else {
                                j = length - wf4Var.b;
                            }
                            long j8 = j;
                            long j9 = length;
                            length = j8;
                            if (zEquals && length != j9) {
                                j7 = j9 - length;
                                j6 = length;
                                zEquals = false;
                            }
                            if (i2 == 0) {
                                j4 = length;
                                j5 = j9;
                            }
                            i2--;
                            z = zEquals;
                        }
                        if (j6 == -1 || j7 == -1 || j4 == -1 || j5 == -1) {
                            xf4Var = null;
                        } else {
                            xf4Var = new xf4(j4, j5, pj0VarB.m, j6, j7);
                        }
                    } else {
                        xf4Var = null;
                    }
                }
                this.g = xf4Var;
                if (xf4Var != null) {
                    this.f = xf4Var.o;
                }
            }
        } else {
            k02Var.q(this.e);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // defpackage.j02
    public final boolean f(k02 k02Var) throws EOFException, InterruptedIOException {
        l71 l71Var = (l71) k02Var;
        y35 y35Var = this.a;
        y35Var.C(2);
        l71Var.g(y35Var.a, 0, 2, false);
        if (y35Var.z() == 65496) {
            y35Var.C(2);
            l71Var.g(y35Var.a, 0, 2, false);
            int iZ = y35Var.z();
            this.d = iZ;
            if (iZ == 65504) {
                y35Var.C(2);
                l71Var.g(y35Var.a, 0, 2, false);
                l71Var.t(y35Var.z() - 2, false);
                y35Var.C(2);
                l71Var.g(y35Var.a, 0, 2, false);
                iZ = y35Var.z();
                this.d = iZ;
            }
            if (iZ == 65505) {
                l71Var.t(2, false);
                y35Var.C(6);
                l71Var.g(y35Var.a, 0, 6, false);
                if (y35Var.v() == 1165519206 && y35Var.z() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.j02
    public final void g(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            ng4 ng4Var = this.j;
            ng4Var.getClass();
            ng4Var.g(j, j2);
        }
    }

    @Override // defpackage.j02
    public final void j(l02 l02Var) {
        this.b = l02Var;
    }
}
