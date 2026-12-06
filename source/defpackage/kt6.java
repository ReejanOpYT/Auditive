package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kt6 implements wz0, cy0 {
    public static final kt6 i = new kt6();

    @Override // defpackage.wz0
    public final wz0 getCallerFrame() {
        return null;
    }

    @Override // defpackage.cy0
    public final lz0 getContext() {
        return mt1.i;
    }

    @Override // defpackage.cy0
    public final void resumeWith(Object obj) {
        throw new IllegalStateException("Failed to capture stack frame. This is usually happens when a coroutine is running so the frame stack is changing quickly and the coroutine debug agent is unable to capture it concurrently. You may retry running your test to see this particular trace.");
    }
}
