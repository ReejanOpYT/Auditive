package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class as2 implements Parcelable {
    public static final Parcelable.Creator<as2> CREATOR = new q28((byte) 20);
    public final int i;
    public final int m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;

    public as2(Parcel parcel) {
        this.i = parcel.readInt();
        this.m = parcel.readInt();
        this.n = parcel.readString();
        this.o = parcel.readString();
        this.p = parcel.readString();
        this.q = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && as2.class == obj.getClass()) {
            as2 as2Var = (as2) obj;
            if (this.i == as2Var.i && this.m == as2Var.m && TextUtils.equals(this.n, as2Var.n) && TextUtils.equals(this.o, as2Var.o) && TextUtils.equals(this.p, as2Var.p) && TextUtils.equals(this.q, as2Var.q)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = ((this.i * 31) + this.m) * 31;
        String str = this.n;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.o;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.p;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.q;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.i);
        parcel.writeInt(this.m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeString(this.p);
        parcel.writeString(this.q);
    }

    public as2(String str, int i, int i2, String str2, String str3, String str4) {
        this.i = i;
        this.m = i2;
        this.n = str;
        this.o = str2;
        this.p = str3;
        this.q = str4;
    }
}
