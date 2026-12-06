package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class za6 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;

    public za6(String str, String str2, String str3, String str4, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof za6)) {
            return false;
        }
        za6 za6Var = (za6) obj;
        return ua3.m(this.a, za6Var.a) && ua3.m(this.b, za6Var.b) && ua3.m(this.c, za6Var.c) && ua3.m(this.d, za6Var.d) && this.e == za6Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + gn4.d(gn4.d(gn4.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbU = g21.u("SessionData(apiKey=", this.a, ", apiSecret=", this.b, ", sessionKey=");
        g21.x(sbU, this.c, ", username=", this.d, ", isLoaded=");
        return oj5.m(")", this.e, sbU);
    }

    public /* synthetic */ za6() {
        this(VideoStream.RESOLUTION_UNKNOWN, VideoStream.RESOLUTION_UNKNOWN, VideoStream.RESOLUTION_UNKNOWN, VideoStream.RESOLUTION_UNKNOWN, true);
    }
}
