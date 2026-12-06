package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jv7 implements cn3, qg2 {
    public final /* synthetic */ ot0 i;

    public jv7(ot0 ot0Var) {
        this.i = ot0Var;
    }

    @Override // defpackage.qg2
    public final hg2 a() {
        return new ug2(1, this.i, ot0.class, "scheduleFrameEndCallback", "scheduleFrameEndCallback(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/CancellationHandle;", 0);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof cn3) && (obj instanceof qg2)) {
            return a().equals(((qg2) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }
}
