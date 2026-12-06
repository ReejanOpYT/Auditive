package defpackage;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class us7 {
    public static final xs7 b;
    public final xs7 a;

    static {
        ns7 ls7Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            ls7Var = new ms7();
        } else {
            ls7Var = i >= 30 ? new ls7() : new ks7();
        }
        b = ls7Var.b().a.a().a.b().a.c();
    }

    public us7(xs7 xs7Var) {
        this.a = xs7Var;
    }

    public xs7 a() {
        return this.a;
    }

    public xs7 b() {
        return this.a;
    }

    public xs7 c() {
        return this.a;
    }

    public void d(View view) {
    }

    public void e(xs7 xs7Var) {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof us7)) {
            return false;
        }
        us7 us7Var = (us7) obj;
        return p() == us7Var.p() && o() == us7Var.o() && Objects.equals(l(), us7Var.l()) && Objects.equals(j(), us7Var.j()) && Objects.equals(f(), us7Var.f());
    }

    public xg1 f() {
        return null;
    }

    public c73 g(int i) {
        return c73.e;
    }

    public c73 h(int i) {
        if ((i & 8) == 0) {
            return c73.e;
        }
        ed0.j("Unable to query the maximum insets for IME");
        return null;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(p()), Boolean.valueOf(o()), l(), j(), f());
    }

    public c73 i() {
        return l();
    }

    public c73 j() {
        return c73.e;
    }

    public c73 k() {
        return l();
    }

    public c73 l() {
        return c73.e;
    }

    public c73 m() {
        return l();
    }

    public xs7 n(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean o() {
        return false;
    }

    public boolean p() {
        return false;
    }

    public boolean q(int i) {
        return true;
    }

    public void r(c73[] c73VarArr) {
    }

    public void s(c73 c73Var) {
    }

    public void t(xs7 xs7Var) {
    }

    public void u(int i) {
    }
}
