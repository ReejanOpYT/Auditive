package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class c11 implements df7 {
    public final int b;

    public c11(int i) {
        this.b = i;
        if (i > 0) {
            return;
        }
        ed0.j("durationMillis must be > 0.");
        throw null;
    }

    @Override // defpackage.df7
    public final hf7 a(nv nvVar, u13 u13Var) {
        if (u13Var instanceof jx6) {
            return ((jx6) u13Var).c == t31.i ? new zt4(nvVar, u13Var) : new d11(nvVar, u13Var, this.b);
        }
        return new zt4(nvVar, u13Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c11) {
            return this.b == ((c11) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.b * 31);
    }
}
