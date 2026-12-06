package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ok5 extends j13 {
    public static final Parcelable.Creator<ok5> CREATOR = new m54((byte) 18);
    public final String m;
    public final byte[] n;

    public ok5(Parcel parcel) {
        super("PRIV");
        String string = parcel.readString();
        int i = nl7.a;
        this.m = string;
        this.n = parcel.createByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ok5.class == obj.getClass()) {
            ok5 ok5Var = (ok5) obj;
            if (nl7.a(this.m, ok5Var.m) && Arrays.equals(this.n, ok5Var.n)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.m;
        return Arrays.hashCode(this.n) + ((527 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // defpackage.j13
    public final String toString() {
        return this.i + ": owner=" + this.m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.m);
        parcel.writeByteArray(this.n);
    }

    public ok5(String str, byte[] bArr) {
        super("PRIV");
        this.m = str;
        this.n = bArr;
    }
}
