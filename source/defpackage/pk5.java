package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pk5 extends os6 {
    public static final Parcelable.Creator<pk5> CREATOR = new m54((byte) 19);
    public final long i;
    public final long m;
    public final byte[] n;

    public pk5(Parcel parcel) {
        this.i = parcel.readLong();
        this.m = parcel.readLong();
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i = nl7.a;
        this.n = bArrCreateByteArray;
    }

    @Override // defpackage.os6
    public final String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
        sb.append(this.i);
        sb.append(", identifier= ");
        return g21.m(this.m, " }", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.i);
        parcel.writeLong(this.m);
        parcel.writeByteArray(this.n);
    }

    public pk5(long j, long j2, byte[] bArr) {
        this.i = j2;
        this.m = j;
        this.n = bArr;
    }
}
