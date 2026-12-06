package defpackage;

import android.os.Handler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class da1 extends jk6 {
    public final Object e = new Object();
    public final ExecutorService f = Executors.newFixedThreadPool(4, new ca1());
    public volatile Handler g;
}
