package defpackage;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class os3 {
    public static final os3 b = new os3(new ps3(new LocaleList(new Locale[0])));
    public final ps3 a;

    public os3(ps3 ps3Var) {
        this.a = ps3Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof os3) {
            return this.a.equals(((os3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return this.a.a.toString();
    }
}
