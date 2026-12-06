package defpackage;

import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ut4 {
    public final f56 a;
    public final gg2 b;
    public jc1 c;
    public boolean d;
    public final m71 e = new m71((byte) 2);

    public ut4(f56 f56Var, gg2 gg2Var, jc1 jc1Var) {
        this.a = f56Var;
        this.b = gg2Var;
        this.c = jc1Var;
    }

    public static void a(gh5 gh5Var) {
        List list = gh5Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((nh5) list.get(i)).a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(gg2 gg2Var, dy0 dy0Var) {
        st4 st4Var;
        if (dy0Var instanceof st4) {
            st4Var = (st4) dy0Var;
            int i = st4Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                st4Var.n = i - Integer.MIN_VALUE;
            } else {
                st4Var = new st4(this, dy0Var);
            }
        } else {
            st4Var = new st4(this, dy0Var);
        }
        Object obj = st4Var.i;
        int i2 = st4Var.n;
        byte b = 0;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(obj);
            this.d = true;
            tt4 tt4Var = new tt4(this, gg2Var, cy0Var, b);
            st4Var.n = 1;
            Object objY = tl6.y(tt4Var, st4Var);
            vz0 vz0Var = vz0.i;
            if (objY == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(obj);
        }
        this.d = false;
        return Unit.a;
    }
}
