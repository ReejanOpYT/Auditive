package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class f13 implements nb4 {
    public static final Parcelable.Creator<f13> CREATOR = new q28((byte) 22);
    public final byte[] i;
    public final String m;
    public final String n;

    public f13(Parcel parcel) {
        byte[] bArrCreateByteArray = parcel.createByteArray();
        bArrCreateByteArray.getClass();
        this.i = bArrCreateByteArray;
        this.m = parcel.readString();
        this.n = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f13.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.i, ((f13) obj).i);
    }

    @Override // defpackage.nb4
    public final void g(j54 j54Var) {
        String str = this.m;
        if (str != null) {
            j54Var.a = str;
        }
    }

    public final int hashCode() {
        return Arrays.hashCode(this.i);
    }

    public final String toString() {
        return gn4.n(this.i.length, "\"", g21.u("ICY: title=\"", this.m, "\", url=\"", this.n, "\", rawMetadata.length=\""));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.i);
        parcel.writeString(this.m);
        parcel.writeString(this.n);
    }

    public f13(String str, String str2, byte[] bArr) {
        this.i = bArr;
        this.m = str;
        this.n = str2;
    }
}
