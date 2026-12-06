package defpackage;

import android.app.Activity;
import android.app.FragmentManager;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ev5 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, om3 om3Var) {
        om3Var.getClass();
        if (activity instanceof ym3) {
            ts0 ts0VarH = ((ym3) activity).h();
            if (ts0VarH instanceof an3) {
                ((an3) ts0VarH).z(om3Var);
            }
        }
    }

    public static void b(Activity activity) {
        gv5.a.Companion.getClass();
        activity.registerActivityLifecycleCallbacks(new gv5.a());
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new gv5(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
