package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class m64 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ boolean i;
    public final /* synthetic */ u64 m;

    public m64(u64 u64Var, boolean z) {
        this.m = u64Var;
        this.i = z;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iM;
        HashMap map;
        HashMap map2;
        Bitmap bitmap;
        u64 u64Var = this.m;
        u64Var.E.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (u64Var.q0) {
            u64Var.r0 = true;
            return;
        }
        c84 c84Var = u64Var.t;
        int i = u64Var.L.getLayoutParams().height;
        u64.p(u64Var.L, -1);
        u64Var.v(u64Var.j());
        View decorView = u64Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(u64Var.getWindow().getAttributes().width, 1073741824), 0);
        u64.p(u64Var.L, i);
        if (!(u64Var.F.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) u64Var.F.getDrawable()).getBitmap()) == null) {
            iM = 0;
        } else {
            iM = u64Var.m(bitmap.getWidth(), bitmap.getHeight());
            u64Var.F.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        }
        int iN = u64Var.n(u64Var.j());
        int size = u64Var.R.size();
        int size2 = u64Var.o() ? Collections.unmodifiableList(c84Var.v).size() * u64Var.Z : 0;
        if (size > 0) {
            size2 += u64Var.b0;
        }
        int iMin = Math.min(size2, u64Var.a0);
        if (!u64Var.p0) {
            iMin = 0;
        }
        int iMax = Math.max(iM, iMin) + iN;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int iHeight = rect.height() - (u64Var.D.getMeasuredHeight() - u64Var.E.getMeasuredHeight());
        if (iM <= 0 || iMax > iHeight) {
            if (u64Var.L.getMeasuredHeight() + u64Var.P.getLayoutParams().height >= u64Var.E.getMeasuredHeight()) {
                u64Var.F.setVisibility(8);
            }
            iMax = iMin + iN;
            iM = 0;
        } else {
            u64Var.F.setVisibility(0);
            u64.p(u64Var.F, iM);
        }
        if (!u64Var.j() || iMax > iHeight) {
            u64Var.M.setVisibility(8);
        } else {
            u64Var.M.setVisibility(0);
        }
        u64Var.v(u64Var.M.getVisibility() == 0);
        int iN2 = u64Var.n(u64Var.M.getVisibility() == 0);
        int iMax2 = Math.max(iM, iMin) + iN2;
        if (iMax2 > iHeight) {
            iMin -= iMax2 - iHeight;
        } else {
            iHeight = iMax2;
        }
        u64Var.L.clearAnimation();
        u64Var.P.clearAnimation();
        u64Var.E.clearAnimation();
        LinearLayout linearLayout = u64Var.L;
        boolean z = this.i;
        if (z) {
            u64Var.i(linearLayout, iN2);
            u64Var.i(u64Var.P, iMin);
            u64Var.i(u64Var.E, iHeight);
        } else {
            u64.p(linearLayout, iN2);
            u64.p(u64Var.P, iMin);
            u64.p(u64Var.E, iHeight);
        }
        u64.p(u64Var.C, rect.height());
        List listUnmodifiableList = Collections.unmodifiableList(c84Var.v);
        boolean zIsEmpty = listUnmodifiableList.isEmpty();
        ArrayList arrayList = u64Var.R;
        if (zIsEmpty) {
            arrayList.clear();
            u64Var.Q.notifyDataSetChanged();
            return;
        }
        if (new HashSet(arrayList).equals(new HashSet(listUnmodifiableList))) {
            u64Var.Q.notifyDataSetChanged();
            return;
        }
        if (z) {
            OverlayListView overlayListView = u64Var.P;
            t64 t64Var = u64Var.Q;
            map = new HashMap();
            int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
            for (int i2 = 0; i2 < overlayListView.getChildCount(); i2++) {
                Object item = t64Var.getItem(firstVisiblePosition + i2);
                View childAt = overlayListView.getChildAt(i2);
                map.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
            }
        } else {
            map = null;
        }
        if (z) {
            Context context = u64Var.u;
            OverlayListView overlayListView2 = u64Var.P;
            t64 t64Var2 = u64Var.Q;
            map2 = new HashMap();
            int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
            for (int i3 = 0; i3 < overlayListView2.getChildCount(); i3++) {
                Object item2 = t64Var2.getItem(firstVisiblePosition2 + i3);
                View childAt2 = overlayListView2.getChildAt(i3);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                childAt2.draw(new Canvas(bitmapCreateBitmap));
                map2.put(item2, new BitmapDrawable(context.getResources(), bitmapCreateBitmap));
            }
        } else {
            map2 = null;
        }
        ArrayList arrayList2 = u64Var.R;
        HashSet hashSet = new HashSet(listUnmodifiableList);
        hashSet.removeAll(arrayList2);
        u64Var.S = hashSet;
        HashSet hashSet2 = new HashSet(u64Var.R);
        hashSet2.removeAll(listUnmodifiableList);
        u64Var.T = hashSet2;
        u64Var.R.addAll(0, u64Var.S);
        u64Var.R.removeAll(u64Var.T);
        u64Var.Q.notifyDataSetChanged();
        if (z && u64Var.p0) {
            if (u64Var.T.size() + u64Var.S.size() > 0) {
                u64Var.P.setEnabled(false);
                u64Var.P.requestLayout();
                u64Var.q0 = true;
                u64Var.P.getViewTreeObserver().addOnGlobalLayoutListener(new o64(u64Var, map, map2));
                return;
            }
        }
        u64Var.S = null;
        u64Var.T = null;
    }
}
