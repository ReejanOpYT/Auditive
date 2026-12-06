package defpackage;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zk0 {
    public final /* synthetic */ byte a;
    public int b;
    public int c;
    public int d;
    public Object e;

    public zk0(gn0 gn0Var) {
        this.a = (byte) 1;
        this.d = 0;
        byte[] bArr = i93.a;
        if (gn0Var == null) {
            cr4.o("input");
            throw null;
        }
        this.e = gn0Var;
        gn0Var.b = this;
    }

    public static void K(int i) throws hb3 {
        if ((i & 3) != 0) {
            throw hb3.f();
        }
    }

    public static void L(int i) throws hb3 {
        if ((i & 7) != 0) {
            throw hb3.f();
        }
    }

    public void A(List list) throws hb3, ib3 {
        int iZ;
        int iZ2;
        int iZ3;
        switch (this.a) {
            case 1:
                gn0 gn0Var = (gn0) this.e;
                boolean z = list instanceof xt3;
                int i = this.b;
                if (!z) {
                    int i2 = i & 7;
                    if (i2 == 0) {
                        do {
                            list.add(Long.valueOf(gn0Var.w()));
                            if (gn0Var.e()) {
                                return;
                            } else {
                                iZ = gn0Var.z();
                            }
                        } while (iZ == this.b);
                        this.d = iZ;
                        return;
                    }
                    if (i2 != 2) {
                        throw hb3.c();
                    }
                    int iD = gn0Var.d() + gn0Var.A();
                    do {
                        list.add(Long.valueOf(gn0Var.w()));
                    } while (gn0Var.d() < iD);
                    F(iD);
                    return;
                }
                xt3 xt3Var = (xt3) list;
                int i3 = i & 7;
                if (i3 == 0) {
                    do {
                        xt3Var.b(gn0Var.w());
                        if (gn0Var.e()) {
                            return;
                        } else {
                            iZ2 = gn0Var.z();
                        }
                    } while (iZ2 == this.b);
                    this.d = iZ2;
                    return;
                }
                if (i3 != 2) {
                    throw hb3.c();
                }
                int iD2 = gn0Var.d() + gn0Var.A();
                do {
                    xt3Var.b(gn0Var.w());
                } while (gn0Var.d() < iD2);
                F(iD2);
                return;
            default:
                hn0 hn0Var = (hn0) this.e;
                int i4 = this.b & 7;
                if (i4 == 0) {
                    do {
                        list.add(Long.valueOf(hn0Var.w()));
                        if (hn0Var.c()) {
                            return;
                        } else {
                            iZ3 = hn0Var.z();
                        }
                    } while (iZ3 == this.b);
                    this.d = iZ3;
                    return;
                }
                if (i4 != 2) {
                    throw ib3.b();
                }
                int iB = hn0Var.b() + hn0Var.A();
                do {
                    list.add(Long.valueOf(hn0Var.w()));
                } while (hn0Var.b() < iB);
                F(iB);
                return;
        }
    }

    public void B(g93 g93Var, boolean z) throws fb3, gb3 {
        String strX;
        int iZ;
        gn0 gn0Var = (gn0) this.e;
        if ((this.b & 7) != 2) {
            throw hb3.c();
        }
        do {
            if (z) {
                G(2);
                strX = gn0Var.y();
            } else {
                G(2);
                strX = gn0Var.x();
            }
            g93Var.add(strX);
            if (gn0Var.e()) {
                return;
            } else {
                iZ = gn0Var.z();
            }
        } while (iZ == this.b);
        this.d = iZ;
    }

    public void C(List list, boolean z) throws fb3, gb3 {
        String strX;
        int iZ;
        int iZ2;
        hn0 hn0Var = (hn0) this.e;
        if ((this.b & 7) != 2) {
            throw ib3.b();
        }
        if ((list instanceof wl3) && !z) {
            wl3 wl3Var = (wl3) list;
            do {
                wl3Var.h(l());
                if (hn0Var.c()) {
                    return;
                } else {
                    iZ2 = hn0Var.z();
                }
            } while (iZ2 == this.b);
            this.d = iZ2;
            return;
        }
        do {
            if (z) {
                G(2);
                strX = hn0Var.y();
            } else {
                G(2);
                strX = hn0Var.x();
            }
            list.add(strX);
            if (hn0Var.c()) {
                return;
            } else {
                iZ = hn0Var.z();
            }
        } while (iZ == this.b);
        this.d = iZ;
    }

    public void D(List list) throws hb3, ib3 {
        int iZ;
        int iZ2;
        int iZ3;
        switch (this.a) {
            case 1:
                gn0 gn0Var = (gn0) this.e;
                boolean z = list instanceof u73;
                int i = this.b;
                if (!z) {
                    int i2 = i & 7;
                    if (i2 == 0) {
                        do {
                            list.add(Integer.valueOf(gn0Var.A()));
                            if (gn0Var.e()) {
                                return;
                            } else {
                                iZ = gn0Var.z();
                            }
                        } while (iZ == this.b);
                        this.d = iZ;
                        return;
                    }
                    if (i2 != 2) {
                        throw hb3.c();
                    }
                    int iD = gn0Var.d() + gn0Var.A();
                    do {
                        list.add(Integer.valueOf(gn0Var.A()));
                    } while (gn0Var.d() < iD);
                    F(iD);
                    return;
                }
                u73 u73Var = (u73) list;
                int i3 = i & 7;
                if (i3 == 0) {
                    do {
                        u73Var.b(gn0Var.A());
                        if (gn0Var.e()) {
                            return;
                        } else {
                            iZ2 = gn0Var.z();
                        }
                    } while (iZ2 == this.b);
                    this.d = iZ2;
                    return;
                }
                if (i3 != 2) {
                    throw hb3.c();
                }
                int iD2 = gn0Var.d() + gn0Var.A();
                do {
                    u73Var.b(gn0Var.A());
                } while (gn0Var.d() < iD2);
                F(iD2);
                return;
            default:
                hn0 hn0Var = (hn0) this.e;
                int i4 = this.b & 7;
                if (i4 == 0) {
                    do {
                        list.add(Integer.valueOf(hn0Var.A()));
                        if (hn0Var.c()) {
                            return;
                        } else {
                            iZ3 = hn0Var.z();
                        }
                    } while (iZ3 == this.b);
                    this.d = iZ3;
                    return;
                }
                if (i4 != 2) {
                    throw ib3.b();
                }
                int iB = hn0Var.b() + hn0Var.A();
                do {
                    list.add(Integer.valueOf(hn0Var.A()));
                } while (hn0Var.b() < iB);
                F(iB);
                return;
        }
    }

    public void E(List list) throws hb3, ib3 {
        int iZ;
        int iZ2;
        int iZ3;
        switch (this.a) {
            case 1:
                gn0 gn0Var = (gn0) this.e;
                boolean z = list instanceof xt3;
                int i = this.b;
                if (!z) {
                    int i2 = i & 7;
                    if (i2 == 0) {
                        do {
                            list.add(Long.valueOf(gn0Var.B()));
                            if (gn0Var.e()) {
                                return;
                            } else {
                                iZ = gn0Var.z();
                            }
                        } while (iZ == this.b);
                        this.d = iZ;
                        return;
                    }
                    if (i2 != 2) {
                        throw hb3.c();
                    }
                    int iD = gn0Var.d() + gn0Var.A();
                    do {
                        list.add(Long.valueOf(gn0Var.B()));
                    } while (gn0Var.d() < iD);
                    F(iD);
                    return;
                }
                xt3 xt3Var = (xt3) list;
                int i3 = i & 7;
                if (i3 == 0) {
                    do {
                        xt3Var.b(gn0Var.B());
                        if (gn0Var.e()) {
                            return;
                        } else {
                            iZ2 = gn0Var.z();
                        }
                    } while (iZ2 == this.b);
                    this.d = iZ2;
                    return;
                }
                if (i3 != 2) {
                    throw hb3.c();
                }
                int iD2 = gn0Var.d() + gn0Var.A();
                do {
                    xt3Var.b(gn0Var.B());
                } while (gn0Var.d() < iD2);
                F(iD2);
                return;
            default:
                hn0 hn0Var = (hn0) this.e;
                int i4 = this.b & 7;
                if (i4 == 0) {
                    do {
                        list.add(Long.valueOf(hn0Var.B()));
                        if (hn0Var.c()) {
                            return;
                        } else {
                            iZ3 = hn0Var.z();
                        }
                    } while (iZ3 == this.b);
                    this.d = iZ3;
                    return;
                }
                if (i4 != 2) {
                    throw ib3.b();
                }
                int iB = hn0Var.b() + hn0Var.A();
                do {
                    list.add(Long.valueOf(hn0Var.B()));
                } while (hn0Var.b() < iB);
                F(iB);
                return;
        }
    }

    public void F(int i) throws hb3, ib3 {
        switch (this.a) {
            case 1:
                if (((gn0) this.e).d() != i) {
                    throw hb3.g();
                }
                return;
            default:
                if (((hn0) this.e).b() != i) {
                    throw ib3.e();
                }
                return;
        }
    }

    public void G(int i) throws fb3, gb3 {
        switch (this.a) {
            case 1:
                if ((this.b & 7) != i) {
                    throw hb3.c();
                }
                return;
            default:
                if ((this.b & 7) != i) {
                    throw ib3.b();
                }
                return;
        }
    }

    public synchronized void H(int i) {
        boolean z = i < this.b;
        this.b = i;
        if (z) {
            J();
        }
    }

    public boolean I() {
        int i;
        hn0 hn0Var = (hn0) this.e;
        if (hn0Var.c() || (i = this.b) == this.c) {
            return false;
        }
        return hn0Var.C(i);
    }

    public synchronized void J() {
        int iMax = Math.max(0, nl7.g(this.b, 65536) - this.c);
        int i = this.d;
        if (iMax >= i) {
            return;
        }
        Arrays.fill((oa[]) this.e, iMax, i, (Object) null);
        this.d = iMax;
    }

    public void a(Object obj) {
        Object[] objArr = (Object[]) this.e;
        int i = this.c;
        objArr[i] = obj;
        int i2 = this.d & (i + 1);
        this.c = i2;
        int i3 = this.b;
        if (i2 == i3) {
            int length = objArr.length;
            int i4 = length - i3;
            int i5 = length << 1;
            if (i5 < 0) {
                cr4.h("Max array capacity exceeded");
                return;
            }
            Object[] objArr2 = new Object[i5];
            qr.M(0, i3, length, objArr, objArr2);
            qr.M(i4, 0, this.b, (Object[]) this.e, objArr2);
            this.e = objArr2;
            this.b = 0;
            this.c = length;
            this.d = i5 - 1;
        }
    }

    public o86 b(int i) {
        return new o86(jb1.C((q67) this.e, i), i, 1L);
    }

    public int c() {
        return this.d - this.c;
    }

    public int d() {
        switch (this.a) {
            case 1:
                int iZ = this.d;
                if (iZ != 0) {
                    this.b = iZ;
                    this.d = 0;
                } else {
                    iZ = ((gn0) this.e).z();
                    this.b = iZ;
                }
                return (iZ == 0 || iZ == this.c) ? ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE : iZ >>> 3;
            default:
                int iZ2 = this.d;
                if (iZ2 != 0) {
                    this.b = iZ2;
                    this.d = 0;
                } else {
                    iZ2 = ((hn0) this.e).z();
                    this.b = iZ2;
                }
                return (iZ2 == 0 || iZ2 == this.c) ? ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE : iZ2 >>> 3;
        }
    }

    public int e(int i) {
        return ((iz4) this.e).p[this.c + i];
    }

    public Object f(int i) {
        return ((iz4) this.e).r[this.d + i];
    }

    public void g(Object obj, w26 w26Var, rz1 rz1Var) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            w26Var.j(obj, this, rz1Var);
            if (this.b != this.c) {
                throw hb3.f();
            }
            this.c = i;
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    public void h(Object obj, x26 x26Var, sz1 sz1Var) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            x26Var.h(obj, this, sz1Var);
            if (this.b != this.c) {
                throw new ib3("Failed to parse the message.");
            }
            this.c = i;
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    public void i(Object obj, w26 w26Var, rz1 rz1Var) throws hb3 {
        gn0 gn0Var = (gn0) this.e;
        int iA = gn0Var.A();
        if (gn0Var.a + 0 >= 100) {
            throw new hb3("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i = gn0Var.i(iA);
        gn0Var.a++;
        w26Var.j(obj, this, rz1Var);
        gn0Var.a(0);
        gn0Var.a--;
        gn0Var.h(i);
    }

    public void j(Object obj, x26 x26Var, sz1 sz1Var) throws ib3 {
        hn0 hn0Var = (hn0) this.e;
        int iA = hn0Var.A();
        if (hn0Var.i >= 100) {
            throw new ib3("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int i = hn0Var.i(iA);
        hn0Var.i++;
        x26Var.h(obj, this, sz1Var);
        hn0Var.a(0);
        hn0Var.i--;
        hn0Var.h(i);
    }

    public void k(List list) throws hb3, ib3 {
        int iZ;
        int iZ2;
        int iZ3;
        switch (this.a) {
            case 1:
                gn0 gn0Var = (gn0) this.e;
                boolean z = list instanceof d60;
                int i = this.b;
                if (!z) {
                    int i2 = i & 7;
                    if (i2 == 0) {
                        do {
                            list.add(Boolean.valueOf(gn0Var.j()));
                            if (gn0Var.e()) {
                                return;
                            } else {
                                iZ = gn0Var.z();
                            }
                        } while (iZ == this.b);
                        this.d = iZ;
                        return;
                    }
                    if (i2 != 2) {
                        throw hb3.c();
                    }
                    int iD = gn0Var.d() + gn0Var.A();
                    do {
                        list.add(Boolean.valueOf(gn0Var.j()));
                    } while (gn0Var.d() < iD);
                    F(iD);
                    return;
                }
                d60 d60Var = (d60) list;
                int i3 = i & 7;
                if (i3 == 0) {
                    do {
                        d60Var.b(gn0Var.j());
                        if (gn0Var.e()) {
                            return;
                        } else {
                            iZ2 = gn0Var.z();
                        }
                    } while (iZ2 == this.b);
                    this.d = iZ2;
                    return;
                }
                if (i3 != 2) {
                    throw hb3.c();
                }
                int iD2 = gn0Var.d() + gn0Var.A();
                do {
                    d60Var.b(gn0Var.j());
                } while (gn0Var.d() < iD2);
                F(iD2);
                return;
            default:
                hn0 hn0Var = (hn0) this.e;
                int i4 = this.b & 7;
                if (i4 == 0) {
                    do {
                        list.add(Boolean.valueOf(hn0Var.k()));
                        if (hn0Var.c()) {
                            return;
                        } else {
                            iZ3 = hn0Var.z();
                        }
                    } while (iZ3 == this.b);
                    this.d = iZ3;
                    return;
                }
                if (i4 != 2) {
                    throw ib3.b();
                }
                int iB = hn0Var.b() + hn0Var.A();
                do {
                    list.add(Boolean.valueOf(hn0Var.k()));
                } while (hn0Var.b() < iB);
                F(iB);
                return;
        }
    }

    public wb0 l() throws fb3, gb3 {
        G(2);
        return ((hn0) this.e).l();
    }

    public xb0 m() throws fb3, gb3 {
        G(2);
        return ((gn0) this.e).k();
    }

    public void n(g93 g93Var) throws fb3 {
        int iZ;
        gn0 gn0Var = (gn0) this.e;
        if ((this.b & 7) != 2) {
            throw hb3.c();
        }
        do {
            g93Var.add(m());
            if (gn0Var.e()) {
                return;
            } else {
                iZ = gn0Var.z();
            }
        } while (iZ == this.b);
        this.d = iZ;
    }

    public void o(List list) throws gb3 {
        int iZ;
        hn0 hn0Var = (hn0) this.e;
        if ((this.b & 7) != 2) {
            throw ib3.b();
        }
        do {
            list.add(l());
            if (hn0Var.c()) {
                return;
            } else {
                iZ = hn0Var.z();
            }
        } while (iZ == this.b);
        this.d = iZ;
    }

    public void p(List list) throws hb3, ib3 {
        int iZ;
        int iZ2;
        int iZ3;
        switch (this.a) {
            case 1:
                gn0 gn0Var = (gn0) this.e;
                boolean z = list instanceof ph1;
                int i = this.b;
                if (!z) {
                    int i2 = i & 7;
                    if (i2 == 1) {
                        do {
                            list.add(Double.valueOf(gn0Var.l()));
                            if (gn0Var.e()) {
                                return;
                            } else {
                                iZ = gn0Var.z();
                            }
                        } while (iZ == this.b);
                        this.d = iZ;
                        return;
                    }
                    if (i2 != 2) {
                        throw hb3.c();
                    }
                    int iA = gn0Var.A();
                    L(iA);
                    int iD = gn0Var.d() + iA;
                    do {
                        list.add(Double.valueOf(gn0Var.l()));
                    } while (gn0Var.d() < iD);
                    return;
                }
                ph1 ph1Var = (ph1) list;
                int i3 = i & 7;
                if (i3 == 1) {
                    do {
                        ph1Var.b(gn0Var.l());
                        if (gn0Var.e()) {
                            return;
                        } else {
                            iZ2 = gn0Var.z();
                        }
                    } while (iZ2 == this.b);
                    this.d = iZ2;
                    return;
                }
                if (i3 != 2) {
                    throw hb3.c();
                }
                int iA2 = gn0Var.A();
                L(iA2);
                int iD2 = gn0Var.d() + iA2;
                do {
                    ph1Var.b(gn0Var.l());
                } while (gn0Var.d() < iD2);
                return;
            default:
                hn0 hn0Var = (hn0) this.e;
                int i4 = this.b & 7;
                if (i4 == 1) {
                    do {
                        list.add(Double.valueOf(hn0Var.m()));
                        if (hn0Var.c()) {
                            return;
                        } else {
                            iZ3 = hn0Var.z();
                        }
                    } while (iZ3 == this.b);
                    this.d = iZ3;
                    return;
                }
                if (i4 != 2) {
                    throw ib3.b();
                }
                int iA3 = hn0Var.A();
                if ((iA3 & 7) != 0) {
                    throw new ib3("Failed to parse the message.");
                }
                int iB = hn0Var.b() + iA3;
                do {
                    list.add(Double.valueOf(hn0Var.m()));
                } while (hn0Var.b() < iB);
                return;
        }
    }

    public void q(List list) throws hb3, ib3 {
        int iZ;
        int iZ2;
        int iZ3;
        switch (this.a) {
            case 1:
                gn0 gn0Var = (gn0) this.e;
                boolean z = list instanceof u73;
                int i = this.b;
                if (!z) {
                    int i2 = i & 7;
                    if (i2 == 0) {
                        do {
                            list.add(Integer.valueOf(gn0Var.m()));
                            if (gn0Var.e()) {
                                return;
                            } else {
                                iZ = gn0Var.z();
                            }
                        } while (iZ == this.b);
                        this.d = iZ;
                        return;
                    }
                    if (i2 != 2) {
                        throw hb3.c();
                    }
                    int iD = gn0Var.d() + gn0Var.A();
                    do {
                        list.add(Integer.valueOf(gn0Var.m()));
                    } while (gn0Var.d() < iD);
                    F(iD);
                    return;
                }
                u73 u73Var = (u73) list;
                int i3 = i & 7;
                if (i3 == 0) {
                    do {
                        u73Var.b(gn0Var.m());
                        if (gn0Var.e()) {
                            return;
                        } else {
                            iZ2 = gn0Var.z();
                        }
                    } while (iZ2 == this.b);
                    this.d = iZ2;
                    return;
                }
                if (i3 != 2) {
                    throw hb3.c();
                }
                int iD2 = gn0Var.d() + gn0Var.A();
                do {
                    u73Var.b(gn0Var.m());
                } while (gn0Var.d() < iD2);
                F(iD2);
                return;
            default:
                hn0 hn0Var = (hn0) this.e;
                int i4 = this.b & 7;
                if (i4 == 0) {
                    do {
                        list.add(Integer.valueOf(hn0Var.n()));
                        if (hn0Var.c()) {
                            return;
                        } else {
                            iZ3 = hn0Var.z();
                        }
                    } while (iZ3 == this.b);
                    this.d = iZ3;
                    return;
                }
                if (i4 != 2) {
                    throw ib3.b();
                }
                int iB = hn0Var.b() + hn0Var.A();
                do {
                    list.add(Integer.valueOf(hn0Var.n()));
                } while (hn0Var.b() < iB);
                F(iB);
                return;
        }
    }

    public Object r(du7 du7Var, Class cls, sz1 sz1Var) throws fb3, ib3 {
        hn0 hn0Var = (hn0) this.e;
        switch (du7Var.ordinal()) {
            case 0:
                G(1);
                return Double.valueOf(hn0Var.m());
            case 1:
                G(5);
                return Float.valueOf(hn0Var.q());
            case 2:
                G(0);
                return Long.valueOf(hn0Var.s());
            case 3:
                G(0);
                return Long.valueOf(hn0Var.B());
            case 4:
                G(0);
                return Integer.valueOf(hn0Var.r());
            case 5:
                G(1);
                return Long.valueOf(hn0Var.p());
            case 6:
                G(5);
                return Integer.valueOf(hn0Var.o());
            case 7:
                G(0);
                return Boolean.valueOf(hn0Var.k());
            case 8:
                G(2);
                return hn0Var.y();
            case 9:
            default:
                ed0.j("unsupported field type.");
                return null;
            case 10:
                G(2);
                x26 x26VarA = jm5.c.a(cls);
                mk2 mk2VarD = x26VarA.d();
                j(mk2VarD, x26VarA, sz1Var);
                x26VarA.b(mk2VarD);
                return mk2VarD;
            case 11:
                return l();
            case 12:
                G(0);
                return Integer.valueOf(hn0Var.A());
            case 13:
                G(0);
                return Integer.valueOf(hn0Var.n());
            case 14:
                G(5);
                return Integer.valueOf(hn0Var.t());
            case 15:
                G(1);
                return Long.valueOf(hn0Var.u());
            case 16:
                G(0);
                return Integer.valueOf(hn0Var.v());
            case 17:
                G(0);
                return Long.valueOf(hn0Var.w());
        }
    }

    public void s(List list) throws hb3, ib3 {
        int iZ;
        int iZ2;
        int iZ3;
        switch (this.a) {
            case 1:
                gn0 gn0Var = (gn0) this.e;
                boolean z = list instanceof u73;
                int i = this.b;
                if (!z) {
                    int i2 = i & 7;
                    if (i2 == 2) {
                        int iA = gn0Var.A();
                        K(iA);
                        int iD = gn0Var.d() + iA;
                        do {
                            list.add(Integer.valueOf(gn0Var.n()));
                        } while (gn0Var.d() < iD);
                        return;
                    }
                    if (i2 != 5) {
                        throw hb3.c();
                    }
                    do {
                        list.add(Integer.valueOf(gn0Var.n()));
                        if (gn0Var.e()) {
                            return;
                        } else {
                            iZ = gn0Var.z();
                        }
                    } while (iZ == this.b);
                    this.d = iZ;
                    return;
                }
                u73 u73Var = (u73) list;
                int i3 = i & 7;
                if (i3 == 2) {
                    int iA2 = gn0Var.A();
                    K(iA2);
                    int iD2 = gn0Var.d() + iA2;
                    do {
                        u73Var.b(gn0Var.n());
                    } while (gn0Var.d() < iD2);
                    return;
                }
                if (i3 != 5) {
                    throw hb3.c();
                }
                do {
                    u73Var.b(gn0Var.n());
                    if (gn0Var.e()) {
                        return;
                    } else {
                        iZ2 = gn0Var.z();
                    }
                } while (iZ2 == this.b);
                this.d = iZ2;
                return;
            default:
                hn0 hn0Var = (hn0) this.e;
                int i4 = this.b & 7;
                if (i4 == 2) {
                    int iA3 = hn0Var.A();
                    if ((iA3 & 3) != 0) {
                        throw new ib3("Failed to parse the message.");
                    }
                    int iB = hn0Var.b() + iA3;
                    do {
                        list.add(Integer.valueOf(hn0Var.o()));
                    } while (hn0Var.b() < iB);
                    return;
                }
                if (i4 != 5) {
                    throw ib3.b();
                }
                do {
                    list.add(Integer.valueOf(hn0Var.o()));
                    if (hn0Var.c()) {
                        return;
                    } else {
                        iZ3 = hn0Var.z();
                    }
                } while (iZ3 == this.b);
                this.d = iZ3;
                return;
        }
    }

    public void t(List list) throws hb3, ib3 {
        int iZ;
        int iZ2;
        int iZ3;
        switch (this.a) {
            case 1:
                gn0 gn0Var = (gn0) this.e;
                boolean z = list instanceof xt3;
                int i = this.b;
                if (!z) {
                    int i2 = i & 7;
                    if (i2 == 1) {
                        do {
                            list.add(Long.valueOf(gn0Var.o()));
                            if (gn0Var.e()) {
                                return;
                            } else {
                                iZ = gn0Var.z();
                            }
                        } while (iZ == this.b);
                        this.d = iZ;
                        return;
                    }
                    if (i2 != 2) {
                        throw hb3.c();
                    }
                    int iA = gn0Var.A();
                    L(iA);
                    int iD = gn0Var.d() + iA;
                    do {
                        list.add(Long.valueOf(gn0Var.o()));
                    } while (gn0Var.d() < iD);
                    return;
                }
                xt3 xt3Var = (xt3) list;
                int i3 = i & 7;
                if (i3 == 1) {
                    do {
                        xt3Var.b(gn0Var.o());
                        if (gn0Var.e()) {
                            return;
                        } else {
                            iZ2 = gn0Var.z();
                        }
                    } while (iZ2 == this.b);
                    this.d = iZ2;
                    return;
                }
                if (i3 != 2) {
                    throw hb3.c();
                }
                int iA2 = gn0Var.A();
                L(iA2);
                int iD2 = gn0Var.d() + iA2;
                do {
                    xt3Var.b(gn0Var.o());
                } while (gn0Var.d() < iD2);
                return;
            default:
                hn0 hn0Var = (hn0) this.e;
                int i4 = this.b & 7;
                if (i4 == 1) {
                    do {
                        list.add(Long.valueOf(hn0Var.p()));
                        if (hn0Var.c()) {
                            return;
                        } else {
                            iZ3 = hn0Var.z();
                        }
                    } while (iZ3 == this.b);
                    this.d = iZ3;
                    return;
                }
                if (i4 != 2) {
                    throw ib3.b();
                }
                int iA3 = hn0Var.A();
                if ((iA3 & 7) != 0) {
                    throw new ib3("Failed to parse the message.");
                }
                int iB = hn0Var.b() + iA3;
                do {
                    list.add(Long.valueOf(hn0Var.p()));
                } while (hn0Var.b() < iB);
                return;
        }
    }

    public String toString() {
        switch (this.a) {
            case 4:
                return VideoStream.RESOLUTION_UNKNOWN;
            case 5:
            default:
                return super.toString();
            case 6:
                int i = this.b;
                q67 q67Var = (q67) this.e;
                cw5 cw5VarC = jb1.C(q67Var, i);
                int i2 = this.c;
                cw5 cw5VarC2 = jb1.C(q67Var, i2);
                int i3 = this.d;
                StringBuilder sb = new StringBuilder("SelectionInfo(id=1, range=(");
                sb.append(i);
                sb.append("-");
                sb.append(cw5VarC);
                sb.append(",");
                sb.append(i2);
                sb.append("-");
                sb.append(cw5VarC2);
                sb.append("), prevOffset=");
                return gn4.n(i3, ")", sb);
        }
    }

    public void u(List list) throws hb3, ib3 {
        int iZ;
        int iZ2;
        int iZ3;
        switch (this.a) {
            case 1:
                gn0 gn0Var = (gn0) this.e;
                boolean z = list instanceof l72;
                int i = this.b;
                if (!z) {
                    int i2 = i & 7;
                    if (i2 == 2) {
                        int iA = gn0Var.A();
                        K(iA);
                        int iD = gn0Var.d() + iA;
                        do {
                            list.add(Float.valueOf(gn0Var.p()));
                        } while (gn0Var.d() < iD);
                        return;
                    }
                    if (i2 != 5) {
                        throw hb3.c();
                    }
                    do {
                        list.add(Float.valueOf(gn0Var.p()));
                        if (gn0Var.e()) {
                            return;
                        } else {
                            iZ = gn0Var.z();
                        }
                    } while (iZ == this.b);
                    this.d = iZ;
                    return;
                }
                l72 l72Var = (l72) list;
                int i3 = i & 7;
                if (i3 == 2) {
                    int iA2 = gn0Var.A();
                    K(iA2);
                    int iD2 = gn0Var.d() + iA2;
                    do {
                        l72Var.b(gn0Var.p());
                    } while (gn0Var.d() < iD2);
                    return;
                }
                if (i3 != 5) {
                    throw hb3.c();
                }
                do {
                    l72Var.b(gn0Var.p());
                    if (gn0Var.e()) {
                        return;
                    } else {
                        iZ2 = gn0Var.z();
                    }
                } while (iZ2 == this.b);
                this.d = iZ2;
                return;
            default:
                hn0 hn0Var = (hn0) this.e;
                int i4 = this.b & 7;
                if (i4 == 2) {
                    int iA3 = hn0Var.A();
                    if ((iA3 & 3) != 0) {
                        throw new ib3("Failed to parse the message.");
                    }
                    int iB = hn0Var.b() + iA3;
                    do {
                        list.add(Float.valueOf(hn0Var.q()));
                    } while (hn0Var.b() < iB);
                    return;
                }
                if (i4 != 5) {
                    throw ib3.b();
                }
                do {
                    list.add(Float.valueOf(hn0Var.q()));
                    if (hn0Var.c()) {
                        return;
                    } else {
                        iZ3 = hn0Var.z();
                    }
                } while (iZ3 == this.b);
                this.d = iZ3;
                return;
        }
    }

    public void v(List list) throws hb3, ib3 {
        int iZ;
        int iZ2;
        int iZ3;
        switch (this.a) {
            case 1:
                gn0 gn0Var = (gn0) this.e;
                boolean z = list instanceof u73;
                int i = this.b;
                if (!z) {
                    int i2 = i & 7;
                    if (i2 == 0) {
                        do {
                            list.add(Integer.valueOf(gn0Var.q()));
                            if (gn0Var.e()) {
                                return;
                            } else {
                                iZ = gn0Var.z();
                            }
                        } while (iZ == this.b);
                        this.d = iZ;
                        return;
                    }
                    if (i2 != 2) {
                        throw hb3.c();
                    }
                    int iD = gn0Var.d() + gn0Var.A();
                    do {
                        list.add(Integer.valueOf(gn0Var.q()));
                    } while (gn0Var.d() < iD);
                    F(iD);
                    return;
                }
                u73 u73Var = (u73) list;
                int i3 = i & 7;
                if (i3 == 0) {
                    do {
                        u73Var.b(gn0Var.q());
                        if (gn0Var.e()) {
                            return;
                        } else {
                            iZ2 = gn0Var.z();
                        }
                    } while (iZ2 == this.b);
                    this.d = iZ2;
                    return;
                }
                if (i3 != 2) {
                    throw hb3.c();
                }
                int iD2 = gn0Var.d() + gn0Var.A();
                do {
                    u73Var.b(gn0Var.q());
                } while (gn0Var.d() < iD2);
                F(iD2);
                return;
            default:
                hn0 hn0Var = (hn0) this.e;
                int i4 = this.b & 7;
                if (i4 == 0) {
                    do {
                        list.add(Integer.valueOf(hn0Var.r()));
                        if (hn0Var.c()) {
                            return;
                        } else {
                            iZ3 = hn0Var.z();
                        }
                    } while (iZ3 == this.b);
                    this.d = iZ3;
                    return;
                }
                if (i4 != 2) {
                    throw ib3.b();
                }
                int iB = hn0Var.b() + hn0Var.A();
                do {
                    list.add(Integer.valueOf(hn0Var.r()));
                } while (hn0Var.b() < iB);
                F(iB);
                return;
        }
    }

    public void w(List list) throws hb3, ib3 {
        int iZ;
        int iZ2;
        int iZ3;
        switch (this.a) {
            case 1:
                gn0 gn0Var = (gn0) this.e;
                boolean z = list instanceof xt3;
                int i = this.b;
                if (!z) {
                    int i2 = i & 7;
                    if (i2 == 0) {
                        do {
                            list.add(Long.valueOf(gn0Var.r()));
                            if (gn0Var.e()) {
                                return;
                            } else {
                                iZ = gn0Var.z();
                            }
                        } while (iZ == this.b);
                        this.d = iZ;
                        return;
                    }
                    if (i2 != 2) {
                        throw hb3.c();
                    }
                    int iD = gn0Var.d() + gn0Var.A();
                    do {
                        list.add(Long.valueOf(gn0Var.r()));
                    } while (gn0Var.d() < iD);
                    F(iD);
                    return;
                }
                xt3 xt3Var = (xt3) list;
                int i3 = i & 7;
                if (i3 == 0) {
                    do {
                        xt3Var.b(gn0Var.r());
                        if (gn0Var.e()) {
                            return;
                        } else {
                            iZ2 = gn0Var.z();
                        }
                    } while (iZ2 == this.b);
                    this.d = iZ2;
                    return;
                }
                if (i3 != 2) {
                    throw hb3.c();
                }
                int iD2 = gn0Var.d() + gn0Var.A();
                do {
                    xt3Var.b(gn0Var.r());
                } while (gn0Var.d() < iD2);
                F(iD2);
                return;
            default:
                hn0 hn0Var = (hn0) this.e;
                int i4 = this.b & 7;
                if (i4 == 0) {
                    do {
                        list.add(Long.valueOf(hn0Var.s()));
                        if (hn0Var.c()) {
                            return;
                        } else {
                            iZ3 = hn0Var.z();
                        }
                    } while (iZ3 == this.b);
                    this.d = iZ3;
                    return;
                }
                if (i4 != 2) {
                    throw ib3.b();
                }
                int iB = hn0Var.b() + hn0Var.A();
                do {
                    list.add(Long.valueOf(hn0Var.s()));
                } while (hn0Var.b() < iB);
                F(iB);
                return;
        }
    }

    public void x(List list) throws hb3, ib3 {
        int iZ;
        int iZ2;
        int iZ3;
        switch (this.a) {
            case 1:
                gn0 gn0Var = (gn0) this.e;
                boolean z = list instanceof u73;
                int i = this.b;
                if (!z) {
                    int i2 = i & 7;
                    if (i2 == 2) {
                        int iA = gn0Var.A();
                        K(iA);
                        int iD = gn0Var.d() + iA;
                        do {
                            list.add(Integer.valueOf(gn0Var.t()));
                        } while (gn0Var.d() < iD);
                        return;
                    }
                    if (i2 != 5) {
                        throw hb3.c();
                    }
                    do {
                        list.add(Integer.valueOf(gn0Var.t()));
                        if (gn0Var.e()) {
                            return;
                        } else {
                            iZ = gn0Var.z();
                        }
                    } while (iZ == this.b);
                    this.d = iZ;
                    return;
                }
                u73 u73Var = (u73) list;
                int i3 = i & 7;
                if (i3 == 2) {
                    int iA2 = gn0Var.A();
                    K(iA2);
                    int iD2 = gn0Var.d() + iA2;
                    do {
                        u73Var.b(gn0Var.t());
                    } while (gn0Var.d() < iD2);
                    return;
                }
                if (i3 != 5) {
                    throw hb3.c();
                }
                do {
                    u73Var.b(gn0Var.t());
                    if (gn0Var.e()) {
                        return;
                    } else {
                        iZ2 = gn0Var.z();
                    }
                } while (iZ2 == this.b);
                this.d = iZ2;
                return;
            default:
                hn0 hn0Var = (hn0) this.e;
                int i4 = this.b & 7;
                if (i4 == 2) {
                    int iA3 = hn0Var.A();
                    if ((iA3 & 3) != 0) {
                        throw new ib3("Failed to parse the message.");
                    }
                    int iB = hn0Var.b() + iA3;
                    do {
                        list.add(Integer.valueOf(hn0Var.t()));
                    } while (hn0Var.b() < iB);
                    return;
                }
                if (i4 != 5) {
                    throw ib3.b();
                }
                do {
                    list.add(Integer.valueOf(hn0Var.t()));
                    if (hn0Var.c()) {
                        return;
                    } else {
                        iZ3 = hn0Var.z();
                    }
                } while (iZ3 == this.b);
                this.d = iZ3;
                return;
        }
    }

    public void y(List list) throws hb3, ib3 {
        int iZ;
        int iZ2;
        int iZ3;
        switch (this.a) {
            case 1:
                gn0 gn0Var = (gn0) this.e;
                boolean z = list instanceof xt3;
                int i = this.b;
                if (!z) {
                    int i2 = i & 7;
                    if (i2 == 1) {
                        do {
                            list.add(Long.valueOf(gn0Var.u()));
                            if (gn0Var.e()) {
                                return;
                            } else {
                                iZ = gn0Var.z();
                            }
                        } while (iZ == this.b);
                        this.d = iZ;
                        return;
                    }
                    if (i2 != 2) {
                        throw hb3.c();
                    }
                    int iA = gn0Var.A();
                    L(iA);
                    int iD = gn0Var.d() + iA;
                    do {
                        list.add(Long.valueOf(gn0Var.u()));
                    } while (gn0Var.d() < iD);
                    return;
                }
                xt3 xt3Var = (xt3) list;
                int i3 = i & 7;
                if (i3 == 1) {
                    do {
                        xt3Var.b(gn0Var.u());
                        if (gn0Var.e()) {
                            return;
                        } else {
                            iZ2 = gn0Var.z();
                        }
                    } while (iZ2 == this.b);
                    this.d = iZ2;
                    return;
                }
                if (i3 != 2) {
                    throw hb3.c();
                }
                int iA2 = gn0Var.A();
                L(iA2);
                int iD2 = gn0Var.d() + iA2;
                do {
                    xt3Var.b(gn0Var.u());
                } while (gn0Var.d() < iD2);
                return;
            default:
                hn0 hn0Var = (hn0) this.e;
                int i4 = this.b & 7;
                if (i4 == 1) {
                    do {
                        list.add(Long.valueOf(hn0Var.u()));
                        if (hn0Var.c()) {
                            return;
                        } else {
                            iZ3 = hn0Var.z();
                        }
                    } while (iZ3 == this.b);
                    this.d = iZ3;
                    return;
                }
                if (i4 != 2) {
                    throw ib3.b();
                }
                int iA3 = hn0Var.A();
                if ((iA3 & 7) != 0) {
                    throw new ib3("Failed to parse the message.");
                }
                int iB = hn0Var.b() + iA3;
                do {
                    list.add(Long.valueOf(hn0Var.u()));
                } while (hn0Var.b() < iB);
                return;
        }
    }

    public void z(List list) throws hb3, ib3 {
        int iZ;
        int iZ2;
        int iZ3;
        switch (this.a) {
            case 1:
                gn0 gn0Var = (gn0) this.e;
                boolean z = list instanceof u73;
                int i = this.b;
                if (!z) {
                    int i2 = i & 7;
                    if (i2 == 0) {
                        do {
                            list.add(Integer.valueOf(gn0Var.v()));
                            if (gn0Var.e()) {
                                return;
                            } else {
                                iZ = gn0Var.z();
                            }
                        } while (iZ == this.b);
                        this.d = iZ;
                        return;
                    }
                    if (i2 != 2) {
                        throw hb3.c();
                    }
                    int iD = gn0Var.d() + gn0Var.A();
                    do {
                        list.add(Integer.valueOf(gn0Var.v()));
                    } while (gn0Var.d() < iD);
                    F(iD);
                    return;
                }
                u73 u73Var = (u73) list;
                int i3 = i & 7;
                if (i3 == 0) {
                    do {
                        u73Var.b(gn0Var.v());
                        if (gn0Var.e()) {
                            return;
                        } else {
                            iZ2 = gn0Var.z();
                        }
                    } while (iZ2 == this.b);
                    this.d = iZ2;
                    return;
                }
                if (i3 != 2) {
                    throw hb3.c();
                }
                int iD2 = gn0Var.d() + gn0Var.A();
                do {
                    u73Var.b(gn0Var.v());
                } while (gn0Var.d() < iD2);
                F(iD2);
                return;
            default:
                hn0 hn0Var = (hn0) this.e;
                int i4 = this.b & 7;
                if (i4 == 0) {
                    do {
                        list.add(Integer.valueOf(hn0Var.v()));
                        if (hn0Var.c()) {
                            return;
                        } else {
                            iZ3 = hn0Var.z();
                        }
                    } while (iZ3 == this.b);
                    this.d = iZ3;
                    return;
                }
                if (i4 != 2) {
                    throw ib3.b();
                }
                int iB = hn0Var.b() + hn0Var.A();
                do {
                    list.add(Integer.valueOf(hn0Var.v()));
                } while (hn0Var.b() < iB);
                F(iB);
                return;
        }
    }

    public /* synthetic */ zk0(byte b) {
        this.a = b;
    }

    public zk0() {
        this.a = (byte) 3;
        this.d = 0;
        this.e = new oa[100];
    }

    public zk0(hn0 hn0Var) {
        this.a = (byte) 2;
        this.d = 0;
        Charset charset = j93.a;
        this.e = hn0Var;
        hn0Var.m = this;
    }

    public zk0(iz4 iz4Var) {
        this.a = (byte) 5;
        this.e = iz4Var;
    }

    public zk0(int i, int i2, int i3, q67 q67Var) {
        this.a = (byte) 6;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = q67Var;
    }
}
