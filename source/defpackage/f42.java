package defpackage;

import com.auditive.app.AiFilter;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class f42 {
    public final String a;
    public final String b;
    public final List c;

    public f42(String str, String str2, List list) {
        List listF = AiFilter.f(list);
        this.a = str;
        this.b = str2;
        this.c = listF;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f42)) {
            return false;
        }
        f42 f42Var = (f42) obj;
        return this.a.equals(f42Var.a) && this.b.equals(f42Var.b) && this.c.equals(f42Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + gn4.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbU = g21.u("FeedSectionData(title=", this.a, ", subtitle=", this.b, ", items=");
        sbU.append(this.c);
        sbU.append(")");
        return sbU.toString();
    }
}
