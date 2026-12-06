package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface f24 extends ma3 {
    e24 V(int i, int i2, Map map, sf2 sf2Var, sf2 sf2Var2);

    default e24 y(int i, int i2, Map map, sf2 sf2Var) {
        return V(i, i2, map, null, sf2Var);
    }
}
