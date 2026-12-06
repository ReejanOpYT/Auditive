package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class t3 {
    public Object a;

    public /* synthetic */ t3(Object obj) {
        this.a = obj;
    }

    public static t3 a(boolean z, int i, int i2, int i3, int i4) {
        return new t3(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, false, z));
    }
}
