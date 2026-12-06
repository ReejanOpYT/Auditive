package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lo implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object m;

    public /* synthetic */ lo(Object obj, byte b) {
        this.i = b;
        this.m = obj;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.i;
        int i = 0;
        boolean z = false;
        Object obj = this.m;
        switch (b) {
            case 0:
                wo woVar = (wo) obj;
                if (!woVar.getInternalPopup().b()) {
                    woVar.q.n(no.b(woVar), no.a(woVar));
                }
                ViewTreeObserver viewTreeObserver = woVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    mo.a(viewTreeObserver, this);
                }
                break;
            case 1:
                to toVar = (to) obj;
                wo woVar2 = toVar.P;
                WeakHashMap weakHashMap = vo7.a;
                if (woVar2.isAttachedToWindow() && woVar2.getGlobalVisibleRect(toVar.N)) {
                    toVar.r();
                    toVar.g();
                } else {
                    toVar.dismiss();
                }
                break;
            case 2:
                dg0 dg0Var = (dg0) obj;
                ArrayList arrayList = dg0Var.s;
                if (dg0Var.b() && arrayList.size() > 0 && !((cg0) arrayList.get(0)).a.J) {
                    View view = dg0Var.z;
                    if (view != null && view.isShown()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((cg0) it.next()).a.g();
                        }
                    } else {
                        dg0Var.dismiss();
                    }
                    break;
                }
                break;
            case 3:
                u64 u64Var = (u64) obj;
                u64Var.P.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = u64Var.S;
                if (hashSet == null || hashSet.size() == 0) {
                    u64Var.l(true);
                } else {
                    k64 k64Var = new k64(u64Var, z ? 1 : 0);
                    int firstVisiblePosition = u64Var.P.getFirstVisiblePosition();
                    boolean z2 = false;
                    while (i < u64Var.P.getChildCount()) {
                        View childAt = u64Var.P.getChildAt(i);
                        if (u64Var.S.contains((c84) u64Var.Q.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(u64Var.t0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            z2 = z2;
                            if (!z2) {
                                alphaAnimation.setAnimationListener(k64Var);
                                z2 = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                        i++;
                        z2 = z2;
                    }
                }
                break;
            default:
                ut6 ut6Var = (ut6) obj;
                pa4 pa4Var = ut6Var.s;
                if (ut6Var.b() && !pa4Var.J) {
                    View view2 = ut6Var.x;
                    if (view2 != null && view2.isShown()) {
                        pa4Var.g();
                    } else {
                        ut6Var.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
