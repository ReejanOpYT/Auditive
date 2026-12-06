package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class i44 extends Binder implements l03 {
    public final WeakReference d;

    public i44(r64 r64Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.d = new WeakReference(r64Var);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // defpackage.l03
    public final void c(int i) {
        r64 r64Var = (r64) this.d.get();
        if (r64Var != null) {
            r64Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // defpackage.l03
    public final void h(int i) {
        r64 r64Var = (r64) this.d.get();
        if (r64Var != null) {
            r64Var.e(12, Integer.valueOf(i), null);
        }
    }

    @Override // defpackage.l03
    public final void k(PlaybackStateCompat playbackStateCompat) {
        r64 r64Var = (r64) this.d.get();
        if (r64Var != null) {
            r64Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
        }
        if (i == 1598968902) {
            parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
            return true;
        }
        switch (i) {
            case 1:
                String string = parcel.readString();
                Bundle bundle = (Bundle) ob1.L(parcel, Bundle.CREATOR);
                r64 r64Var = (r64) this.d.get();
                if (r64Var != null) {
                    r64Var.e(1, string, bundle);
                }
                return true;
            case 2:
                hs6.e();
                return false;
            case 3:
                k((PlaybackStateCompat) ob1.L(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                hs6.e();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                hs6.e();
                return false;
            case 6:
                hs6.e();
                return false;
            case 7:
                hs6.e();
                return false;
            case 8:
                hs6.e();
                return false;
            case 9:
                c(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                r64 r64Var2 = (r64) this.d.get();
                if (r64Var2 != null) {
                    r64Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                h(parcel.readInt());
                return true;
            case 13:
                r64 r64Var3 = (r64) this.d.get();
                if (r64Var3 != null) {
                    r64Var3.e(13, null, null);
                }
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }
}
