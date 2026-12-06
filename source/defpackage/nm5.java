package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nm5 implements yl7 {
    public boolean a = false;
    public boolean b = false;
    public u42 c;
    public final mm5 d;

    public nm5(mm5 mm5Var) {
        this.d = mm5Var;
    }

    @Override // defpackage.yl7
    public final yl7 b(String str) {
        if (this.a) {
            throw new cu1("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
        this.d.e(this.c, str, this.b);
        return this;
    }

    @Override // defpackage.yl7
    public final yl7 c(boolean z) {
        if (this.a) {
            throw new cu1("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
        this.d.b(this.c, z ? 1 : 0, this.b);
        return this;
    }
}
