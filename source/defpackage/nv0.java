package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nv0 {
    public static final pl4 a;

    static {
        zx5 zx5Var = mo0.e;
        int i = zx5Var.c;
        kv0 kv0Var = new kv0(zx5Var, zx5Var, 1);
        int i2 = zx5Var.c;
        tw4 tw4Var = mo0.x;
        int i3 = (tw4Var.c << 6) | i2;
        mv0 mv0Var = new mv0(zx5Var, tw4Var, 0);
        int i4 = (i2 << 6) | tw4Var.c;
        mv0 mv0Var2 = new mv0(tw4Var, zx5Var, 0);
        pl4 pl4Var = b83.a;
        pl4 pl4Var2 = new pl4();
        pl4Var2.i(i | (i << 6), kv0Var);
        pl4Var2.i(i3, mv0Var);
        pl4Var2.i(i4, mv0Var2);
        a = pl4Var2;
    }
}
