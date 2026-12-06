package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wa1 extends uz4 {
    public final nx0 a;
    public final long b;
    public final /* synthetic */ Object c;

    public wa1(nx0 nx0Var, Object obj) {
        this.c = obj;
        if (nx0Var == null) {
            nx0 nx0Var2 = jx0.a;
            nx0Var = jx0.b;
        }
        this.a = nx0Var;
        this.b = ((byte[]) obj).length;
    }

    @Override // defpackage.uz4
    public final byte[] a() {
        return (byte[]) this.c;
    }

    @Override // defpackage.wz4
    public final Long getContentLength() {
        return Long.valueOf(this.b);
    }

    @Override // defpackage.wz4
    public final nx0 getContentType() {
        return this.a;
    }
}
