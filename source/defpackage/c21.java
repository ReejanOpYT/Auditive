package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import com.auditive.app.R;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c21 extends BaseAdapter implements Filterable {
    public boolean i;
    public boolean m;
    public Cursor n;
    public int o;
    public a21 p;
    public b21 q;
    public f21 r;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.n;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                a21 a21Var = this.p;
                if (a21Var != null) {
                    cursor2.unregisterContentObserver(a21Var);
                }
                b21 b21Var = this.q;
                if (b21Var != null) {
                    cursor2.unregisterDataSetObserver(b21Var);
                }
            }
            this.n = cursor;
            if (cursor != null) {
                a21 a21Var2 = this.p;
                if (a21Var2 != null) {
                    cursor.registerContentObserver(a21Var2);
                }
                b21 b21Var2 = this.q;
                if (b21Var2 != null) {
                    cursor.registerDataSetObserver(b21Var2);
                }
                this.o = cursor.getColumnIndexOrThrow("_id");
                this.i = true;
                notifyDataSetChanged();
            } else {
                this.o = -1;
                this.i = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.i || (cursor = this.n) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.i) {
            return null;
        }
        this.n.moveToPosition(i);
        if (view == null) {
            lx6 lx6Var = (lx6) this;
            view = lx6Var.u.inflate(lx6Var.t, viewGroup, false);
        }
        a(view, this.n);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        f21 f21Var = this.r;
        if (f21Var != null) {
            return f21Var;
        }
        f21 f21Var2 = new f21();
        f21Var2.a = this;
        this.r = f21Var2;
        return f21Var2;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Cursor cursor;
        if (!this.i || (cursor = this.n) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.n;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        Cursor cursor;
        if (this.i && (cursor = this.n) != null && cursor.moveToPosition(i)) {
            return this.n.getLong(this.o);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.i) {
            ed0.l("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.n.moveToPosition(i)) {
            ed0.l(gn4.l(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            lx6 lx6Var = (lx6) this;
            view = lx6Var.u.inflate(lx6Var.s, viewGroup, false);
            view.setTag(new kx6(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(lx6Var.z);
        }
        a(view, this.n);
        return view;
    }
}
