package defpackage;

import android.net.Uri;
import androidx.compose.runtime.MutableState;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pj1 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ sz3 m;
    public final /* synthetic */ MutableState n;
    public final /* synthetic */ MutableState o;

    public /* synthetic */ pj1(sz3 sz3Var, MutableState mutableState, MutableState mutableState2, byte b) {
        this.i = b;
        this.m = sz3Var;
        this.n = mutableState;
        this.o = mutableState2;
    }

    @Override // defpackage.qf2
    public final Object b() throws Exception {
        Object dx5Var;
        byte b = this.i;
        Unit unit = Unit.a;
        MutableState mutableState = this.o;
        MutableState mutableState2 = this.n;
        sz3 sz3Var = this.m;
        switch (b) {
            case 0:
                mutableState2.setValue(Boolean.FALSE);
                try {
                    dx5Var = Uri.parse((String) mutableState.getValue());
                } catch (Throwable th) {
                    dx5Var = new dx5(th);
                }
                if (dx5Var instanceof dx5) {
                    dx5Var = null;
                }
                sz3Var.N(dx5Var);
                break;
            default:
                mutableState2.setValue(Boolean.TRUE);
                mutableState.setValue(Boolean.FALSE);
                sz3Var.N(new String[]{"image/*"});
                break;
        }
        return unit;
    }
}
