package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gs7 extends WindowInsetsAnimation$Callback {
    public final hn0 a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public gs7(hn0 hn0Var) {
        super(hn0Var.i);
        this.d = new HashMap();
        this.a = hn0Var;
    }

    public final js7 a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap map = this.d;
        js7 js7Var = (js7) map.get(windowInsetsAnimation);
        if (js7Var == null) {
            js7Var = new js7(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                js7Var.a = new hs7(windowInsetsAnimation);
            }
            map.put(windowInsetsAnimation, js7Var);
        }
        return js7Var;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.d(a(windowInsetsAnimation));
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        a(windowInsetsAnimation);
        this.a.e();
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) list.get(size);
            js7 js7VarA = a(windowInsetsAnimation);
            js7VarA.a.e(windowInsetsAnimation.getFraction());
            this.c.add(js7VarA);
        }
        return this.a.f(xs7.c(windowInsets, null), this.b).b();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        bp7 bp7VarG = this.a.g(a(windowInsetsAnimation), new bp7(bounds));
        bp7VarG.getClass();
        d84.c();
        return d84.a(((c73) bp7VarG.m).d(), ((c73) bp7VarG.n).d());
    }
}
