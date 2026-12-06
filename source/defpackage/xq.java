package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xq implements Executor {
    public final /* synthetic */ byte i;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.i) {
            case 0:
                yq.r().e.f.execute(runnable);
                break;
            default:
                runnable.run();
                break;
        }
    }
}
