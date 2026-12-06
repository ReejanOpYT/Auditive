package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ik2 implements Comparable {
    public final int i;
    public final cu7 m;

    public ik2(int i, cu7 cu7Var, boolean z, boolean z2) {
        this.i = i;
        this.m = cu7Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.i - ((ik2) obj).i;
    }
}
