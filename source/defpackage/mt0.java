package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mt0 {
    public final f44 a;

    public mt0(f44 f44Var) {
        this.a = f44Var;
    }

    public final void a() throws xn7 {
        try {
            ((mt0) Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(f44.class).newInstance(this.a)).a();
        } catch (Exception e) {
            if (!(e instanceof xn7)) {
                throw new xn7(e);
            }
            int i = xn7.i;
        }
    }
}
