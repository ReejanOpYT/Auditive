package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class p97 extends os6 {
    public static final Parcelable.Creator<p97> CREATOR = new ev6((byte) 2);
    public final long i;
    public final long m;

    public p97(long j, long j2) {
        this.i = j;
        this.m = j2;
    }

    public static long a(long j, y35 y35Var) {
        long jU = y35Var.u();
        if ((128 & jU) != 0) {
            return 8589934591L & ((((jU & 1) << 32) | y35Var.v()) + j);
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.os6
    public final String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
        sb.append(this.i);
        sb.append(", playbackPositionUs= ");
        return g21.m(this.m, " }", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.i);
        parcel.writeLong(this.m);
    }
}
