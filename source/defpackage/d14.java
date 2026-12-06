package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class d14 extends i1 {
    public final /* synthetic */ byte i = 0;
    public final Object m;

    public d14(List list) {
        list.getClass();
        this.m = list;
    }

    @Override // defpackage.c0
    public final int a() {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                return ((f14) obj).a.groupCount() + 1;
            default:
                return ((List) obj).size();
        }
    }

    @Override // defpackage.c0, java.util.Collection
    public /* bridge */ boolean contains(Object obj) {
        switch (this.i) {
            case 0:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                String strGroup = ((f14) obj).a.group(i);
                return strGroup == null ? VideoStream.RESOLUTION_UNKNOWN : strGroup;
            default:
                return ((List) obj).get(on0.F0(i, this));
        }
    }

    @Override // defpackage.i1, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.i) {
            case 0:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // defpackage.i1, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.i) {
            case 1:
                return new tx5(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // defpackage.i1, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.i) {
            case 0:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // defpackage.i1, java.util.List
    public ListIterator listIterator() {
        switch (this.i) {
            case 1:
                return new tx5(this, 0);
            default:
                return super.listIterator();
        }
    }

    public d14(f14 f14Var) {
        this.m = f14Var;
    }

    @Override // defpackage.i1, java.util.List
    public ListIterator listIterator(int i) {
        switch (this.i) {
            case 1:
                return new tx5(this, i);
            default:
                return super.listIterator(i);
        }
    }
}
