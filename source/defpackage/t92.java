package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class t92 extends le4 implements fa2, ViewTreeObserver.OnGlobalFocusChangeListener {
    public ViewTreeObserver i;
    public final s92 m;
    public final s92 n;

    /* JADX WARN: Type inference failed for: r0v0, types: [s92] */
    /* JADX WARN: Type inference failed for: r0v1, types: [s92] */
    public t92() {
        final byte b = 0;
        this.m = new sf2(this) { // from class: s92
            public final /* synthetic */ t92 m;

            {
                this.m = this;
            }

            @Override // defpackage.sf2
            public final Object invoke(Object obj) {
                byte b2 = b;
                Unit unit = Unit.a;
                t92 t92Var = this.m;
                he0 he0Var = (he0) obj;
                switch (b2) {
                    case 0:
                        View viewX = jb1.x(t92Var);
                        if (!viewX.isFocused() && !viewX.hasFocus()) {
                            z92 focusOwner = ((ae) nb1.K(t92Var)).getFocusOwner();
                            View viewM = ob1.M(t92Var);
                            Integer numC = w92.c(he0Var.a);
                            int[] iArr = new int[2];
                            viewM.getLocationOnScreen(iArr);
                            int[] iArr2 = new int[2];
                            viewX.getLocationOnScreen(iArr2);
                            pa2 pa2VarJ = ac1.j(((ca2) focusOwner).c);
                            Rect rect = null;
                            tr5 tr5VarK = pa2VarJ != null ? ac1.k(pa2VarJ) : null;
                            if (tr5VarK != null) {
                                int i = (int) tr5VarK.a;
                                int i2 = iArr[0];
                                int i3 = iArr2[0];
                                int i4 = (int) tr5VarK.b;
                                int i5 = iArr[1];
                                int i6 = iArr2[1];
                                rect = new Rect((i + i2) - i3, (i4 + i5) - i6, (((int) tr5VarK.c) + i2) - i3, (((int) tr5VarK.d) + i5) - i6);
                            }
                            if (!w92.b(viewX, numC, rect)) {
                                he0Var.b = true;
                            }
                        }
                        break;
                    default:
                        jb1.x(t92Var);
                        break;
                }
                return unit;
            }
        };
        final byte b2 = 1;
        this.n = new sf2(this) { // from class: s92
            public final /* synthetic */ t92 m;

            {
                this.m = this;
            }

            @Override // defpackage.sf2
            public final Object invoke(Object obj) {
                byte b3 = b2;
                Unit unit = Unit.a;
                t92 t92Var = this.m;
                he0 he0Var = (he0) obj;
                switch (b3) {
                    case 0:
                        View viewX = jb1.x(t92Var);
                        if (!viewX.isFocused() && !viewX.hasFocus()) {
                            z92 focusOwner = ((ae) nb1.K(t92Var)).getFocusOwner();
                            View viewM = ob1.M(t92Var);
                            Integer numC = w92.c(he0Var.a);
                            int[] iArr = new int[2];
                            viewM.getLocationOnScreen(iArr);
                            int[] iArr2 = new int[2];
                            viewX.getLocationOnScreen(iArr2);
                            pa2 pa2VarJ = ac1.j(((ca2) focusOwner).c);
                            Rect rect = null;
                            tr5 tr5VarK = pa2VarJ != null ? ac1.k(pa2VarJ) : null;
                            if (tr5VarK != null) {
                                int i = (int) tr5VarK.a;
                                int i2 = iArr[0];
                                int i3 = iArr2[0];
                                int i4 = (int) tr5VarK.b;
                                int i5 = iArr[1];
                                int i6 = iArr2[1];
                                rect = new Rect((i + i2) - i3, (i4 + i5) - i6, (((int) tr5VarK.c) + i2) - i3, (((int) tr5VarK.d) + i5) - i6);
                            }
                            if (!w92.b(viewX, numC, rect)) {
                                he0Var.b = true;
                            }
                        }
                        break;
                    default:
                        jb1.x(t92Var);
                        break;
                }
                return unit;
            }
        };
    }

    public final pa2 j0() {
        boolean z;
        if (!getNode().isAttached()) {
            c43.b("visitLocalDescendants called on an unattached node");
        }
        le4 node = getNode();
        if ((node.getAggregateChildKindSet$ui() & 1024) != 0) {
            boolean z2 = false;
            for (le4 child$ui = node.getChild$ui(); child$ui != null; child$ui = child$ui.getChild$ui()) {
                if ((child$ui.getKindSet$ui() & 1024) != 0) {
                    le4 le4VarF = child$ui;
                    qm4 qm4Var = null;
                    while (le4VarF != null) {
                        if (le4VarF instanceof pa2) {
                            pa2 pa2Var = (pa2) le4VarF;
                            if (z2) {
                                return pa2Var;
                            }
                            z = false;
                            z2 = true;
                        } else {
                            z = true;
                        }
                        if (z && (le4VarF.getKindSet$ui() & 1024) != 0 && (le4VarF instanceof sb1)) {
                            int i = 0;
                            for (le4 child$ui2 = ((sb1) le4VarF).m; child$ui2 != null; child$ui2 = child$ui2.getChild$ui()) {
                                if ((child$ui2.getKindSet$ui() & 1024) != 0) {
                                    i++;
                                    if (i == 1) {
                                        le4VarF = child$ui2;
                                    } else {
                                        if (qm4Var == null) {
                                            qm4Var = new qm4(new le4[16]);
                                        }
                                        if (le4VarF != null) {
                                            qm4Var.b(le4VarF);
                                            le4VarF = null;
                                        }
                                        qm4Var.b(child$ui2);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        le4VarF = nb1.F(qm4Var);
                    }
                }
            }
        }
        ed0.l("Could not find focus target of embedded view wrapper");
        return null;
    }

    @Override // defpackage.le4
    public final void onAttach() {
        super.onAttach();
        ViewTreeObserver viewTreeObserver = ob1.M(this).getViewTreeObserver();
        this.i = viewTreeObserver;
        viewTreeObserver.addOnGlobalFocusChangeListener(this);
    }

    @Override // defpackage.le4
    public final void onDetach() {
        ViewTreeObserver viewTreeObserver = this.i;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
        }
        this.i = null;
        ob1.M(this).getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        boolean z;
        if (nb1.J(this).y == null) {
            return;
        }
        View viewX = jb1.x(this);
        z92 focusOwner = ((ae) nb1.K(this)).getFocusOwner();
        r05 r05VarK = nb1.K(this);
        boolean z2 = true;
        if (view != null && !view.equals(r05VarK)) {
            ViewParent parent = view.getParent();
            while (true) {
                if (parent == null) {
                    z = false;
                    break;
                } else {
                    if (parent == viewX.getParent()) {
                        z = true;
                        break;
                    }
                    parent = parent.getParent();
                }
            }
        } else {
            z = false;
            break;
        }
        if (view2 != null && !view2.equals(r05VarK)) {
            ViewParent parent2 = view2.getParent();
            while (true) {
                if (parent2 == null) {
                    z2 = false;
                    break;
                } else if (parent2 == viewX.getParent()) {
                    break;
                } else {
                    parent2 = parent2.getParent();
                }
            }
        } else {
            z2 = false;
            break;
        }
        if (z && z2) {
            return;
        }
        if (z2) {
            pa2 pa2VarJ0 = j0();
            if (pa2VarJ0.o0().a()) {
                return;
            }
            ob1.F(pa2VarJ0);
            return;
        }
        if (z && j0().o0().b()) {
            ((ca2) focusOwner).c(8, false, false);
        }
    }

    @Override // defpackage.fa2
    public final void q(da2 da2Var) {
        da2Var.c(false);
        da2Var.b(this.m);
        da2Var.e(this.n);
    }
}
