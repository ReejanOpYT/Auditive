package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class r63 implements cy0 {
    public final lz0 i;
    public final /* synthetic */ me0 m;

    public r63(me0 me0Var) {
        this.m = me0Var;
        this.i = me0Var.p;
    }

    @Override // defpackage.cy0
    public final lz0 getContext() {
        return this.i;
    }

    @Override // defpackage.cy0
    public final void resumeWith(Object obj) {
        this.m.resumeWith(obj);
    }
}
