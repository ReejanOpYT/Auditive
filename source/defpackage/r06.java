package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class r06 implements Executor {
    public final /* synthetic */ byte i;
    public final Object m;

    public r06() {
        this.i = (byte) 2;
        lt5 lt5Var = new lt5(Looper.getMainLooper());
        Looper.getMainLooper();
        this.m = lt5Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                ((Executor) obj).execute(new xd((Object) runnable, (byte) 16));
                break;
            case 1:
                ((Handler) ((dm0) obj).n).post(runnable);
                break;
            default:
                ((lt5) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ r06(Object obj, byte b) {
        this.i = b;
        this.m = obj;
    }
}
