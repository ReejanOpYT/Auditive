package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ob4 implements Parcelable {
    public static final Parcelable.Creator<ob4> CREATOR = new m54((byte) 4);
    public final nb4[] i;
    public final long m;

    public ob4(Parcel parcel) {
        this.i = new nb4[parcel.readInt()];
        int i = 0;
        while (true) {
            nb4[] nb4VarArr = this.i;
            if (i >= nb4VarArr.length) {
                this.m = parcel.readLong();
                return;
            } else {
                nb4VarArr[i] = (nb4) parcel.readParcelable(nb4.class.getClassLoader());
                i++;
            }
        }
    }

    public final ob4 a(nb4... nb4VarArr) {
        if (nb4VarArr.length == 0) {
            return this;
        }
        int i = nl7.a;
        nb4[] nb4VarArr2 = this.i;
        Object[] objArrCopyOf = Arrays.copyOf(nb4VarArr2, nb4VarArr2.length + nb4VarArr.length);
        System.arraycopy(nb4VarArr, 0, objArrCopyOf, nb4VarArr2.length, nb4VarArr.length);
        return new ob4(this.m, (nb4[]) objArrCopyOf);
    }

    public final ob4 b(ob4 ob4Var) {
        return ob4Var == null ? this : a(ob4Var.i);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ob4.class == obj.getClass()) {
            ob4 ob4Var = (ob4) obj;
            if (Arrays.equals(this.i, ob4Var.i) && this.m == ob4Var.m) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return fd1.J(this.m) + (Arrays.hashCode(this.i) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.i));
        long j = this.m;
        if (j == -9223372036854775807L) {
            str = VideoStream.RESOLUTION_UNKNOWN;
        } else {
            str = ", presentationTimeUs=" + j;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        nb4[] nb4VarArr = this.i;
        parcel.writeInt(nb4VarArr.length);
        for (nb4 nb4Var : nb4VarArr) {
            parcel.writeParcelable(nb4Var, 0);
        }
        parcel.writeLong(this.m);
    }

    public ob4(long j, nb4... nb4VarArr) {
        this.m = j;
        this.i = nb4VarArr;
    }

    public ob4(List list) {
        this((nb4[]) list.toArray(new nb4[0]));
    }

    public ob4(nb4... nb4VarArr) {
        this(-9223372036854775807L, nb4VarArr);
    }
}
