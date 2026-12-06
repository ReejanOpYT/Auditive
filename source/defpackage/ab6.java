package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ab6 {
    public static final rt3 c = new rt3("SessionManager", null);
    public final s48 a;
    public final Context b;

    public ab6(s48 s48Var, Context context) {
        this.a = s48Var;
        this.b = context;
    }

    public final void a(gb6 gb6Var) {
        fd1.l();
        try {
            s48 s48Var = this.a;
            n58 n58Var = new n58(gb6Var);
            Parcel parcelE = s48Var.e();
            a68.c(parcelE, n58Var);
            s48Var.m(parcelE, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", s48.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        rt3 rt3Var = c;
        fd1.l();
        try {
            Log.i(rt3Var.a, rt3Var.c("End session for %s", this.b.getPackageName()));
            s48 s48Var = this.a;
            Parcel parcelE = s48Var.e();
            int i = a68.a;
            parcelE.writeInt(1);
            parcelE.writeInt(z ? 1 : 0);
            s48Var.m(parcelE, 6);
        } catch (RemoteException e) {
            rt3Var.a(e, "Unable to call %s on %s.", "endCurrentSession", s48.class.getSimpleName());
        }
    }

    public final ya6 c() {
        fd1.l();
        try {
            s48 s48Var = this.a;
            Parcel parcelF = s48Var.f(s48Var.e(), 1);
            r03 r03VarN = fv4.n(parcelF.readStrongBinder());
            parcelF.recycle();
            return (ya6) fv4.o(r03VarN);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", s48.class.getSimpleName());
            return null;
        }
    }
}
