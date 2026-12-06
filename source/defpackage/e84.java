package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class e84 {
    public static tm2 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public e84(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        ed0.l("The media router service must only be accessed on the application's main thread.");
    }

    public static tm2 c() {
        tm2 tm2Var = c;
        if (tm2Var != null) {
            return tm2Var;
        }
        ed0.l("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static e84 d(Context context) {
        if (context == null) {
            ed0.j("context must not be null");
            return null;
        }
        b();
        tm2 tm2Var = c;
        if (tm2Var == null) {
            tm2Var = new tm2(context.getApplicationContext());
            c = tm2Var;
        }
        ArrayList arrayList = tm2Var.h;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                e84 e84Var = new e84(context);
                arrayList.add(new WeakReference(e84Var));
                return e84Var;
            }
            e84 e84Var2 = (e84) ((WeakReference) arrayList.get(size)).get();
            if (e84Var2 == null) {
                arrayList.remove(size);
            } else if (e84Var2.a == context) {
                return e84Var2;
            }
        }
    }

    public static MediaSessionCompat$Token e() {
        tm2 tm2Var = c;
        if (tm2Var == null) {
            return null;
        }
        q84 q84Var = tm2Var.C;
        if (q84Var != null) {
            q84 q84Var2 = (q84) q84Var.m;
            if (q84Var2 != null) {
                return ((o84) q84Var2.m).c;
            }
            return null;
        }
        q84 q84Var3 = tm2Var.D;
        if (q84Var3 != null) {
            return ((o84) q84Var3.m).c;
        }
        return null;
    }

    public static c84 f() {
        b();
        return c().h();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        return c().u == null || (bundle = Bundle.EMPTY) == null || bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true);
    }

    public static void i(jz5 jz5Var) {
        b();
        c64 c64Var = c().r;
        if (c64Var == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        k3.y(c64Var.i, jz5Var != null ? k3.A(jz5Var) : null);
    }

    public static void j(int i) {
        if (i < 0 || i > 3) {
            ed0.j("Unsupported reason to unselect route");
            return;
        }
        b();
        tm2 tm2VarC = c();
        c84 c84VarC = tm2VarC.c();
        if (tm2VarC.h() != c84VarC) {
            tm2VarC.k(c84VarC, i, true);
        }
    }

    public final void a(w74 w74Var, x74 x74Var, int i) {
        y74 y74Var;
        w74 w74Var2;
        if (w74Var == null) {
            ed0.j("selector must not be null");
            return;
        }
        if (x74Var == null) {
            ed0.j("callback must not be null");
            return;
        }
        b();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((y74) arrayList.get(i2)).b == x74Var) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            y74Var = new y74(this, x74Var);
            arrayList.add(y74Var);
        } else {
            y74Var = (y74) arrayList.get(i2);
        }
        boolean z2 = true;
        if (i != y74Var.d) {
            y74Var.d = i;
            z = true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if ((i & 1) != 0) {
            z = true;
        }
        y74Var.e = jElapsedRealtime;
        w74 w74Var3 = y74Var.c;
        w74Var3.a();
        w74Var.a();
        if (w74Var3.b.containsAll(w74Var.b)) {
            z2 = z;
        } else {
            w74 w74Var4 = y74Var.c;
            if (w74Var4 == null) {
                ed0.j("selector must not be null");
                return;
            }
            w74Var4.a();
            ArrayList<String> arrayList2 = !w74Var4.b.isEmpty() ? new ArrayList<>(w74Var4.b) : null;
            ArrayList<String> arrayListC = w74Var.c();
            if (!arrayListC.isEmpty()) {
                for (String str : arrayListC) {
                    if (str == null) {
                        ed0.j("category must not be null");
                        return;
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    ArrayList<String> arrayList3 = arrayList2;
                    if (!arrayList2.contains(str)) {
                        arrayList3.add(str);
                    }
                    arrayList2 = arrayList3;
                }
            }
            if (arrayList2 == null) {
                w74Var2 = w74.c;
            } else {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList2);
                w74Var2 = new w74(bundle, arrayList2);
            }
            y74Var.c = w74Var2;
        }
        if (z2) {
            c().m();
        }
    }

    public final void h(x74 x74Var) {
        if (x74Var == null) {
            ed0.j("callback must not be null");
            return;
        }
        b();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (((y74) arrayList.get(i)).b == x74Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            arrayList.remove(i);
            c().m();
        }
    }
}
