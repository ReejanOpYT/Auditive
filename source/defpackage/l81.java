package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l81 extends cs5 {
    public static TimeInterpolator s;
    public boolean g;
    public ArrayList h;
    public ArrayList i;
    public ArrayList j;
    public ArrayList k;
    public ArrayList l;
    public ArrayList m;
    public ArrayList n;
    public ArrayList o;
    public ArrayList p;
    public ArrayList q;
    public ArrayList r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((ss5) arrayList.get(size)).a.animate().cancel();
        }
    }

    @Override // defpackage.cs5
    public final boolean a(ss5 ss5Var, ss5 ss5Var2, n02 n02Var, n02 n02Var2) {
        int i;
        int i2;
        int i3 = n02Var.b;
        int i4 = n02Var.c;
        if (ss5Var2.n()) {
            int i5 = n02Var.b;
            i2 = n02Var.c;
            i = i5;
        } else {
            i = n02Var2.b;
            i2 = n02Var2.c;
        }
        if (ss5Var == ss5Var2) {
            return g(ss5Var, i3, i4, i, i2);
        }
        View view = ss5Var.a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        l(ss5Var);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = ss5Var2.a;
        l(ss5Var2);
        view2.setTranslationX(-((int) ((i - i3) - translationX)));
        view2.setTranslationY(-((int) ((i2 - i4) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.k;
        j81 j81Var = new j81();
        j81Var.a = ss5Var;
        j81Var.b = ss5Var2;
        j81Var.c = i3;
        j81Var.d = i4;
        j81Var.e = i;
        j81Var.f = i2;
        arrayList.add(j81Var);
        return true;
    }

    @Override // defpackage.cs5
    public final void d(ss5 ss5Var) {
        ArrayList arrayList = this.l;
        ArrayList arrayList2 = this.m;
        ArrayList arrayList3 = this.n;
        View view = ss5Var.a;
        view.animate().cancel();
        ArrayList arrayList4 = this.j;
        int size = arrayList4.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((k81) arrayList4.get(size)).a == ss5Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(ss5Var);
                arrayList4.remove(size);
            }
        }
        j(this.k, ss5Var);
        if (this.h.remove(ss5Var)) {
            view.setAlpha(1.0f);
            c(ss5Var);
        }
        if (this.i.remove(ss5Var)) {
            view.setAlpha(1.0f);
            c(ss5Var);
        }
        for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList5 = (ArrayList) arrayList3.get(size2);
            j(arrayList5, ss5Var);
            if (arrayList5.isEmpty()) {
                arrayList3.remove(size2);
            }
        }
        for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList6 = (ArrayList) arrayList2.get(size3);
            for (int size4 = arrayList6.size() - 1; size4 >= 0; size4--) {
                if (((k81) arrayList6.get(size4)).a == ss5Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(ss5Var);
                    arrayList6.remove(size4);
                    if (!arrayList6.isEmpty()) {
                        break;
                    }
                    arrayList2.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList.get(size5);
            if (arrayList7.remove(ss5Var)) {
                view.setAlpha(1.0f);
                c(ss5Var);
                if (arrayList7.isEmpty()) {
                    arrayList.remove(size5);
                }
            }
        }
        this.q.remove(ss5Var);
        this.o.remove(ss5Var);
        this.r.remove(ss5Var);
        this.p.remove(ss5Var);
        i();
    }

    @Override // defpackage.cs5
    public final void e() {
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = this.n;
        ArrayList arrayList3 = this.l;
        ArrayList arrayList4 = this.m;
        ArrayList arrayList5 = this.i;
        ArrayList arrayList6 = this.h;
        ArrayList arrayList7 = this.j;
        int size = arrayList7.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            k81 k81Var = (k81) arrayList7.get(size);
            View view = k81Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(k81Var.a);
            arrayList7.remove(size);
        }
        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
            c((ss5) arrayList6.get(size2));
            arrayList6.remove(size2);
        }
        int size3 = arrayList5.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            ss5 ss5Var = (ss5) arrayList5.get(size3);
            ss5Var.a.setAlpha(1.0f);
            c(ss5Var);
            arrayList5.remove(size3);
        }
        for (int size4 = arrayList.size() - 1; size4 >= 0; size4--) {
            j81 j81Var = (j81) arrayList.get(size4);
            ss5 ss5Var2 = j81Var.a;
            if (ss5Var2 != null) {
                k(j81Var, ss5Var2);
            }
            ss5 ss5Var3 = j81Var.b;
            if (ss5Var3 != null) {
                k(j81Var, ss5Var3);
            }
        }
        arrayList.clear();
        if (f()) {
            for (int size5 = arrayList4.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList8 = (ArrayList) arrayList4.get(size5);
                for (int size6 = arrayList8.size() - 1; size6 >= 0; size6--) {
                    k81 k81Var2 = (k81) arrayList8.get(size6);
                    View view2 = k81Var2.a.a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(k81Var2.a);
                    arrayList8.remove(size6);
                    if (arrayList8.isEmpty()) {
                        arrayList4.remove(arrayList8);
                    }
                }
            }
            for (int size7 = arrayList3.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList9 = (ArrayList) arrayList3.get(size7);
                for (int size8 = arrayList9.size() - 1; size8 >= 0; size8--) {
                    ss5 ss5Var4 = (ss5) arrayList9.get(size8);
                    ss5Var4.a.setAlpha(1.0f);
                    c(ss5Var4);
                    arrayList9.remove(size8);
                    if (arrayList9.isEmpty()) {
                        arrayList3.remove(arrayList9);
                    }
                }
            }
            for (int size9 = arrayList2.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList2.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    j81 j81Var2 = (j81) arrayList10.get(size10);
                    ss5 ss5Var5 = j81Var2.a;
                    if (ss5Var5 != null) {
                        k(j81Var2, ss5Var5);
                    }
                    ss5 ss5Var6 = j81Var2.b;
                    if (ss5Var6 != null) {
                        k(j81Var2, ss5Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList2.remove(arrayList10);
                    }
                }
            }
            h(this.q);
            h(this.p);
            h(this.o);
            h(this.r);
            ArrayList arrayList11 = this.b;
            if (arrayList11.size() <= 0) {
                arrayList11.clear();
            } else {
                arrayList11.get(0).getClass();
                cr4.a();
            }
        }
    }

    @Override // defpackage.cs5
    public final boolean f() {
        return (this.i.isEmpty() && this.k.isEmpty() && this.j.isEmpty() && this.h.isEmpty() && this.p.isEmpty() && this.q.isEmpty() && this.o.isEmpty() && this.r.isEmpty() && this.m.isEmpty() && this.l.isEmpty() && this.n.isEmpty()) ? false : true;
    }

    public final boolean g(ss5 ss5Var, int i, int i2, int i3, int i4) {
        View view = ss5Var.a;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) ss5Var.a.getTranslationY());
        l(ss5Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            c(ss5Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        ArrayList arrayList = this.j;
        k81 k81Var = new k81();
        k81Var.a = ss5Var;
        k81Var.b = translationX;
        k81Var.c = translationY;
        k81Var.d = i3;
        k81Var.e = i4;
        arrayList.add(k81Var);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            cr4.a();
        }
    }

    public final void j(ArrayList arrayList, ss5 ss5Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            j81 j81Var = (j81) arrayList.get(size);
            if (k(j81Var, ss5Var) && j81Var.a == null && j81Var.b == null) {
                arrayList.remove(j81Var);
            }
        }
    }

    public final boolean k(j81 j81Var, ss5 ss5Var) {
        if (j81Var.b == ss5Var) {
            j81Var.b = null;
        } else {
            if (j81Var.a != ss5Var) {
                return false;
            }
            j81Var.a = null;
        }
        View view = ss5Var.a;
        View view2 = ss5Var.a;
        view.setAlpha(1.0f);
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        c(ss5Var);
        return true;
    }

    public final void l(ss5 ss5Var) {
        if (s == null) {
            s = new ValueAnimator().getInterpolator();
        }
        ss5Var.a.animate().setInterpolator(s);
        d(ss5Var);
    }
}
