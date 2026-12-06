package defpackage;

import java.util.function.IntConsumer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nm implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ int m;
    public final /* synthetic */ Object n;

    public /* synthetic */ nm(Object obj, int i, byte b) {
        this.i = b;
        this.n = obj;
        this.m = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tw twVar;
        byte b = this.i;
        int i = this.m;
        Object obj = this.n;
        switch (b) {
            case 0:
                ((IntConsumer) obj).accept(i);
                break;
            default:
                jx jxVar = ((ix) obj).b;
                if (i == -3 || i == -2) {
                    if (i != -2 && ((twVar = jxVar.d) == null || twVar.i != 1)) {
                        jxVar.c(3);
                    } else {
                        ly1 ly1Var = jxVar.c;
                        if (ly1Var != null) {
                            oy1 oy1Var = ly1Var.a;
                            boolean zV = oy1Var.v();
                            oy1Var.d0(0, zV ? 2 : 1, zV);
                        }
                        jxVar.c(2);
                    }
                } else if (i == -1) {
                    ly1 ly1Var2 = jxVar.c;
                    if (ly1Var2 != null) {
                        oy1 oy1Var2 = ly1Var2.a;
                        boolean zV2 = oy1Var2.v();
                        oy1Var2.d0(-1, zV2 ? 2 : 1, zV2);
                    }
                    jxVar.a();
                } else if (i == 1) {
                    jxVar.c(1);
                    ly1 ly1Var3 = jxVar.c;
                    if (ly1Var3 != null) {
                        oy1 oy1Var3 = ly1Var3.a;
                        oy1Var3.d0(1, 1, oy1Var3.v());
                    }
                } else {
                    gn4.w(i, "Unknown focus change type: ", "AudioFocusManager");
                }
                break;
        }
    }
}
