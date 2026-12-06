package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class le1 implements ServiceConnection {
    public final /* synthetic */ me0 a;

    public le1(me0 me0Var) {
        this.a = me0Var;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        Log.w("DiscordIpcTransport", "Discord RPC binding died");
        me0 me0Var = this.a;
        if (me0Var.s() instanceof bu4) {
            me0Var.resumeWith(null);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        Log.w("DiscordIpcTransport", "Discord RPC null binding");
        me0 me0Var = this.a;
        if (me0Var.s() instanceof bu4) {
            me0Var.resumeWith(null);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        me0 me0Var = this.a;
        if (iBinder != null) {
            if (me0Var.s() instanceof bu4) {
                me0Var.resumeWith(new je1(iBinder, this));
            }
        } else {
            Log.w("DiscordIpcTransport", "Discord RPC onServiceConnected with null binder");
            if (me0Var.s() instanceof bu4) {
                me0Var.resumeWith(null);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Log.d("DiscordIpcTransport", "Discord RPC service disconnected");
    }
}
