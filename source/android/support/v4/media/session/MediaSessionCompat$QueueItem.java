package android.support.v4.media.session;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaDescriptionCompat;
import defpackage.ed0;
import defpackage.g21;
import defpackage.m54;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class MediaSessionCompat$QueueItem implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new m54((byte) 1);
    public final MediaDescriptionCompat i;
    public final long m;
    public MediaSession.QueueItem n;

    public MediaSessionCompat$QueueItem(MediaSession.QueueItem queueItem, MediaDescriptionCompat mediaDescriptionCompat, long j) {
        if (mediaDescriptionCompat == null) {
            ed0.j("Description cannot be null");
            throw null;
        }
        if (j == -1) {
            ed0.j("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.i = mediaDescriptionCompat;
        this.m = j;
        this.n = queueItem;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSession.QueueItem {Description=");
        sb.append(this.i);
        sb.append(", Id=");
        return g21.m(this.m, " }", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.i.writeToParcel(parcel, i);
        parcel.writeLong(this.m);
    }

    public MediaSessionCompat$QueueItem(Parcel parcel) {
        this.i = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        this.m = parcel.readLong();
    }
}
