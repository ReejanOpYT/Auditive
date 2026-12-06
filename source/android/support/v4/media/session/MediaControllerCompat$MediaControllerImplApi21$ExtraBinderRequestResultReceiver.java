package android.support.v4.media.session;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import android.os.ResultReceiver;
import androidx.versionedparcelable.ParcelImpl;
import defpackage.m03;
import defpackage.m35;
import defpackage.n03;
import defpackage.rn7;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
class MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver extends ResultReceiver {
    public WeakReference i;

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        n03 n03Var;
        a aVar = (a) this.i.get();
        if (aVar == null || bundle == null) {
            return;
        }
        synchronized (aVar.b) {
            MediaSessionCompat$Token mediaSessionCompat$Token = aVar.e;
            IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
            int i2 = b.e;
            rn7 rn7Var = null;
            if (binder == null) {
                n03Var = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof n03)) {
                    m03 m03Var = new m03();
                    m03Var.d = binder;
                    n03Var = m03Var;
                } else {
                    n03Var = (n03) iInterfaceQueryLocalInterface;
                }
            }
            synchronized (mediaSessionCompat$Token.i) {
                mediaSessionCompat$Token.n = n03Var;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token2 = aVar.e;
            try {
                Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
                if (bundle2 != null) {
                    bundle2.setClassLoader(m35.class.getClassLoader());
                    Parcelable parcelable = bundle2.getParcelable("a");
                    if (!(parcelable instanceof ParcelImpl)) {
                        throw new IllegalArgumentException("Invalid parcel");
                    }
                    rn7Var = ((ParcelImpl) parcelable).i;
                }
            } catch (RuntimeException unused) {
            }
            synchronized (mediaSessionCompat$Token2.i) {
                mediaSessionCompat$Token2.o = rn7Var;
            }
            aVar.a();
        }
    }
}
