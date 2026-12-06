package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pk7 extends j13 {
    public static final Parcelable.Creator<pk7> CREATOR = new ev6((byte) 3);
    public final String m;
    public final String n;

    /* JADX WARN: Illegal instructions before constructor call */
    public pk7(Parcel parcel) {
        String string = parcel.readString();
        int i = nl7.a;
        super(string);
        this.m = parcel.readString();
        this.n = parcel.readString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pk7.class == obj.getClass()) {
            pk7 pk7Var = (pk7) obj;
            if (this.i.equals(pk7Var.i) && nl7.a(this.m, pk7Var.m) && nl7.a(this.n, pk7Var.n)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iD = gn4.d(527, 31, this.i);
        String str = this.m;
        int iHashCode = (iD + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.n;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // defpackage.j13
    public final String toString() {
        return this.i + ": url=" + this.n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.i);
        parcel.writeString(this.m);
        parcel.writeString(this.n);
    }

    public pk7(String str, String str2, String str3) {
        super(str);
        this.m = str2;
        this.n = str3;
    }
}
