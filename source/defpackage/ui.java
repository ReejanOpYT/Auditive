package defpackage;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ui implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ vi i;

    public ui(vi viVar) {
        this.i = viVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.i.o.removeCallbacks(this);
        this.i.i0();
        vi viVar = this.i;
        synchronized (viVar.p) {
            if (viVar.u) {
                viVar.u = false;
                ArrayList arrayList = viVar.r;
                viVar.r = viVar.s;
                viVar.s = arrayList;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) arrayList.get(i)).doFrame(j);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.i.i0();
        vi viVar = this.i;
        synchronized (viVar.p) {
            if (viVar.r.isEmpty()) {
                viVar.n.removeFrameCallback(this);
                viVar.u = false;
            }
        }
    }
}
