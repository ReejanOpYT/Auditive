package defpackage;

import com.auditive.app.data.lyrics.LrclibRecord;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vv3 {
    public final LrclibRecord a;
    public final double b;

    public vv3(LrclibRecord lrclibRecord, double d) {
        this.a = lrclibRecord;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vv3)) {
            return false;
        }
        vv3 vv3Var = (vv3) obj;
        return this.a.equals(vv3Var.a) && Double.compare(this.b, vv3Var.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Scored(record=" + this.a + ", durationDelta=" + this.b + ")";
    }
}
