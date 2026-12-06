package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.auditive.app.R;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class fo extends RadioButton implements ja7 {
    public final fn i;
    public final bn m;
    public final dp n;
    public zn o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        ha7.a(context);
        q87.a(this, getContext());
        fn fnVar = new fn(this);
        this.i = fnVar;
        fnVar.c(attributeSet, R.attr.radioButtonStyle);
        bn bnVar = new bn(this);
        this.m = bnVar;
        bnVar.s(attributeSet, R.attr.radioButtonStyle);
        dp dpVar = new dp(this);
        this.n = dpVar;
        dpVar.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().a(attributeSet, R.attr.radioButtonStyle);
    }

    private zn getEmojiTextViewHelper() {
        zn znVar = this.o;
        if (znVar != null) {
            return znVar;
        }
        zn znVar2 = new zn(this);
        this.o = znVar2;
        return znVar2;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        bn bnVar = this.m;
        if (bnVar != null) {
            bnVar.b();
        }
        dp dpVar = this.n;
        if (dpVar != null) {
            dpVar.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        fn fnVar = this.i;
        if (fnVar != null) {
            fnVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        bn bnVar = this.m;
        if (bnVar != null) {
            return bnVar.p();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        bn bnVar = this.m;
        if (bnVar != null) {
            return bnVar.q();
        }
        return null;
    }

    @Override // defpackage.ja7
    public ColorStateList getSupportButtonTintList() {
        fn fnVar = this.i;
        if (fnVar != null) {
            return fnVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        fn fnVar = this.i;
        if (fnVar != null) {
            return fnVar.b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.n.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.n.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        bn bnVar = this.m;
        if (bnVar != null) {
            bnVar.t();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        bn bnVar = this.m;
        if (bnVar != null) {
            bnVar.u(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        fn fnVar = this.i;
        if (fnVar != null) {
            if (fnVar.e) {
                fnVar.e = false;
            } else {
                fnVar.e = true;
                fnVar.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        dp dpVar = this.n;
        if (dpVar != null) {
            dpVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        dp dpVar = this.n;
        if (dpVar != null) {
            dpVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((pd1) getEmojiTextViewHelper().b.m).H(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        bn bnVar = this.m;
        if (bnVar != null) {
            bnVar.B(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        bn bnVar = this.m;
        if (bnVar != null) {
            bnVar.C(mode);
        }
    }

    @Override // defpackage.ja7
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        fn fnVar = this.i;
        if (fnVar != null) {
            fnVar.a = colorStateList;
            fnVar.c = true;
            fnVar.a();
        }
    }

    @Override // defpackage.ja7
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        fn fnVar = this.i;
        if (fnVar != null) {
            fnVar.b = mode;
            fnVar.d = true;
            fnVar.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        dp dpVar = this.n;
        dpVar.h(colorStateList);
        dpVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        dp dpVar = this.n;
        dpVar.i(mode);
        dpVar.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(l5.A(getContext(), i));
    }
}
