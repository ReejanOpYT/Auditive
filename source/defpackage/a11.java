package defpackage;

import com.metrolist.innertubex.sabr.SabrMediaStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class a11 {
    public final boolean a;
    public final boolean b;
    public final long c;
    public final long d;
    public final long e;
    public final float f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final long l;
    public final long m;

    public a11(boolean z, boolean z2, long j, long j2, long j3, float f, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, long j4, long j5) {
        this.a = z;
        this.b = z2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = f;
        this.g = z3;
        this.h = z4;
        this.i = z5;
        this.j = z6;
        this.k = z7;
        this.l = j4;
        this.m = j5;
    }

    public final long a() {
        return Math.min((long) (this.e * this.f), this.c / 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a11)) {
            return false;
        }
        a11 a11Var = (a11) obj;
        return this.a == a11Var.a && this.b == a11Var.b && this.c == a11Var.c && this.d == a11Var.d && this.e == a11Var.e && Float.compare(this.f, a11Var.f) == 0 && this.g == a11Var.g && this.h == a11Var.h && this.i == a11Var.i && this.j == a11Var.j && this.k == a11Var.k && this.l == a11Var.l && this.m == a11Var.m;
    }

    public final int hashCode() {
        return Long.hashCode(SabrMediaStream.MAX_BACKOFF_MS) + gn4.c(gn4.c(gn4.c(gn4.e(gn4.e(gn4.e(gn4.e(gn4.e(g21.b(this.f, gn4.c(gn4.c(gn4.c(gn4.e(gn4.e(gn4.e(Boolean.hashCode(true) * 31, 31, false), 31, this.a), 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m), 31, 10000L);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CrossfadePlanInput(crossfadeEnabled=true, bitPerfectEnabled=false, isPlaying=");
        sb.append(this.a);
        sb.append(", repeatOne=");
        sb.append(this.b);
        sb.append(", durationMs=");
        sb.append(this.c);
        oj5.A(sb, ", positionMs=", this.d, ", crossfadeMs=");
        sb.append(this.e);
        sb.append(", playbackSpeed=");
        sb.append(this.f);
        sb.append(", hasNextItem=");
        sb.append(this.g);
        sb.append(", nextItemResolved=");
        sb.append(this.h);
        sb.append(", streamExpired=");
        sb.append(this.i);
        sb.append(", standbyArmedForNext=");
        sb.append(this.j);
        sb.append(", standbyReady=");
        sb.append(this.k);
        sb.append(", standbyDurationMs=");
        sb.append(this.l);
        sb.append(", standbyBufferedMs=");
        sb.append(this.m);
        sb.append(", armLeadMs=10000, refreshLeadMs=30000)");
        return sb.toString();
    }
}
