package defpackage;

import java.util.LinkedHashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dj5 extends uy6 implements gg2 {
    public final /* synthetic */ byte i;
    public boolean m;
    public /* synthetic */ Object n;
    public final /* synthetic */ gg2 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dj5(gg2 gg2Var, cy0 cy0Var, byte b) {
        super(2, cy0Var);
        this.i = b;
        this.o = gg2Var;
    }

    @Override // defpackage.s20
    public final cy0 create(Object obj, cy0 cy0Var) {
        byte b = this.i;
        gg2 gg2Var = this.o;
        switch (b) {
            case 0:
                dj5 dj5Var = new dj5(gg2Var, cy0Var, (byte) 0);
                dj5Var.n = obj;
                return dj5Var;
            case 1:
                dj5 dj5Var2 = new dj5(gg2Var, cy0Var, (byte) 1);
                dj5Var2.n = obj;
                return dj5Var2;
            default:
                dj5 dj5Var3 = new dj5(gg2Var, cy0Var, (byte) 2);
                dj5Var3.n = obj;
                return dj5Var3;
        }
    }

    @Override // defpackage.gg2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.i;
        Unit unit = Unit.a;
        switch (b) {
            case 0:
                return ((dj5) create((fm4) obj, (cy0) obj2)).invokeSuspend(unit);
            case 1:
                return ((dj5) create((fm4) obj, (cy0) obj2)).invokeSuspend(unit);
            default:
                return ((dj5) create((uz0) obj, (cy0) obj2)).invokeSuspend(unit);
        }
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        byte b = this.i;
        gg2 gg2Var = this.o;
        vz0 vz0Var = vz0.i;
        switch (b) {
            case 0:
                boolean z = this.m;
                if (!z) {
                    mt.R(obj);
                    fm4 fm4Var = (fm4) this.n;
                    this.m = true;
                    obj = gg2Var.invoke(fm4Var, this);
                    if (obj == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (!z) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj);
                }
                fm4 fm4Var2 = (fm4) obj;
                fm4Var2.getClass();
                fm4Var2.b.a.set(true);
                return fm4Var2;
            case 1:
                boolean z2 = this.m;
                if (!z2) {
                    mt.R(obj);
                    fm4 fm4Var3 = new fm4(new LinkedHashMap(((fm4) this.n).a()), false);
                    this.n = fm4Var3;
                    this.m = true;
                    return gg2Var.invoke(fm4Var3, this) == vz0Var ? vz0Var : fm4Var3;
                }
                if (!z2) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fm4 fm4Var4 = (fm4) this.n;
                mt.R(obj);
                return fm4Var4;
            default:
                boolean z3 = this.m;
                if (!z3) {
                    mt.R(obj);
                    uz0 uz0Var = (uz0) this.n;
                    this.m = true;
                    if (gg2Var.invoke(uz0Var, this) == vz0Var) {
                        return vz0Var;
                    }
                } else {
                    if (!z3) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mt.R(obj);
                }
                return Unit.a;
        }
    }
}
