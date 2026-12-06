package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class eu4 extends r2 {
    public static final Parcelable.Creator<eu4> CREATOR = new v58(29);
    public final String i;
    public final int m;
    public final String n;

    public eu4(String str, int i, String str2) {
        this.i = str;
        this.m = i;
        this.n = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iI0 = be1.I0(parcel, 20293);
        be1.B0(parcel, 2, this.i);
        be1.H0(parcel, 3, 4);
        parcel.writeInt(this.m);
        be1.B0(parcel, 4, this.n);
        be1.J0(parcel, iI0);
    }
}
