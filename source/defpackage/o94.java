package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class o94 implements Parcelable {

    @Deprecated
    public static final Parcelable.Creator<o94> CREATOR = new m54((byte) 3);
    public final String i;
    public final Map m;

    public o94(String str, Map map) {
        this.i = str;
        this.m = map;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o94)) {
            return false;
        }
        o94 o94Var = (o94) obj;
        return ua3.m(this.i, o94Var.i) && ua3.m(this.m, o94Var.m);
    }

    public final int hashCode() {
        return this.m.hashCode() + (this.i.hashCode() * 31);
    }

    public final String toString() {
        return "Key(key=" + this.i + ", extras=" + this.m + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.i);
        Map map = this.m;
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }
}
