package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class eh2 implements qt0 {
    public final nt0 i;

    public eh2(nt0 nt0Var) {
        this.i = nt0Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof eh2) {
            return this.i.equals(((eh2) obj).i);
        }
        return false;
    }

    public final int hashCode() {
        return this.i.hashCode() * 31;
    }
}
