package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qi1 {
    public final long a;
    public final long b;
    public final String c;

    public qi1(long j, long j2, String str) {
        this.a = j;
        this.b = j2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qi1)) {
            return false;
        }
        qi1 qi1Var = (qi1) obj;
        return this.a == qi1Var.a && this.b == qi1Var.b && this.c.equals(qi1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + gn4.c(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbT = gn4.t(this.a, "DownloadTransfer(bytesDownloaded=", ", totalBytes=");
        sbT.append(this.b);
        sbT.append(", contentType=");
        sbT.append(this.c);
        sbT.append(")");
        return sbT.toString();
    }
}
