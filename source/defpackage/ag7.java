package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ag7 {
    public static final ag7 e = new ag7(0, 0, new Object[0], null);
    public int a;
    public int b;
    public final b98 c;
    public Object[] d;

    public ag7(int i, int i2, Object[] objArr, b98 b98Var) {
        this.a = i;
        this.b = i2;
        this.c = b98Var;
        this.d = objArr;
    }

    public static ag7 j(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, b98 b98Var) {
        if (i3 > 30) {
            return new ag7(0, 0, new Object[]{obj, obj2, obj3, obj4}, b98Var);
        }
        int iG = pk6.g(i, i3);
        int iG2 = pk6.g(i2, i3);
        if (iG != iG2) {
            return new ag7((1 << iG) | (1 << iG2), 0, iG < iG2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, b98Var);
        }
        return new ag7(0, 1 << iG, new Object[]{j(i, obj, obj2, i2, obj3, obj4, i3 + 5, b98Var)}, b98Var);
    }

    public final Object[] a(int i, int i2, int i3, Object obj, Object obj2, int i4, b98 b98Var) {
        Object obj3 = this.d[i];
        ag7 ag7VarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i), i3, obj, obj2, i4 + 5, b98Var);
        int iT = t(i2);
        int i5 = iT + 1;
        Object[] objArr = this.d;
        Object[] objArr2 = new Object[objArr.length - 1];
        qr.P(0, i, 6, objArr, objArr2);
        qr.M(i, i + 2, i5, objArr, objArr2);
        objArr2[iT - 1] = ag7VarJ;
        qr.M(iT, i5, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final int b() {
        if (this.b == 0) {
            return this.d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.a);
        int length = this.d.length;
        for (int i = iBitCount * 2; i < length; i++) {
            iBitCount += s(i).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        d83 d83VarR = zc1.R(2, zc1.S(0, this.d.length));
        int i = d83VarR.i;
        int i2 = d83VarR.m;
        int i3 = d83VarR.n;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!ua3.m(obj, this.d[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(Object obj, int i, int i2) {
        int iG = 1 << pk6.g(i, i2);
        if (h(iG)) {
            return ua3.m(obj, this.d[f(iG)]);
        }
        if (!i(iG)) {
            return false;
        }
        ag7 ag7VarS = s(t(iG));
        return i2 == 30 ? ag7VarS.c(obj) : ag7VarS.d(obj, i, i2 + 5);
    }

    public final boolean e(ag7 ag7Var) {
        if (this == ag7Var) {
            return true;
        }
        if (this.b == ag7Var.b && this.a == ag7Var.a) {
            int length = this.d.length;
            for (int i = 0; i < length; i++) {
                if (this.d[i] == ag7Var.d[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i) {
        return Integer.bitCount(this.a & (i - 1)) * 2;
    }

    public final Object g(Object obj, int i, int i2) {
        int iG = 1 << pk6.g(i, i2);
        if (h(iG)) {
            int iF = f(iG);
            if (ua3.m(obj, this.d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iG)) {
            return null;
        }
        ag7 ag7VarS = s(t(iG));
        if (i2 != 30) {
            return ag7VarS.g(obj, i, i2 + 5);
        }
        d83 d83VarR = zc1.R(2, zc1.S(0, ag7VarS.d.length));
        int i3 = d83VarR.i;
        int i4 = d83VarR.m;
        int i5 = d83VarR.n;
        if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
            return null;
        }
        while (!ua3.m(obj, ag7VarS.d[i3])) {
            if (i3 == i4) {
                return null;
            }
            i3 += i5;
        }
        return ag7VarS.x(i3);
    }

    public final boolean h(int i) {
        return (this.a & i) != 0;
    }

    public final boolean i(int i) {
        return (this.b & i) != 0;
    }

    public final ag7 k(int i, b65 b65Var) {
        b65Var.c(b65Var.q - 1);
        b65Var.o = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != b65Var.m) {
            return new ag7(0, 0, pk6.m(i, objArr), b65Var.m);
        }
        this.d = pk6.m(i, objArr);
        return this;
    }

    public final ag7 l(int i, Object obj, Object obj2, int i2, b65 b65Var) {
        b65 b65Var2;
        ag7 ag7VarL;
        int iG = 1 << pk6.g(i, i2);
        boolean zH = h(iG);
        b98 b98Var = this.c;
        if (zH) {
            int iF = f(iG);
            if (!ua3.m(obj, this.d[iF])) {
                b65Var.c(b65Var.q + 1);
                b98 b98Var2 = b65Var.m;
                if (b98Var != b98Var2) {
                    return new ag7(this.a ^ iG, this.b | iG, a(iF, iG, i, obj, obj2, i2, b98Var2), b98Var2);
                }
                this.d = a(iF, iG, i, obj, obj2, i2, b98Var2);
                this.a ^= iG;
                this.b |= iG;
                return this;
            }
            b65Var.o = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (b98Var == b65Var.m) {
                this.d[iF + 1] = obj2;
                return this;
            }
            b65Var.p++;
            Object[] objArr = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iF + 1] = obj2;
            return new ag7(this.a, this.b, objArrCopyOf, b65Var.m);
        }
        if (!i(iG)) {
            b65Var.c(b65Var.q + 1);
            b98 b98Var3 = b65Var.m;
            int iF2 = f(iG);
            Object[] objArr2 = this.d;
            if (b98Var != b98Var3) {
                return new ag7(this.a | iG, this.b, pk6.h(objArr2, iF2, obj, obj2), b98Var3);
            }
            this.d = pk6.h(objArr2, iF2, obj, obj2);
            this.a |= iG;
            return this;
        }
        int iT = t(iG);
        ag7 ag7VarS = s(iT);
        if (i2 == 30) {
            d83 d83VarR = zc1.R(2, zc1.S(0, ag7VarS.d.length));
            int i3 = d83VarR.i;
            int i4 = d83VarR.m;
            int i5 = d83VarR.n;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!ua3.m(obj, ag7VarS.d[i3])) {
                        if (i3 == i4) {
                            b65Var.c(b65Var.q + 1);
                            ag7VarL = new ag7(0, 0, pk6.h(ag7VarS.d, 0, obj, obj2), b65Var.m);
                            break;
                        }
                        i3 += i5;
                    } else {
                        b65Var.o = ag7VarS.x(i3);
                        if (ag7VarS.c != b65Var.m) {
                            b65Var.p++;
                            Object[] objArr3 = ag7VarS.d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length);
                            objArrCopyOf2[i3 + 1] = obj2;
                            ag7VarL = new ag7(0, 0, objArrCopyOf2, b65Var.m);
                            break;
                        }
                        ag7VarS.d[i3 + 1] = obj2;
                        ag7VarL = ag7VarS;
                        break;
                    }
                }
            } else {
                b65Var.c(b65Var.q + 1);
                ag7VarL = new ag7(0, 0, pk6.h(ag7VarS.d, 0, obj, obj2), b65Var.m);
                break;
            }
            b65Var2 = b65Var;
        } else {
            b65Var2 = b65Var;
            ag7VarL = ag7VarS.l(i, obj, obj2, i2 + 5, b65Var2);
        }
        return ag7VarS == ag7VarL ? this : r(iT, ag7VarL, b65Var2.m);
    }

    public final ag7 m(ag7 ag7Var, int i, ic1 ic1Var, b65 b65Var) {
        ag7 ag7Var2;
        Object[] objArr;
        ag7 ag7VarJ;
        if (this == ag7Var) {
            ic1Var.a += b();
            return this;
        }
        int i2 = 0;
        if (i > 30) {
            b98 b98Var = b65Var.m;
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + ag7Var.d.length);
            int length = this.d.length;
            d83 d83VarR = zc1.R(2, zc1.S(0, ag7Var.d.length));
            int i3 = d83VarR.i;
            int i4 = d83VarR.m;
            int i5 = d83VarR.n;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (c(ag7Var.d[i3])) {
                        ic1Var.a++;
                    } else {
                        Object[] objArr3 = ag7Var.d;
                        objArrCopyOf[length] = objArr3[i3];
                        objArrCopyOf[length + 1] = objArr3[i3 + 1];
                        length += 2;
                    }
                    if (i3 == i4) {
                        break;
                    }
                    i3 += i5;
                }
            }
            if (length != this.d.length) {
                if (length != ag7Var.d.length) {
                    return length == objArrCopyOf.length ? new ag7(0, 0, objArrCopyOf, b98Var) : new ag7(0, 0, Arrays.copyOf(objArrCopyOf, length), b98Var);
                }
            }
            return this;
        }
        int i6 = this.b | ag7Var.b;
        int i7 = this.a;
        int i8 = ag7Var.a;
        int i9 = (i7 ^ i8) & (~i6);
        int i10 = i7 & i8;
        int i11 = i9;
        while (i10 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i10);
            if (ua3.m(this.d[f(iLowestOneBit)], ag7Var.d[ag7Var.f(iLowestOneBit)])) {
                i11 |= iLowestOneBit;
            } else {
                i6 |= iLowestOneBit;
            }
            i10 ^= iLowestOneBit;
        }
        if ((i6 & i11) != 0) {
            ui5.b("Check failed.");
        }
        if (ua3.m(this.c, b65Var.m) && this.a == i11 && this.b == i6) {
            ag7Var2 = this;
        } else {
            ag7Var2 = new ag7(i11, i6, new Object[Integer.bitCount(i6) + (Integer.bitCount(i11) * 2)], null);
        }
        int i12 = i6;
        int i13 = 0;
        while (i12 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i12);
            Object[] objArr4 = ag7Var2.d;
            int length2 = (objArr4.length - 1) - i13;
            if (i(iLowestOneBit2)) {
                ag7VarJ = s(t(iLowestOneBit2));
                if (ag7Var.i(iLowestOneBit2)) {
                    ag7VarJ = ag7VarJ.m(ag7Var.s(ag7Var.t(iLowestOneBit2)), i + 5, ic1Var, b65Var);
                    objArr = objArr4;
                } else if (ag7Var.h(iLowestOneBit2)) {
                    int iF = ag7Var.f(iLowestOneBit2);
                    Object obj = ag7Var.d[iF];
                    Object objX = ag7Var.x(iF);
                    int i14 = b65Var.q;
                    objArr = objArr4;
                    ag7VarJ = ag7VarJ.l(obj != null ? obj.hashCode() : i2, obj, objX, i + 5, b65Var);
                    if (b65Var.q == i14) {
                        ic1Var.a++;
                    }
                } else {
                    objArr = objArr4;
                }
            } else {
                objArr = objArr4;
                if (ag7Var.i(iLowestOneBit2)) {
                    ag7 ag7VarS = ag7Var.s(ag7Var.t(iLowestOneBit2));
                    if (h(iLowestOneBit2)) {
                        int iF2 = f(iLowestOneBit2);
                        Object obj2 = this.d[iF2];
                        int i15 = i + 5;
                        if (ag7VarS.d(obj2, obj2 != null ? obj2.hashCode() : 0, i15)) {
                            ic1Var.a++;
                            ag7VarJ = ag7VarS;
                        } else {
                            ag7VarJ = ag7VarS.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i15, b65Var);
                        }
                    } else {
                        ag7VarJ = ag7VarS;
                    }
                } else {
                    int iF3 = f(iLowestOneBit2);
                    Object obj3 = this.d[iF3];
                    Object objX2 = x(iF3);
                    int iF4 = ag7Var.f(iLowestOneBit2);
                    Object obj4 = ag7Var.d[iF4];
                    ag7VarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, ag7Var.x(iF4), i + 5, b65Var.m);
                }
            }
            objArr[length2] = ag7VarJ;
            i13++;
            i12 ^= iLowestOneBit2;
            i2 = 0;
        }
        int i16 = 0;
        while (i11 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i11);
            int i17 = i16 * 2;
            if (ag7Var.h(iLowestOneBit3)) {
                int iF5 = ag7Var.f(iLowestOneBit3);
                Object[] objArr5 = ag7Var2.d;
                objArr5[i17] = ag7Var.d[iF5];
                objArr5[i17 + 1] = ag7Var.x(iF5);
                if (h(iLowestOneBit3)) {
                    ic1Var.a++;
                }
            } else {
                int iF6 = f(iLowestOneBit3);
                Object[] objArr6 = ag7Var2.d;
                objArr6[i17] = this.d[iF6];
                objArr6[i17 + 1] = x(iF6);
            }
            i16++;
            i11 ^= iLowestOneBit3;
        }
        if (!e(ag7Var2)) {
            return ag7Var.e(ag7Var2) ? ag7Var : ag7Var2;
        }
        return this;
    }

    public final ag7 n(int i, Object obj, int i2, b65 b65Var) {
        ag7 ag7VarN;
        int iG = 1 << pk6.g(i, i2);
        if (h(iG)) {
            int iF = f(iG);
            if (ua3.m(obj, this.d[iF])) {
                return p(iF, iG, b65Var);
            }
        } else if (i(iG)) {
            int iT = t(iG);
            ag7 ag7VarS = s(iT);
            if (i2 == 30) {
                d83 d83VarR = zc1.R(2, zc1.S(0, ag7VarS.d.length));
                int i3 = d83VarR.i;
                int i4 = d83VarR.m;
                int i5 = d83VarR.n;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        if (!ua3.m(obj, ag7VarS.d[i3])) {
                            if (i3 == i4) {
                                ag7VarN = ag7VarS;
                                break;
                            }
                            i3 += i5;
                        } else {
                            ag7VarN = ag7VarS.k(i3, b65Var);
                            break;
                        }
                    }
                } else {
                    ag7VarN = ag7VarS;
                    break;
                }
            } else {
                ag7VarN = ag7VarS.n(i, obj, i2 + 5, b65Var);
            }
            return q(ag7VarS, ag7VarN, iT, iG, b65Var.m);
        }
        return this;
    }

    public final ag7 o(int i, Object obj, Object obj2, int i2, b65 b65Var) {
        b65 b65Var2;
        ag7 ag7VarO;
        int iG = 1 << pk6.g(i, i2);
        if (h(iG)) {
            int iF = f(iG);
            return (ua3.m(obj, this.d[iF]) && ua3.m(obj2, x(iF))) ? p(iF, iG, b65Var) : this;
        }
        if (!i(iG)) {
            return this;
        }
        int iT = t(iG);
        ag7 ag7VarS = s(iT);
        if (i2 == 30) {
            d83 d83VarR = zc1.R(2, zc1.S(0, ag7VarS.d.length));
            int i3 = d83VarR.i;
            int i4 = d83VarR.m;
            int i5 = d83VarR.n;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!ua3.m(obj, ag7VarS.d[i3]) || !ua3.m(obj2, ag7VarS.x(i3))) {
                        if (i3 == i4) {
                            ag7VarO = ag7VarS;
                            break;
                        }
                        i3 += i5;
                    } else {
                        ag7VarO = ag7VarS.k(i3, b65Var);
                        break;
                    }
                }
            } else {
                ag7VarO = ag7VarS;
                break;
            }
            b65Var2 = b65Var;
        } else {
            b65Var2 = b65Var;
            ag7VarO = ag7VarS.o(i, obj, obj2, i2 + 5, b65Var2);
        }
        return q(ag7VarS, ag7VarO, iT, iG, b65Var2.m);
    }

    public final ag7 p(int i, int i2, b65 b65Var) {
        b65Var.c(b65Var.q - 1);
        b65Var.o = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != b65Var.m) {
            return new ag7(i2 ^ this.a, this.b, pk6.m(i, objArr), b65Var.m);
        }
        this.d = pk6.m(i, objArr);
        this.a ^= i2;
        return this;
    }

    public final ag7 q(ag7 ag7Var, ag7 ag7Var2, int i, int i2, b98 b98Var) {
        b98 b98Var2 = this.c;
        if (ag7Var2 != null) {
            return (b98Var2 == b98Var || ag7Var != ag7Var2) ? r(i, ag7Var2, b98Var) : this;
        }
        Object[] objArr = this.d;
        if (objArr.length == 1) {
            return null;
        }
        if (b98Var2 != b98Var) {
            return new ag7(this.a, this.b ^ i2, pk6.n(i, objArr), b98Var);
        }
        this.d = pk6.n(i, objArr);
        this.b ^= i2;
        return this;
    }

    public final ag7 r(int i, ag7 ag7Var, b98 b98Var) {
        Object[] objArr = this.d;
        if (objArr.length == 1 && ag7Var.d.length == 2 && ag7Var.b == 0) {
            ag7Var.a = this.b;
            return ag7Var;
        }
        if (this.c == b98Var) {
            objArr[i] = ag7Var;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = ag7Var;
        return new ag7(this.a, this.b, objArrCopyOf, b98Var);
    }

    public final ag7 s(int i) {
        Object obj = this.d[i];
        obj.getClass();
        return (ag7) obj;
    }

    public final int t(int i) {
        return (this.d.length - 1) - Integer.bitCount(this.b & (i - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c6, code lost:
    
        if (r13 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00cf, code lost:
    
        if (r13 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d2, code lost:
    
        r13.b = w(r11, r4, (defpackage.ag7) r13.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dc, code lost:
    
        return r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.jk0 u(int r12, java.lang.Object r13, java.lang.Object r14, int r15) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag7.u(int, java.lang.Object, java.lang.Object, int):jk0");
    }

    public final ag7 v(Object obj, int i, int i2) {
        ag7 ag7VarV;
        int iG = 1 << pk6.g(i, i2);
        if (h(iG)) {
            int iF = f(iG);
            if (!ua3.m(obj, this.d[iF])) {
                return this;
            }
            Object[] objArr = this.d;
            if (objArr.length != 2) {
                return new ag7(this.a ^ iG, this.b, pk6.m(iF, objArr), null);
            }
        } else {
            if (!i(iG)) {
                return this;
            }
            int iT = t(iG);
            ag7 ag7VarS = s(iT);
            if (i2 == 30) {
                d83 d83VarR = zc1.R(2, zc1.S(0, ag7VarS.d.length));
                int i3 = d83VarR.i;
                int i4 = d83VarR.m;
                int i5 = d83VarR.n;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        if (!ua3.m(obj, ag7VarS.d[i3])) {
                            if (i3 == i4) {
                                ag7VarV = ag7VarS;
                                break;
                            }
                            i3 += i5;
                        } else {
                            Object[] objArr2 = ag7VarS.d;
                            if (objArr2.length != 2) {
                                ag7VarV = new ag7(0, 0, pk6.m(i3, objArr2), null);
                                break;
                            }
                            ag7VarV = null;
                            break;
                        }
                    }
                } else {
                    ag7VarV = ag7VarS;
                    break;
                }
            } else {
                ag7VarV = ag7VarS.v(obj, i, i2 + 5);
            }
            if (ag7VarV != null) {
                return ag7VarS != ag7VarV ? w(iT, iG, ag7VarV) : this;
            }
            Object[] objArr3 = this.d;
            if (objArr3.length != 1) {
                return new ag7(this.a, this.b ^ iG, pk6.n(iT, objArr3), null);
            }
        }
        return null;
    }

    public final ag7 w(int i, int i2, ag7 ag7Var) {
        Object[] objArr = ag7Var.d;
        if (objArr.length != 2 || ag7Var.b != 0) {
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            objArrCopyOf[i] = ag7Var;
            return new ag7(this.a, this.b, objArrCopyOf, null);
        }
        if (this.d.length == 1) {
            ag7Var.a = this.b;
            return ag7Var;
        }
        int iF = f(i2);
        Object[] objArr3 = this.d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        qr.M(i + 2, i + 1, objArr3.length, objArrCopyOf2, objArrCopyOf2);
        qr.M(iF + 2, iF, i, objArrCopyOf2, objArrCopyOf2);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new ag7(this.a ^ i2, this.b ^ i2, objArrCopyOf2, null);
    }

    public final Object x(int i) {
        return this.d[i + 1];
    }
}
