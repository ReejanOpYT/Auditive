package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q08 implements u08 {
    public final long a;
    public final int b;
    public final int c;
    public final int d;

    public q08(long j, int i, int i2, int i3) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q08)) {
            return false;
        }
        q08 q08Var = (q08) obj;
        return this.a == q08Var.a && this.b == q08Var.b && this.c == q08Var.c && this.d == q08Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + g21.c(this.c, g21.c(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "Completed(atMillis=" + this.a + ", syncedPlaylists=" + this.b + ", failedPlaylists=" + this.c + ", unmatchedTracks=" + this.d + ")";
    }
}
