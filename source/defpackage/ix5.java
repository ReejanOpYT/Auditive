package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class ix5 implements Parcelable {
    public static final Parcelable.Creator<ix5> CREATOR = new m54((byte) 21);
    public t03 i;

    public void a(int i, Bundle bundle) {
    }

    public final void b(int i, Bundle bundle) {
        t03 t03Var = this.i;
        if (t03Var != null) {
            try {
                t03Var.l(i, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            try {
                t03 hx5Var = this.i;
                if (hx5Var == null) {
                    hx5Var = new hx5(this);
                    this.i = hx5Var;
                }
                parcel.writeStrongBinder(hx5Var.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
