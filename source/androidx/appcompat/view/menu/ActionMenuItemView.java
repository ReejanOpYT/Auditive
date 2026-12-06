package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import defpackage.db7;
import defpackage.fp;
import defpackage.po5;
import defpackage.r4;
import defpackage.s4;
import defpackage.s94;
import defpackage.t94;
import defpackage.ua4;
import defpackage.y4;
import defpackage.y94;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends fp implements ua4, View.OnClickListener, y4 {
    public int A;
    public final int B;
    public y94 r;
    public CharSequence s;
    public Drawable t;
    public s94 u;
    public r4 v;
    public s4 w;
    public boolean x;
    public boolean y;
    public final int z;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.x = d();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, po5.c, 0, 0);
        this.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.B = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.A = -1;
        setSaveEnabled(false);
    }

    @Override // defpackage.ua4
    public final void a(y94 y94Var) {
        this.r = y94Var;
        setIcon(y94Var.getIcon());
        setTitle(y94Var.getTitleCondensed());
        setId(y94Var.a);
        setVisibility(y94Var.isVisible() ? 0 : 8);
        setEnabled(y94Var.isEnabled());
        if (y94Var.hasSubMenu() && this.v == null) {
            this.v = new r4(this);
        }
    }

    @Override // defpackage.y4
    public final boolean b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // defpackage.y4
    public final boolean c() {
        return !TextUtils.isEmpty(getText()) && this.r.getIcon() == null;
    }

    public final boolean d() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (i < 480) {
            return (i >= 640 && i2 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    public final void e() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.s);
        if (this.t != null && ((this.r.y & 4) != 4 || (!this.x && !this.y))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.s : null);
        CharSequence charSequence = this.r.q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z3 ? null : this.r.e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.r.r;
        if (TextUtils.isEmpty(charSequence2)) {
            db7.a(this, z3 ? null : this.r.e);
        } else {
            db7.a(this, charSequence2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // defpackage.ua4
    public y94 getItemData() {
        return this.r;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        s94 s94Var = this.u;
        if (s94Var != null) {
            s94Var.a(this.r);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.x = d();
        e();
    }

    @Override // defpackage.fp, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i3 = this.A) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i4 = this.z;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i4) : i4;
        if (mode != 1073741824 && i4 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (!zIsEmpty || this.t == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.t.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        r4 r4Var;
        if (this.r.hasSubMenu() && (r4Var = this.v) != null && r4Var.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if (this.y != z) {
            this.y = z;
            y94 y94Var = this.r;
            if (y94Var != null) {
                t94 t94Var = y94Var.n;
                t94Var.k = true;
                t94Var.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.t = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.B;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        e();
    }

    public void setItemInvoker(s94 s94Var) {
        this.u = s94Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.A = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(s4 s4Var) {
        this.w = s4Var;
    }

    public void setTitle(CharSequence charSequence) {
        this.s = charSequence;
        e();
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }
}
