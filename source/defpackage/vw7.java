package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vw7 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ List m;
    public final /* synthetic */ gg2 n;

    public /* synthetic */ vw7(gg2 gg2Var, List list, byte b) {
        this.i = b;
        this.n = gg2Var;
        this.m = list;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        List list = this.m;
        gg2 gg2Var = this.n;
        switch (b) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                return ((o96) gg2Var).invoke(Integer.valueOf(iIntValue), list.get(iIntValue));
            default:
                int iIntValue2 = ((Number) obj).intValue();
                return ((o96) gg2Var).invoke(Integer.valueOf(iIntValue2), list.get(iIntValue2));
        }
    }
}
