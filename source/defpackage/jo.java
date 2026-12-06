package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.auditive.app.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jo extends v63 {
    public final io s;
    public Drawable t;
    public ColorStateList u;
    public PorterDuff.Mode v;
    public boolean w;
    public boolean x;

    public jo(io ioVar) {
        super((Object) ioVar, (byte) 1);
        this.u = null;
        this.v = null;
        this.w = false;
        this.x = false;
        this.s = ioVar;
    }

    public final void I() {
        Drawable drawable = this.t;
        if (drawable != null) {
            if (this.w || this.x) {
                Drawable drawableMutate = drawable.mutate();
                this.t = drawableMutate;
                if (this.w) {
                    drawableMutate.setTintList(this.u);
                }
                if (this.x) {
                    this.t.setTintMode(this.v);
                }
                if (this.t.isStateful()) {
                    this.t.setState(this.s.getDrawableState());
                }
            }
        }
    }

    public final void J(Canvas canvas) {
        if (this.t != null) {
            io ioVar = this.s;
            int max = ioVar.getMax();
            if (max > 1) {
                int intrinsicWidth = this.t.getIntrinsicWidth();
                int intrinsicHeight = this.t.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.t.setBounds(-i, -i2, i, i2);
                float width = ((ioVar.getWidth() - ioVar.getPaddingLeft()) - ioVar.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(ioVar.getPaddingLeft(), ioVar.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.t.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // defpackage.v63
    public final void t(AttributeSet attributeSet, int i) {
        super.t(attributeSet, R.attr.seekBarStyle);
        io ioVar = this.s;
        Context context = ioVar.getContext();
        int[] iArr = po5.g;
        dm0 dm0VarI0 = dm0.i0(context, attributeSet, iArr, R.attr.seekBarStyle);
        TypedArray typedArray = (TypedArray) dm0VarI0.n;
        Context context2 = ioVar.getContext();
        TypedArray typedArray2 = (TypedArray) dm0VarI0.n;
        WeakHashMap weakHashMap = vo7.a;
        so7.b(ioVar, context2, iArr, attributeSet, typedArray2, R.attr.seekBarStyle, 0);
        Drawable drawableP = dm0VarI0.P(0);
        if (drawableP != null) {
            ioVar.setThumb(drawableP);
        }
        Drawable drawableO = dm0VarI0.O(1);
        Drawable drawable = this.t;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.t = drawableO;
        if (drawableO != null) {
            drawableO.setCallback(ioVar);
            drawableO.setLayoutDirection(ioVar.getLayoutDirection());
            if (drawableO.isStateful()) {
                drawableO.setState(ioVar.getDrawableState());
            }
            I();
        }
        ioVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.v = qp1.b(typedArray.getInt(3, -1), this.v);
            this.x = true;
        }
        if (typedArray.hasValue(2)) {
            this.u = dm0VarI0.L(2);
            this.w = true;
        }
        dm0VarI0.m0();
        I();
    }
}
