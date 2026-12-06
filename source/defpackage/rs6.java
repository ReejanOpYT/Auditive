package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rs6 extends os6 {
    public static final Parcelable.Creator<rs6> CREATOR = new m54((byte) 25);
    public final long i;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final long q;
    public final long r;
    public final List s;
    public final boolean t;
    public final long u;
    public final int v;
    public final int w;
    public final int x;

    public rs6(Parcel parcel) {
        this.i = parcel.readLong();
        this.m = parcel.readByte() == 1;
        this.n = parcel.readByte() == 1;
        this.o = parcel.readByte() == 1;
        this.p = parcel.readByte() == 1;
        this.q = parcel.readLong();
        this.r = parcel.readLong();
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(new qs6(parcel.readLong(), parcel.readLong(), parcel.readInt()));
        }
        this.s = Collections.unmodifiableList(arrayList);
        this.t = parcel.readByte() == 1;
        this.u = parcel.readLong();
        this.v = parcel.readInt();
        this.w = parcel.readInt();
        this.x = parcel.readInt();
    }

    @Override // defpackage.os6
    public final String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
        sb.append(this.q);
        sb.append(", programSplicePlaybackPositionUs= ");
        return g21.m(this.r, " }", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.i);
        parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.o ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.p ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.q);
        parcel.writeLong(this.r);
        List list = this.s;
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            qs6 qs6Var = (qs6) list.get(i2);
            parcel.writeInt(qs6Var.a);
            parcel.writeLong(qs6Var.b);
            parcel.writeLong(qs6Var.c);
        }
        parcel.writeByte(this.t ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.u);
        parcel.writeInt(this.v);
        parcel.writeInt(this.w);
        parcel.writeInt(this.x);
    }

    public rs6(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List list, boolean z5, long j4, int i, int i2, int i3) {
        this.i = j;
        this.m = z;
        this.n = z2;
        this.o = z3;
        this.p = z4;
        this.q = j2;
        this.r = j3;
        this.s = Collections.unmodifiableList(list);
        this.t = z5;
        this.u = j4;
        this.v = i;
        this.w = i2;
        this.x = i3;
    }
}
