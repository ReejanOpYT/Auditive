package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xu1 extends ig3 implements sf2 {
    public final /* synthetic */ byte m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xu1(int i, byte b) {
        super(i);
        this.m = b;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        switch (this.m) {
            case 0:
                return new j83((((long) ((int) (((j83) obj).a >> 32))) << 32) | (((long) 0) & 4294967295L));
            default:
                return new j83((((long) ((int) (((j83) obj).a & 4294967295L))) & 4294967295L) | (((long) 0) << 32));
        }
    }
}
