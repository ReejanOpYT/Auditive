package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class a74 {
    public final Object a;
    public final byte b;

    public a74(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof c84) {
            this.b = (byte) 2;
        } else {
            cr4.m();
            throw null;
        }
    }
}
