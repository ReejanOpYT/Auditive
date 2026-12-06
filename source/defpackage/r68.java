package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class r68 implements ServiceConnection {
    public final int a;
    public final /* synthetic */ v20 b;

    public r68(v20 v20Var, int i) {
        this.b = v20Var;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        byte b;
        int i;
        v20 v20Var = this.b;
        if (iBinder == null) {
            synchronized (v20Var.g) {
                b = v20Var.n;
            }
            if (b == 3) {
                v20Var.v = true;
                i = 5;
            } else {
                i = 4;
            }
            c58 c58Var = v20Var.f;
            c58Var.sendMessage(c58Var.obtainMessage(i, v20Var.x.get(), 16));
            return;
        }
        synchronized (v20Var.h) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                v20Var.i = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof t28)) ? new t28(iBinder) : (t28) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        v20 v20Var2 = this.b;
        int i2 = this.a;
        f78 f78Var = new f78(v20Var2, 0, null);
        c58 c58Var2 = v20Var2.f;
        c58Var2.sendMessage(c58Var2.obtainMessage(7, i2, -1, f78Var));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        v20 v20Var = this.b;
        synchronized (v20Var.h) {
            v20Var.i = null;
        }
        v20 v20Var2 = this.b;
        int i = this.a;
        c58 c58Var = v20Var2.f;
        c58Var.sendMessage(c58Var.obtainMessage(6, i, 1));
    }
}
