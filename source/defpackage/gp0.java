package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gp0 extends j13 {
    public static final Parcelable.Creator<gp0> CREATOR = new q28((byte) 10);
    public final String m;
    public final String n;
    public final String o;

    public gp0(Parcel parcel) {
        super("COMM");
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
        if (obj != null && gp0.class == obj.getClass()) {
            gp0 gp0Var = (gp0) obj;
            if (nl7.a(this.n, gp0Var.n) && nl7.a(this.m, gp0Var.m) && nl7.a(this.o, gp0Var.o)) {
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
        return this.i + ": language=" + this.m + ", description=" + this.n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.i);
        parcel.writeString(this.m);
        parcel.writeString(this.o);
    }

    public gp0(String str, String str2, String str3) {
        super("COMM");
        this.m = str;
        this.n = str2;
        this.o = str3;
    }
}
