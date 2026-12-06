package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l40 {
    public static Long a(String str) {
        long jDoubleValue;
        String string = wv6.I0(str).toString();
        if (string.length() == 0) {
            return null;
        }
        try {
            if (wv6.Q(string, ':')) {
                List listT0 = wv6.t0(string, new char[]{':'}, 6);
                int size = listT0.size();
                jDoubleValue = 0;
                for (int i = 0; i < size; i++) {
                    Double dW = cw6.w((String) listT0.get(i));
                    if (dW == null) {
                        return null;
                    }
                    double dDoubleValue = dW.doubleValue();
                    double d = 1.0d;
                    for (int i2 = 0; i2 < (listT0.size() - 1) - i; i2++) {
                        d *= 60.0d;
                    }
                    jDoubleValue += (long) (dDoubleValue * d * 1000.0d);
                }
            } else {
                Double dW2 = cw6.w(string);
                if (dW2 == null) {
                    return null;
                }
                jDoubleValue = (long) (dW2.doubleValue() * 1000.0d);
            }
            return Long.valueOf(jDoubleValue);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String b(String str) {
        str.getClass();
        return dw6.H(dw6.H(dw6.H(dw6.H(dw6.H(dw6.H(str, "&amp;", "&"), "&lt;", "<"), "&gt;", ">"), "&quot;", "\""), "&apos;", "'"), "&#39;", "'");
    }
}
