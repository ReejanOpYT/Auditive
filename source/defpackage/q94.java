package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q94 extends BaseAdapter {
    public final t94 i;
    public int m = -1;
    public boolean n;
    public final boolean o;
    public final LayoutInflater p;
    public final int q;

    public q94(t94 t94Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.o = z;
        this.p = layoutInflater;
        this.i = t94Var;
        this.q = i;
        a();
    }

    public final void a() {
        t94 t94Var = this.i;
        y94 y94Var = t94Var.v;
        if (y94Var != null) {
            t94Var.i();
            ArrayList arrayList = t94Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((y94) arrayList.get(i)) == y94Var) {
                    this.m = i;
                    return;
                }
            }
        }
        this.m = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final y94 getItem(int i) {
        ArrayList arrayListL;
        boolean z = this.o;
        t94 t94Var = this.i;
        if (z) {
            t94Var.i();
            arrayListL = t94Var.j;
        } else {
            arrayListL = t94Var.l();
        }
        int i2 = this.m;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (y94) arrayListL.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListL;
        boolean z = this.o;
        t94 t94Var = this.i;
        if (z) {
            t94Var.i();
            arrayListL = t94Var.j;
        } else {
            arrayListL = t94Var.l();
        }
        return this.m < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.p.inflate(this.q, viewGroup, false);
        }
        int i2 = getItem(i).b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.i.m() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        ua4 ua4Var = (ua4) view;
        if (this.n) {
            listMenuItemView.setForceShowIcon(true);
        }
        ua4Var.a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
