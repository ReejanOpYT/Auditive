package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class m10 implements Parcelable {
    public static final Parcelable.Creator<m10> CREATOR = new q28((byte) 5);
    public final int[] i;
    public final ArrayList m;
    public final int[] n;
    public final int[] o;
    public final int p;
    public final String q;
    public final int r;
    public final int s;
    public final CharSequence t;
    public final int u;
    public final CharSequence v;
    public final ArrayList w;
    public final ArrayList x;
    public final boolean y;

    public m10(l10 l10Var) {
        int size = l10Var.a.size();
        this.i = new int[size * 6];
        if (!l10Var.g) {
            ed0.l("Not on back stack");
            throw null;
        }
        this.m = new ArrayList(size);
        this.n = new int[size];
        this.o = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            zd2 zd2Var = (zd2) l10Var.a.get(i2);
            int i3 = i + 1;
            this.i[i] = zd2Var.a;
            ArrayList arrayList = this.m;
            ad2 ad2Var = zd2Var.b;
            arrayList.add(ad2Var != null ? ad2Var.p : null);
            int[] iArr = this.i;
            iArr[i3] = zd2Var.c ? 1 : 0;
            iArr[i + 2] = zd2Var.d;
            iArr[i + 3] = zd2Var.e;
            int i4 = i + 5;
            iArr[i + 4] = zd2Var.f;
            i += 6;
            iArr[i4] = zd2Var.g;
            this.n[i2] = zd2Var.h.ordinal();
            this.o[i2] = zd2Var.i.ordinal();
        }
        this.p = l10Var.f;
        this.q = l10Var.h;
        this.r = l10Var.r;
        this.s = l10Var.i;
        this.t = l10Var.j;
        this.u = l10Var.k;
        this.v = l10Var.l;
        this.w = l10Var.m;
        this.x = l10Var.n;
        this.y = l10Var.o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.i);
        parcel.writeStringList(this.m);
        parcel.writeIntArray(this.n);
        parcel.writeIntArray(this.o);
        parcel.writeInt(this.p);
        parcel.writeString(this.q);
        parcel.writeInt(this.r);
        parcel.writeInt(this.s);
        TextUtils.writeToParcel(this.t, parcel, 0);
        parcel.writeInt(this.u);
        TextUtils.writeToParcel(this.v, parcel, 0);
        parcel.writeStringList(this.w);
        parcel.writeStringList(this.x);
        parcel.writeInt(this.y ? 1 : 0);
    }

    public m10(Parcel parcel) {
        this.i = parcel.createIntArray();
        this.m = parcel.createStringArrayList();
        this.n = parcel.createIntArray();
        this.o = parcel.createIntArray();
        this.p = parcel.readInt();
        this.q = parcel.readString();
        this.r = parcel.readInt();
        this.s = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.t = (CharSequence) creator.createFromParcel(parcel);
        this.u = parcel.readInt();
        this.v = (CharSequence) creator.createFromParcel(parcel);
        this.w = parcel.createStringArrayList();
        this.x = parcel.createStringArrayList();
        this.y = parcel.readInt() != 0;
    }
}
