package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ea3 extends j13 {
    public static final Parcelable.Creator<ea3> CREATOR = new q28((byte) 24);
    public final String m;
    public final String n;
    public final String o;

    public ea3(Parcel parcel) {
        super("----");
        String string = parcel.readString();
        int i = nl7.a;
        this.m = string;
        this.n = parcel.readString();
        this.o = parcel.readString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ea3.class == obj.getClass()) {
            ea3 ea3Var = (ea3) obj;
            if (nl7.a(this.n, ea3Var.n) && nl7.a(this.m, ea3Var.m) && nl7.a(this.o, ea3Var.o)) {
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
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // defpackage.j13
    public final String toString() {
        return this.i + ": domain=" + this.m + ", description=" + this.n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.i);
        parcel.writeString(this.m);
        parcel.writeString(this.o);
    }

    public ea3(String str, String str2, String str3) {
        super("----");
        this.m = str;
        this.n = str2;
        this.o = str3;
    }
}
