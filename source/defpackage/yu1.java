package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yu1 extends ig3 implements sf2 {
    public final /* synthetic */ byte m;
    public final /* synthetic */ sf2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yu1(sf2 sf2Var, byte b) {
        super(1);
        this.m = b;
        this.n = sf2Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.m;
        sf2 sf2Var = this.n;
        switch (b) {
            case 0:
                return new c83(((long) ((Number) sf2Var.invoke(Integer.valueOf((int) (((j83) obj).a >> 32)))).intValue()) << 32);
            case 1:
                return new c83(((long) ((Number) sf2Var.invoke(Integer.valueOf((int) (((j83) obj).a & 4294967295L)))).intValue()) & 4294967295L);
            case 2:
                return new c83(((long) ((Number) sf2Var.invoke(Integer.valueOf((int) (((j83) obj).a >> 32)))).intValue()) << 32);
            default:
                return new c83(((long) ((Number) sf2Var.invoke(Integer.valueOf((int) (((j83) obj).a & 4294967295L)))).intValue()) & 4294967295L);
        }
    }
}
