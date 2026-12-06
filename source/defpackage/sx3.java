package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sx3 {
    public final rd7 a;
    public final ArrayList b;
    public final int c;

    public sx3(rd7 rd7Var, ArrayList arrayList, int i) {
        rd7Var.getClass();
        this.a = rd7Var;
        this.b = arrayList;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sx3)) {
            return false;
        }
        sx3 sx3Var = (sx3) obj;
        return ua3.m(this.a, sx3Var.a) && this.b.equals(sx3Var.b) && this.c == sx3Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LyricsSnapshot(trackInfo=");
        sb.append(this.a);
        sb.append(", lines=");
        sb.append(this.b);
        sb.append(", initialActiveLineIndex=");
        return gn4.n(this.c, ")", sb);
    }
}
