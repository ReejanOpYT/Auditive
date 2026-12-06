package defpackage;

import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface up1 {
    static void b(up1 up1Var, up1 up1Var2) {
        if (up1Var == up1Var2) {
            return;
        }
        if (up1Var2 != null) {
            up1Var2.f(null);
        }
        if (up1Var != null) {
            up1Var.d(null);
        }
    }

    UUID a();

    boolean c();

    void d(xp1 xp1Var);

    Map e();

    void f(xp1 xp1Var);

    int g();

    byte[] h();

    boolean i(String str);

    tp1 j();

    fe2 k();
}
