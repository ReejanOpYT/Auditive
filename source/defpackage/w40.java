package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class w40 extends j13 {
    public static final Parcelable.Creator<w40> CREATOR = new q28((byte) 7);
    public final byte[] m;

    /* JADX WARN: Illegal instructions before constructor call */
    public w40(Parcel parcel) {
        String string = parcel.readString();
        int i = nl7.a;
        super(string);
        this.m = parcel.createByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w40.class == obj.getClass()) {
            w40 w40Var = (w40) obj;
            if (this.i.equals(w40Var.i) && Arrays.equals(this.m, w40Var.m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.m) + gn4.d(527, 31, this.i);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.i);
        parcel.writeByteArray(this.m);
    }

    public w40(String str, byte[] bArr) {
        super(str);
        this.m = bArr;
    }
}
