package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t18 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public t18(int i) {
        this.a = i;
    }

    public static Status g(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    public abstract z02[] a(l18 l18Var);

    public abstract boolean b(l18 l18Var);

    public abstract void c(Status status);

    public abstract void d(Exception exc);

    public abstract void e(bp7 bp7Var, boolean z);

    public abstract void f(l18 l18Var);
}
