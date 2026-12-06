package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wf3 {
    public final Float a;
    public mr1 b;

    public wf3(Float f, mr1 mr1Var) {
        this.a = f;
        this.b = mr1Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wf3)) {
            return false;
        }
        wf3 wf3Var = (wf3) obj;
        return wf3Var.a.equals(this.a) && ua3.m(wf3Var.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + g21.c(0, this.a.hashCode() * 31, 31);
    }
}
