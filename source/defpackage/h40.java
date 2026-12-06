package defpackage;

import android.os.Build;
import androidx.work.impl.model.WorkSpec;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class h40 extends yv0 {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h40(bw0 bw0Var, byte b) {
        super(bw0Var);
        this.e = b;
    }

    @Override // defpackage.yv0
    public final boolean a(WorkSpec workSpec) {
        switch (this.e) {
            case 0:
                return workSpec.constraints.b;
            case 1:
                return workSpec.constraints.d;
            case 2:
                return workSpec.constraints.a == 2;
            case 3:
                int i = workSpec.constraints.a;
                if (i != 3) {
                    return Build.VERSION.SDK_INT >= 30 && i == 6;
                }
                return true;
            default:
                return workSpec.constraints.e;
        }
    }

    @Override // defpackage.yv0
    public final boolean b(Object obj) {
        boolean zBooleanValue;
        switch (this.e) {
            case 0:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 1:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 2:
                hs4 hs4Var = (hs4) obj;
                return (hs4Var.a && hs4Var.b) ? false : true;
            case 3:
                hs4 hs4Var2 = (hs4) obj;
                return !hs4Var2.a || hs4Var2.c;
            default:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
        }
        return !zBooleanValue;
    }
}
