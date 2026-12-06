package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rj5 {
    public final List a;
    public final List[] b;
    public int c;
    public int d;
    public boolean e;
    public final /* synthetic */ sj5 f;

    public rj5(sj5 sj5Var, List list) {
        this.f = sj5Var;
        this.a = list;
        this.b = new List[list.size()];
        if (list.isEmpty()) {
            f43.a("NestedPrefetchController shouldn't be created with no states");
        }
    }
}
