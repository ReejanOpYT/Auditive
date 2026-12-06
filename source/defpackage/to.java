package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.auditive.app.R;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class to extends wp3 implements vo {
    public CharSequence L;
    public qo M;
    public final Rect N;
    public int O;
    public final /* synthetic */ wo P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public to(wo woVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.P = woVar;
        this.N = new Rect();
        this.z = woVar;
        this.J = true;
        this.K.setFocusable(true);
        this.A = new ro(this, (byte) 0);
    }

    @Override // defpackage.vo
    public final CharSequence f() {
        return this.L;
    }

    @Override // defpackage.vo
    public final void i(CharSequence charSequence) {
        this.L = charSequence;
    }

    @Override // defpackage.vo
    public final void m(int i) {
        this.O = i;
    }

    @Override // defpackage.vo
    public final void n(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        eo eoVar = this.K;
        boolean zIsShowing = eoVar.isShowing();
        r();
        eoVar.setInputMethodMode(2);
        g();
        lq1 lq1Var = this.n;
        byte b = 1;
        lq1Var.setChoiceMode(1);
        no.d(lq1Var, i);
        no.c(lq1Var, i2);
        wo woVar = this.P;
        int selectedItemPosition = woVar.getSelectedItemPosition();
        lq1 lq1Var2 = this.n;
        if (eoVar.isShowing() && lq1Var2 != null) {
            lq1Var2.setListSelectionHidden(false);
            lq1Var2.setSelection(selectedItemPosition);
            if (lq1Var2.getChoiceMode() != 0) {
                lq1Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = woVar.getViewTreeObserver()) == null) {
            return;
        }
        lo loVar = new lo(this, b);
        viewTreeObserver.addOnGlobalLayoutListener(loVar);
        eoVar.setOnDismissListener(new so(this, loVar));
    }

    @Override // defpackage.wp3, defpackage.vo
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.M = (qo) listAdapter;
    }

    public final void r() {
        int i;
        eo eoVar = this.K;
        Drawable background = eoVar.getBackground();
        wo woVar = this.P;
        Rect rect = woVar.s;
        if (background != null) {
            background.getPadding(rect);
            i = up7.a(woVar) ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = woVar.getPaddingLeft();
        int paddingRight = woVar.getPaddingRight();
        int width = woVar.getWidth();
        int i2 = woVar.r;
        if (i2 == -2) {
            int iA = woVar.a(this.M, eoVar.getBackground());
            int i3 = (woVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iA > i3) {
                iA = i3;
            }
            q(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            q((width - paddingLeft) - paddingRight);
        } else {
            q(i2);
        }
        this.q = up7.a(woVar) ? (((width - paddingRight) - this.p) - this.O) + i : paddingLeft + this.O + i;
    }
}
