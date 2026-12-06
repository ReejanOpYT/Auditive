package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class av3 {
    public static bv3 a(String str) {
        Object lowerCase;
        String string;
        jv1 jv1Var = bv3.o;
        jv1Var.getClass();
        f1 f1Var = new f1(jv1Var, (byte) 0);
        while (true) {
            lowerCase = null;
            if (!f1Var.hasNext()) {
                break;
            }
            Object next = f1Var.next();
            String str2 = ((bv3) next).i;
            if (str != null && (string = wv6.I0(str).toString()) != null) {
                lowerCase = string.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            }
            if (str2.equals(lowerCase)) {
                lowerCase = next;
                break;
            }
        }
        bv3 bv3Var = (bv3) lowerCase;
        return bv3Var == null ? bv3.OFF : bv3Var;
    }
}
