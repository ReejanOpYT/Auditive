package defpackage;

import java.util.LinkedHashMap;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vx1 {
    public static final vx1 b;
    public static final vx1 c;
    public final if7 a;

    static {
        LinkedHashMap linkedHashMap = null;
        o02 o02Var = null;
        qn6 qn6Var = null;
        th0 th0Var = null;
        n26 n26Var = null;
        b = new vx1(new if7(o02Var, qn6Var, th0Var, n26Var, linkedHashMap, Token.SWITCH));
        c = new vx1(new if7(o02Var, qn6Var, th0Var, n26Var, linkedHashMap, 95));
    }

    public vx1(if7 if7Var) {
        this.a = if7Var;
    }

    public final vx1 a(vx1 vx1Var) {
        if7 if7Var = vx1Var.a;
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
        return new vx1(new if7(o02Var, qn6Var, th0Var, n26Var, if7Var.e || if7Var2.e, r04.P(if7Var2.f, if7Var.f)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof vx1) && ((vx1) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "ExitTransition.None";
        }
        if (equals(c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        if7 if7Var = this.a;
        o02 o02Var = if7Var.a;
        String string = o02Var != null ? o02Var.toString() : null;
        qn6 qn6Var = if7Var.b;
        String string2 = qn6Var != null ? qn6Var.toString() : null;
        th0 th0Var = if7Var.c;
        String string3 = th0Var != null ? th0Var.toString() : null;
        n26 n26Var = if7Var.d;
        String string4 = n26Var != null ? n26Var.toString() : null;
        boolean z = if7Var.e;
        StringBuilder sbU = g21.u("ExitTransition:  Fade - ", string, ",  Slide - ", string2, ",  Shrink - ");
        g21.x(sbU, string3, ",  Scale - ", string4, ",  Veil - null,  KeepUntilTransitionsFinished - ");
        sbU.append(z);
        return sbU.toString();
    }
}
