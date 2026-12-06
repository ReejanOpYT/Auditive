package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class r14 extends Drawable implements yj6 {
    public final c81 A;
    public final lu5 B;
    public PorterDuffColorFilter C;
    public PorterDuffColorFilter D;
    public final RectF E;
    public q14 i;
    public final vj6[] m;
    public final vj6[] n;
    public final BitSet o;
    public boolean p;
    public final Matrix q;
    public final Path r;
    public final Path s;
    public final RectF t;
    public final RectF u;
    public final Region v;
    public final Region w;
    public kj6 x;
    public final Paint y;
    public final Paint z;

    static {
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public r14(q14 q14Var) {
        this.m = new vj6[4];
        this.n = new vj6[4];
        this.o = new BitSet(8);
        this.q = new Matrix();
        this.r = new Path();
        this.s = new Path();
        this.t = new RectF();
        this.u = new RectF();
        this.v = new Region();
        this.w = new Region();
        Paint paint = new Paint(1);
        this.y = paint;
        Paint paint2 = new Paint(1);
        this.z = paint2;
        new gj6();
        this.B = Looper.getMainLooper().getThread() == Thread.currentThread() ? lj6.a : new lu5((byte) 1);
        this.E = new RectF();
        this.i = q14Var;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        f();
        e(getState());
        this.A = new c81(this, (byte) 24);
    }

    public final void a(RectF rectF, Path path) {
        q14 q14Var = this.i;
        this.B.a(q14Var.a, q14Var.i, rectF, this.A, path);
        if (this.i.h != 1.0f) {
            Matrix matrix = this.q;
            matrix.reset();
            float f = this.i.h;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.E, true);
    }

    public final int b(int i) {
        int i2;
        q14 q14Var = this.i;
        float f = q14Var.m + 0.0f + q14Var.l;
        is1 is1Var = q14Var.b;
        if (is1Var == null || !is1Var.a || qo0.i(i, 255) != is1Var.d) {
            return i;
        }
        float f2 = is1Var.e;
        float fMin = (f2 <= 0.0f || f <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f / f2)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i);
        int iK = zc1.K(fMin, qo0.i(i, 255), is1Var.b);
        if (fMin > 0.0f && (i2 = is1Var.c) != 0) {
            iK = qo0.g(qo0.i(i2, is1.f), iK);
        }
        return qo0.i(iK, iAlpha);
    }

    public final RectF c() {
        Rect bounds = getBounds();
        RectF rectF = this.t;
        rectF.set(bounds);
        return rectF;
    }

    public final boolean d() {
        Paint.Style style = this.i.p;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.z.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        PorterDuffColorFilter porterDuffColorFilter = this.C;
        Paint paint = this.y;
        paint.setColorFilter(porterDuffColorFilter);
        int alpha = paint.getAlpha();
        int i = this.i.k;
        paint.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.D;
        Paint paint2 = this.z;
        paint2.setColorFilter(porterDuffColorFilter2);
        paint2.setStrokeWidth(this.i.j);
        int alpha2 = paint2.getAlpha();
        int i2 = this.i.k;
        paint2.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        boolean z = this.p;
        RectF rectF = this.u;
        Path path = this.s;
        Path path2 = this.r;
        if (z) {
            float f = -(d() ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            kj6 kj6Var = this.i.a;
            jj6 jj6VarD = kj6Var.d();
            hz0 l7Var = kj6Var.e;
            if (!(l7Var instanceof gu5)) {
                l7Var = new l7(f, l7Var);
            }
            jj6VarD.e = l7Var;
            hz0 l7Var2 = kj6Var.f;
            if (!(l7Var2 instanceof gu5)) {
                l7Var2 = new l7(f, l7Var2);
            }
            jj6VarD.f = l7Var2;
            hz0 l7Var3 = kj6Var.h;
            if (!(l7Var3 instanceof gu5)) {
                l7Var3 = new l7(f, l7Var3);
            }
            jj6VarD.h = l7Var3;
            hz0 l7Var4 = kj6Var.g;
            if (!(l7Var4 instanceof gu5)) {
                l7Var4 = new l7(f, l7Var4);
            }
            jj6VarD.g = l7Var4;
            kj6 kj6VarA = jj6VarD.a();
            this.x = kj6VarA;
            float f2 = this.i.i;
            rectF.set(c());
            float strokeWidth = d() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            this.B.a(kj6VarA, f2, rectF, null, path);
            a(c(), path2);
            this.p = false;
        }
        q14 q14Var = this.i;
        q14Var.getClass();
        if (q14Var.n > 0 && !this.i.a.c(c())) {
            path2.isConvex();
        }
        q14 q14Var2 = this.i;
        Paint.Style style = q14Var2.p;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            kj6 kj6Var2 = q14Var2.a;
            RectF rectFC = c();
            if (kj6Var2.c(rectFC)) {
                float fA = kj6Var2.f.a(rectFC) * this.i.i;
                canvas.drawRoundRect(rectFC, fA, fA, paint);
            } else {
                canvas.drawPath(path2, paint);
            }
        }
        if (d()) {
            kj6 kj6Var3 = this.x;
            rectF.set(c());
            float strokeWidth2 = d() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth2, strokeWidth2);
            if (kj6Var3.c(rectF)) {
                float fA2 = kj6Var3.f.a(rectF) * this.i.i;
                canvas.drawRoundRect(rectF, fA2, fA2, paint2);
            } else {
                canvas.drawPath(path, paint2);
            }
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final boolean e(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.i.c == null || color2 == (colorForState2 = this.i.c.getColorForState(iArr, (color2 = (paint2 = this.y).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.i.d == null || color == (colorForState = this.i.d.getColorForState(iArr, (color = (paint = this.z).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final boolean f() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.C;
        PorterDuffColorFilter porterDuffColorFilter3 = this.D;
        q14 q14Var = this.i;
        ColorStateList colorStateList = q14Var.e;
        PorterDuff.Mode mode = q14Var.f;
        if (colorStateList == null || mode == null) {
            int color = this.y.getColor();
            int iB = b(color);
            porterDuffColorFilter = iB != color ? new PorterDuffColorFilter(iB, PorterDuff.Mode.SRC_IN) : null;
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(b(colorStateList.getColorForState(getState(), 0)), mode);
        }
        this.C = porterDuffColorFilter;
        this.i.getClass();
        this.D = null;
        this.i.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.C) && Objects.equals(porterDuffColorFilter3, this.D)) ? false : true;
    }

    public final void g() {
        q14 q14Var = this.i;
        float f = q14Var.m + 0.0f;
        q14Var.n = (int) Math.ceil(0.75f * f);
        this.i.o = (int) Math.ceil(f * 0.25f);
        f();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.i.k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        this.i.getClass();
        if (this.i.a.c(c())) {
            outline.setRoundRect(getBounds(), this.i.a.e.a(c()) * this.i.i);
            return;
        }
        RectF rectFC = c();
        Path path = this.r;
        a(rectFC, path);
        if (Build.VERSION.SDK_INT >= 30) {
            pp1.a(outline, path);
        } else {
            try {
                op1.a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.i.g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.v;
        region.set(bounds);
        RectF rectFC = c();
        Path path = this.r;
        a(rectFC, path);
        Region region2 = this.w;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.p = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.i.e;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.i.getClass();
        ColorStateList colorStateList2 = this.i.d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.i.c;
        return colorStateList3 != null && colorStateList3.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        q14 q14Var = this.i;
        q14 q14Var2 = new q14();
        q14Var2.c = null;
        q14Var2.d = null;
        q14Var2.e = null;
        q14Var2.f = PorterDuff.Mode.SRC_IN;
        q14Var2.g = null;
        q14Var2.h = 1.0f;
        q14Var2.i = 1.0f;
        q14Var2.k = 255;
        q14Var2.l = 0.0f;
        q14Var2.m = 0.0f;
        q14Var2.n = 0;
        q14Var2.o = 0;
        q14Var2.p = Paint.Style.FILL_AND_STROKE;
        q14Var2.a = q14Var.a;
        q14Var2.b = q14Var.b;
        q14Var2.j = q14Var.j;
        q14Var2.c = q14Var.c;
        q14Var2.d = q14Var.d;
        q14Var2.f = q14Var.f;
        q14Var2.e = q14Var.e;
        q14Var2.k = q14Var.k;
        q14Var2.h = q14Var.h;
        q14Var2.o = q14Var.o;
        q14Var2.i = q14Var.i;
        q14Var2.l = q14Var.l;
        q14Var2.m = q14Var.m;
        q14Var2.n = q14Var.n;
        q14Var2.p = q14Var.p;
        Rect rect = q14Var.g;
        if (rect != null) {
            q14Var2.g = new Rect(rect);
        }
        this.i = q14Var2;
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.p = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z = e(iArr) || f();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        q14 q14Var = this.i;
        if (q14Var.k != i) {
            q14Var.k = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.i.getClass();
        super.invalidateSelf();
    }

    @Override // defpackage.yj6
    public final void setShapeAppearanceModel(kj6 kj6Var) {
        this.i.a = kj6Var;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.i.e = colorStateList;
        f();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        q14 q14Var = this.i;
        if (q14Var.f != mode) {
            q14Var.f = mode;
            f();
            super.invalidateSelf();
        }
    }

    public r14(kj6 kj6Var) {
        q14 q14Var = new q14();
        q14Var.c = null;
        q14Var.d = null;
        q14Var.e = null;
        q14Var.f = PorterDuff.Mode.SRC_IN;
        q14Var.g = null;
        q14Var.h = 1.0f;
        q14Var.i = 1.0f;
        q14Var.k = 255;
        q14Var.l = 0.0f;
        q14Var.m = 0.0f;
        q14Var.n = 0;
        q14Var.o = 0;
        q14Var.p = Paint.Style.FILL_AND_STROKE;
        q14Var.a = kj6Var;
        q14Var.b = null;
        this(q14Var);
    }
}
