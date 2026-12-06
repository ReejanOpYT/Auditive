package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qm7 extends hm7 {
    public static final PorterDuff.Mode u = PorterDuff.Mode.SRC_IN;
    public om7 m;
    public PorterDuffColorFilter n;
    public ColorFilter o;
    public boolean p;
    public boolean q;
    public final float[] r;
    public final Matrix s;
    public final Rect t;

    public qm7() {
        this.q = true;
        this.r = new float[9];
        this.s = new Matrix();
        this.t = new Rect();
        om7 om7Var = new om7();
        om7Var.c = null;
        om7Var.d = u;
        om7Var.b = new nm7();
        this.m = om7Var;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.i;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.t;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.o;
        if (colorFilter == null) {
            colorFilter = this.n;
        }
        Matrix matrix = this.s;
        canvas.getMatrix(matrix);
        float[] fArr = this.r;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        om7 om7Var = this.m;
        Bitmap bitmap = om7Var.f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != om7Var.f.getHeight()) {
            om7Var.f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            om7Var.k = true;
        }
        boolean z = this.q;
        om7 om7Var2 = this.m;
        if (!z) {
            om7Var2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(om7Var2.f);
            nm7 nm7Var = om7Var2.b;
            nm7Var.a(nm7Var.g, nm7.p, canvas2, iMin, iMin2);
        } else if (om7Var2.k || om7Var2.g != om7Var2.c || om7Var2.h != om7Var2.d || om7Var2.j != om7Var2.e || om7Var2.i != om7Var2.b.getRootAlpha()) {
            om7 om7Var3 = this.m;
            om7Var3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(om7Var3.f);
            nm7 nm7Var2 = om7Var3.b;
            nm7Var2.a(nm7Var2.g, nm7.p, canvas3, iMin, iMin2);
            om7 om7Var4 = this.m;
            om7Var4.g = om7Var4.c;
            om7Var4.h = om7Var4.d;
            om7Var4.i = om7Var4.b.getRootAlpha();
            om7Var4.j = om7Var4.e;
            om7Var4.k = false;
        }
        om7 om7Var5 = this.m;
        if (om7Var5.b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (om7Var5.l == null) {
                Paint paint2 = new Paint();
                om7Var5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            om7Var5.l.setAlpha(om7Var5.b.getRootAlpha());
            om7Var5.l.setColorFilter(colorFilter);
            paint = om7Var5.l;
        }
        canvas.drawBitmap(om7Var5.f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.i;
        return drawable != null ? drawable.getAlpha() : this.m.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.i;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.m.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.i;
        return drawable != null ? drawable.getColorFilter() : this.o;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.i != null) {
            return new pm7(this.i.getConstantState());
        }
        this.m.a = getChangingConfigurations();
        return this.m;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.i;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.m.b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.i;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.m.b.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.i;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i;
        int i2;
        int i3;
        int i4;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        om7 om7Var = this.m;
        om7Var.b = new nm7();
        TypedArray typedArrayS = ic6.s(resources, theme, attributeSet, u14.a);
        om7 om7Var2 = this.m;
        nm7 nm7Var = om7Var2.b;
        int i5 = !ic6.o(xmlPullParser, "tintMode") ? -1 : typedArrayS.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i6 = 3;
        if (i5 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i5 != 5) {
            if (i5 != 9) {
                switch (i5) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        om7Var2.d = mode;
        ColorStateList colorStateListL = ic6.l(typedArrayS, xmlPullParser, theme);
        if (colorStateListL != null) {
            om7Var2.c = colorStateListL;
        }
        boolean z = om7Var2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = typedArrayS.getBoolean(5, z);
        }
        om7Var2.e = z;
        float f = nm7Var.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = typedArrayS.getFloat(7, f);
        }
        nm7Var.j = f;
        float f2 = nm7Var.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = typedArrayS.getFloat(8, f2);
        }
        nm7Var.k = f2;
        if (nm7Var.j <= 0.0f) {
            throw new XmlPullParserException(typedArrayS.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayS.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        nm7Var.h = typedArrayS.getDimension(3, nm7Var.h);
        int i7 = 2;
        float dimension = typedArrayS.getDimension(2, nm7Var.i);
        nm7Var.i = dimension;
        if (nm7Var.h <= 0.0f) {
            throw new XmlPullParserException(typedArrayS.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayS.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = nm7Var.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = typedArrayS.getFloat(4, alpha);
        }
        nm7Var.setAlpha(alpha);
        String string = typedArrayS.getString(0);
        if (string != null) {
            nm7Var.m = string;
            nm7Var.o.put(string, nm7Var);
        }
        typedArrayS.recycle();
        om7Var.a = getChangingConfigurations();
        int i8 = 1;
        om7Var.k = true;
        om7 om7Var3 = this.m;
        nm7 nm7Var2 = om7Var3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        km7 km7Var = nm7Var2.g;
        nr nrVar = nm7Var2.o;
        arrayDeque.push(km7Var);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i8 && (xmlPullParser.getDepth() >= depth || eventType != i6)) {
            if (eventType == i7) {
                String name = xmlPullParser.getName();
                km7 km7Var2 = (km7) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    jm7 jm7Var = new jm7();
                    jm7Var.e = 0.0f;
                    jm7Var.g = 1.0f;
                    jm7Var.h = 1.0f;
                    jm7Var.i = 0.0f;
                    jm7Var.j = 1.0f;
                    jm7Var.k = 0.0f;
                    Paint.Cap cap2 = Paint.Cap.BUTT;
                    jm7Var.l = cap2;
                    Paint.Join join2 = Paint.Join.MITER;
                    jm7Var.m = join2;
                    jm7Var.n = 4.0f;
                    TypedArray typedArrayS2 = ic6.s(resources, theme, attributeSet, u14.c);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = typedArrayS2.getString(0);
                        if (string2 != null) {
                            jm7Var.b = string2;
                        }
                        String string3 = typedArrayS2.getString(2);
                        if (string3 != null) {
                            jm7Var.a = zc1.u(string3);
                        }
                        jm7Var.f = ic6.m(typedArrayS2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = jm7Var.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = typedArrayS2.getFloat(12, f3);
                        }
                        jm7Var.h = f3;
                        int i9 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayS2.getInt(8, -1) : -1;
                        Paint.Cap cap3 = jm7Var.l;
                        if (i9 == 0) {
                            cap = cap2;
                        } else if (i9 != 1) {
                            cap = i9 != 2 ? cap3 : Paint.Cap.SQUARE;
                        } else {
                            cap = Paint.Cap.ROUND;
                        }
                        jm7Var.l = cap;
                        int i10 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayS2.getInt(9, -1) : -1;
                        Paint.Join join3 = jm7Var.m;
                        if (i10 == 0) {
                            join = join2;
                        } else if (i10 != 1) {
                            join = i10 != 2 ? join3 : Paint.Join.BEVEL;
                        } else {
                            join = Paint.Join.ROUND;
                        }
                        jm7Var.m = join;
                        float f4 = jm7Var.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = typedArrayS2.getFloat(10, f4);
                        }
                        jm7Var.n = f4;
                        jm7Var.d = ic6.m(typedArrayS2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = jm7Var.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = typedArrayS2.getFloat(11, f5);
                        }
                        jm7Var.g = f5;
                        float f6 = jm7Var.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = typedArrayS2.getFloat(4, f6);
                        }
                        jm7Var.e = f6;
                        float f7 = jm7Var.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = typedArrayS2.getFloat(6, f7);
                        }
                        jm7Var.j = f7;
                        float f8 = jm7Var.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = typedArrayS2.getFloat(7, f8);
                        }
                        jm7Var.k = f8;
                        float f9 = jm7Var.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = typedArrayS2.getFloat(5, f9);
                        }
                        jm7Var.i = f9;
                        int i11 = jm7Var.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i11 = typedArrayS2.getInt(13, i11);
                        }
                        jm7Var.c = i11;
                    }
                    typedArrayS2.recycle();
                    km7Var2.b.add(jm7Var);
                    if (jm7Var.getPathName() != null) {
                        nrVar.put(jm7Var.getPathName(), jm7Var);
                    }
                    om7Var3.a = om7Var3.a;
                    i4 = 1;
                    z2 = false;
                } else {
                    if ("clip-path".equals(name)) {
                        im7 im7Var = new im7();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                            TypedArray typedArrayS3 = ic6.s(resources, theme, attributeSet, u14.d);
                            String string4 = typedArrayS3.getString(0);
                            if (string4 != null) {
                                im7Var.b = string4;
                            }
                            String string5 = typedArrayS3.getString(1);
                            if (string5 != null) {
                                im7Var.a = zc1.u(string5);
                            }
                            im7Var.c = !ic6.o(xmlPullParser, "fillType") ? 0 : typedArrayS3.getInt(2, 0);
                            typedArrayS3.recycle();
                        }
                        km7Var2.b.add(im7Var);
                        if (im7Var.getPathName() != null) {
                            nrVar.put(im7Var.getPathName(), im7Var);
                        }
                        om7Var3.a = om7Var3.a;
                    } else if ("group".equals(name)) {
                        km7 km7Var3 = new km7();
                        TypedArray typedArrayS4 = ic6.s(resources, theme, attributeSet, u14.b);
                        float f10 = km7Var3.c;
                        if (ic6.o(xmlPullParser, "rotation")) {
                            f10 = typedArrayS4.getFloat(5, f10);
                        }
                        km7Var3.c = f10;
                        i4 = 1;
                        km7Var3.d = typedArrayS4.getFloat(1, km7Var3.d);
                        km7Var3.e = typedArrayS4.getFloat(2, km7Var3.e);
                        float f11 = km7Var3.f;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                            f11 = typedArrayS4.getFloat(3, f11);
                        }
                        km7Var3.f = f11;
                        float f12 = km7Var3.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                            f12 = typedArrayS4.getFloat(4, f12);
                        }
                        km7Var3.g = f12;
                        float f13 = km7Var3.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                            f13 = typedArrayS4.getFloat(6, f13);
                        }
                        km7Var3.h = f13;
                        float f14 = km7Var3.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                            f14 = typedArrayS4.getFloat(7, f14);
                        }
                        km7Var3.i = f14;
                        String string6 = typedArrayS4.getString(0);
                        if (string6 != null) {
                            km7Var3.k = string6;
                        }
                        km7Var3.c();
                        typedArrayS4.recycle();
                        km7Var2.b.add(km7Var3);
                        arrayDeque.push(km7Var3);
                        if (km7Var3.getGroupName() != null) {
                            nrVar.put(km7Var3.getGroupName(), km7Var3);
                        }
                        om7Var3.a = om7Var3.a;
                    }
                    i4 = 1;
                }
                i3 = i4;
                i2 = 3;
            } else {
                i = depth;
                i2 = i6;
                i3 = 1;
                if (eventType == i2 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i6 = i2;
            i8 = i3;
            depth = i;
            i7 = 2;
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.n = a(om7Var.c, om7Var.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.i;
        return drawable != null ? drawable.isAutoMirrored() : this.m.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.i;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        om7 om7Var = this.m;
        if (om7Var == null) {
            return false;
        }
        nm7 nm7Var = om7Var.b;
        Boolean boolValueOf = nm7Var.n;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(nm7Var.g.a());
            nm7Var.n = boolValueOf;
        }
        if (boolValueOf.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.m.c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.p && super.mutate() == this) {
            om7 om7Var = this.m;
            om7 om7Var2 = new om7();
            om7Var2.c = null;
            om7Var2.d = u;
            if (om7Var != null) {
                om7Var2.a = om7Var.a;
                nm7 nm7Var = new nm7(om7Var.b);
                om7Var2.b = nm7Var;
                if (om7Var.b.e != null) {
                    nm7Var.e = new Paint(om7Var.b.e);
                }
                if (om7Var.b.d != null) {
                    om7Var2.b.d = new Paint(om7Var.b.d);
                }
                om7Var2.c = om7Var.c;
                om7Var2.d = om7Var.d;
                om7Var2.e = om7Var.e;
            }
            this.m = om7Var2;
            this.p = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.i;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        om7 om7Var = this.m;
        ColorStateList colorStateList = om7Var.c;
        if (colorStateList == null || (mode = om7Var.d) == null) {
            z = false;
        } else {
            this.n = a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        nm7 nm7Var = om7Var.b;
        Boolean boolValueOf = nm7Var.n;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(nm7Var.g.a());
            nm7Var.n = boolValueOf;
        }
        if (boolValueOf.booleanValue()) {
            boolean zB = om7Var.b.g.b(iArr);
            om7Var.k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.m.b.getRootAlpha() != i) {
            this.m.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.m.e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.o = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        om7 om7Var = this.m;
        if (om7Var.c != colorStateList) {
            om7Var.c = colorStateList;
            this.n = a(colorStateList, om7Var.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        om7 om7Var = this.m;
        if (om7Var.d != mode) {
            om7Var.d = mode;
            this.n = a(om7Var.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.i;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public qm7(om7 om7Var) {
        this.q = true;
        this.r = new float[9];
        this.s = new Matrix();
        this.t = new Rect();
        this.m = om7Var;
        this.n = a(om7Var.c, om7Var.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
