package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n implements Parcelable {
    public final Parcelable i;
    public static final m m = new m();
    public static final Parcelable.Creator<n> CREATOR = new q35(1);

    public n(Parcelable parcelable) {
        if (parcelable != null) {
            this.i = parcelable == m ? null : parcelable;
        } else {
            ed0.j("superState must not be null");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.i, i);
    }

    public n() {
        this.i = null;
    }

    public n(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.i = parcelable == null ? m : parcelable;
    }
}
