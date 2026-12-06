package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ko extends rc2 {
    public final /* synthetic */ to u;
    public final /* synthetic */ wo v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko(wo woVar, wo woVar2, to toVar) {
        super(woVar2);
        this.v = woVar;
        this.u = toVar;
    }

    @Override // defpackage.rc2
    public final il6 b() {
        return this.u;
    }

    @Override // defpackage.rc2
    public final boolean c() {
        wo woVar = this.v;
        if (woVar.getInternalPopup().b()) {
            return true;
        }
        woVar.q.n(no.b(woVar), no.a(woVar));
        return true;
    }
}
