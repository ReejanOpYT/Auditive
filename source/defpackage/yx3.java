package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yx3 {
    public final ArrayList a;
    public final String b;
    public final int c;

    public yx3(ArrayList arrayList, String str, int i) {
        this.a = arrayList;
        this.b = str;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yx3)) {
            return false;
        }
        yx3 yx3Var = (yx3) obj;
        return this.a.equals(yx3Var.a) && this.b.equals(yx3Var.b) && this.c == yx3Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + gn4.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BatchAnswer(translations=");
        sb.append(this.a);
        sb.append(", sourceLanguage=");
        sb.append(this.b);
        sb.append(", sourceWeight=");
        return gn4.n(this.c, ")", sb);
    }
}
