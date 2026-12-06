package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ni0 extends j13 {
    public static final Parcelable.Creator<ni0> CREATOR = new q28((byte) 8);
    public final String m;
    public final int n;
    public final int o;
    public final long p;
    public final long q;
    public final j13[] r;

    public ni0(Parcel parcel) {
        super("CHAP");
        String string = parcel.readString();
        int i = nl7.a;
        this.m = string;
        this.n = parcel.readInt();
        this.o = parcel.readInt();
        this.p = parcel.readLong();
        this.q = parcel.readLong();
        int i2 = parcel.readInt();
        this.r = new j13[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            this.r[i3] = (j13) parcel.readParcelable(j13.class.getClassLoader());
        }
    }

    @Override // defpackage.j13, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ni0.class == obj.getClass()) {
            ni0 ni0Var = (ni0) obj;
            if (this.n == ni0Var.n && this.o == ni0Var.o && this.p == ni0Var.p && this.q == ni0Var.q && nl7.a(this.m, ni0Var.m) && Arrays.equals(this.r, ni0Var.r)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (((((((527 + this.n) * 31) + this.o) * 31) + ((int) this.p)) * 31) + ((int) this.q)) * 31;
        String str = this.m;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.m);
        parcel.writeInt(this.n);
        parcel.writeInt(this.o);
        parcel.writeLong(this.p);
        parcel.writeLong(this.q);
        j13[] j13VarArr = this.r;
        parcel.writeInt(j13VarArr.length);
        for (j13 j13Var : j13VarArr) {
            parcel.writeParcelable(j13Var, 0);
        }
    }

    public ni0(String str, int i, int i2, long j, long j2, j13[] j13VarArr) {
        super("CHAP");
        this.m = str;
        this.n = i;
        this.o = i2;
        this.p = j;
        this.q = j2;
        this.r = j13VarArr;
    }
}
