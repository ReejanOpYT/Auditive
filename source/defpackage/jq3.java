package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jq3 {
    public final Object a;
    public jk0 b = new jk0();
    public boolean c;
    public boolean d;

    public jq3(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jq3.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((jq3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
