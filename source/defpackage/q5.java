package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.glance.session.SessionWorker;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q5 extends ig3 implements qf2 {
    public static final q5 n;
    public static final q5 o;
    public static final q5 p;
    public static final q5 q;
    public static final q5 r;
    public static final q5 s;
    public static final q5 t;
    public static final q5 u;
    public static final q5 v;
    public static final q5 w;
    public final /* synthetic */ byte m;

    static {
        int i = 0;
        n = new q5(i, (byte) 0);
        o = new q5(i, (byte) 1);
        p = new q5(i, (byte) 2);
        q = new q5(i, (byte) 3);
        r = new q5(i, (byte) 4);
        s = new q5(i, (byte) 5);
        t = new q5(i, (byte) 6);
        u = new q5(i, (byte) 7);
        v = new q5(i, (byte) 8);
        w = new q5(i, (byte) 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(SessionWorker sessionWorker) {
        super(0);
        this.m = (byte) 11;
    }

    @Override // defpackage.qf2
    public final Object b() {
        switch (this.m) {
            case 0:
                return Integer.valueOf(uo5.m.d(2147418112) + 65536);
            case 1:
                return UUID.randomUUID().toString();
            case 2:
                throw new IllegalStateException("No default context");
            case 3:
                throw new IllegalStateException("No default glance id");
            case 4:
                throw new IllegalStateException("No default size");
            case 5:
                return null;
            case 6:
                return new Handler(Looper.getMainLooper());
            case 7:
                return Boolean.TRUE;
            case 8:
            case 9:
                return null;
            case 10:
                return new ki3(3);
            default:
                return be1.n();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q5(int i, byte b) {
        super(i);
        this.m = b;
    }
}
