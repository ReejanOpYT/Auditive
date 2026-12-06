package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class at1 implements zs1 {
    public final int i;
    public int m = -1;
    public int n = -1;

    public at1(int i) {
        this.i = i;
    }

    @Override // defpackage.zs1
    public final Object e() {
        return this;
    }

    @Override // defpackage.zs1
    public final boolean v(CharSequence charSequence, int i, int i2, sh7 sh7Var) {
        int i3 = this.i;
        if (i > i3 || i3 >= i2) {
            return i2 <= i3;
        }
        this.m = i;
        this.n = i2;
        return false;
    }
}
