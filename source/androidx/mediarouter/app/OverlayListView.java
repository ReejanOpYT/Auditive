package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import android.widget.ListView;
import defpackage.c84;
import defpackage.k05;
import defpackage.m71;
import defpackage.u64;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class OverlayListView extends ListView {
    public final ArrayList i;

    public OverlayListView(Context context) {
        super(context);
        this.i = new ArrayList();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        super.onDraw(canvas);
        ArrayList arrayList = this.i;
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                k05 k05Var = (k05) it.next();
                BitmapDrawable bitmapDrawable = k05Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = k05Var.a;
                Rect rect = k05Var.c;
                if (k05Var.k) {
                    z = false;
                } else {
                    float fMax = k05Var.j ? Math.max(0.0f, Math.min(1.0f, (drawingTime - k05Var.i) / k05Var.e)) : 0.0f;
                    Interpolator interpolator = k05Var.d;
                    float interpolation = interpolator == null ? fMax : interpolator.getInterpolation(fMax);
                    int i = (int) (k05Var.g * interpolation);
                    Rect rect2 = k05Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float f = ((k05Var.h - 1.0f) * interpolation) + 1.0f;
                    k05Var.b = f;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (f * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (k05Var.j && fMax >= 1.0f) {
                        k05Var.k = true;
                        m71 m71Var = k05Var.l;
                        if (m71Var != null) {
                            u64 u64Var = (u64) m71Var.n;
                            u64Var.U.remove((c84) m71Var.m);
                            u64Var.Q.notifyDataSetChanged();
                        }
                    }
                    z = !k05Var.k;
                }
                if (!z) {
                    it.remove();
                }
            }
        }
    }

    public OverlayListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new ArrayList();
    }
}
