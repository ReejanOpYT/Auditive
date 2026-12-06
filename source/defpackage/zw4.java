package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zw4 implements OnBackAnimationCallback {
    public final /* synthetic */ sf2 a;
    public final /* synthetic */ sf2 b;
    public final /* synthetic */ qf2 c;
    public final /* synthetic */ qf2 d;

    public zw4(sf2 sf2Var, sf2 sf2Var2, qf2 qf2Var, qf2 qf2Var2) {
        this.a = sf2Var;
        this.b = sf2Var2;
        this.c = qf2Var;
        this.d = qf2Var2;
    }

    public final void onBackCancelled() {
        this.d.b();
    }

    public final void onBackInvoked() {
        this.c.b();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new f10(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new f10(backEvent));
    }
}
