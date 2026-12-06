package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.m54;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new m54((byte) 20);
    public final int i;
    public final float m;

    public RatingCompat(int i, float f) {
        this.i = i;
        this.m = f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.i);
        sb.append(" rating=");
        float f = this.m;
        sb.append(f < 0.0f ? "unrated" : String.valueOf(f));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.i);
        parcel.writeFloat(this.m);
    }
}
