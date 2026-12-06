package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ul3 extends j2 implements wl3, RandomAccess {
    public final ArrayList m;

    static {
        new ul3(10).i = false;
    }

    public ul3(int i) {
        this(new ArrayList(i));
    }

    @Override // defpackage.wl3
    public final Object A(int i) {
        return this.m.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        a();
        this.m.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.j2, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        a();
        if (collection instanceof wl3) {
            collection = ((wl3) collection).e();
        }
        boolean zAddAll = this.m.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // defpackage.h93
    public final h93 c(int i) {
        ArrayList arrayList = this.m;
        if (i < arrayList.size()) {
            cr4.m();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new ul3(arrayList2);
    }

    @Override // defpackage.j2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        a();
        this.m.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.wl3
    public final List e() {
        return Collections.unmodifiableList(this.m);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.m;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof wb0)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, j93.a);
            if (kl7.a.m(0, bArr, bArr.length) == 0) {
                arrayList.set(i, str);
            }
            return str;
        }
        wb0 wb0Var = (wb0) obj;
        String str2 = wb0Var.size() == 0 ? VideoStream.RESOLUTION_UNKNOWN : new String(wb0Var.m, wb0Var.g(), wb0Var.size(), j93.a);
        int iG = wb0Var.g();
        if (kl7.a.m(iG, wb0Var.m, wb0Var.size() + iG) == 0) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // defpackage.wl3
    public final void h(wb0 wb0Var) {
        a();
        this.m.add(wb0Var);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.j2, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        a();
        Object objRemove = this.m.remove(i);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof wb0)) {
            return new String((byte[]) objRemove, j93.a);
        }
        wb0 wb0Var = (wb0) objRemove;
        return wb0Var.size() == 0 ? VideoStream.RESOLUTION_UNKNOWN : new String(wb0Var.m, wb0Var.g(), wb0Var.size(), j93.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        a();
        Object obj2 = this.m.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof wb0)) {
            return new String((byte[]) obj2, j93.a);
        }
        wb0 wb0Var = (wb0) obj2;
        return wb0Var.size() == 0 ? VideoStream.RESOLUTION_UNKNOWN : new String(wb0Var.m, wb0Var.g(), wb0Var.size(), j93.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.m.size();
    }

    @Override // defpackage.wl3
    public final wl3 x() {
        return this.i ? new oj7(this) : this;
    }

    public ul3(ArrayList arrayList) {
        this.m = arrayList;
    }

    @Override // defpackage.j2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.m.size(), collection);
    }
}
