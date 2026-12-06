package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class y64 {
    public final Bundle a;
    public w74 b;

    public y64(w74 w74Var, boolean z) {
        if (w74Var == null) {
            ed0.j("selector must not be null");
            throw null;
        }
        Bundle bundle = new Bundle();
        this.a = bundle;
        this.b = w74Var;
        bundle.putBundle("selector", w74Var.a);
        bundle.putBoolean("activeScan", z);
    }

    public final void a() {
        if (this.b == null) {
            w74 w74VarB = w74.b(this.a.getBundle("selector"));
            this.b = w74VarB;
            if (w74VarB == null) {
                this.b = w74.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y64) {
            y64 y64Var = (y64) obj;
            a();
            w74 w74Var = this.b;
            y64Var.a();
            if (w74Var.equals(y64Var.b) && b() == y64Var.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        a();
        return (b() ? 1 : 0) ^ this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscoveryRequest{ selector=");
        a();
        sb.append(this.b);
        sb.append(", activeScan=");
        sb.append(b());
        sb.append(", isValid=");
        a();
        w74 w74Var = this.b;
        w74Var.a();
        return oj5.m(" }", !w74Var.b.contains(null), sb);
    }
}
