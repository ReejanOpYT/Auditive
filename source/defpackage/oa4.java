package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class oa4 extends lq1 {
    public y94 A;
    public final byte x;
    public final byte y;
    public x94 z;

    public oa4(Context context, boolean z) {
        super(context, z);
        if (1 == na4.a(context.getResources().getConfiguration())) {
            this.x = (byte) 21;
            this.y = (byte) 22;
        } else {
            this.x = (byte) 22;
            this.y = (byte) 21;
        }
    }

    @Override // defpackage.lq1, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        q94 q94Var;
        int headersCount;
        int iPointToPosition;
        int i;
        if (this.z != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                q94Var = (q94) headerViewListAdapter.getWrappedAdapter();
            } else {
                q94Var = (q94) adapter;
                headersCount = 0;
            }
            y94 y94VarB = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= q94Var.getCount()) ? null : q94Var.getItem(i);
            y94 y94Var = this.A;
            if (y94Var != y94VarB) {
                t94 t94Var = q94Var.i;
                if (y94Var != null) {
                    this.z.e(t94Var, y94Var);
                }
                this.A = y94VarB;
                if (y94VarB != null) {
                    this.z.t(t94Var, y94VarB);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.x) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.y) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (q94) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (q94) adapter).i.c(false);
        return true;
    }

    public void setHoverListener(x94 x94Var) {
        this.z = x94Var;
    }

    @Override // defpackage.lq1, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
