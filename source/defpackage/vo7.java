package defpackage;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import com.auditive.app.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vo7 {
    public static WeakHashMap a;
    public static final ko7 b = new ko7();
    public static final lo7 c = new lo7();

    public static np7 a(View view) {
        WeakHashMap weakHashMap = a;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            a = weakHashMap;
        }
        np7 np7Var = (np7) weakHashMap.get(view);
        if (np7Var != null) {
            return np7Var;
        }
        np7 np7Var2 = new np7(view);
        a.put(view, np7Var2);
        return np7Var2;
    }

    public static void b(View view, xs7 xs7Var) {
        WindowInsets windowInsetsB = xs7Var.b();
        if (windowInsetsB != null) {
            WindowInsets windowInsetsA = Build.VERSION.SDK_INT >= 30 ? to7.a(view, windowInsetsB) : mo7.a(view, windowInsetsB);
            if (windowInsetsA.equals(windowInsetsB)) {
                return;
            }
            xs7.c(windowInsetsA, view);
        }
    }

    public static String[] c(yn ynVar) {
        return Build.VERSION.SDK_INT >= 31 ? uo7.a(ynVar) : (String[]) ynVar.getTag(R.id.tag_on_receive_content_mime_types);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static cx0 d(View view, cx0 cx0Var) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + cx0Var + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return uo7.b(view, cx0Var);
        }
        q77 q77Var = (q77) view.getTag(R.id.tag_on_receive_content_listener);
        lx4 lx4Var = b;
        if (q77Var == null) {
            if (view instanceof lx4) {
                lx4Var = (lx4) view;
            }
            return lx4Var.a(cx0Var);
        }
        cx0 cx0VarA = q77.a(view, cx0Var);
        if (cx0VarA == null) {
            return null;
        }
        if (view instanceof lx4) {
            lx4Var = (lx4) view;
        }
        return lx4Var.a(cx0VarA);
    }

    public static void e(View view, j3 j3Var) {
        if (j3Var == null && (so7.a(view) instanceof i3)) {
            j3Var = new j3();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(j3Var == null ? null : j3Var.m);
    }

    public static void f(View view, CharSequence charSequence) {
        ro7.d(view, charSequence);
        lo7 lo7Var = c;
        if (charSequence == null) {
            lo7Var.i.remove(view);
            view.removeOnAttachStateChangeListener(lo7Var);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(lo7Var);
        } else {
            lo7Var.i.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(lo7Var);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(lo7Var);
            }
        }
    }
}
