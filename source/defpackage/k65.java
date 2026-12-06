package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class k65 extends d2 implements Collection, te3 {
    public g2 i;
    public Object[] m;
    public Object[] n;
    public int o;
    public b98 p = new b98(21);
    public Object[] q;
    public Object[] r;
    public int s;

    public k65(g2 g2Var, Object[] objArr, Object[] objArr2, int i) {
        this.i = g2Var;
        this.m = objArr;
        this.n = objArr2;
        this.o = i;
        this.q = objArr;
        this.r = objArr2;
        this.s = g2Var.a();
    }

    public static void f(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    public final Object[] B(int i, Object[] objArr, Object[] objArr2) {
        int iJ = dj6.j(a() - 1, i);
        Object[] objArrO = o(objArr);
        if (i == 5) {
            objArrO[iJ] = objArr2;
            return objArrO;
        }
        objArrO[iJ] = B(i - 5, (Object[]) objArrO[iJ], objArr2);
        return objArrO;
    }

    public final int C(sf2 sf2Var, Object[] objArr, int i, int i2, t3 t3Var, ArrayList arrayList, ArrayList arrayList2) {
        if (l(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = t3Var.a;
        obj.getClass();
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrQ = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj2 = objArr[i3];
            if (!((Boolean) sf2Var.invoke(obj2)).booleanValue()) {
                if (i2 == 32) {
                    objArrQ = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : q();
                    i2 = 0;
                }
                objArrQ[i2] = obj2;
                i2++;
            }
        }
        t3Var.a = objArrQ;
        if (objArr2 != objArrQ) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    public final int D(sf2 sf2Var, Object[] objArr, int i, t3 t3Var) {
        Object[] objArrO = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) sf2Var.invoke(obj)).booleanValue()) {
                if (!z) {
                    objArrO = o(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArrO[i2] = obj;
                i2++;
            }
        }
        t3Var.a = objArrO;
        return i2;
    }

    public final int E(sf2 sf2Var, int i, t3 t3Var) {
        int iD = D(sf2Var, this.r, i, t3Var);
        Object obj = t3Var.a;
        if (iD == i) {
            return i;
        }
        obj.getClass();
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iD, i, (Object) null);
        this.r = objArr;
        this.s -= i - iD;
        return iD;
    }

    public final boolean F(sf2 sf2Var) {
        int i;
        sf2 sf2Var2 = sf2Var;
        int iL = L();
        Object[] objArrT = null;
        t3 t3Var = new t3(null);
        boolean z = false;
        if (this.q != null) {
            j1 j1VarM = m(0);
            int iD = 32;
            while (iD == 32 && j1VarM.hasNext()) {
                iD = D(sf2Var2, (Object[]) j1VarM.next(), 32, t3Var);
            }
            if (iD == 32) {
                int iE = E(sf2Var2, iL, t3Var);
                if (iE == 0) {
                    v(this.q, this.s, this.o);
                }
                if (iE != iL) {
                }
            } else {
                int i2 = (j1VarM.i - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iC = iD;
                while (j1VarM.hasNext()) {
                    iC = C(sf2Var2, (Object[]) j1VarM.next(), 32, iC, t3Var, arrayList2, arrayList);
                    sf2Var2 = sf2Var;
                }
                int iC2 = C(sf2Var, this.r, iL, iC, t3Var, arrayList2, arrayList);
                Object obj = t3Var.a;
                obj.getClass();
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iC2, 32, (Object) null);
                boolean zIsEmpty = arrayList.isEmpty();
                Object[] objArrW = this.q;
                if (zIsEmpty) {
                    objArrW.getClass();
                } else {
                    objArrW = w(objArrW, i2, this.o, arrayList.iterator());
                }
                int size = i2 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    ui5.a("invalid size");
                }
                if (size == 0) {
                    this.o = 0;
                } else {
                    int i3 = size - 1;
                    while (true) {
                        i = this.o;
                        if ((i3 >> i) != 0) {
                            break;
                        }
                        this.o = i - 5;
                        Object[] objArr2 = objArrW[0];
                        objArr2.getClass();
                        objArrW = objArr2;
                    }
                    objArrT = t(objArrW, i3, i);
                }
                this.q = objArrT;
                this.r = objArr;
                this.s = size + iC2;
            }
            z = true;
        } else if (E(sf2Var2, iL, t3Var) != iL) {
            z = true;
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    public final Object[] G(Object[] objArr, int i, int i2, t3 t3Var) {
        int iJ = dj6.j(i2, i);
        if (i == 0) {
            Object obj = objArr[iJ];
            Object[] objArrO = o(objArr);
            qr.M(iJ, iJ + 1, 32, objArr, objArrO);
            objArrO[31] = t3Var.a;
            t3Var.a = obj;
            return objArrO;
        }
        int iJ2 = objArr[31] == null ? dj6.j(I() - 1, i) : 31;
        Object[] objArrO2 = o(objArr);
        int i3 = i - 5;
        int i4 = iJ + 1;
        if (i4 <= iJ2) {
            while (true) {
                Object obj2 = objArrO2[iJ2];
                obj2.getClass();
                objArrO2[iJ2] = G((Object[]) obj2, i3, 0, t3Var);
                if (iJ2 == i4) {
                    break;
                }
                iJ2--;
            }
        }
        Object obj3 = objArrO2[iJ];
        obj3.getClass();
        objArrO2[iJ] = G((Object[]) obj3, i3, i2, t3Var);
        return objArrO2;
    }

    public final Object H(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.s - i;
        Object[] objArr2 = this.r;
        if (i4 == 1) {
            Object obj = objArr2[0];
            v(objArr, i, i2);
            return obj;
        }
        Object obj2 = objArr2[i3];
        Object[] objArrO = o(objArr2);
        qr.M(i3, i3 + 1, i4, objArr2, objArrO);
        objArrO[i4 - 1] = null;
        this.q = objArr;
        this.r = objArrO;
        this.s = (i + i4) - 1;
        this.o = i2;
        return obj2;
    }

    public final int I() {
        int i = this.s;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    public final Object[] J(Object[] objArr, int i, int i2, Object obj, t3 t3Var) {
        int iJ = dj6.j(i2, i);
        Object[] objArrO = o(objArr);
        if (i != 0) {
            Object obj2 = objArrO[iJ];
            obj2.getClass();
            objArrO[iJ] = J((Object[]) obj2, i - 5, i2, obj, t3Var);
            return objArrO;
        }
        if (objArrO != objArr) {
            ((AbstractList) this).modCount++;
        }
        t3Var.a = objArrO[iJ];
        objArrO[iJ] = obj;
        return objArrO;
    }

    public final void K(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] objArrQ;
        if (i3 < 1) {
            ui5.a("requires at least one nullBuffer");
        }
        Object[] objArrO = o(objArr);
        objArr2[0] = objArrO;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            qr.M(size + 1, i4, i2, objArrO, objArr3);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                objArrQ = objArrO;
            } else {
                objArrQ = q();
                i3--;
                objArr2[i3] = objArrQ;
            }
            int i7 = i2 - i6;
            qr.M(0, i7, i2, objArrO, objArr3);
            qr.M(size + 1, i4, i7, objArrO, objArrQ);
            objArr3 = objArrQ;
        }
        Iterator it = collection.iterator();
        f(objArrO, i4, it);
        for (int i8 = 1; i8 < i3; i8++) {
            Object[] objArrQ2 = q();
            f(objArrQ2, 0, it);
            objArr2[i8] = objArrQ2;
        }
        f(objArr3, 0, it);
    }

    public final int L() {
        int i = this.s;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    @Override // defpackage.d2
    public final int a() {
        return this.s;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        be1.L(i, a());
        if (i == a()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int I = I();
        if (i >= I) {
            k(i - I, obj, this.q);
            return;
        }
        t3 t3Var = new t3(null);
        Object[] objArr = this.q;
        objArr.getClass();
        k(0, t3Var.a, j(objArr, this.o, i, obj, t3Var));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Collection collection2;
        Object[] objArrQ;
        be1.L(i, this.s);
        if (i == this.s) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.s - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.r;
            Object[] objArrO = o(objArr);
            qr.M(size2 + 1, i3, L(), objArr, objArrO);
            f(objArrO, i3, collection.iterator());
            this.r = objArrO;
            this.s = collection.size() + this.s;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iL = L();
        int size3 = collection.size() + this.s;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= I()) {
            objArrQ = q();
            collection2 = collection;
            K(collection2, i, this.r, iL, objArr2, size, objArrQ);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            Object[] objArr3 = this.r;
            if (size3 > iL) {
                int i4 = size3 - iL;
                Object[] objArrP = p(i4, objArr3);
                i(collection2, i, i4, objArr2, size, objArrP);
                objArr2 = objArr2;
                objArrQ = objArrP;
            } else {
                objArrQ = q();
                int i5 = iL - size3;
                qr.M(0, i5, iL, objArr3, objArrQ);
                int i6 = 32 - i5;
                Object[] objArrP2 = p(i6, this.r);
                int i7 = size - 1;
                objArr2[i7] = objArrP2;
                i(collection2, i, i6, objArr2, i7, objArrP2);
                collection2 = collection2;
            }
        }
        this.q = y(this.q, i2, objArr2);
        this.r = objArrQ;
        this.s = collection2.size() + this.s;
        return true;
    }

    @Override // defpackage.d2
    public final Object b(int i) {
        be1.I(i, a());
        ((AbstractList) this).modCount++;
        int I = I();
        if (i >= I) {
            return H(this.q, I, this.o, i - I);
        }
        t3 t3Var = new t3(this.r[0]);
        Object[] objArr = this.q;
        objArr.getClass();
        H(G(objArr, this.o, i, t3Var), I, this.o, 0);
        return t3Var.a;
    }

    public final g2 d() {
        g2 j65Var;
        Object[] objArr = this.q;
        if (objArr == this.m && this.r == this.n) {
            j65Var = this.i;
        } else {
            this.p = new b98((byte) 21);
            this.m = objArr;
            Object[] objArr2 = this.r;
            this.n = objArr2;
            if (objArr == null) {
                j65Var = objArr2.length == 0 ? qo6.m : new qo6(Arrays.copyOf(objArr2, this.s));
            } else {
                j65Var = new j65(objArr, objArr2, this.s, this.o);
            }
        }
        this.i = j65Var;
        return j65Var;
    }

    public final int g() {
        return ((AbstractList) this).modCount;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        be1.I(i, a());
        if (I() <= i) {
            objArr = this.r;
        } else {
            Object[] objArr2 = this.q;
            objArr2.getClass();
            for (int i2 = this.o; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[dj6.j(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    public final void i(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.q == null) {
            ed0.l("root is null");
            return;
        }
        int i4 = i >> 5;
        j1 j1VarM = m(I() >> 5);
        int i5 = i3;
        Object[] objArrP = objArr2;
        while (j1VarM.i - 1 != i4) {
            Object[] objArr3 = (Object[]) j1VarM.previous();
            qr.M(0, 32 - i2, 32, objArr3, objArrP);
            objArrP = p(i2, objArr3);
            i5--;
            objArr[i5] = objArrP;
        }
        Object[] objArr4 = (Object[]) j1VarM.previous();
        int I = i3 - (((I() >> 5) - 1) - i4);
        if (I < i3) {
            objArr2 = objArr[I];
            objArr2.getClass();
        }
        K(collection, i, objArr4, 32, objArr, I, objArr2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final Object[] j(Object[] objArr, int i, int i2, Object obj, t3 t3Var) {
        Object obj2;
        int iJ = dj6.j(i2, i);
        if (i == 0) {
            t3Var.a = objArr[31];
            Object[] objArrO = o(objArr);
            qr.M(iJ + 1, iJ, 31, objArr, objArrO);
            objArrO[iJ] = obj;
            return objArrO;
        }
        Object[] objArrO2 = o(objArr);
        int i3 = i - 5;
        Object obj3 = objArrO2[iJ];
        obj3.getClass();
        objArrO2[iJ] = j((Object[]) obj3, i3, i2, obj, t3Var);
        while (true) {
            iJ++;
            if (iJ >= 32 || (obj2 = objArrO2[iJ]) == null) {
                break;
            }
            objArrO2[iJ] = j((Object[]) obj2, i3, 0, t3Var.a, t3Var);
        }
        return objArrO2;
    }

    public final void k(int i, Object obj, Object[] objArr) {
        int iL = L();
        Object[] objArrO = o(this.r);
        Object[] objArr2 = this.r;
        if (iL >= 32) {
            Object obj2 = objArr2[31];
            qr.M(i + 1, i, 31, objArr2, objArrO);
            objArrO[i] = obj;
            z(objArr, objArrO, s(obj2));
            return;
        }
        qr.M(i + 1, i, iL, objArr2, objArrO);
        objArrO[i] = obj;
        this.q = objArr;
        this.r = objArrO;
        this.s++;
    }

    public final boolean l(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.p;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        be1.L(i, this.s);
        return new m65(this, i);
    }

    public final j1 m(int i) {
        Object[] objArr = this.q;
        if (objArr == null) {
            ed0.l("Invalid root");
            return null;
        }
        int I = I() >> 5;
        be1.L(i, I);
        int i2 = this.o;
        return i2 == 0 ? new u80(objArr, i) : new zf7(objArr, i, I, i2 / 5);
    }

    public final Object[] o(Object[] objArr) {
        if (objArr == null) {
            return q();
        }
        if (l(objArr)) {
            return objArr;
        }
        Object[] objArrQ = q();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        qr.P(0, length, 6, objArr, objArrQ);
        return objArrQ;
    }

    public final Object[] p(int i, Object[] objArr) {
        if (l(objArr)) {
            qr.M(i, 0, 32 - i, objArr, objArr);
            return objArr;
        }
        Object[] objArrQ = q();
        qr.M(i, 0, 32 - i, objArr, objArrQ);
        return objArrQ;
    }

    public final Object[] q() {
        Object[] objArr = new Object[33];
        objArr[32] = this.p;
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return F(new f2(collection, (byte) 1));
    }

    public final Object[] s(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.p;
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        be1.I(i, a());
        if (I() > i) {
            t3 t3Var = new t3(null);
            Object[] objArr = this.q;
            objArr.getClass();
            this.q = J(objArr, this.o, i, obj, t3Var);
            return t3Var.a;
        }
        Object[] objArrO = o(this.r);
        if (objArrO != this.r) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = objArrO[i2];
        objArrO[i2] = obj;
        this.r = objArrO;
        return obj2;
    }

    public final Object[] t(Object[] objArr, int i, int i2) {
        if (i2 < 0) {
            ui5.a("shift should be positive");
        }
        if (i2 == 0) {
            return objArr;
        }
        int iJ = dj6.j(i, i2);
        Object obj = objArr[iJ];
        obj.getClass();
        Object objT = t((Object[]) obj, i, i2 - 5);
        if (iJ < 31) {
            int i3 = iJ + 1;
            if (objArr[i3] != null) {
                if (l(objArr)) {
                    Arrays.fill(objArr, i3, 32, (Object) null);
                }
                Object[] objArrQ = q();
                qr.M(0, 0, i3, objArr, objArrQ);
                objArr = objArrQ;
            }
        }
        if (objT == objArr[iJ]) {
            return objArr;
        }
        Object[] objArrO = o(objArr);
        objArrO[iJ] = objT;
        return objArrO;
    }

    public final Object[] u(Object[] objArr, int i, int i2, t3 t3Var) {
        Object[] objArrU;
        int iJ = dj6.j(i2 - 1, i);
        if (i == 5) {
            t3Var.a = objArr[iJ];
            objArrU = null;
        } else {
            Object obj = objArr[iJ];
            obj.getClass();
            objArrU = u((Object[]) obj, i - 5, i2, t3Var);
        }
        if (objArrU == null && iJ == 0) {
            return null;
        }
        Object[] objArrO = o(objArr);
        objArrO[iJ] = objArrU;
        return objArrO;
    }

    public final void v(Object[] objArr, int i, int i2) {
        if (i2 == 0) {
            this.q = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.r = objArr;
            this.s = i;
            this.o = i2;
            return;
        }
        t3 t3Var = new t3(null);
        objArr.getClass();
        Object[] objArrU = u(objArr, i2, i, t3Var);
        objArrU.getClass();
        Object obj = t3Var.a;
        obj.getClass();
        this.r = (Object[]) obj;
        this.s = i;
        if (objArrU[1] == null) {
            this.q = (Object[]) objArrU[0];
            this.o = i2 - 5;
        } else {
            this.q = objArrU;
            this.o = i2;
        }
    }

    public final Object[] w(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            ui5.a("invalid buffersIterator");
        }
        if (!(i2 >= 0)) {
            ui5.a("negative shift");
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrO = o(objArr);
        int iJ = dj6.j(i, i2);
        int i3 = i2 - 5;
        objArrO[iJ] = w((Object[]) objArrO[iJ], i, i3, it);
        while (true) {
            iJ++;
            if (iJ >= 32 || !it.hasNext()) {
                break;
            }
            objArrO[iJ] = w((Object[]) objArrO[iJ], 0, i3, it);
        }
        return objArrO;
    }

    public final Object[] y(Object[] objArr, int i, Object[][] objArr2) {
        f1 f1Var = new f1(objArr2);
        int i2 = i >> 5;
        int i3 = this.o;
        Object[] objArrW = i2 < (1 << i3) ? w(objArr, i, i3, f1Var) : o(objArr);
        while (f1Var.hasNext()) {
            this.o += 5;
            objArrW = s(objArrW);
            int i4 = this.o;
            w(objArrW, 1 << i4, i4, f1Var);
        }
        return objArrW;
    }

    public final void z(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.s;
        int i2 = i >> 5;
        int i3 = this.o;
        if (i2 > (1 << i3)) {
            this.q = B(this.o + 5, s(objArr), objArr2);
            this.r = objArr3;
            this.o += 5;
            this.s++;
            return;
        }
        if (objArr == null) {
            this.q = objArr2;
            this.r = objArr3;
            this.s = i + 1;
        } else {
            this.q = B(i3, objArr, objArr2);
            this.r = objArr3;
            this.s++;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iL = L();
        if (iL < 32) {
            Object[] objArrO = o(this.r);
            objArrO[iL] = obj;
            this.r = objArrO;
            this.s = a() + 1;
        } else {
            z(this.q, this.r, s(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iL = L();
        Iterator it = collection.iterator();
        if (32 - iL >= collection.size()) {
            Object[] objArrO = o(this.r);
            f(objArrO, iL, it);
            this.r = objArrO;
            this.s = collection.size() + this.s;
            return true;
        }
        int size = ((collection.size() + iL) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrO2 = o(this.r);
        f(objArrO2, iL, it);
        objArr[0] = objArrO2;
        for (int i = 1; i < size; i++) {
            Object[] objArrQ = q();
            f(objArrQ, 0, it);
            objArr[i] = objArrQ;
        }
        this.q = y(this.q, I(), objArr);
        Object[] objArrQ2 = q();
        f(objArrQ2, 0, it);
        this.r = objArrQ2;
        this.s = collection.size() + this.s;
        return true;
    }
}
