package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nx4 extends le4 implements h24 {
    public sf2 i;
    public long m;

    @Override // defpackage.h24
    public final void a(long j) {
        if (j83.a(this.m, j)) {
            return;
        }
        this.i.invoke(new j83(j));
        this.m = j;
    }

    @Override // defpackage.le4
    public final boolean getShouldAutoInvalidate() {
        return true;
    }
}
