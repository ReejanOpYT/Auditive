package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.auditive.app.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class op3 extends BaseAdapter {
    public int i = -1;
    public final /* synthetic */ pp3 m;

    public op3(pp3 pp3Var) {
        this.m = pp3Var;
        a();
    }

    public final void a() {
        t94 t94Var = this.m.n;
        y94 y94Var = t94Var.v;
        if (y94Var != null) {
            t94Var.i();
            ArrayList arrayList = t94Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((y94) arrayList.get(i)) == y94Var) {
                    this.i = i;
                    return;
                }
            }
        }
        this.i = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final y94 getItem(int i) {
        t94 t94Var = this.m.n;
        t94Var.i();
        ArrayList arrayList = t94Var.j;
        int i2 = this.i;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (y94) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        t94 t94Var = this.m.n;
        t94Var.i();
        int size = t94Var.j.size();
        return this.i < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.m.m.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((ua4) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
