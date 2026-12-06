package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ru2 {
    public final gg2 a;
    public final /* synthetic */ byte b;

    public ru2(gg2 gg2Var, byte b) {
        this.b = b;
        this.a = gg2Var;
    }

    public final float a(float f, sh3 sh3Var, sh3 sh3Var2) {
        switch (this.b) {
            case 0:
                return Float.intBitsToFloat((int) (sh3Var2.J(sh3Var, (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (Float.floatToRawIntBits(((int) (sh3Var.n() >> 32)) / 2.0f) << 32)) & 4294967295L));
            default:
                return Float.intBitsToFloat((int) (sh3Var2.J(sh3Var, (((long) Float.floatToRawIntBits(((int) (sh3Var.n() & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32)) >> 32));
        }
    }
}
