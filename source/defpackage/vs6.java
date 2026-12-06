package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vs6 extends os6 {
    public static final Parcelable.Creator<vs6> CREATOR = new m54((byte) 27);
    public final List i;

    public vs6(Parcel parcel) {
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(new us6(parcel));
        }
        this.i = Collections.unmodifiableList(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        List list = this.i;
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            us6 us6Var = (us6) list.get(i2);
            parcel.writeLong(us6Var.a);
            parcel.writeByte(us6Var.b ? (byte) 1 : (byte) 0);
            parcel.writeByte(us6Var.c ? (byte) 1 : (byte) 0);
            parcel.writeByte(us6Var.d ? (byte) 1 : (byte) 0);
            List list2 = us6Var.f;
            int size2 = list2.size();
            parcel.writeInt(size2);
            for (int i3 = 0; i3 < size2; i3++) {
                ts6 ts6Var = (ts6) list2.get(i3);
                parcel.writeInt(ts6Var.a);
                parcel.writeLong(ts6Var.b);
            }
            parcel.writeLong(us6Var.e);
            parcel.writeByte(us6Var.g ? (byte) 1 : (byte) 0);
            parcel.writeLong(us6Var.h);
            parcel.writeInt(us6Var.i);
            parcel.writeInt(us6Var.j);
            parcel.writeInt(us6Var.k);
        }
    }

    public vs6(ArrayList arrayList) {
        this.i = Collections.unmodifiableList(arrayList);
    }
}
