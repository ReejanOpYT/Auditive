package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ds3 {
    public final tt2 a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;

    public ds3(tt2 tt2Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = tt2Var;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = arrayList3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ds3)) {
            return false;
        }
        ds3 ds3Var = (ds3) obj;
        return this.a.equals(ds3Var.a) && this.b.equals(ds3Var.b) && this.c.equals(ds3Var.c) && this.d.equals(ds3Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "LocalStats(stats=" + this.a + ", topTracks=" + this.b + ", topArtists=" + this.c + ", topAlbums=" + this.d + ")";
    }
}
