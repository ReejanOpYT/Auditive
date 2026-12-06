package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class uu3 {
    public final List a;
    public final String b;
    public final TreeSet c;
    public final LinkedHashSet d;

    public uu3(List list, String str, TreeSet treeSet, LinkedHashSet linkedHashSet) {
        this.a = list;
        this.b = str;
        this.c = treeSet;
        this.d = linkedHashSet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uu3)) {
            return false;
        }
        uu3 uu3Var = (uu3) obj;
        return this.a.equals(uu3Var.a) && this.b.equals(uu3Var.b) && this.c.equals(uu3Var.c) && this.d.equals(uu3Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + gn4.d(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "TitleParts(words=" + this.a + ", core=" + this.b + ", versions=" + this.c + ", context=" + this.d + ")";
    }
}
