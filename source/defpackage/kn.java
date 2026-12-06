package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kn {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static os3 b(Configuration configuration) {
        String languageTags = configuration.getLocales().toLanguageTags();
        if (languageTags != null) {
            os3 os3Var = os3.b;
            if (!languageTags.isEmpty()) {
                String[] strArrSplit = languageTags.split(",", -1);
                int length = strArrSplit.length;
                Locale[] localeArr = new Locale[length];
                for (int i = 0; i < length; i++) {
                    String str = strArrSplit[i];
                    int i2 = ns3.a;
                    localeArr[i] = Locale.forLanguageTag(str);
                }
                return new os3(new ps3(new LocaleList(localeArr)));
            }
        }
        return os3.b;
    }

    public static void c(os3 os3Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(os3Var.a.a.toLanguageTags()));
    }

    public static void d(Configuration configuration, os3 os3Var) {
        configuration.setLocales(LocaleList.forLanguageTags(os3Var.a.a.toLanguageTags()));
    }
}
