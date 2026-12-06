package kotlinx.coroutines.flow;

import defpackage.gu6;
import defpackage.nm4;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface MutableStateFlow extends gu6, nm4 {
    boolean c(Object obj, Object obj2);

    @Override // defpackage.gu6
    Object getValue();

    void setValue(Object obj);
}
