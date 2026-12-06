package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rx2 {
    public static final rx2 b;
    public static final rx2 c;
    public static final rx2 d;
    public static final rx2 e;
    public static final rx2 f;
    public static final List g;
    public final String a;

    static {
        rx2 rx2Var = new rx2("GET");
        b = rx2Var;
        rx2 rx2Var2 = new rx2("POST");
        c = rx2Var2;
        rx2 rx2Var3 = new rx2("PUT");
        rx2 rx2Var4 = new rx2("PATCH");
        rx2 rx2Var5 = new rx2("DELETE");
        rx2 rx2Var6 = new rx2("HEAD");
        d = rx2Var6;
        rx2 rx2Var7 = new rx2("OPTIONS");
        e = rx2Var7;
        f = new rx2("TRACE");
        g = o90.E(rx2Var, rx2Var2, rx2Var3, rx2Var4, rx2Var5, rx2Var6, rx2Var7);
    }

    public rx2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rx2) && this.a.equals(((rx2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
