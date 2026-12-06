package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p23 extends g23 implements Set {
    public static final /* synthetic */ int n = 0;
    public transient m23 m;

    public static int j(int i) {
        int iMax = Math.max(i, 2);
        if (iMax < 751619276) {
            int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
            while (((double) iHighestOneBit) * 0.7d < iMax) {
                iHighestOneBit <<= 1;
            }
            return iHighestOneBit;
        }
        if (iMax < 1073741824) {
            return 1073741824;
        }
        ed0.j("collection too large");
        return 0;
    }

    public static p23 k(int i, Object... objArr) {
        if (i == 0) {
            return xt5.u;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new an6(obj);
        }
        int iJ = j(i);
        Object[] objArr2 = new Object[iJ];
        int i2 = iJ - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                StringBuilder sb = new StringBuilder(20);
                sb.append("at index ");
                sb.append(i5);
                throw new NullPointerException(sb.toString());
            }
            int iHashCode = obj2.hashCode();
            int iG0 = pd1.g0(iHashCode);
            while (true) {
                int i6 = iG0 & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iG0++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new an6(obj4);
        }
        if (j(i4) < iJ / 2) {
            return k(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new xt5(i3, i2, i4, objArr, objArr2);
    }

    public static p23 l(Collection collection) {
        if ((collection instanceof p23) && !(collection instanceof SortedSet)) {
            p23 p23Var = (p23) collection;
            if (!p23Var.i()) {
                return p23Var;
            }
        }
        Object[] array = collection.toArray();
        return k(array.length, array);
    }

    @Override // defpackage.g23
    public m23 a() {
        m23 m23Var = this.m;
        if (m23Var != null) {
            return m23Var;
        }
        m23 m23VarM = m();
        this.m = m23VarM;
        return m23VarM;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof p23) && (this instanceof xt5) && (((p23) obj) instanceof xt5) && hashCode() != obj.hashCode()) {
            return false;
        }
        return vf1.t(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return vf1.C(this);
    }

    public m23 m() {
        Object[] array = toArray(g23.i);
        j23 j23Var = m23.m;
        return m23.j(array.length, array);
    }

    /* JADX INFO: renamed from: o */
    public mj7 iterator() {
        return a().listIterator(0);
    }
}
