package defpackage;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zx6 implements uz5 {
    public final ke2 i;

    public zx6(ke2 ke2Var) {
        ke2Var.getClass();
        this.i = ke2Var;
    }

    @Override // defpackage.uz5
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final jy6 b0(String str) {
        str.getClass();
        ke2 ke2Var = this.i;
        ke2Var.getClass();
        String string = wv6.I0(str).toString();
        if (string.length() >= 3) {
            String upperCase = string.substring(0, 3).toUpperCase(Locale.ROOT);
            upperCase.getClass();
            int iHashCode = upperCase.hashCode();
            if (iHashCode == 79487 ? upperCase.equals("PRA") : !(iHashCode == 81978 ? !upperCase.equals("SEL") : !(iHashCode == 85954 && upperCase.equals("WIT")))) {
                hy6 hy6Var = new hy6(ke2Var, str);
                hy6Var.o = new int[0];
                hy6Var.p = new long[0];
                hy6Var.q = new double[0];
                hy6Var.r = new String[0];
                hy6Var.s = new byte[0][];
                return hy6Var;
            }
        }
        return new iy6(ke2Var, str);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.i.close();
    }
}
