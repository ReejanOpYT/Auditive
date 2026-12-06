package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class f81 implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ ArrayList m;
    public final /* synthetic */ l81 n;

    public /* synthetic */ f81(l81 l81Var, ArrayList arrayList, byte b) {
        this.i = b;
        this.n = l81Var;
        this.m = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.i;
        ArrayList arrayList = this.m;
        switch (b) {
            case 0:
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    l81 l81Var = this.n;
                    if (!zHasNext) {
                        arrayList.clear();
                        l81Var.m.remove(arrayList);
                    } else {
                        k81 k81Var = (k81) it.next();
                        ss5 ss5Var = k81Var.a;
                        int i = k81Var.b;
                        int i2 = k81Var.c;
                        int i3 = k81Var.d;
                        int i4 = k81Var.e;
                        l81Var.getClass();
                        View view = ss5Var.a;
                        int i5 = i3 - i;
                        int i6 = i4 - i2;
                        if (i5 != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i6 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        l81Var.p.add(ss5Var);
                        viewPropertyAnimatorAnimate.setDuration(l81Var.e).setListener(new h81(l81Var, ss5Var, i5, view, i6, viewPropertyAnimatorAnimate)).start();
                    }
                    break;
                }
                break;
            case 1:
                Iterator it2 = arrayList.iterator();
                while (true) {
                    boolean zHasNext2 = it2.hasNext();
                    l81 l81Var2 = this.n;
                    if (!zHasNext2) {
                        arrayList.clear();
                        l81Var2.n.remove(arrayList);
                        break;
                    } else {
                        j81 j81Var = (j81) it2.next();
                        ArrayList arrayList2 = l81Var2.r;
                        long j = l81Var2.f;
                        ss5 ss5Var2 = j81Var.a;
                        View view2 = ss5Var2 == null ? null : ss5Var2.a;
                        ss5 ss5Var3 = j81Var.b;
                        View view3 = ss5Var3 != null ? ss5Var3.a : null;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(j);
                            arrayList2.add(j81Var.a);
                            duration.translationX(j81Var.e - j81Var.c);
                            duration.translationY(j81Var.f - j81Var.d);
                            duration.alpha(0.0f).setListener(new i81(l81Var2, j81Var, duration, view2, (byte) 0)).start();
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                            arrayList2.add(j81Var.b);
                            viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(j).alpha(1.0f).setListener(new i81(l81Var2, j81Var, viewPropertyAnimatorAnimate2, view3, (byte) 1)).start();
                        }
                    }
                }
                break;
            default:
                Iterator it3 = arrayList.iterator();
                while (true) {
                    boolean zHasNext3 = it3.hasNext();
                    l81 l81Var3 = this.n;
                    if (!zHasNext3) {
                        arrayList.clear();
                        l81Var3.l.remove(arrayList);
                    } else {
                        ss5 ss5Var4 = (ss5) it3.next();
                        l81Var3.getClass();
                        View view4 = ss5Var4.a;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view4.animate();
                        l81Var3.o.add(ss5Var4);
                        viewPropertyAnimatorAnimate3.alpha(1.0f).setDuration(l81Var3.c).setListener(new g81(l81Var3, ss5Var4, view4, viewPropertyAnimatorAnimate3)).start();
                    }
                    break;
                }
                break;
        }
    }
}
