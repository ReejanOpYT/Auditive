package defpackage;

import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m23 extends g23 implements List, RandomAccess {
    public static final j23 m = new j23(rt5.p, 0);

    public static rt5 j(int i, Object[] objArr) {
        return i == 0 ? rt5.p : new rt5(objArr, i);
    }

    public static m23 k(Collection collection) {
        if (!(collection instanceof g23)) {
            Object[] array = collection.toArray();
            pd1.s(array.length, array);
            return j(array.length, array);
        }
        m23 m23VarA = ((g23) collection).a();
        if (!m23VarA.i()) {
            return m23VarA;
        }
        Object[] array2 = m23VarA.toArray(g23.i);
        return j(array2.length, array2);
    }

    public static rt5 l(Object[] objArr) {
        if (objArr.length == 0) {
            return rt5.p;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        pd1.s(objArr2.length, objArr2);
        return j(objArr2.length, objArr2);
    }

    public static rt5 o(Long l, Long l2, Long l3, Long l4, Long l5) {
        Object[] objArr = {l, l2, l3, l4, l5};
        pd1.s(5, objArr);
        return j(5, objArr);
    }

    public static rt5 p(Object obj) {
        Object[] objArr = {obj};
        pd1.s(1, objArr);
        return j(1, objArr);
    }

    public static rt5 q(oz4 oz4Var, AbstractCollection abstractCollection) {
        oz4Var.getClass();
        Object[] array = abstractCollection.toArray();
        pd1.s(array.length, array);
        Arrays.sort(array, oz4Var);
        return j(array.length, array);
    }

    @Override // defpackage.g23
    public final m23 a() {
        return this;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.g23
    public int b(int i, Object[] objArr) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // defpackage.g23, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = iterator();
                        Iterator it2 = list.iterator();
                        while (it.hasNext()) {
                            if (it2.hasNext() && be1.T(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i = 0; i < size; i++) {
                        if (be1.T(get(i), list.get(i))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~(get(i2).hashCode() + (i * 31)));
        }
        return i;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final j23 listIterator(int i) {
        pd1.u(i, size());
        return isEmpty() ? m : new j23(this, i);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public m23 subList(int i, int i2) {
        pd1.v(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? rt5.p : new k23(this, i, i3);
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }
}
