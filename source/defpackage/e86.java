package defpackage;

import android.content.Context;
import android.widget.Toast;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class e86 implements qf2 {
    public final /* synthetic */ f83 i;
    public final /* synthetic */ int m;
    public final /* synthetic */ sx3 n;
    public final /* synthetic */ sf2 o;
    public final /* synthetic */ dp2 p;
    public final /* synthetic */ Context q;
    public final /* synthetic */ String r;

    public e86(f83 f83Var, int i, sx3 sx3Var, sf2 sf2Var, dp2 dp2Var, Context context, String str) {
        this.i = f83Var;
        this.m = i;
        this.n = sx3Var;
        this.o = sf2Var;
        this.p = dp2Var;
        this.q = context;
        this.r = str;
    }

    @Override // defpackage.qf2
    public final Object b() {
        int size = this.n.b.size();
        f83 f83Var = this.i;
        f83Var.getClass();
        int i = this.m;
        if (i >= 0 && i < size) {
            if (f83Var.isEmpty()) {
                f83Var = new f83(i, i, 1);
            } else {
                int i2 = f83Var.i;
                int i3 = f83Var.m;
                int i4 = (i3 - i2) + 1;
                if (i == i2 && i4 > 1) {
                    f83Var = new f83(i2 + 1, i3, 1);
                } else if (i == i3 && i4 > 1) {
                    f83Var = new f83(i2, i3 - 1, 1);
                } else if (i != i2 || i4 != 1) {
                    int i5 = i2 - 1;
                    dp2 dp2Var = this.p;
                    Context context = this.q;
                    String str = this.r;
                    if (i == i5) {
                        if (i4 >= 5) {
                            ((k75) dp2Var).a(0);
                            Toast.makeText(context, str, 0).show();
                        } else {
                            f83Var = new f83(i, i3, 1);
                        }
                    } else if (i != i3 + 1) {
                        f83Var = new f83(i, i, 1);
                    } else if (i4 >= 5) {
                        ((k75) dp2Var).a(0);
                        Toast.makeText(context, str, 0).show();
                    } else {
                        f83Var = new f83(i2, i, 1);
                    }
                }
            }
        }
        this.o.invoke(f83Var);
        return Unit.a;
    }
}
