package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import java.util.WeakHashMap;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class wp3 implements il6 {
    public AdapterView.OnItemClickListener A;
    public AdapterView.OnItemSelectedListener B;
    public final Handler G;
    public Rect I;
    public boolean J;
    public final eo K;
    public final Context i;
    public ListAdapter m;
    public lq1 n;
    public int q;
    public int r;
    public boolean t;
    public boolean u;
    public boolean v;
    public b21 y;
    public View z;
    public final int o = -2;
    public int p = -2;
    public final short s = 1002;
    public int w = 0;
    public final int x = ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
    public final tp3 C = new tp3(this, 1);
    public final vp3 D = new vp3(this);
    public final up3 E = new up3(this);
    public final tp3 F = new tp3(this, 0);
    public final Rect H = new Rect();

    public wp3(Context context, AttributeSet attributeSet, int i, int i2) {
        int resourceId;
        this.i = context;
        this.G = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, po5.o, i, 0);
        this.q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.r = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.t = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        eo eoVar = new eo(context, attributeSet, i, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, po5.s, i, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            eoVar.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        eoVar.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : l5.A(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.K = eoVar;
        eoVar.setInputMethodMode(1);
    }

    public lq1 a(Context context, boolean z) {
        return new lq1(context, z);
    }

    @Override // defpackage.il6
    public final boolean b() {
        return this.K.isShowing();
    }

    public final int c() {
        return this.q;
    }

    public final void d(int i) {
        this.q = i;
    }

    @Override // defpackage.il6
    public final void dismiss() {
        eo eoVar = this.K;
        eoVar.dismiss();
        eoVar.setContentView(null);
        this.n = null;
        this.G.removeCallbacks(this.C);
    }

    @Override // defpackage.il6
    public final void g() {
        int i;
        int iMakeMeasureSpec;
        int paddingBottom;
        lq1 lq1Var;
        lq1 lq1Var2 = this.n;
        Context context = this.i;
        eo eoVar = this.K;
        if (lq1Var2 == null) {
            lq1 lq1VarA = a(context, !this.J);
            this.n = lq1VarA;
            lq1VarA.setAdapter(this.m);
            this.n.setOnItemClickListener(this.A);
            this.n.setFocusable(true);
            this.n.setFocusableInTouchMode(true);
            this.n.setOnItemSelectedListener(new qp3(this, (byte) 0));
            this.n.setOnScrollListener(this.E);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.B;
            if (onItemSelectedListener != null) {
                this.n.setOnItemSelectedListener(onItemSelectedListener);
            }
            eoVar.setContentView(this.n);
        }
        Drawable background = eoVar.getBackground();
        Rect rect = this.H;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.t) {
                this.r = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int iA = rp3.a(eoVar, this.z, this.r, eoVar.getInputMethodMode() == 2);
        int i3 = this.o;
        if (i3 == -1) {
            paddingBottom = iA + i;
        } else {
            int i4 = this.p;
            if (i4 != -2) {
                iMakeMeasureSpec = i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA2 = this.n.a(iMakeMeasureSpec, iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.n.getPaddingBottom() + this.n.getPaddingTop() + i : 0);
        }
        boolean z = eoVar.getInputMethodMode() == 2;
        eoVar.setWindowLayoutType(this.s);
        if (!eoVar.isShowing()) {
            int width = this.p;
            if (width == -1) {
                width = -1;
            } else if (width == -2) {
                width = this.z.getWidth();
            }
            if (i3 == -1) {
                i3 = -1;
            } else if (i3 == -2) {
                i3 = paddingBottom;
            }
            eoVar.setWidth(width);
            eoVar.setHeight(i3);
            sp3.b(eoVar, true);
            eoVar.setOutsideTouchable(true);
            eoVar.setTouchInterceptor(this.D);
            if (this.v) {
                eoVar.setOverlapAnchor(this.u);
            }
            sp3.a(eoVar, this.I);
            eoVar.showAsDropDown(this.z, this.q, this.r, this.w);
            this.n.setSelection(-1);
            if ((!this.J || this.n.isInTouchMode()) && (lq1Var = this.n) != null) {
                lq1Var.setListSelectionHidden(true);
                lq1Var.requestLayout();
            }
            if (this.J) {
                return;
            }
            this.G.post(this.F);
            return;
        }
        View view = this.z;
        WeakHashMap weakHashMap = vo7.a;
        if (view.isAttachedToWindow()) {
            int width2 = this.p;
            if (width2 == -1) {
                width2 = -1;
            } else if (width2 == -2) {
                width2 = this.z.getWidth();
            }
            if (i3 == -1) {
                i3 = z ? paddingBottom : -1;
                int i5 = this.p;
                if (z) {
                    eoVar.setWidth(i5 == -1 ? -1 : 0);
                    eoVar.setHeight(0);
                } else {
                    eoVar.setWidth(i5 == -1 ? -1 : 0);
                    eoVar.setHeight(-1);
                }
            } else if (i3 == -2) {
                i3 = paddingBottom;
            }
            eoVar.setOutsideTouchable(true);
            View view2 = this.z;
            int i6 = width2;
            int i7 = this.q;
            int i8 = this.r;
            int i9 = i6 < 0 ? -1 : i6;
            if (i3 < 0) {
                i3 = -1;
            }
            eoVar.update(view2, i7, i8, i9, i3);
        }
    }

    public final Drawable h() {
        return this.K.getBackground();
    }

    @Override // defpackage.il6
    public final lq1 j() {
        return this.n;
    }

    public final void k(Drawable drawable) {
        this.K.setBackgroundDrawable(drawable);
    }

    public final void l(int i) {
        this.r = i;
        this.t = true;
    }

    public final int o() {
        if (this.t) {
            return this.r;
        }
        return 0;
    }

    public void p(ListAdapter listAdapter) {
        b21 b21Var = this.y;
        if (b21Var == null) {
            this.y = new b21(this, (byte) 1);
        } else {
            ListAdapter listAdapter2 = this.m;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(b21Var);
            }
        }
        this.m = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.y);
        }
        lq1 lq1Var = this.n;
        if (lq1Var != null) {
            lq1Var.setAdapter(this.m);
        }
    }

    public final void q(int i) {
        Drawable background = this.K.getBackground();
        if (background == null) {
            this.p = i;
            return;
        }
        Rect rect = this.H;
        background.getPadding(rect);
        this.p = rect.left + rect.right + i;
    }
}
