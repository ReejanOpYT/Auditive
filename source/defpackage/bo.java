package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class bo extends ImageView {
    public final bn i;
    public final ie2 m;
    public boolean n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bo(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ha7.a(context);
        this.n = false;
        q87.a(this, getContext());
        bn bnVar = new bn(this);
        this.i = bnVar;
        bnVar.s(attributeSet, i);
        ie2 ie2Var = new ie2(this);
        this.m = ie2Var;
        ie2Var.J(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        bn bnVar = this.i;
        if (bnVar != null) {
            bnVar.b();
        }
        ie2 ie2Var = this.m;
        if (ie2Var != null) {
            ie2Var.e();
        }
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

    public ColorStateList getSupportImageTintList() {
        fv0 fv0Var;
        ie2 ie2Var = this.m;
        if (ie2Var == null || (fv0Var = (fv0) ie2Var.o) == null) {
            return null;
        }
        return (ColorStateList) fv0Var.d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        fv0 fv0Var;
        ie2 ie2Var = this.m;
        if (ie2Var == null || (fv0Var = (fv0) ie2Var.o) == null) {
            return null;
        }
        return (PorterDuff.Mode) fv0Var.e;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.m.n).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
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

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        ie2 ie2Var = this.m;
        if (ie2Var != null) {
            ie2Var.e();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        ie2 ie2Var = this.m;
        if (ie2Var != null && drawable != null && !this.n) {
            ie2Var.m = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (ie2Var != null) {
            ie2Var.e();
            if (this.n) {
                return;
            }
            ImageView imageView = (ImageView) ie2Var.n;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(ie2Var.m);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.n = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        ie2 ie2Var = this.m;
        if (ie2Var != null) {
            ImageView imageView = (ImageView) ie2Var.n;
            if (i != 0) {
                Drawable drawableA = l5.A(imageView.getContext(), i);
                if (drawableA != null) {
                    qp1.a(drawableA);
                }
                imageView.setImageDrawable(drawableA);
            } else {
                imageView.setImageDrawable(null);
            }
            ie2Var.e();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        ie2 ie2Var = this.m;
        if (ie2Var != null) {
            ie2Var.e();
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

    public void setSupportImageTintList(ColorStateList colorStateList) {
        ie2 ie2Var = this.m;
        if (ie2Var != null) {
            fv0 fv0Var = (fv0) ie2Var.o;
            if (fv0Var == null) {
                fv0Var = new fv0((byte) 1);
                ie2Var.o = fv0Var;
            }
            fv0Var.d = colorStateList;
            fv0Var.c = true;
            ie2Var.e();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        ie2 ie2Var = this.m;
        if (ie2Var != null) {
            fv0 fv0Var = (fv0) ie2Var.o;
            if (fv0Var == null) {
                fv0Var = new fv0((byte) 1);
                ie2Var.o = fv0Var;
            }
            fv0Var.e = mode;
            fv0Var.b = true;
            ie2Var.e();
        }
    }
}
