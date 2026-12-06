package defpackage;

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kv5 {
    public final pc2 i;
    public final m23 m;
    public final long n;
    public final List o;
    public final wo5 p;

    public kv5(pc2 pc2Var, List list, q76 q76Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        l5.f(!list.isEmpty());
        this.i = pc2Var;
        this.m = m23.k(list);
        this.o = Collections.unmodifiableList(arrayList);
        this.p = q76Var.a(this);
        long j = q76Var.c;
        long j2 = q76Var.b;
        int i = nl7.a;
        this.n = nl7.R(j, 1000000L, j2, RoundingMode.FLOOR);
    }

    public String a() {
        return null;
    }

    public abstract k31 d();

    public wo5 f() {
        return null;
    }
}
