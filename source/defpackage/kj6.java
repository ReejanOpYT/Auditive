package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kj6 {
    public m35 a;
    public m35 b;
    public m35 c;
    public m35 d;
    public hz0 e;
    public hz0 f;
    public hz0 g;
    public hz0 h;
    public yr1 i;
    public yr1 j;
    public yr1 k;
    public yr1 l;

    public static jj6 a(Context context, AttributeSet attributeSet, int i, int i2) {
        o oVar = new o(0.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo5.i, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, resourceId);
        if (resourceId2 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, resourceId2);
        }
        TypedArray typedArrayObtainStyledAttributes2 = contextThemeWrapper.obtainStyledAttributes(oo5.m);
        try {
            int i3 = typedArrayObtainStyledAttributes2.getInt(0, 0);
            int i4 = typedArrayObtainStyledAttributes2.getInt(3, i3);
            int i5 = typedArrayObtainStyledAttributes2.getInt(4, i3);
            int i6 = typedArrayObtainStyledAttributes2.getInt(2, i3);
            int i7 = typedArrayObtainStyledAttributes2.getInt(1, i3);
            hz0 hz0VarB = b(typedArrayObtainStyledAttributes2, 5, oVar);
            hz0 hz0VarB2 = b(typedArrayObtainStyledAttributes2, 8, hz0VarB);
            hz0 hz0VarB3 = b(typedArrayObtainStyledAttributes2, 9, hz0VarB);
            hz0 hz0VarB4 = b(typedArrayObtainStyledAttributes2, 7, hz0VarB);
            hz0 hz0VarB5 = b(typedArrayObtainStyledAttributes2, 6, hz0VarB);
            jj6 jj6Var = new jj6();
            jj6Var.a = fd1.t(i4);
            jj6Var.e = hz0VarB2;
            jj6Var.b = fd1.t(i5);
            jj6Var.f = hz0VarB3;
            jj6Var.c = fd1.t(i6);
            jj6Var.g = hz0VarB4;
            jj6Var.d = fd1.t(i7);
            jj6Var.h = hz0VarB5;
            return jj6Var;
        } finally {
            typedArrayObtainStyledAttributes2.recycle();
        }
    }

    public static hz0 b(TypedArray typedArray, int i, hz0 hz0Var) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new o(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new gu5(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return hz0Var;
    }

    public final boolean c(RectF rectF) {
        boolean z = this.l.getClass().equals(yr1.class) && this.j.getClass().equals(yr1.class) && this.i.getClass().equals(yr1.class) && this.k.getClass().equals(yr1.class);
        float fA = this.e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.b instanceof fz5) && (this.a instanceof fz5) && (this.c instanceof fz5) && (this.d instanceof fz5));
    }

    public final jj6 d() {
        jj6 jj6Var = new jj6();
        jj6Var.a = this.a;
        jj6Var.b = this.b;
        jj6Var.c = this.c;
        jj6Var.d = this.d;
        jj6Var.e = this.e;
        jj6Var.f = this.f;
        jj6Var.g = this.g;
        jj6Var.h = this.h;
        jj6Var.i = this.i;
        jj6Var.j = this.j;
        jj6Var.k = this.k;
        jj6Var.l = this.l;
        return jj6Var;
    }
}
