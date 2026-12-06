package defpackage;

import android.os.Handler;
import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ft1 extends ls1 implements Runnable {
    public final WeakReference i;

    public ft1(EditText editText) {
        this.i = new WeakReference(editText);
    }

    @Override // defpackage.ls1
    public final void b() {
        Handler handler;
        EditText editText = (EditText) this.i.get();
        if (editText == null || (handler = editText.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        gt1.a((EditText) this.i.get(), 1);
    }
}
