package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class i62 implements fa6 {
    public final fa6 a;
    public final boolean b;
    public final sf2 c;

    public i62(fa6 fa6Var, boolean z, sf2 sf2Var) {
        fa6Var.getClass();
        sf2Var.getClass();
        this.a = fa6Var;
        this.b = z;
        this.c = sf2Var;
    }

    @Override // defpackage.fa6
    public final Iterator iterator() {
        return new h62(this);
    }
}
