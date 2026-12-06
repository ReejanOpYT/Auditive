package androidx.compose.runtime.snapshots;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.aa2;
import defpackage.bq6;
import defpackage.f2;
import defpackage.g2;
import defpackage.j90;
import defpackage.k65;
import defpackage.ku6;
import defpackage.lq6;
import defpackage.mu6;
import defpackage.mw6;
import defpackage.ou6;
import defpackage.qo6;
import defpackage.ua3;
import defpackage.ue3;
import defpackage.ui5;
import defpackage.vq2;
import defpackage.wp6;
import defpackage.zm2;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class SnapshotStateList implements Parcelable, mu6, List, RandomAccess, ue3 {
    public static final Parcelable.Creator<SnapshotStateList> CREATOR = new lq6((byte) 0);
    public ku6 i;

    public SnapshotStateList(g2 g2Var) {
        wp6 wp6VarH = bq6.h();
        ku6 ku6Var = new ku6(wp6VarH.g(), g2Var);
        if (!(wp6VarH instanceof zm2)) {
            ku6Var.b = new ku6(1L, g2Var);
        }
        this.i = ku6Var;
    }

    @Override // defpackage.mu6
    public final ou6 a() {
        return this.i;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        g2 g2Var;
        wp6 wp6VarH;
        boolean zE;
        do {
            synchronized (j90.g0) {
                ku6 ku6Var = this.i;
                ku6Var.getClass();
                ku6 ku6Var2 = (ku6) bq6.f(ku6Var);
                i = ku6Var2.d;
                g2Var = ku6Var2.c;
            }
            g2Var.getClass();
            g2 g2VarD = g2Var.d(obj);
            if (g2VarD.equals(g2Var)) {
                return false;
            }
            ku6 ku6Var3 = this.i;
            ku6Var3.getClass();
            synchronized (bq6.c) {
                wp6VarH = bq6.h();
                zE = j90.e((ku6) bq6.w(ku6Var3, this, wp6VarH), i, g2VarD, true);
            }
            bq6.l(wp6VarH, this);
        } while (!zE);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        g2 g2Var;
        wp6 wp6VarH;
        boolean zE;
        do {
            synchronized (j90.g0) {
                ku6 ku6Var = this.i;
                ku6Var.getClass();
                ku6 ku6Var2 = (ku6) bq6.f(ku6Var);
                i = ku6Var2.d;
                g2Var = ku6Var2.c;
            }
            g2Var.getClass();
            g2 g2VarF = g2Var.f(collection);
            if (ua3.m(g2VarF, g2Var)) {
                return false;
            }
            ku6 ku6Var3 = this.i;
            ku6Var3.getClass();
            synchronized (bq6.c) {
                wp6VarH = bq6.h();
                zE = j90.e((ku6) bq6.w(ku6Var3, this, wp6VarH), i, g2VarF, true);
            }
            bq6.l(wp6VarH, this);
        } while (!zE);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        wp6 wp6VarH;
        ku6 ku6Var = this.i;
        ku6Var.getClass();
        synchronized (bq6.c) {
            wp6VarH = bq6.h();
            ku6 ku6Var2 = (ku6) bq6.w(ku6Var, this, wp6VarH);
            synchronized (j90.g0) {
                ku6Var2.c = qo6.m;
                ku6Var2.d++;
                ku6Var2.e++;
            }
        }
        bq6.l(wp6VarH, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return j90.A(this).c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return j90.A(this).c.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.mu6
    public final void f(ou6 ou6Var) {
        ou6Var.b = this.i;
        this.i = (ku6) ou6Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return j90.A(this).c.get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return j90.A(this).c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return j90.A(this).c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    public final void j(int i, int i2) {
        int i3;
        g2 g2Var;
        wp6 wp6VarH;
        boolean zE;
        do {
            synchronized (j90.g0) {
                ku6 ku6Var = this.i;
                ku6Var.getClass();
                ku6 ku6Var2 = (ku6) bq6.f(ku6Var);
                i3 = ku6Var2.d;
                g2Var = ku6Var2.c;
            }
            g2Var.getClass();
            k65 k65VarG = g2Var.g();
            k65VarG.subList(i, i2).clear();
            g2 g2VarD = k65VarG.d();
            if (ua3.m(g2VarD, g2Var)) {
                return;
            }
            ku6 ku6Var3 = this.i;
            ku6Var3.getClass();
            synchronized (bq6.c) {
                wp6VarH = bq6.h();
                zE = j90.e((ku6) bq6.w(ku6Var3, this, wp6VarH), i3, g2VarD, true);
            }
            bq6.l(wp6VarH, this);
        } while (!zE);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return j90.A(this).c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new vq2(this, 0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        g2 g2Var;
        wp6 wp6VarH;
        boolean zE;
        do {
            synchronized (j90.g0) {
                ku6 ku6Var = this.i;
                ku6Var.getClass();
                ku6 ku6Var2 = (ku6) bq6.f(ku6Var);
                i = ku6Var2.d;
                g2Var = ku6Var2.c;
            }
            g2Var.getClass();
            int iIndexOf = g2Var.indexOf(obj);
            g2 g2VarJ = iIndexOf != -1 ? g2Var.j(iIndexOf) : g2Var;
            if (g2VarJ.equals(g2Var)) {
                return false;
            }
            ku6 ku6Var3 = this.i;
            ku6Var3.getClass();
            synchronized (bq6.c) {
                wp6VarH = bq6.h();
                zE = j90.e((ku6) bq6.w(ku6Var3, this, wp6VarH), i, g2VarJ, true);
            }
            bq6.l(wp6VarH, this);
        } while (!zE);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        g2 g2Var;
        wp6 wp6VarH;
        boolean zE;
        do {
            synchronized (j90.g0) {
                ku6 ku6Var = this.i;
                ku6Var.getClass();
                ku6 ku6Var2 = (ku6) bq6.f(ku6Var);
                i = ku6Var2.d;
                g2Var = ku6Var2.c;
            }
            g2Var.getClass();
            g2 g2VarI = g2Var.i(new f2(collection, (byte) 0));
            if (ua3.m(g2VarI, g2Var)) {
                return false;
            }
            ku6 ku6Var3 = this.i;
            ku6Var3.getClass();
            synchronized (bq6.c) {
                wp6VarH = bq6.h();
                zE = j90.e((ku6) bq6.w(ku6Var3, this, wp6VarH), i, g2VarI, true);
            }
            bq6.l(wp6VarH, this);
        } while (!zE);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return j90.I(this, new f2(collection, (byte) 2));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        g2 g2Var;
        wp6 wp6VarH;
        boolean zE;
        Object obj2 = get(i);
        do {
            synchronized (j90.g0) {
                ku6 ku6Var = this.i;
                ku6Var.getClass();
                ku6 ku6Var2 = (ku6) bq6.f(ku6Var);
                i2 = ku6Var2.d;
                g2Var = ku6Var2.c;
            }
            g2Var.getClass();
            g2 g2VarK = g2Var.k(i, obj);
            if (g2VarK.equals(g2Var)) {
                break;
            }
            ku6 ku6Var3 = this.i;
            ku6Var3.getClass();
            synchronized (bq6.c) {
                wp6VarH = bq6.h();
                zE = j90.e((ku6) bq6.w(ku6Var3, this, wp6VarH), i2, g2VarK, false);
            }
            bq6.l(wp6VarH, this);
        } while (!zE);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return j90.A(this).c.a();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= size())) {
            ui5.a("fromIndex or toIndex are out of bounds");
        }
        return new mw6(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return ua3.t0(this);
    }

    public final String toString() {
        ku6 ku6Var = this.i;
        ku6Var.getClass();
        return "SnapshotStateList(value=" + ((ku6) bq6.f(ku6Var)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        g2 g2Var = j90.A(this).c;
        int iA = g2Var.a();
        parcel.writeInt(iA);
        for (int i2 = 0; i2 < iA; i2++) {
            parcel.writeValue(g2Var.get(i2));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return ua3.u0(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new vq2(this, i);
    }

    public SnapshotStateList() {
        this(qo6.m);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        g2 g2Var;
        wp6 wp6VarH;
        boolean zE;
        do {
            synchronized (j90.g0) {
                ku6 ku6Var = this.i;
                ku6Var.getClass();
                ku6 ku6Var2 = (ku6) bq6.f(ku6Var);
                i2 = ku6Var2.d;
                g2Var = ku6Var2.c;
            }
            g2Var.getClass();
            g2 g2VarB = g2Var.b(i, obj);
            if (g2VarB.equals(g2Var)) {
                return;
            }
            ku6 ku6Var3 = this.i;
            ku6Var3.getClass();
            synchronized (bq6.c) {
                wp6VarH = bq6.h();
                zE = j90.e((ku6) bq6.w(ku6Var3, this, wp6VarH), i2, g2VarB, true);
            }
            bq6.l(wp6VarH, this);
        } while (!zE);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return j90.I(this, new aa2(i, collection));
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        g2 g2Var;
        wp6 wp6VarH;
        boolean zE;
        Object obj = get(i);
        do {
            synchronized (j90.g0) {
                ku6 ku6Var = this.i;
                ku6Var.getClass();
                ku6 ku6Var2 = (ku6) bq6.f(ku6Var);
                i2 = ku6Var2.d;
                g2Var = ku6Var2.c;
            }
            g2Var.getClass();
            g2 g2VarJ = g2Var.j(i);
            if (g2VarJ.equals(g2Var)) {
                break;
            }
            ku6 ku6Var3 = this.i;
            ku6Var3.getClass();
            synchronized (bq6.c) {
                wp6VarH = bq6.h();
                zE = j90.e((ku6) bq6.w(ku6Var3, this, wp6VarH), i2, g2VarJ, true);
            }
            bq6.l(wp6VarH, this);
        } while (!zE);
        return obj;
    }
}
