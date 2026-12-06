package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xl2 extends j13 {
    public static final Parcelable.Creator<xl2> CREATOR = new q28((byte) 18);
    public final String m;
    public final String n;
    public final String o;
    public final byte[] p;

    public xl2(Parcel parcel) {
        super("GEOB");
        String string = parcel.readString();
        int i = nl7.a;
        this.m = string;
        this.n = parcel.readString();
        this.o = parcel.readString();
        this.p = parcel.createByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xl2.class == obj.getClass()) {
            xl2 xl2Var = (xl2) obj;
            if (nl7.a(this.m, xl2Var.m) && nl7.a(this.n, xl2Var.n) && nl7.a(this.o, xl2Var.o) && Arrays.equals(this.p, xl2Var.p)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.m;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.n;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.o;
        return Arrays.hashCode(this.p) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // defpackage.j13
    public final String toString() {
        return this.i + ": mimeType=" + this.m + ", filename=" + this.n + ", description=" + this.o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeByteArray(this.p);
    }

    public xl2(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.m = str;
        this.n = str2;
        this.o = str3;
        this.p = bArr;
    }
}
