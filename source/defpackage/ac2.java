package defpackage;

import java.util.List;
import org.mozilla.javascript.Context;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ac2 implements Comparable {
    public static final ac2 m;
    public static final ac2 n;
    public static final ac2 o;
    public static final ac2 p;
    public static final ac2 q;
    public static final ac2 r;
    public static final ac2 s;
    public static final ac2 t;
    public static final ac2 u;
    public static final List v;
    public final int i;

    static {
        ac2 ac2Var = new ac2(100);
        ac2 ac2Var2 = new ac2(Context.VERSION_ES6);
        ac2 ac2Var3 = new ac2(300);
        ac2 ac2Var4 = new ac2(400);
        m = ac2Var4;
        ac2 ac2Var5 = new ac2(500);
        n = ac2Var5;
        ac2 ac2Var6 = new ac2(600);
        o = ac2Var6;
        ac2 ac2Var7 = new ac2(700);
        ac2 ac2Var8 = new ac2(800);
        ac2 ac2Var9 = new ac2(900);
        p = ac2Var4;
        q = ac2Var5;
        r = ac2Var6;
        s = ac2Var7;
        t = ac2Var8;
        u = ac2Var9;
        v = o90.E(ac2Var, ac2Var2, ac2Var3, ac2Var4, ac2Var5, ac2Var6, ac2Var7, ac2Var8, ac2Var9);
    }

    public ac2(int i) {
        this.i = i;
        boolean z = false;
        if (1 <= i && i < 1001) {
            z = true;
        }
        if (z) {
            return;
        }
        d43.a("Font weight can be in range [1, 1000]. Current value: " + i);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ac2 ac2Var) {
        return ua3.x(this.i, ac2Var.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ac2) {
            return this.i == ((ac2) obj).i;
        }
        return false;
    }

    public final int hashCode() {
        return this.i;
    }

    public final String toString() {
        return gn4.m(this.i, "FontWeight(weight=", ")");
    }
}
