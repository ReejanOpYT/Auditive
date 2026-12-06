package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g14 extends ArrayAdapter {
    public ColorStateList i;
    public ColorStateList m;
    public final /* synthetic */ h14 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g14(h14 h14Var, Context context, int i, String[] strArr) {
        super(context, i, strArr);
        this.n = h14Var;
        a();
    }

    public final void a() {
        ColorStateList colorStateList;
        h14 h14Var = this.n;
        ColorStateList colorStateList2 = h14Var.v;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.m = colorStateList;
        if (h14Var.u != 0 && h14Var.v != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{qo0.g(h14Var.v.getColorForState(iArr3, 0), h14Var.u), qo0.g(h14Var.v.getColorForState(iArr2, 0), h14Var.u), h14Var.u});
        }
        this.i = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            h14 h14Var = this.n;
            Drawable rippleDrawable = null;
            if (h14Var.getText().toString().contentEquals(textView.getText()) && h14Var.u != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(h14Var.u);
                if (this.m != null) {
                    colorDrawable.setTintList(this.i);
                    rippleDrawable = new RippleDrawable(this.m, colorDrawable, null);
                } else {
                    rippleDrawable = colorDrawable;
                }
            }
            WeakHashMap weakHashMap = vo7.a;
            textView.setBackground(rippleDrawable);
        }
        return view2;
    }
}
