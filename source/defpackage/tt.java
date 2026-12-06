package defpackage;

import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tt implements s72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ s72 m;
    public final /* synthetic */ String n;

    public /* synthetic */ tt(s72 s72Var, String str, byte b) {
        this.i = b;
        this.m = s72Var;
        this.n = str;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.s72
    public final Object emit(Object obj, cy0 cy0Var) {
        st stVar;
        j92 j92Var;
        hb5 hb5Var;
        byte b = this.i;
        Unit unit = Unit.a;
        String str = this.n;
        s72 s72Var = this.m;
        vz0 vz0Var = vz0.i;
        switch (b) {
            case 0:
                if (cy0Var instanceof st) {
                    stVar = (st) cy0Var;
                    int i = stVar.m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        stVar.m = i - Integer.MIN_VALUE;
                    } else {
                        stVar = new st(this, cy0Var);
                    }
                } else {
                    stVar = new st(this, cy0Var);
                }
                Object obj2 = stVar.i;
                int i2 = stVar.m;
                if (i2 == 0) {
                    mt.R(obj2);
                    Object obj3 = ((Map) obj).get(str);
                    stVar.m = 1;
                    return s72Var.emit(obj3, stVar) == vz0Var ? vz0Var : unit;
                }
                if (i2 == 1) {
                    mt.R(obj2);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (cy0Var instanceof j92) {
                    j92Var = (j92) cy0Var;
                    int i3 = j92Var.m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        j92Var.m = i3 - Integer.MIN_VALUE;
                    } else {
                        j92Var = new j92(this, cy0Var);
                    }
                } else {
                    j92Var = new j92(this, cy0Var);
                }
                Object obj4 = j92Var.i;
                int i4 = j92Var.m;
                if (i4 == 0) {
                    mt.R(obj4);
                    Object obj5 = ((Map) obj).get(str);
                    j92Var.m = 1;
                    return s72Var.emit(obj5, j92Var) == vz0Var ? vz0Var : unit;
                }
                if (i4 == 1) {
                    mt.R(obj4);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (cy0Var instanceof hb5) {
                    hb5Var = (hb5) cy0Var;
                    int i5 = hb5Var.m;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        hb5Var.m = i5 - Integer.MIN_VALUE;
                    } else {
                        hb5Var = new hb5(this, cy0Var);
                    }
                } else {
                    hb5Var = new hb5(this, cy0Var);
                }
                Object obj6 = hb5Var.i;
                int i6 = hb5Var.m;
                if (i6 == 0) {
                    mt.R(obj6);
                    Object obj7 = ((Map) obj).get(str);
                    hb5Var.m = 1;
                    return s72Var.emit(obj7, hb5Var) == vz0Var ? vz0Var : unit;
                }
                if (i6 == 1) {
                    mt.R(obj6);
                    return unit;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
