package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wo extends Spinner {
    public static final int[] t = {R.attr.spinnerMode};
    public final bn i;
    public final Context m;
    public final ko n;
    public SpinnerAdapter o;
    public final boolean p;
    public final vo q;
    public int r;
    public final Rect s;

    /* JADX WARN: Code duplicated, block: B:26:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7  */
    public wo(Context context, AttributeSet attributeSet) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, com.auditive.app.R.attr.spinnerStyle);
        this.s = new Rect();
        q87.a(this, getContext());
        int[] iArr = po5.v;
        dm0 dm0VarI0 = dm0.i0(context, attributeSet, iArr, com.auditive.app.R.attr.spinnerStyle);
        TypedArray typedArray = (TypedArray) dm0VarI0.n;
        this.i = new bn(this);
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            this.m = new by0(context, resourceId);
        } else {
            this.m = context;
        }
        int i = -1;
        TypedArray typedArray2 = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t, com.auditive.app.R.attr.spinnerStyle, 0);
            try {
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception e) {
                    e = e;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (i != 0) {
                        po poVar = new po(this);
                        this.q = poVar;
                        poVar.n = typedArray.getString(2);
                    } else if (i == 1) {
                        to toVar = new to(this, this.m, attributeSet);
                        dm0 dm0VarI1 = dm0.i0(this.m, attributeSet, iArr, com.auditive.app.R.attr.spinnerStyle);
                        this.r = ((TypedArray) dm0VarI1.n).getLayoutDimension(3, -2);
                        toVar.k(dm0VarI1.O(1));
                        toVar.L = typedArray.getString(2);
                        dm0VarI1.m0();
                        this.q = toVar;
                        this.n = new ko(this, this, toVar);
                    }
                    textArray = typedArray.getTextArray(0);
                    if (textArray != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                        arrayAdapter.setDropDownViewResource(com.auditive.app.R.layout.support_simple_spinner_dropdown_item);
                        setAdapter((SpinnerAdapter) arrayAdapter);
                    }
                    dm0VarI0.m0();
                    this.p = true;
                    spinnerAdapter = this.o;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.o = null;
                    }
                    this.i.s(attributeSet, com.auditive.app.R.attr.spinnerStyle);
                }
            } catch (Throwable th) {
                th = th;
                typedArray2 = typedArrayObtainStyledAttributes;
                if (typedArray2 != null) {
                    typedArray2.recycle();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray2 != null) {
                typedArray2.recycle();
            }
            throw th;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (i != 0) {
            po poVar2 = new po(this);
            this.q = poVar2;
            poVar2.n = typedArray.getString(2);
        } else if (i == 1) {
            to toVar2 = new to(this, this.m, attributeSet);
            dm0 dm0VarI2 = dm0.i0(this.m, attributeSet, iArr, com.auditive.app.R.attr.spinnerStyle);
            this.r = ((TypedArray) dm0VarI2.n).getLayoutDimension(3, -2);
            toVar2.k(dm0VarI2.O(1));
            toVar2.L = typedArray.getString(2);
            dm0VarI2.m0();
            this.q = toVar2;
            this.n = new ko(this, this, toVar2);
        }
        textArray = typedArray.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(com.auditive.app.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        dm0VarI0.m0();
        this.p = true;
        spinnerAdapter = this.o;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.o = null;
        }
        this.i.s(attributeSet, com.auditive.app.R.attr.spinnerStyle);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.s;
        drawable.getPadding(rect);
        return rect.left + rect.right + iMax2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        bn bnVar = this.i;
        if (bnVar != null) {
            bnVar.b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        vo voVar = this.q;
        return voVar != null ? voVar.c() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        vo voVar = this.q;
        return voVar != null ? voVar.o() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.q != null ? this.r : super.getDropDownWidth();
    }

    public final vo getInternalPopup() {
        return this.q;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        vo voVar = this.q;
        return voVar != null ? voVar.h() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.m;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        vo voVar = this.q;
        return voVar != null ? voVar.f() : super.getPrompt();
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

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vo voVar = this.q;
        if (voVar == null || !voVar.b()) {
            return;
        }
        voVar.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.q == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        uo uoVar = (uo) parcelable;
        super.onRestoreInstanceState(uoVar.getSuperState());
        if (!uoVar.i || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new lo(this, (byte) 0));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        uo uoVar = new uo(super.onSaveInstanceState());
        vo voVar = this.q;
        uoVar.i = voVar != null && voVar.b();
        return uoVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ko koVar = this.n;
        if (koVar == null || !koVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        vo voVar = this.q;
        if (voVar == null) {
            return super.performClick();
        }
        if (voVar.b()) {
            return true;
        }
        voVar.n(no.b(this), no.a(this));
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.p) {
            this.o = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        vo voVar = this.q;
        if (voVar != null) {
            Context context = this.m;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            qo qoVar = new qo();
            qoVar.i = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                qoVar.m = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                oo.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            voVar.p(qoVar);
        }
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

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        vo voVar = this.q;
        if (voVar == null) {
            super.setDropDownHorizontalOffset(i);
        } else {
            voVar.m(i);
            voVar.d(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        vo voVar = this.q;
        if (voVar != null) {
            voVar.l(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.q != null) {
            this.r = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        vo voVar = this.q;
        if (voVar != null) {
            voVar.k(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(l5.A(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        vo voVar = this.q;
        if (voVar != null) {
            voVar.i(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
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
}
