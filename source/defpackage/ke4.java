package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface ke4 extends me4 {
    @Override // defpackage.me4
    default boolean all(sf2 sf2Var) {
        return ((Boolean) sf2Var.invoke(this)).booleanValue();
    }

    @Override // defpackage.me4
    default Object foldIn(Object obj, gg2 gg2Var) {
        return gg2Var.invoke(obj, this);
    }
}
