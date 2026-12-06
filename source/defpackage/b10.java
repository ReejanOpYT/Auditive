package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class b10 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(b10.class, "notCompletedCount$volatile");
    public final cb1[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public b10(cb1[] cb1VarArr) {
        this.a = cb1VarArr;
        this.notCompletedCount$volatile = cb1VarArr.length;
    }
}
