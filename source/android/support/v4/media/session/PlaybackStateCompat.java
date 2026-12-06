package android.support.v4.media.session;

import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import defpackage.g21;
import defpackage.m54;
import defpackage.q84;
import defpackage.t85;
import defpackage.u85;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new m54((byte) 17);
    public final int i;
    public final long m;
    public final long n;
    public final float o;
    public final long p;
    public final int q;
    public final CharSequence r;
    public final long s;
    public final ArrayList t;
    public final long u;
    public final Bundle v;
    public PlaybackState w;

    public PlaybackStateCompat(Parcel parcel) {
        this.i = parcel.readInt();
        this.m = parcel.readLong();
        this.o = parcel.readFloat();
        this.s = parcel.readLong();
        this.n = parcel.readLong();
        this.p = parcel.readLong();
        this.r = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.t = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.u = parcel.readLong();
        this.v = parcel.readBundle(q84.class.getClassLoader());
        this.q = parcel.readInt();
    }

    public static PlaybackStateCompat a(PlaybackState playbackState) {
        ArrayList arrayList;
        CustomAction customAction;
        if (playbackState == null) {
            return null;
        }
        List<PlaybackState.CustomAction> listJ = t85.j(playbackState);
        if (listJ != null) {
            ArrayList arrayList2 = new ArrayList(listJ.size());
            for (PlaybackState.CustomAction customAction2 : listJ) {
                if (customAction2 != null) {
                    PlaybackState.CustomAction customAction3 = customAction2;
                    Bundle bundleL = t85.l(customAction3);
                    q84.v(bundleL);
                    customAction = new CustomAction(t85.f(customAction3), t85.o(customAction3), t85.m(customAction3), bundleL);
                    customAction.p = customAction3;
                } else {
                    customAction = null;
                }
                arrayList2.add(customAction);
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        Bundle bundleA = u85.a(playbackState);
        q84.v(bundleA);
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(t85.r(playbackState), t85.q(playbackState), t85.i(playbackState), t85.p(playbackState), t85.g(playbackState), 0, t85.k(playbackState), t85.n(playbackState), arrayList, t85.h(playbackState), bundleA);
        playbackStateCompat.w = playbackState;
        return playbackStateCompat;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.i);
        sb.append(", position=");
        sb.append(this.m);
        sb.append(", buffered position=");
        sb.append(this.n);
        sb.append(", speed=");
        sb.append(this.o);
        sb.append(", updated=");
        sb.append(this.s);
        sb.append(", actions=");
        sb.append(this.p);
        sb.append(", error code=");
        sb.append(this.q);
        sb.append(", error message=");
        sb.append(this.r);
        sb.append(", custom actions=");
        sb.append(this.t);
        sb.append(", active item id=");
        return g21.m(this.u, "}", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.i);
        parcel.writeLong(this.m);
        parcel.writeFloat(this.o);
        parcel.writeLong(this.s);
        parcel.writeLong(this.n);
        parcel.writeLong(this.p);
        TextUtils.writeToParcel(this.r, parcel, i);
        parcel.writeTypedList(this.t);
        parcel.writeLong(this.u);
        parcel.writeBundle(this.v);
        parcel.writeInt(this.q);
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new e();
        public final String i;
        public final CharSequence m;
        public final int n;
        public final Bundle o;
        public PlaybackState.CustomAction p;

        public CustomAction(Parcel parcel) {
            this.i = parcel.readString();
            this.m = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.n = parcel.readInt();
            this.o = parcel.readBundle(q84.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.m) + ", mIcon=" + this.n + ", mExtras=" + this.o;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.i);
            TextUtils.writeToParcel(this.m, parcel, i);
            parcel.writeInt(this.n);
            parcel.writeBundle(this.o);
        }

        public CustomAction(String str, CharSequence charSequence, int i, Bundle bundle) {
            this.i = str;
            this.m = charSequence;
            this.n = i;
            this.o = bundle;
        }
    }

    public PlaybackStateCompat(int i, long j, long j2, float f, long j3, int i2, CharSequence charSequence, long j4, ArrayList arrayList, long j5, Bundle bundle) {
        this.i = i;
        this.m = j;
        this.n = j2;
        this.o = f;
        this.p = j3;
        this.q = i2;
        this.r = charSequence;
        this.s = j4;
        this.t = new ArrayList(arrayList);
        this.u = j5;
        this.v = bundle;
    }
}
