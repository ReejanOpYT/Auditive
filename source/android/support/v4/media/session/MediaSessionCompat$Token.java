package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.m54;
import defpackage.n03;
import defpackage.rn7;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class MediaSessionCompat$Token implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new m54((byte) 2);
    public final Object m;
    public n03 n;
    public final Object i = new Object();
    public rn7 o = null;

    public MediaSessionCompat$Token(Object obj, n03 n03Var) {
        this.m = obj;
        this.n = n03Var;
    }

    public final n03 a() {
        n03 n03Var;
        synchronized (this.i) {
            n03Var = this.n;
        }
        return n03Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaSessionCompat$Token)) {
            return false;
        }
        Object obj2 = ((MediaSessionCompat$Token) obj).m;
        Object obj3 = this.m;
        if (obj3 == null) {
            return obj2 == null;
        }
        if (obj2 == null) {
            return false;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.m;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((Parcelable) this.m, i);
    }
}
