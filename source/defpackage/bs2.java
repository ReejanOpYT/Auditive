package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bs2 implements nb4 {
    public static final Parcelable.Creator<bs2> CREATOR = new q28((byte) 19);
    public final String i;
    public final String m;
    public final List n;

    public bs2(Parcel parcel) {
        this.i = parcel.readString();
        this.m = parcel.readString();
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add((as2) parcel.readParcelable(as2.class.getClassLoader()));
        }
        this.n = Collections.unmodifiableList(arrayList);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bs2.class == obj.getClass()) {
            bs2 bs2Var = (bs2) obj;
            if (TextUtils.equals(this.i, bs2Var.i) && TextUtils.equals(this.m, bs2Var.m) && this.n.equals(bs2Var.n)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.i;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.m;
        return this.n.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.i;
        return "HlsTrackMetadataEntry".concat(str != null ? oj5.o(oj5.s(" [", str, ", "), this.m, "]") : VideoStream.RESOLUTION_UNKNOWN);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.i);
        parcel.writeString(this.m);
        List list = this.n;
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeParcelable((Parcelable) list.get(i2), 0);
        }
    }

    public bs2(String str, String str2, List list) {
        this.i = str;
        this.m = str2;
        this.n = Collections.unmodifiableList(new ArrayList(list));
    }
}
