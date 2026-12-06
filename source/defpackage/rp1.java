package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rp1 implements Parcelable {
    public static final Parcelable.Creator<rp1> CREATOR = new q28((byte) 13);
    public int i;
    public final UUID m;
    public final String n;
    public final String o;
    public final byte[] p;

    public rp1(Parcel parcel) {
        this.m = new UUID(parcel.readLong(), parcel.readLong());
        this.n = parcel.readString();
        String string = parcel.readString();
        int i = nl7.a;
        this.o = string;
        this.p = parcel.createByteArray();
    }

    public final boolean a(UUID uuid) {
        UUID uuid2 = cc0.a;
        UUID uuid3 = this.m;
        return uuid2.equals(uuid3) || uuid.equals(uuid3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rp1)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        rp1 rp1Var = (rp1) obj;
        return nl7.a(this.n, rp1Var.n) && nl7.a(this.o, rp1Var.o) && nl7.a(this.m, rp1Var.m) && Arrays.equals(this.p, rp1Var.p);
    }

    public final int hashCode() {
        int i = this.i;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.m.hashCode() * 31;
        String str = this.n;
        int iHashCode2 = Arrays.hashCode(this.p) + gn4.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.o);
        this.i = iHashCode2;
        return iHashCode2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        UUID uuid = this.m;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeByteArray(this.p);
    }

    public rp1(UUID uuid, String str, String str2, byte[] bArr) {
        uuid.getClass();
        this.m = uuid;
        this.n = str;
        str2.getClass();
        this.o = str2;
        this.p = bArr;
    }
}
