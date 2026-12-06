package defpackage;

import android.text.Editable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ts1 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile ts1 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new ds6(cls, charSequence) : super.newEditable(charSequence);
    }
}
