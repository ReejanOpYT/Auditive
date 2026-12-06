package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.k44;
import defpackage.l44;
import defpackage.q28;
import defpackage.q84;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new q28((byte) 29);
    public final String i;
    public final CharSequence m;
    public final CharSequence n;
    public final CharSequence o;
    public final Bitmap p;
    public final Uri q;
    public final Bundle r;
    public final Uri s;
    public MediaDescription t;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.i = str;
        this.m = charSequence;
        this.n = charSequence2;
        this.o = charSequence3;
        this.p = bitmap;
        this.q = uri;
        this.r = bundle;
        this.s = uri2;
    }

    public static MediaDescriptionCompat a(Object obj) {
        Bundle bundle;
        if (obj == null) {
            return null;
        }
        MediaDescription mediaDescription = (MediaDescription) obj;
        String strG = k44.g(mediaDescription);
        CharSequence charSequenceI = k44.i(mediaDescription);
        CharSequence charSequenceH = k44.h(mediaDescription);
        CharSequence charSequenceC = k44.c(mediaDescription);
        Bitmap bitmapE = k44.e(mediaDescription);
        Uri uriF = k44.f(mediaDescription);
        Bundle bundleD = k44.d(mediaDescription);
        if (bundleD != null) {
            bundleD = q84.R(bundleD);
        }
        Uri uriA = bundleD != null ? (Uri) bundleD.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
        if (uriA == null) {
            bundle = bundleD;
        } else if (bundleD.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && bundleD.size() == 2) {
            bundle = null;
        } else {
            bundleD.remove("android.support.v4.media.description.MEDIA_URI");
            bundleD.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleD;
        }
        if (uriA == null) {
            uriA = l44.a(mediaDescription);
        }
        MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(strG, charSequenceI, charSequenceH, charSequenceC, bitmapE, uriF, bundle, uriA);
        mediaDescriptionCompat.t = mediaDescription;
        return mediaDescriptionCompat;
    }

    public final MediaDescription b() {
        MediaDescription mediaDescription = this.t;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builderB = k44.b();
        k44.n(builderB, this.i);
        k44.p(builderB, this.m);
        k44.o(builderB, this.n);
        k44.j(builderB, this.o);
        k44.l(builderB, this.p);
        k44.m(builderB, this.q);
        k44.k(builderB, this.r);
        l44.b(builderB, this.s);
        MediaDescription mediaDescriptionA = k44.a(builderB);
        this.t = mediaDescriptionA;
        return mediaDescriptionA;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.m) + ", " + ((Object) this.n) + ", " + ((Object) this.o);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        b().writeToParcel(parcel, i);
    }
}
