package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q6 {
    public byte a;
    public int b;
    public int c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || q6.class != obj.getClass()) {
                return false;
            }
            q6 q6Var = (q6) obj;
            byte b = this.a;
            if (b != q6Var.a) {
                return false;
            }
            if (b != 8 || Math.abs(this.c - this.b) != 1 || this.c != q6Var.b || this.b != q6Var.c) {
                return this.c == q6Var.c && this.b == q6Var.b;
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        byte b = this.a;
        if (b == 1) {
            str = "add";
        } else if (b == 2) {
            str = "rm";
        } else if (b != 4) {
            str = b != 8 ? "??" : "mv";
        } else {
            str = "up";
        }
        sb.append(str);
        sb.append(",s:");
        sb.append(this.b);
        sb.append("c:");
        return gn4.n(this.c, ",p:null]", sb);
    }
}
