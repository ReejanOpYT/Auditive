package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fm6 extends Thread {
    public final /* synthetic */ gm6 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm6(gm6 gm6Var) {
        super("ExoPlayer:SimpleDecoder");
        this.i = gm6Var;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (this.i.j());
    }
}
