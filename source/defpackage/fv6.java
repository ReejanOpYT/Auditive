package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fv6 implements Comparable, Parcelable, n90 {
    public static final Parcelable.Creator<fv6> CREATOR = new ev6(0);
    public static final String o;
    public static final String p;
    public static final String q;
    public final int i;
    public final int m;
    public final int n;

    static {
        int i = nl7.a;
        o = Integer.toString(0, 36);
        p = Integer.toString(1, 36);
        q = Integer.toString(2, 36);
    }

    public fv6(Parcel parcel) {
        this.i = parcel.readInt();
        this.m = parcel.readInt();
        this.n = parcel.readInt();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        fv6 fv6Var = (fv6) obj;
        int i = this.i - fv6Var.i;
        return (i == 0 && (i = this.m - fv6Var.m) == 0) ? this.n - fv6Var.n : i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fv6.class == obj.getClass()) {
            fv6 fv6Var = (fv6) obj;
            if (this.i == fv6Var.i && this.m == fv6Var.m && this.n == fv6Var.n) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.i * 31) + this.m) * 31) + this.n;
    }

    public final String toString() {
        return this.i + "." + this.m + "." + this.n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.i);
        parcel.writeInt(this.m);
        parcel.writeInt(this.n);
    }

    public fv6(int i, int i2, int i3) {
        this.i = i;
        this.m = i2;
        this.n = i3;
    }
}
