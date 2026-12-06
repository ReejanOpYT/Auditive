package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ya6 {
    public static final rt3 b = new rt3("Session", null);
    public final r48 a;

    public ya6(Context context, String str, String str2) {
        r48 r48VarO;
        try {
            r48VarO = w48.b(context).o(str, str2, new l58(this));
        } catch (RemoteException | gf4 e) {
            w48.a.a(e, "Unable to call %s on %s.", "newSessionImpl", g58.class.getSimpleName());
            r48VarO = null;
        }
        this.a = r48VarO;
    }

    public final boolean a() {
        fd1.l();
        r48 r48Var = this.a;
        if (r48Var != null) {
            try {
                n48 n48Var = (n48) r48Var;
                Parcel parcelF = n48Var.f(n48Var.e(), 5);
                int i = a68.a;
                boolean z = parcelF.readInt() != 0;
                parcelF.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", r48.class.getSimpleName());
            }
        }
        return false;
    }

    public final void b(int i) {
        r48 r48Var = this.a;
        if (r48Var == null) {
            return;
        }
        try {
            n48 n48Var = (n48) r48Var;
            Parcel parcelE = n48Var.e();
            parcelE.writeInt(i);
            n48Var.m(parcelE, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", r48.class.getSimpleName());
        }
    }

    public final int c() {
        fd1.l();
        r48 r48Var = this.a;
        if (r48Var != null) {
            try {
                n48 n48Var = (n48) r48Var;
                Parcel parcelF = n48Var.f(n48Var.e(), 17);
                int i = parcelF.readInt();
                parcelF.recycle();
                if (i >= 211100000) {
                    n48 n48Var2 = (n48) r48Var;
                    Parcel parcelF2 = n48Var2.f(n48Var2.e(), 18);
                    int i2 = parcelF2.readInt();
                    parcelF2.recycle();
                    return i2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", r48.class.getSimpleName());
            }
        }
        return 0;
    }

    public final r03 d() {
        r48 r48Var = this.a;
        if (r48Var != null) {
            try {
                n48 n48Var = (n48) r48Var;
                Parcel parcelF = n48Var.f(n48Var.e(), 1);
                r03 r03VarN = fv4.n(parcelF.readStrongBinder());
                parcelF.recycle();
                return r03VarN;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", r48.class.getSimpleName());
            }
        }
        return null;
    }
}
