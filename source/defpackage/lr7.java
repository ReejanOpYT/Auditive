package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lr7 implements Comparable {
    public final int i;
    public final hr7 m;

    public lr7(int i, hr7 hr7Var) {
        this.i = i;
        this.m = hr7Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.i, ((lr7) obj).i);
    }
}
