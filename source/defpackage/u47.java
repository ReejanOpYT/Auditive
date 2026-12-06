package defpackage;

import androidx.compose.runtime.MutableState;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u47 extends hm4 implements ze3 {
    @Override // defpackage.qf2
    public final Object b() {
        return get();
    }

    @Override // defpackage.wd0
    public final oe3 computeReflected() {
        dt5.a.getClass();
        return this;
    }

    @Override // defpackage.ze3
    public final Object get() {
        return ((MutableState) this.receiver).getValue();
    }
}
