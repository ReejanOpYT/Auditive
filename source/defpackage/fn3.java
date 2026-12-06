package defpackage;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fn3 extends Service implements ym3 {
    public final dm0 i = new dm0(this);

    @Override // defpackage.ym3
    public final ts0 h() {
        return (an3) this.i.m;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        intent.getClass();
        dm0 dm0Var = this.i;
        dm0Var.getClass();
        dm0Var.k0(om3.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        dm0 dm0Var = this.i;
        dm0Var.getClass();
        dm0Var.k0(om3.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        dm0 dm0Var = this.i;
        dm0Var.getClass();
        dm0Var.k0(om3.ON_STOP);
        dm0Var.k0(om3.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i) {
        dm0 dm0Var = this.i;
        dm0Var.getClass();
        dm0Var.k0(om3.ON_START);
        super.onStart(intent, i);
    }
}
