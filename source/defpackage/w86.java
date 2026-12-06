package defpackage;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w86 {
    public static final cr4 a = yr1.B;

    public static final boolean a(gh5 gh5Var) {
        MotionEvent motionEventA;
        List list = gh5Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((nh5) list.get(i)).i != 2) {
                MotionEvent motionEventA2 = gh5Var.a();
                if ((motionEventA2 == null || !motionEventA2.isFromSource(8194)) && ((motionEventA = gh5Var.a()) == null || !motionEventA.isFromSource(1048584))) {
                    return false;
                }
            }
        }
        return true;
    }
}
