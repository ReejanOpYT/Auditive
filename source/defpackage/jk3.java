package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jk3 extends em5 implements ze3 {
    public final /* synthetic */ byte i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jk3(Object obj, Class cls, String str, String str2, int i, byte b) {
        super(obj, cls, str, str2, i);
        this.i = b;
    }

    @Override // defpackage.qf2
    public final Object b() {
        return get();
    }

    @Override // defpackage.ze3
    public final Object get() {
        switch (this.i) {
            case 0:
                return ((fu6) this.receiver).getValue();
            case 1:
                return ((fu6) this.receiver).getValue();
            case 2:
                return this.receiver.getClass().getSimpleName();
            case 3:
                return ((fu6) this.receiver).getValue();
            case 4:
                return ((s85) this.receiver).d;
            default:
                return ((fu6) this.receiver).getValue();
        }
    }
}
