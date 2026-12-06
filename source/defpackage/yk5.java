package defpackage;

import androidx.compose.runtime.MutableState;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yk5 implements MutableState, uz0 {
    public final /* synthetic */ MutableState i;
    public final lz0 m;

    public yk5(MutableState mutableState, lz0 lz0Var) {
        this.i = mutableState;
        this.m = lz0Var;
    }

    @Override // defpackage.uz0
    public final lz0 getCoroutineContext() {
        return this.m;
    }

    @Override // defpackage.fu6
    public final Object getValue() {
        return this.i.getValue();
    }

    @Override // androidx.compose.runtime.MutableState
    public final void setValue(Object obj) {
        this.i.setValue(obj);
    }
}
