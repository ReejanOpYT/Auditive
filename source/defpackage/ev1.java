package defpackage;

import java.util.LinkedHashMap;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ev1 {
    public static final ev1 b = new ev1(new if7((o02) null, (qn6) null, (th0) null, (n26) null, (LinkedHashMap) null, Token.SWITCH));
    public final if7 a;

    public ev1(if7 if7Var) {
        this.a = if7Var;
    }

    public final ev1 a(ev1 ev1Var) {
        if7 if7Var = ev1Var.a;
        o02 o02Var = if7Var.a;
        if7 if7Var2 = this.a;
        if (o02Var == null) {
            o02Var = if7Var2.a;
        }
        qn6 qn6Var = if7Var.b;
        if (qn6Var == null) {
            qn6Var = if7Var2.b;
        }
        th0 th0Var = if7Var.c;
        if (th0Var == null) {
            th0Var = if7Var2.c;
        }
        n26 n26Var = if7Var.d;
        if (n26Var == null) {
            n26Var = if7Var2.d;
        }
        return new ev1(new if7(o02Var, qn6Var, th0Var, n26Var, r04.P(if7Var2.f, if7Var.f), 32));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ev1) && ((ev1) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "EnterTransition.None";
        }
        if7 if7Var = this.a;
        o02 o02Var = if7Var.a;
        String string = o02Var != null ? o02Var.toString() : null;
        qn6 qn6Var = if7Var.b;
        String string2 = qn6Var != null ? qn6Var.toString() : null;
        th0 th0Var = if7Var.c;
        String string3 = th0Var != null ? th0Var.toString() : null;
        n26 n26Var = if7Var.d;
        return g21.q(g21.u("EnterTransition: Fade - ", string, ", Slide - ", string2, ", Shrink - "), string3, ", Scale - ", n26Var != null ? n26Var.toString() : null, ", Veil - null");
    }
}
