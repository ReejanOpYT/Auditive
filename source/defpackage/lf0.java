package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lf0 extends uy6 implements sf2 {
    public boolean i;
    public final /* synthetic */ pf0 m;
    public final /* synthetic */ String n;
    public final /* synthetic */ String o;
    public final /* synthetic */ String p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lf0(pf0 pf0Var, String str, String str2, String str3, cy0 cy0Var) {
        super(1, cy0Var);
        this.m = pf0Var;
        this.n = str;
        this.o = str2;
        this.p = str3;
    }

    @Override // defpackage.s20
    public final cy0 create(cy0 cy0Var) {
        return new lf0(this.m, this.n, this.o, this.p, cy0Var);
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        return ((lf0) create((cy0) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        boolean z = this.i;
        if (z) {
            if (z) {
                mt.R(obj);
                return obj;
            }
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mt.R(obj);
        pf0 pf0Var = this.m;
        sf2[] sf2VarArr = {new kf0(pf0Var, this.n, this.o, this.p, null, (byte) 0), new kf0(this.m, this.n, this.o, this.p, null, (byte) 1), new kf0(this.m, this.n, this.o, this.p, null, (byte) 2)};
        jf0 jf0Var = new jf0(this.n, this.o, this.p, (byte) 0);
        this.i = true;
        gt5 gt5Var = pf0.e;
        Object objC = pf0Var.c(sf2VarArr, jf0Var, this);
        vz0 vz0Var = vz0.i;
        return objC == vz0Var ? vz0Var : objC;
    }
}
