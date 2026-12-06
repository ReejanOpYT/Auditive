package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class uc7 {
    public static String a(String str, String str2) {
        str.getClass();
        str2.getClass();
        String string = wv6.I0(str2).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string.toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = wv6.I0(str).toString().toLowerCase(locale);
        lowerCase2.getClass();
        return g21.o(lowerCase, "_", lowerCase2);
    }
}
