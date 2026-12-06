package defpackage;

import com.auditive.app.playback.PlayableTrack;
import java.util.List;
import org.jsoup.internal.SharedConstants;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bl4 {
    public final boolean a;
    public final PlayableTrack b;
    public final List c;
    public final int d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final long i;
    public final long j;
    public final long k;
    public final boolean l;
    public final int m;
    public final float n;
    public final Integer o;
    public final String p;
    public final boolean q;
    public final Integer r;
    public final Double s;
    public final Long t;
    public final String u;

    public /* synthetic */ bl4(PlayableTrack playableTrack, List list, int i, String str, boolean z, boolean z2, boolean z3, long j, long j2, long j3, boolean z4, int i2, float f, Integer num, String str2, boolean z5, Integer num2, Double d, Long l, String str3, int i3) {
        this(true, (i3 & 2) != 0 ? null : playableTrack, (i3 & 4) != 0 ? pt1.i : list, (i3 & 8) != 0 ? -1 : i, (i3 & 16) != 0 ? "Auditive" : str, (i3 & 32) != 0 ? false : z, (i3 & 64) != 0 ? false : z2, (i3 & Token.CASE) != 0 ? false : z3, (i3 & 256) != 0 ? 0L : j, (i3 & 512) != 0 ? 0L : j2, (i3 & 1024) == 0 ? j3 : 0L, (i3 & 2048) != 0 ? false : z4, (i3 & 4096) != 0 ? 0 : i2, (i3 & SharedConstants.DefaultBufferSize) != 0 ? 1.0f : f, (i3 & 16384) != 0 ? null : num, (32768 & i3) != 0 ? null : str2, (65536 & i3) != 0 ? false : z5, (131072 & i3) != 0 ? null : num2, (262144 & i3) != 0 ? null : d, (524288 & i3) != 0 ? null : l, (i3 & 1048576) != 0 ? null : str3);
    }

    public static bl4 a(bl4 bl4Var, PlayableTrack playableTrack, List list, int i, String str, boolean z, boolean z2, boolean z3, long j, long j2, long j3, boolean z4, int i2, float f, Integer num, String str2, boolean z5, Integer num2, Double d, Long l, String str3, int i3) {
        boolean z6 = bl4Var.a;
        PlayableTrack playableTrack2 = (i3 & 2) != 0 ? bl4Var.b : playableTrack;
        List list2 = (i3 & 4) != 0 ? bl4Var.c : list;
        int i4 = (i3 & 8) != 0 ? bl4Var.d : i;
        String str4 = (i3 & 16) != 0 ? bl4Var.e : str;
        boolean z7 = (i3 & 32) != 0 ? bl4Var.f : z;
        boolean z8 = (i3 & 64) != 0 ? bl4Var.g : z2;
        boolean z9 = (i3 & Token.CASE) != 0 ? bl4Var.h : z3;
        long j4 = (i3 & 256) != 0 ? bl4Var.i : j;
        long j5 = (i3 & 512) != 0 ? bl4Var.j : j2;
        long j6 = (i3 & 1024) != 0 ? bl4Var.k : j3;
        boolean z10 = (i3 & 2048) != 0 ? bl4Var.l : z4;
        int i5 = (i3 & 4096) != 0 ? bl4Var.m : i2;
        float f2 = (i3 & SharedConstants.DefaultBufferSize) != 0 ? bl4Var.n : f;
        Integer num3 = (i3 & 16384) != 0 ? bl4Var.o : num;
        String str5 = (i3 & 32768) != 0 ? bl4Var.p : str2;
        boolean z11 = (i3 & 65536) != 0 ? bl4Var.q : z5;
        Integer num4 = (i3 & 131072) != 0 ? bl4Var.r : num2;
        Double d2 = (i3 & 262144) != 0 ? bl4Var.s : d;
        Long l2 = (i3 & 524288) != 0 ? bl4Var.t : l;
        String str6 = (i3 & 1048576) != 0 ? bl4Var.u : str3;
        bl4Var.getClass();
        list2.getClass();
        str4.getClass();
        return new bl4(z6, playableTrack2, list2, i4, str4, z7, z8, z9, j4, j5, j6, z10, i5, f2, num3, str5, z11, num4, d2, l2, str6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bl4)) {
            return false;
        }
        bl4 bl4Var = (bl4) obj;
        return this.a == bl4Var.a && ua3.m(this.b, bl4Var.b) && ua3.m(this.c, bl4Var.c) && this.d == bl4Var.d && ua3.m(this.e, bl4Var.e) && this.f == bl4Var.f && this.g == bl4Var.g && this.h == bl4Var.h && this.i == bl4Var.i && this.j == bl4Var.j && this.k == bl4Var.k && this.l == bl4Var.l && this.m == bl4Var.m && Float.compare(this.n, bl4Var.n) == 0 && ua3.m(this.o, bl4Var.o) && ua3.m(this.p, bl4Var.p) && this.q == bl4Var.q && ua3.m(this.r, bl4Var.r) && ua3.m(this.s, bl4Var.s) && ua3.m(this.t, bl4Var.t) && ua3.m(this.u, bl4Var.u);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        PlayableTrack playableTrack = this.b;
        int iB = g21.b(this.n, g21.c(this.m, gn4.e(gn4.c(gn4.c(gn4.c(gn4.e(gn4.e(gn4.e(gn4.d(g21.c(this.d, gn4.f((iHashCode + (playableTrack == null ? 0 : playableTrack.hashCode())) * 31, this.c, 31), 31), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31), 31);
        Integer num = this.o;
        int iHashCode2 = (iB + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.p;
        int iE = gn4.e((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.q);
        Integer num2 = this.r;
        int iHashCode3 = (iE + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d = this.s;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        Long l = this.t;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.u;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MusicPlayerState(connected=");
        sb.append(this.a);
        sb.append(", current=");
        sb.append(this.b);
        sb.append(", queue=");
        sb.append(this.c);
        sb.append(", currentIndex=");
        sb.append(this.d);
        sb.append(", sourceLabel=");
        sb.append(this.e);
        sb.append(", isEndlessQueue=");
        sb.append(this.f);
        sb.append(", isPlaying=");
        gn4.B(sb, this.g, ", isBuffering=", this.h, ", positionMs=");
        sb.append(this.i);
        oj5.A(sb, ", bufferedPositionMs=", this.j, ", durationMs=");
        sb.append(this.k);
        sb.append(", shuffleEnabled=");
        sb.append(this.l);
        sb.append(", repeatMode=");
        sb.append(this.m);
        sb.append(", speed=");
        sb.append(this.n);
        sb.append(", bitrateKbps=");
        sb.append(this.o);
        sb.append(", audioCodec=");
        sb.append(this.p);
        sb.append(", isLossless=");
        sb.append(this.q);
        sb.append(", bitDepth=");
        sb.append(this.r);
        sb.append(", samplingRateKHz=");
        sb.append(this.s);
        sb.append(", sleepTimerRemainingMs=");
        sb.append(this.t);
        return oj5.p(sb, ", error=", this.u, ")");
    }

    public bl4(boolean z, PlayableTrack playableTrack, List list, int i, String str, boolean z2, boolean z3, boolean z4, long j, long j2, long j3, boolean z5, int i2, float f, Integer num, String str2, boolean z6, Integer num2, Double d, Long l, String str3) {
        list.getClass();
        str.getClass();
        this.a = z;
        this.b = playableTrack;
        this.c = list;
        this.d = i;
        this.e = str;
        this.f = z2;
        this.g = z3;
        this.h = z4;
        this.i = j;
        this.j = j2;
        this.k = j3;
        this.l = z5;
        this.m = i2;
        this.n = f;
        this.o = num;
        this.p = str2;
        this.q = z6;
        this.r = num2;
        this.s = d;
        this.t = l;
        this.u = str3;
    }
}
