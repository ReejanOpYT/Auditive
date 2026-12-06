package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class u27 {
    public final Set a;
    public final Set b;
    public final Set c;
    public final Set d;
    public final Set e;
    public final List f;
    public final List g;
    public final List h;
    public final long i;
    public final LinkedHashMap j;
    public final List k;
    public final List l;
    public final List m;
    public final boolean n;

    public u27(Set set, Set set2, Set set3, Set set4, Set set5, List list, List list2, List list3, long j, LinkedHashMap linkedHashMap, List list4, List list5, List list6, boolean z) {
        set.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        list6.getClass();
        this.a = set;
        this.b = set2;
        this.c = set3;
        this.d = set4;
        this.e = set5;
        this.f = list;
        this.g = list2;
        this.h = list3;
        this.i = j;
        this.j = linkedHashMap;
        this.k = list4;
        this.l = list5;
        this.m = list6;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u27)) {
            return false;
        }
        u27 u27Var = (u27) obj;
        return ua3.m(this.a, u27Var.a) && this.b.equals(u27Var.b) && this.c.equals(u27Var.c) && this.d.equals(u27Var.d) && this.e.equals(u27Var.e) && ua3.m(this.f, u27Var.f) && ua3.m(this.g, u27Var.g) && ua3.m(this.h, u27Var.h) && this.i == u27Var.i && this.j.equals(u27Var.j) && ua3.m(this.k, u27Var.k) && ua3.m(this.l, u27Var.l) && ua3.m(this.m, u27Var.m) && this.n == u27Var.n;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.n) + gn4.f(gn4.f(gn4.f((this.j.hashCode() + gn4.c(gn4.f(gn4.f(gn4.f((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31, this.f, 31), this.g, 31), this.h, 31), 31, this.i)) * 31, this.k, 31), this.l, 31), this.m, 31);
    }

    public final String toString() {
        return "TasteProfile(topArtistNames=" + this.a + ", recentArtists=" + this.b + ", topTags=" + this.c + ", topTrackKeys=" + this.d + ", recentTrackKeys=" + this.e + ", topTracksRaw=" + this.f + ", recentTracksRaw=" + this.g + ", topArtistsRaw=" + this.h + ", builtAtMillis=" + this.i + ", artistAffinity=" + this.j + ", ytMusicRecentRaw=" + this.k + ", ytMusicLikedRaw=" + this.l + ", ytMusicFeedRaw=" + this.m + ", hasPersonalSignals=" + this.n + ")";
    }
}
