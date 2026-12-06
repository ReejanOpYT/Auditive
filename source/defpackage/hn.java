package defpackage;

import android.view.ViewGroup;
import java.util.WeakHashMap;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hn implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ sn m;

    public /* synthetic */ hn(sn snVar, byte b) {
        this.i = b;
        this.m = snVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.i;
        sn snVar = this.m;
        byte b2 = 0;
        switch (b) {
            case 0:
                if ((snVar.d0 & 1) != 0) {
                    snVar.k(0);
                }
                if ((snVar.d0 & 4096) != 0) {
                    snVar.k(Token.ASSIGN_ADD);
                }
                snVar.c0 = false;
                snVar.d0 = 0;
                break;
            default:
                snVar.z.showAtLocation(snVar.y, 55, 0, 0);
                np7 np7Var = snVar.B;
                if (np7Var != null) {
                    np7Var.b();
                }
                if (snVar.D && (viewGroup = snVar.E) != null) {
                    WeakHashMap weakHashMap = vo7.a;
                    if (viewGroup.isLaidOut()) {
                        snVar.y.setAlpha(0.0f);
                        np7 np7VarA = vo7.a(snVar.y);
                        np7VarA.a(1.0f);
                        snVar.B = np7VarA;
                        np7VarA.d(new jn(this, b2));
                    }
                }
                snVar.y.setAlpha(1.0f);
                snVar.y.setVisibility(0);
                break;
        }
    }
}
