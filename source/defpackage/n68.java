package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class n68 extends j18 {
    public v20 e;
    public final int f;

    public n68(v20 v20Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 2);
        this.e = v20Var;
        this.f = i;
    }

    @Override // defpackage.j18
    public final boolean m(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int i2 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) b68.a(parcel, Bundle.CREATOR);
            b68.c(parcel);
            fd1.p(this.e, "onPostInitComplete can be called only once per call to getRemoteService");
            this.e.p(i2, strongBinder, bundle, this.f);
            this.e = null;
        } else if (i == 2) {
            parcel.readInt();
            b68.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int i3 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            f88 f88Var = (f88) b68.a(parcel, f88.CREATOR);
            b68.c(parcel);
            v20 v20Var = this.e;
            fd1.p(v20Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            fd1.o(f88Var);
            v20Var.w = f88Var;
            if (v20Var.r()) {
                iv0 iv0Var = f88Var.o;
                az5 az5VarJ = az5.J();
                bz5 bz5Var = iv0Var == null ? null : iv0Var.i;
                synchronized (az5VarJ) {
                    try {
                        if (bz5Var == null) {
                            bz5Var = az5.n;
                        } else {
                            bz5 bz5Var2 = (bz5) az5VarJ.i;
                            if (bz5Var2 == null || bz5Var2.i < bz5Var.i) {
                            }
                        }
                        az5VarJ.i = bz5Var;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Bundle bundle2 = f88Var.i;
            fd1.p(this.e, "onPostInitComplete can be called only once per call to getRemoteService");
            this.e.p(i3, strongBinder2, bundle2, this.f);
            this.e = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
