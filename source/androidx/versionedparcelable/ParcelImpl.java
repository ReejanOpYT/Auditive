package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.m54;
import defpackage.qn7;
import defpackage.rn7;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new m54((byte) 11);
    public final rn7 i;

    public ParcelImpl(Parcel parcel) {
        this.i = new qn7(parcel).h();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new qn7(parcel).l(this.i);
    }

    public ParcelImpl(rn7 rn7Var) {
        this.i = rn7Var;
    }
}
