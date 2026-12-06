package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bk6 {
    public final float a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final int e;
    public final StaticLayout f;
    public final StaticLayout g;

    public bk6(float f, ArrayList arrayList, int i, int i2, int i3, StaticLayout staticLayout, StaticLayout staticLayout2) {
        this.a = f;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = staticLayout;
        this.g = staticLayout2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bk6)) {
            return false;
        }
        bk6 bk6Var = (bk6) obj;
        return Float.compare(this.a, bk6Var.a) == 0 && this.b.equals(bk6Var.b) && this.c == bk6Var.c && this.d == bk6Var.d && this.e == bk6Var.e && this.f.equals(bk6Var.f) && this.g.equals(bk6Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + ((this.f.hashCode() + g21.c(this.e, g21.c(this.d, g21.c(this.c, (this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31, 31), 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LayoutPlan(fontSize=");
        sb.append(this.a);
        sb.append(", lyricLayouts=");
        sb.append(this.b);
        sb.append(", lyricsBlockHeight=");
        gn4.A(sb, this.c, ", requiredHeight=", this.d, ", headerHeight=");
        sb.append(this.e);
        sb.append(", titleLayout=");
        sb.append(this.f);
        sb.append(", artistLayout=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
