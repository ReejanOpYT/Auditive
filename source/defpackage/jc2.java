package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jc2 implements Comparable {
    public final int i;
    public final int m;
    public final String n;
    public final String o;

    public jc2(String str, int i, String str2, int i2) {
        str.getClass();
        str2.getClass();
        this.i = i;
        this.m = i2;
        this.n = str;
        this.o = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        jc2 jc2Var = (jc2) obj;
        jc2Var.getClass();
        int i = this.i - jc2Var.i;
        return i == 0 ? this.m - jc2Var.m : i;
    }
}
