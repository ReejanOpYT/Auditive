package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xb4 extends r2 {
    public static final Parcelable.Creator<xb4> CREATOR = new ev6(12);
    public final int i;
    public final int m;
    public final int n;
    public final long o;
    public final long p;
    public final String q;
    public final String r;
    public final int s;
    public final int t;

    public xb4(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.i = i;
        this.m = i2;
        this.n = i3;
        this.o = j;
        this.p = j2;
        this.q = str;
        this.r = str2;
        this.s = i4;
        this.t = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iI0 = be1.I0(parcel, 20293);
        be1.H0(parcel, 1, 4);
        parcel.writeInt(this.i);
        be1.H0(parcel, 2, 4);
        parcel.writeInt(this.m);
        be1.H0(parcel, 3, 4);
        parcel.writeInt(this.n);
        be1.H0(parcel, 4, 8);
        parcel.writeLong(this.o);
        be1.H0(parcel, 5, 8);
        parcel.writeLong(this.p);
        be1.B0(parcel, 6, this.q);
        be1.B0(parcel, 7, this.r);
        be1.H0(parcel, 8, 4);
        parcel.writeInt(this.s);
        be1.H0(parcel, 9, 4);
        parcel.writeInt(this.t);
        be1.J0(parcel, iI0);
    }
}
