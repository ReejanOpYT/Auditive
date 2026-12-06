package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class an extends AutoCompleteTextView {
    public static final int[] o = {R.attr.popupBackground};
    public final bn i;
    public final dp m;
    public final v63 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public an(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.auditive.app.R.attr.autoCompleteTextViewStyle);
        ha7.a(context);
        q87.a(this, getContext());
        dm0 dm0VarI0 = dm0.i0(getContext(), attributeSet, o, com.auditive.app.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) dm0VarI0.n).hasValue(0)) {
            setDropDownBackgroundDrawable(dm0VarI0.O(0));
        }
        dm0VarI0.m0();
        bn bnVar = new bn(this);
        this.i = bnVar;
        bnVar.s(attributeSet, com.auditive.app.R.attr.autoCompleteTextViewStyle);
        dp dpVar = new dp(this);
        this.m = dpVar;
        dpVar.f(attributeSet, com.auditive.app.R.attr.autoCompleteTextViewStyle);
        dpVar.b();
        v63 v63Var = new v63((EditText) this);
        this.n = v63Var;
        v63Var.t(attributeSet, com.auditive.app.R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerQ = v63Var.q(keyListener);
        if (keyListenerQ == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerQ);
        super.setRawInputType(inputType);
        super.setFocusable(zIsFocusable);
        super.setClickable(zIsClickable);
        super.setLongClickable(zIsLongClickable);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        bn bnVar = this.i;
        if (bnVar != null) {
            bnVar.b();
        }
        dp dpVar = this.m;
        if (dpVar != null) {
            dpVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    public ColorStateList getSupportBackgroundTintList() {
        bn bnVar = this.i;
        if (bnVar != null) {
            return bnVar.p();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        bn bnVar = this.i;
        if (bnVar != null) {
            return bnVar.q();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.m.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.m.e();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        l13.B(editorInfo, inputConnectionOnCreateInputConnection, this);
        return this.n.v(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        bn bnVar = this.i;
        if (bnVar != null) {
            bnVar.t();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        bn bnVar = this.i;
        if (bnVar != null) {
            bnVar.u(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        dp dpVar = this.m;
        if (dpVar != null) {
            dpVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        dp dpVar = this.m;
        if (dpVar != null) {
            dpVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(l5.A(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.n.C(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.n.q(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        bn bnVar = this.i;
        if (bnVar != null) {
            bnVar.B(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        bn bnVar = this.i;
        if (bnVar != null) {
            bnVar.C(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        dp dpVar = this.m;
        dpVar.h(colorStateList);
        dpVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        dp dpVar = this.m;
        dpVar.i(mode);
        dpVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        dp dpVar = this.m;
        if (dpVar != null) {
            dpVar.g(context, i);
        }
    }
}
