package defpackage;

import androidx.compose.runtime.MutableState;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface ml4 extends MutableState, fu6 {
    @Override // defpackage.fu6
    default Object getValue() {
        return Float.valueOf(((n35) this).k());
    }

    @Override // androidx.compose.runtime.MutableState
    default void setValue(Object obj) {
        ((n35) this).l(((Number) obj).floatValue());
    }
}
