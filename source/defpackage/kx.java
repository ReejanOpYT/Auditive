package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kx {
    public boolean a;
    public boolean b;
    public boolean c;

    public final lx a() {
        if (this.a || !(this.b || this.c)) {
            return new lx(this);
        }
        ed0.l("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }
}
