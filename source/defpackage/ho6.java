package defpackage;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class ho6 {
    public static final ph h = new ph(19);
    public static final ph i = new ph(20);
    public final /* synthetic */ byte a;
    public int b;
    public int c;
    public int d;
    public int e;
    public final Object f;
    public final Object g;

    public ho6(int i2) {
        this.a = (byte) 1;
        this.b = i2;
        if (i2 <= 0) {
            ed0.j("maxSize <= 0");
            throw null;
        }
        this.f = new ud3((byte) 1);
        this.g = new b98((byte) 20);
    }

    public void a(int i2, float f) {
        go6 go6Var;
        go6[] go6VarArr = (go6[]) this.g;
        ArrayList arrayList = (ArrayList) this.f;
        if (this.b != 1) {
            Collections.sort(arrayList, h);
            this.b = 1;
        }
        int i3 = this.e;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.e = i4;
            go6Var = go6VarArr[i4];
        } else {
            go6Var = new go6();
        }
        int i5 = this.c;
        this.c = i5 + 1;
        go6Var.a = i5;
        go6Var.b = i2;
        go6Var.c = f;
        arrayList.add(go6Var);
        this.d += i2;
        while (true) {
            int i6 = this.d;
            if (i6 <= 2000) {
                return;
            }
            int i7 = i6 - 2000;
            go6 go6Var2 = (go6) arrayList.get(0);
            int i8 = go6Var2.b;
            if (i8 <= i7) {
                this.d -= i8;
                arrayList.remove(0);
                int i9 = this.e;
                if (i9 < 5) {
                    this.e = i9 + 1;
                    go6VarArr[i9] = go6Var2;
                }
            } else {
                go6Var2.b = i8 - i7;
                this.d -= i7;
            }
        }
    }

    public void b() {
        View view = (View) oj5.f((ArrayList) this.f, 1);
        mt6 mt6Var = (mt6) view.getLayoutParams();
        this.c = ((StaggeredGridLayoutManager) this.g).q.d(view);
        mt6Var.getClass();
    }

    public void c() {
        ((ArrayList) this.f).clear();
        this.b = Integer.MIN_VALUE;
        this.c = Integer.MIN_VALUE;
        this.d = 0;
    }

    public void d(Object obj, Object obj2, Object obj3) {
        obj.getClass();
        obj2.getClass();
    }

    public int e() {
        boolean z = ((StaggeredGridLayoutManager) this.g).v;
        ArrayList arrayList = (ArrayList) this.f;
        return z ? g(arrayList.size() - 1, -1) : g(0, arrayList.size());
    }

    public int f() {
        boolean z = ((StaggeredGridLayoutManager) this.g).v;
        ArrayList arrayList = (ArrayList) this.f;
        return z ? g(0, arrayList.size()) : g(arrayList.size() - 1, -1);
    }

    public int g(int i2, int i3) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.g;
        int iM = staggeredGridLayoutManager.q.m();
        int i4 = staggeredGridLayoutManager.q.i();
        int i5 = i3 > i2 ? 1 : -1;
        while (i2 != i3) {
            View view = (View) ((ArrayList) this.f).get(i2);
            int iG = staggeredGridLayoutManager.q.g(view);
            int iD = staggeredGridLayoutManager.q.d(view);
            boolean z = iG <= i4;
            boolean z2 = iD >= iM;
            if (z && z2 && (iG < iM || iD > i4)) {
                return fs5.G(view);
            }
            i2 += i5;
        }
        return -1;
    }

    public Object h(Object obj) {
        synchronized (((b98) this.g)) {
            Object obj2 = ((ud3) this.f).a.get(obj);
            if (obj2 != null) {
                this.d++;
                return obj2;
            }
            this.e++;
            return null;
        }
    }

    public int i(int i2) {
        int i3 = this.c;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        if (((ArrayList) this.f).size() == 0) {
            return i2;
        }
        b();
        return this.c;
    }

    public View j(int i2, int i3) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.g;
        ArrayList arrayList = (ArrayList) this.f;
        View view = null;
        if (i3 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.v && fs5.G(view2) >= i2) || ((!staggeredGridLayoutManager.v && fs5.G(view2) <= i2) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            View view3 = (View) arrayList.get(i4);
            if ((staggeredGridLayoutManager.v && fs5.G(view3) <= i2) || ((!staggeredGridLayoutManager.v && fs5.G(view3) >= i2) || !view3.hasFocusable())) {
                break;
            }
            i4++;
            view = view3;
        }
        return view;
    }

    public float k() {
        ArrayList arrayList = (ArrayList) this.f;
        if (this.b != 0) {
            Collections.sort(arrayList, i);
            this.b = 0;
        }
        float f = 0.5f * this.d;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            go6 go6Var = (go6) arrayList.get(i3);
            i2 += go6Var.b;
            if (i2 >= f) {
                return go6Var.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((go6) oj5.f(arrayList, 1)).c;
    }

    public int l(int i2) {
        ArrayList arrayList = (ArrayList) this.f;
        int i3 = this.b;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        if (arrayList.size() == 0) {
            return i2;
        }
        View view = (View) arrayList.get(0);
        mt6 mt6Var = (mt6) view.getLayoutParams();
        this.b = ((StaggeredGridLayoutManager) this.g).q.g(view);
        mt6Var.getClass();
        return this.b;
    }

    public Object m(Object obj, Object obj2) {
        Object objPut;
        obj.getClass();
        synchronized (((b98) this.g)) {
            this.c += o(obj, obj2);
            objPut = ((ud3) this.f).a.put(obj, obj2);
            if (objPut != null) {
                this.c -= o(obj, objPut);
            }
        }
        if (objPut != null) {
            d(obj, objPut, obj2);
        }
        q(this.b);
        return objPut;
    }

    public Object n(Object obj) {
        Object objRemove;
        synchronized (((b98) this.g)) {
            objRemove = ((ud3) this.f).a.remove(obj);
            if (objRemove != null) {
                this.c -= o(obj, objRemove);
            }
        }
        if (objRemove != null) {
            d(obj, objRemove, null);
        }
        return objRemove;
    }

    public int o(Object obj, Object obj2) {
        int iP = p(obj, obj2);
        if (iP >= 0) {
            return iP;
        }
        throw new IllegalStateException("Negative size: " + obj + '=' + obj2);
    }

    public int p(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        return 1;
    }

    public void q(int i2) {
        Object key;
        Object value;
        while (true) {
            synchronized (((b98) this.g)) {
                try {
                    if (this.c < 0 || (((ud3) this.f).a.isEmpty() && this.c != 0)) {
                        break;
                    }
                    if (this.c > i2 && !((ud3) this.f).a.isEmpty()) {
                        Set setEntrySet = ((ud3) this.f).a.entrySet();
                        setEntrySet.getClass();
                        Map.Entry entry = (Map.Entry) on0.l0(setEntrySet);
                        if (entry == null) {
                            return;
                        }
                        key = entry.getKey();
                        value = entry.getValue();
                        ud3 ud3Var = (ud3) this.f;
                        key.getClass();
                        ud3Var.a.remove(key);
                        this.c -= o(key, value);
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
            d(key, value, null);
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }

    public String toString() {
        String str;
        switch (this.a) {
            case 1:
                synchronized (((b98) this.g)) {
                    try {
                        int i2 = this.d;
                        int i3 = this.e + i2;
                        str = "LruCache[maxSize=" + this.b + ",hits=" + this.d + ",misses=" + this.e + ",hitRate=" + (i3 != 0 ? (i2 * 100) / i3 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public ho6() {
        this.a = (byte) 0;
        this.g = new go6[5];
        this.f = new ArrayList();
        this.b = -1;
    }

    public ho6(StaggeredGridLayoutManager staggeredGridLayoutManager, int i2) {
        this.a = (byte) 2;
        this.g = staggeredGridLayoutManager;
        this.f = new ArrayList();
        this.b = Integer.MIN_VALUE;
        this.c = Integer.MIN_VALUE;
        this.d = 0;
        this.e = i2;
    }
}
