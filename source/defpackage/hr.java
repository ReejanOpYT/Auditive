package defpackage;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hr extends d2 {
    public static final Object[] o = new Object[0];
    public int i;
    public Object[] m;
    public int n;

    public hr(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = o;
        } else {
            if (i <= 0) {
                ed0.j(gn4.l(i, "Illegal Capacity: "));
                throw null;
            }
            objArr = new Object[i];
        }
        this.m = objArr;
    }

    @Override // defpackage.d2
    public final int a() {
        return this.n;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2 = this.n;
        if (i < 0 || i > i2) {
            ed0.k(oj5.k("index: ", i, ", size: ", i2));
            return;
        }
        if (i == i2) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        o();
        f(this.n + 1);
        int iM = m(this.i + i);
        int i3 = this.n;
        if (i < ((i3 + 1) >> 1)) {
            int length = iM == 0 ? this.m.length - 1 : iM - 1;
            int i4 = this.i;
            int length2 = i4 == 0 ? this.m.length - 1 : i4 - 1;
            Object[] objArr = this.m;
            if (length >= i4) {
                objArr[length2] = objArr[i4];
                qr.M(i4, i4 + 1, length + 1, objArr, objArr);
            } else {
                qr.M(i4 - 1, i4, objArr.length, objArr, objArr);
                Object[] objArr2 = this.m;
                objArr2[objArr2.length - 1] = objArr2[0];
                qr.M(0, 1, length + 1, objArr2, objArr2);
            }
            this.m[length] = obj;
            this.i = length2;
        } else {
            int iM2 = m(i3 + this.i);
            Object[] objArr3 = this.m;
            if (iM < iM2) {
                qr.M(iM + 1, iM, iM2, objArr3, objArr3);
            } else {
                qr.M(1, 0, iM2, objArr3, objArr3);
                Object[] objArr4 = this.m;
                objArr4[0] = objArr4[objArr4.length - 1];
                qr.M(iM + 1, iM, objArr4.length - 1, objArr4, objArr4);
            }
            this.m[iM] = obj;
        }
        this.n++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        int i2 = this.n;
        if (i < 0 || i > i2) {
            ed0.k(oj5.k("index: ", i, ", size: ", i2));
            return false;
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.n) {
            return addAll(collection);
        }
        o();
        f(collection.size() + this.n);
        int iM = m(this.n + this.i);
        int iM2 = m(this.i + i);
        int size = collection.size();
        if (i >= ((this.n + 1) >> 1)) {
            int i3 = iM2 + size;
            Object[] objArr = this.m;
            if (iM2 < iM) {
                int i4 = size + iM;
                if (i4 <= objArr.length) {
                    qr.M(i3, iM2, iM, objArr, objArr);
                } else if (i3 >= objArr.length) {
                    qr.M(i3 - objArr.length, iM2, iM, objArr, objArr);
                } else {
                    int length = iM - (i4 - objArr.length);
                    qr.M(0, length, iM, objArr, objArr);
                    Object[] objArr2 = this.m;
                    qr.M(i3, iM2, length, objArr2, objArr2);
                }
            } else {
                qr.M(size, 0, iM, objArr, objArr);
                Object[] objArr3 = this.m;
                if (i3 >= objArr3.length) {
                    qr.M(i3 - objArr3.length, iM2, objArr3.length, objArr3, objArr3);
                } else {
                    qr.M(0, objArr3.length - size, objArr3.length, objArr3, objArr3);
                    Object[] objArr4 = this.m;
                    qr.M(i3, iM2, objArr4.length - size, objArr4, objArr4);
                }
            }
            d(iM2, collection);
            return true;
        }
        int i5 = this.i;
        int length2 = i5 - size;
        Object[] objArr5 = this.m;
        if (iM2 < i5) {
            qr.M(length2, i5, objArr5.length, objArr5, objArr5);
            Object[] objArr6 = this.m;
            if (size >= iM2) {
                qr.M(objArr6.length - size, 0, iM2, objArr6, objArr6);
            } else {
                qr.M(objArr6.length - size, 0, size, objArr6, objArr6);
                Object[] objArr7 = this.m;
                qr.M(0, size, iM2, objArr7, objArr7);
            }
        } else if (length2 >= 0) {
            qr.M(length2, i5, iM2, objArr5, objArr5);
        } else {
            length2 += objArr5.length;
            int i6 = iM2 - i5;
            int length3 = objArr5.length - length2;
            if (length3 >= i6) {
                qr.M(length2, i5, iM2, objArr5, objArr5);
            } else {
                qr.M(length2, i5, i5 + length3, objArr5, objArr5);
                Object[] objArr8 = this.m;
                qr.M(0, this.i + length3, iM2, objArr8, objArr8);
            }
        }
        this.i = length2;
        d(k(iM2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        o();
        f(this.n + 1);
        int length = this.i;
        if (length == 0) {
            length = this.m.length;
        }
        int i = length - 1;
        this.i = i;
        this.m[i] = obj;
        this.n++;
    }

    public final void addLast(Object obj) {
        o();
        f(this.n + 1);
        this.m[m(this.n + this.i)] = obj;
        this.n++;
    }

    @Override // defpackage.d2
    public final Object b(int i) {
        int i2 = this.n;
        if (i < 0 || i >= i2) {
            ed0.k(oj5.k("index: ", i, ", size: ", i2));
            return null;
        }
        if (i == a() - 1) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        o();
        int iM = m(this.i + i);
        Object[] objArr = this.m;
        Object obj = objArr[iM];
        int i3 = this.n >> 1;
        int i4 = this.i;
        if (i < i3) {
            if (iM >= i4) {
                qr.M(i4 + 1, i4, iM, objArr, objArr);
            } else {
                qr.M(1, 0, iM, objArr, objArr);
                Object[] objArr2 = this.m;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i5 = this.i;
                qr.M(i5 + 1, i5, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.m;
            int i6 = this.i;
            objArr3[i6] = null;
            this.i = i(i6);
        } else {
            int iM2 = m((a() - 1) + i4);
            Object[] objArr4 = this.m;
            if (iM <= iM2) {
                qr.M(iM, iM + 1, iM2 + 1, objArr4, objArr4);
            } else {
                qr.M(iM, iM + 1, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.m;
                objArr5[objArr5.length - 1] = objArr5[0];
                qr.M(0, 1, iM2 + 1, objArr5, objArr5);
            }
            this.m[iM2] = null;
        }
        this.n--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            o();
            l(this.i, m(this.n + this.i));
        }
        this.i = 0;
        this.n = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.m.length;
        while (i < length && it.hasNext()) {
            this.m[i] = it.next();
            i++;
        }
        int i2 = this.i;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.m[i3] = it.next();
        }
        this.n = collection.size() + this.n;
    }

    public final void f(int i) {
        if (i < 0) {
            ed0.l("Deque is too big.");
            return;
        }
        Object[] objArr = this.m;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == o) {
            if (i < 10) {
                i = 10;
            }
            this.m = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        qr.M(0, this.i, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.m;
        int length2 = objArr3.length;
        int i3 = this.i;
        qr.M(length2 - i3, 0, i3, objArr3, objArr2);
        this.i = 0;
        this.m = objArr2;
    }

    public final Object first() {
        if (!isEmpty()) {
            return this.m[this.i];
        }
        hs6.h("ArrayDeque is empty.");
        return null;
    }

    public final Object g() {
        if (isEmpty()) {
            return null;
        }
        return this.m[this.i];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i2 = this.n;
        if (i >= 0 && i < i2) {
            return this.m[m(this.i + i)];
        }
        ed0.k(oj5.k("index: ", i, ", size: ", i2));
        return null;
    }

    public final int i(int i) {
        if (i == this.m.length - 1) {
            return 0;
        }
        return i + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int iM = m(this.n + this.i);
        int length = this.i;
        if (length < iM) {
            while (length < iM) {
                if (ua3.m(obj, this.m[length])) {
                    i = this.i;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.i) < iM) {
            return -1;
        }
        int length2 = this.m.length;
        while (length < length2) {
            if (ua3.m(obj, this.m[length])) {
                i = this.i;
            } else {
                length++;
            }
        }
        for (int i2 = 0; i2 < iM; i2++) {
            if (ua3.m(obj, this.m[i2])) {
                length = i2 + this.m.length;
                i = this.i;
            }
        }
        return -1;
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return a() == 0;
    }

    public final Object j() {
        if (isEmpty()) {
            return null;
        }
        return this.m[m((a() - 1) + this.i)];
    }

    public final int k(int i) {
        return i < 0 ? i + this.m.length : i;
    }

    public final void l(int i, int i2) {
        Object[] objArr = this.m;
        if (i < i2) {
            Arrays.fill(objArr, i, i2, (Object) null);
        } else {
            Arrays.fill(objArr, i, objArr.length, (Object) null);
            Arrays.fill(this.m, 0, i2, (Object) null);
        }
    }

    public final Object last() {
        if (isEmpty()) {
            hs6.h("ArrayDeque is empty.");
            return null;
        }
        return this.m[m((a() - 1) + this.i)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr;
        int length;
        int i;
        int iM = m(this.n + this.i);
        int i2 = this.i;
        if (i2 < iM) {
            length = iM - 1;
            if (i2 <= length) {
                while (!ua3.m(obj, this.m[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.i;
                return length - i;
            }
            return -1;
        }
        if (!isEmpty() && this.i >= iM) {
            do {
                iM--;
                objArr = this.m;
                if (-1 >= iM) {
                    length = objArr.length - 1;
                    int i3 = this.i;
                    if (i3 <= length) {
                        while (!ua3.m(obj, this.m[length])) {
                            if (length != i3) {
                                length--;
                            }
                        }
                        i = this.i;
                    }
                }
                return length - i;
            } while (!ua3.m(obj, objArr[iM]));
            length = iM + this.m.length;
            i = this.i;
            return length - i;
        }
        return -1;
    }

    public final int m(int i) {
        Object[] objArr = this.m;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final void o() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        b(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iM;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.m.length != 0) {
            int iM2 = m(this.n + this.i);
            int i = this.i;
            if (i < iM2) {
                iM = i;
                while (true) {
                    objArr = this.m;
                    if (i >= iM2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.m[iM] = obj;
                        iM++;
                    }
                    i++;
                }
                Arrays.fill(objArr, iM, iM2, (Object) null);
            } else {
                int length = this.m.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.m;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.m[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iM = m(i2);
                for (int i3 = 0; i3 < iM2; i3++) {
                    Object[] objArr3 = this.m;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.m[iM] = obj3;
                        iM = i(iM);
                    }
                }
                z = z2;
            }
            if (z) {
                o();
                this.n = k(iM - this.i);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            hs6.h("ArrayDeque is empty.");
            return null;
        }
        o();
        Object[] objArr = this.m;
        int i = this.i;
        Object obj = objArr[i];
        objArr[i] = null;
        this.i = i(i);
        this.n--;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            hs6.h("ArrayDeque is empty.");
            return null;
        }
        o();
        int iM = m((a() - 1) + this.i);
        Object[] objArr = this.m;
        Object obj = objArr[iM];
        objArr[iM] = null;
        this.n--;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        d18.s(i, i2, this.n);
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == this.n) {
            clear();
            return;
        }
        if (i3 == 1) {
            b(i);
            return;
        }
        o();
        int i4 = this.n - i2;
        int i5 = this.i;
        int i6 = this.i;
        if (i < i4) {
            int iM = m((i - 1) + i5);
            int iM2 = m((i2 - 1) + i6);
            while (i > 0) {
                int i7 = iM + 1;
                int iMin = Math.min(i, Math.min(i7, iM2 + 1));
                Object[] objArr = this.m;
                int i8 = iM2 - iMin;
                int i9 = iM - iMin;
                qr.M(i8 + 1, i9 + 1, i7, objArr, objArr);
                iM = k(i9);
                iM2 = k(i8);
                i -= iMin;
            }
            int iM3 = m(this.i + i3);
            l(this.i, iM3);
            this.i = iM3;
        } else {
            int iM4 = m(i5 + i2);
            int iM5 = m(i6 + i);
            int i10 = this.n;
            while (true) {
                i10 -= i2;
                if (i10 <= 0) {
                    break;
                }
                Object[] objArr2 = this.m;
                i2 = Math.min(i10, Math.min(objArr2.length - iM4, objArr2.length - iM5));
                Object[] objArr3 = this.m;
                int i11 = iM4 + i2;
                qr.M(iM5, iM4, i11, objArr3, objArr3);
                iM4 = m(i11);
                iM5 = m(iM5 + i2);
            }
            int iM6 = m(this.n + this.i);
            l(k(iM6 - i3), iM6);
        }
        this.n -= i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iM;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.m.length != 0) {
            int iM2 = m(this.n + this.i);
            int i = this.i;
            if (i < iM2) {
                iM = i;
                while (true) {
                    objArr = this.m;
                    if (i >= iM2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.m[iM] = obj;
                        iM++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                Arrays.fill(objArr, iM, iM2, (Object) null);
            } else {
                int length = this.m.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.m;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.m[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iM = m(i2);
                for (int i3 = 0; i3 < iM2; i3++) {
                    Object[] objArr3 = this.m;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.m[iM] = obj3;
                        iM = i(iM);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                o();
                this.n = k(iM - this.i);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int i2 = this.n;
        if (i < 0 || i >= i2) {
            ed0.k(oj5.k("index: ", i, ", size: ", i2));
            return null;
        }
        int iM = m(this.i + i);
        Object[] objArr = this.m;
        Object obj2 = objArr[iM];
        objArr[iM] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.n;
        if (length < i) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            objNewInstance.getClass();
            objArr = (Object[]) objNewInstance;
        }
        int iM = m(this.n + this.i);
        int i2 = this.i;
        if (i2 < iM) {
            qr.P(i2, iM, 2, this.m, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.m;
            qr.M(0, this.i, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.m;
            qr.M(objArr3.length - this.i, 0, iM, objArr3, objArr);
        }
        int i3 = this.n;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    public hr() {
        this.m = o;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        o();
        f(collection.size() + this.n);
        d(m(this.n + this.i), collection);
        return true;
    }
}
