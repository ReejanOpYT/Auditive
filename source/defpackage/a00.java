package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class a00 extends h01 {
    public final Context a;
    public final om0 b;
    public final om0 c;
    public final String d;

    public a00(Context context, om0 om0Var, om0 om0Var2, String str) {
        if (context == null) {
            cr4.o("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (om0Var == null) {
            cr4.o("Null wallClock");
            throw null;
        }
        this.b = om0Var;
        if (om0Var2 == null) {
            cr4.o("Null monotonicClock");
            throw null;
        }
        this.c = om0Var2;
        if (str != null) {
            this.d = str;
        } else {
            cr4.o("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h01) {
            a00 a00Var = (a00) ((h01) obj);
            if (this.a.equals(a00Var.a) && this.b.equals(a00Var.b) && this.c.equals(a00Var.c) && this.d.equals(a00Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return oj5.o(sb, this.d, "}");
    }
}
