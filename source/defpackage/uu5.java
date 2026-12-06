package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class uu5 {
    public int a;
    public final ArrayList b;
    public qy2 c;

    public uu5() {
        this.a = (2 & 1) != 0 ? ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE : 50;
        this.b = new ArrayList();
        this.c = qy2.I;
    }

    public final uu5 a() {
        uu5 uu5Var = new uu5();
        uu5Var.c = this.c;
        ArrayList arrayList = this.b;
        ArrayList arrayList2 = new ArrayList(pn0.S(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((uu5) it.next()).a());
        }
        uu5Var.b.addAll(arrayList2);
        return uu5Var;
    }

    public final String toString() {
        return "RemoteViewsRoot(modifier=" + this.c + ", children=[\n" + xv6.s(on0.s0(this.b, ",\n", null, null, null, 62), "  ") + "\n])";
    }
}
