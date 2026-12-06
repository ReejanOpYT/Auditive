package defpackage;

import android.content.Context;
import com.auditive.app.R;
import kotlin.Unit;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tr0 implements jg2 {
    public final /* synthetic */ byte i;

    public /* synthetic */ tr0(byte b) {
        this.i = b;
    }

    @Override // defpackage.jg2
    public final Object g(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.i) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ct0 ct0Var = (ct0) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((ik) obj).getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= ((dh2) ct0Var).g(zBooleanValue) ? 32 : 16;
                }
                dh2 dh2Var = (dh2) ct0Var;
                if (dh2Var.S(iIntValue & 1, (iIntValue & Token.TARGET) != 144)) {
                    b13.a(zBooleanValue ? fd1.G() : ec1.e0(), ej6.q(R.string.player_play_pause_cd, dh2Var), kn6.d(je4.a, 1.0f), 0L, dh2Var, 384, 8);
                } else {
                    dh2Var.V();
                }
                return Unit.a;
            default:
                return new z75((lz0) obj, (Context) obj2, (n86) obj3, (ms3) obj4);
        }
    }
}
