package defpackage;

import java.util.ListIterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ww4 extends ig3 implements sf2 {
    public final /* synthetic */ byte m;
    public final /* synthetic */ dx4 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ww4(dx4 dx4Var, byte b) {
        super(1);
        this.m = b;
        this.n = dx4Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0066  */
    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        vw4 vw4Var;
        byte b = this.m;
        Unit unit = Unit.a;
        Object obj2 = null;
        dx4 dx4Var = this.n;
        switch (b) {
            case 0:
                f10 f10Var = (f10) obj;
                f10Var.getClass();
                hr hrVar = dx4Var.b;
                ListIterator listIterator = hrVar.listIterator(hrVar.a());
                while (listIterator.hasPrevious()) {
                    Object objPrevious = listIterator.previous();
                    if (((vw4) objPrevious).a) {
                        obj2 = objPrevious;
                        vw4Var = (vw4) obj2;
                        if (dx4Var.c != null) {
                            dx4Var.b();
                        }
                        dx4Var.c = vw4Var;
                        if (vw4Var != null) {
                            vw4Var.d(f10Var);
                        }
                        break;
                    }
                }
                vw4Var = (vw4) obj2;
                if (dx4Var.c != null) {
                    dx4Var.b();
                }
                dx4Var.c = vw4Var;
                if (vw4Var != null) {
                    vw4Var.d(f10Var);
                }
                break;
            default:
                f10 f10Var2 = (f10) obj;
                f10Var2.getClass();
                vw4 vw4Var2 = dx4Var.c;
                if (vw4Var2 == null) {
                    hr hrVar2 = dx4Var.b;
                    ListIterator listIterator2 = hrVar2.listIterator(hrVar2.a());
                    while (listIterator2.hasPrevious()) {
                        Object objPrevious2 = listIterator2.previous();
                        if (((vw4) objPrevious2).a) {
                            obj2 = objPrevious2;
                            vw4Var2 = (vw4) obj2;
                        }
                    }
                    vw4Var2 = (vw4) obj2;
                }
                if (vw4Var2 != null) {
                    vw4Var2.c(f10Var2);
                }
                break;
        }
        return unit;
    }
}
