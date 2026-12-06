package defpackage;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ih1 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public /* synthetic */ ih1(Object obj, Object obj2, boolean z, byte b) {
        this.i = b;
        this.m = z;
        this.n = obj;
        this.o = obj2;
    }

    @Override // defpackage.qf2
    public final Object b() {
        switch (this.i) {
            case 0:
                boolean z = this.m;
                pb4 pb4Var = (pb4) this.n;
                String str = (String) this.o;
                if (z) {
                    u44 u44Var = (u44) pb4Var.m;
                    synchronized (((j98) u44Var.f)) {
                    }
                }
                return Unit.a;
            case 1:
                boolean z2 = this.m;
                Context context = (Context) this.n;
                MutableState mutableState = (MutableState) this.o;
                if (z2) {
                    f64 f64Var = (f64) mutableState.getValue();
                    if (f64Var != null) {
                        f64Var.performClick();
                    }
                } else {
                    Toast.makeText(context, "Chromecast requires Google Play services", 0).show();
                }
                return Unit.a;
            default:
                boolean z3 = this.m;
                sf2 sf2Var = (sf2) this.n;
                wx7 wx7Var = (wx7) this.o;
                if (!z3) {
                    sf2Var.invoke(wx7Var);
                }
                return Unit.a;
        }
    }
}
