package defpackage;

import kotlin.Unit;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ge3 extends cx5 implements ig2 {
    public boolean m;
    public /* synthetic */ u51 n;
    public final /* synthetic */ bm7 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge3(bm7 bm7Var, cy0 cy0Var) {
        super(3, cy0Var);
        this.o = bm7Var;
    }

    @Override // defpackage.ig2
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ge3 ge3Var = new ge3(this.o, (cy0) obj3);
        ge3Var.n = (u51) obj;
        return ge3Var.invokeSuspend(Unit.a);
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        bm7 bm7Var = this.o;
        bn bnVar = (bn) bm7Var.c;
        u51 u51Var = this.n;
        boolean z = this.m;
        if (!z) {
            mt.R(obj);
            byte bW = bnVar.w();
            if (bW == 1) {
                return bm7Var.f(true);
            }
            if (bW == 0) {
                return bm7Var.f(false);
            }
            if (bW != 6) {
                if (bW == 8) {
                    return bm7Var.c();
                }
                bn.n(bnVar, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.n = null;
            this.m = true;
            obj = bm7Var.d(u51Var, this);
            vz0 vz0Var = vz0.i;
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
        return (JsonElement) obj;
    }
}
