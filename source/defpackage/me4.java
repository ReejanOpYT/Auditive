package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface me4 {
    boolean all(sf2 sf2Var);

    Object foldIn(Object obj, gg2 gg2Var);

    default me4 then(me4 me4Var) {
        return me4Var == je4.a ? this : new dp0(this, me4Var);
    }
}
