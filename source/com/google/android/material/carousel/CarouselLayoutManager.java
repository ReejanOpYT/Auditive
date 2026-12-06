package com.google.android.material.carousel;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.auditive.app.R;
import defpackage.ag0;
import defpackage.ed0;
import defpackage.fs5;
import defpackage.gn4;
import defpackage.gs5;
import defpackage.ls5;
import defpackage.oo5;
import defpackage.ps5;
import defpackage.tr;
import defpackage.yf0;
import defpackage.zf0;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class CarouselLayoutManager extends fs5 {
    public final tr o;
    public ag0 p;
    public final View.OnLayoutChangeListener q;

    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        Paint paint = new Paint();
        Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
        this.q = new View.OnLayoutChangeListener() { // from class: xf0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                if (i3 == i7 && i4 == i8 && i5 == i9 && i6 == i10) {
                    return;
                }
                view.post(new e0(this.a, (byte) 5));
            }
        };
        this.o = new tr((byte) 2);
        k0();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo5.b);
            typedArrayObtainStyledAttributes.getInt(0, 0);
            k0();
            y0(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // defpackage.fs5
    public final boolean K() {
        return true;
    }

    @Override // defpackage.fs5
    public final void P(RecyclerView recyclerView) {
        Context context = recyclerView.getContext();
        tr trVar = this.o;
        float dimension = trVar.i;
        if (dimension <= 0.0f) {
            dimension = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
        }
        trVar.i = dimension;
        float dimension2 = trVar.m;
        if (dimension2 <= 0.0f) {
            dimension2 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
        }
        trVar.m = dimension2;
        k0();
        recyclerView.addOnLayoutChangeListener(this.q);
    }

    @Override // defpackage.fs5
    public final void Q(RecyclerView recyclerView) {
        recyclerView.removeOnLayoutChangeListener(this.q);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    @Override // defpackage.fs5
    public final View R(View view, int i, ls5 ls5Var, ps5 ps5Var) {
        byte b;
        if (u() != 0) {
            boolean z = this.p.a;
            if (i == 1) {
                b = -1;
            } else if (i == 2) {
                b = 1;
            } else if (i != 17) {
                if (i != 33) {
                    if (i != 66) {
                        if (i != 130) {
                            Log.d("CarouselLayoutManager", "Unknown focus request:" + i);
                        } else if (z) {
                            b = 1;
                        }
                        b = -2147483648;
                    } else if (z) {
                        b = -2147483648;
                    } else if (x0()) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                } else if (z) {
                    b = -1;
                } else {
                    b = -2147483648;
                }
            } else if (z) {
                b = -2147483648;
            } else if (x0()) {
                b = 1;
            } else {
                b = -1;
            }
            if (b != -2147483648) {
                if (b == -1) {
                    if (fs5.G(view) != 0) {
                        int iG = fs5.G(t(0)) - 1;
                        if (iG < 0 || iG >= A()) {
                            return t(x0() ? u() - 1 : 0);
                        }
                        this.p.a();
                        throw null;
                    }
                } else if (fs5.G(view) != A() - 1) {
                    int iG2 = fs5.G(t(u() - 1)) + 1;
                    if (iG2 < 0 || iG2 >= A()) {
                        return t(x0() ? 0 : u() - 1);
                    }
                    this.p.a();
                    throw null;
                }
            }
        }
        return null;
    }

    @Override // defpackage.fs5
    public final void S(AccessibilityEvent accessibilityEvent) {
        super.S(accessibilityEvent);
        if (u() > 0) {
            accessibilityEvent.setFromIndex(fs5.G(t(0)));
            accessibilityEvent.setToIndex(fs5.G(t(u() - 1)));
        }
    }

    @Override // defpackage.fs5
    public final void V(int i, int i2) {
        A();
    }

    @Override // defpackage.fs5
    public final void Y(int i, int i2) {
        A();
    }

    @Override // defpackage.fs5
    public final void a0(ls5 ls5Var, ps5 ps5Var) {
        if (ps5Var.b() > 0) {
            if ((w0() ? this.m : this.n) > 0.0f) {
                x0();
                View view = ls5Var.i(0, Long.MAX_VALUE).a;
                ed0.l("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
                return;
            }
        }
        f0(ls5Var);
    }

    @Override // defpackage.fs5
    public final boolean c() {
        return w0();
    }

    @Override // defpackage.fs5
    public final boolean d() {
        return !w0();
    }

    @Override // defpackage.fs5
    public final boolean j0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }

    @Override // defpackage.fs5
    public final int l0(int i, ls5 ls5Var, ps5 ps5Var) {
        if (!w0() || u() == 0 || i == 0) {
            return 0;
        }
        View view = ls5Var.i(0, Long.MAX_VALUE).a;
        ed0.l("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        return 0;
    }

    @Override // defpackage.fs5
    public final int m0(int i, ls5 ls5Var, ps5 ps5Var) {
        if (!d() || u() == 0 || i == 0) {
            return 0;
        }
        View view = ls5Var.i(0, Long.MAX_VALUE).a;
        ed0.l("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        return 0;
    }

    @Override // defpackage.fs5
    public final gs5 q() {
        return new gs5(-2, -2);
    }

    public final boolean w0() {
        return !this.p.a;
    }

    @Override // defpackage.fs5
    public final void x(View view, Rect rect) {
        super.x(view, rect);
        rect.centerY();
        if (w0()) {
            rect.centerX();
        }
        throw null;
    }

    public final boolean x0() {
        return w0() && B() == 1;
    }

    public final void y0(int i) {
        ag0 zf0Var;
        if (i != 0 && i != 1) {
            ed0.j(gn4.l(i, "invalid orientation:"));
            return;
        }
        b(null);
        ag0 ag0Var = this.p;
        if (ag0Var == null || i != ag0Var.a) {
            if (i == 0) {
                zf0Var = new zf0(this);
            } else {
                if (i != 1) {
                    ed0.j("invalid orientation");
                    return;
                }
                zf0Var = new yf0(1);
            }
            this.p = zf0Var;
            k0();
        }
    }

    public CarouselLayoutManager() {
        tr trVar = new tr((byte) 2);
        Paint paint = new Paint();
        Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
        this.q = new View.OnLayoutChangeListener() { // from class: xf0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                if (i3 == i7 && i4 == i8 && i5 == i9 && i6 == i10) {
                    return;
                }
                view.post(new e0(this.a, (byte) 5));
            }
        };
        this.o = trVar;
        k0();
        y0(0);
    }
}
