package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class h00 extends zr4 {
    public final yr4 a;
    public final xr4 b;

    public h00(yr4 yr4Var, xr4 xr4Var) {
        this.a = yr4Var;
        this.b = xr4Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zr4) {
            zr4 zr4Var = (zr4) obj;
            yr4 yr4Var = this.a;
            if (yr4Var != null ? yr4Var.equals(((h00) zr4Var).a) : ((h00) zr4Var).a == null) {
                xr4 xr4Var = this.b;
                if (xr4Var != null ? xr4Var.equals(((h00) zr4Var).b) : ((h00) zr4Var).b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        yr4 yr4Var = this.a;
        int iHashCode = ((yr4Var == null ? 0 : yr4Var.hashCode()) ^ 1000003) * 1000003;
        xr4 xr4Var = this.b;
        return iHashCode ^ (xr4Var != null ? xr4Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
