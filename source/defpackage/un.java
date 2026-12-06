package defpackage;

import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import com.auditive.app.R;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class un extends uq0 {
    public sn o;
    public final tn p;

    public un(ContextThemeWrapper contextThemeWrapper, int i) {
        int i2;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i;
        }
        super(contextThemeWrapper, i2);
        this.p = new tn(this);
        gn gnVarE = e();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((sn) gnVarE).X = i;
        gnVarE.a();
    }

    @Override // defpackage.uq0, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        sn snVar = (sn) e();
        snVar.l();
        ((ViewGroup) snVar.E.findViewById(android.R.id.content)).addView(view, layoutParams);
        snVar.r.a(snVar.q.getCallback());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        sn snVar = (sn) e();
        un unVar = snVar.o;
        if (snVar.c0) {
            snVar.q.getDecorView().removeCallbacks(snVar.e0);
        }
        snVar.U = true;
        if (snVar.W != -100) {
            un unVar2 = snVar.o;
        }
        sn.l0.remove(snVar.o.getClass().getName());
        on onVar = snVar.a0;
        if (onVar != null) {
            onVar.c();
        }
        on onVar2 = snVar.b0;
        if (onVar2 != null) {
            onVar2.c();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        tn tnVar = this.p;
        if (tnVar == null) {
            return false;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final gn e() {
        sn snVar = this.o;
        if (snVar != null) {
            return snVar;
        }
        int i = gn.i;
        sn snVar2 = new sn(this, this);
        this.o = snVar2;
        return snVar2;
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        sn snVar = (sn) e();
        snVar.l();
        return snVar.q.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        sn snVar = (sn) e();
        if (snVar.s != null) {
            snVar.q().getClass();
            snVar.r(0);
        }
    }

    @Override // defpackage.uq0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        sn snVar = (sn) e();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(snVar.p);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(snVar);
        } else if (!(layoutInflaterFrom.getFactory2() instanceof sn)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        e().a();
    }

    @Override // defpackage.uq0, android.app.Dialog
    public final void onStop() {
        pp7 pp7Var;
        super.onStop();
        yr7 yr7VarQ = ((sn) e()).q();
        if (yr7VarQ == null || (pp7Var = yr7VarQ.s) == null) {
            return;
        }
        pp7Var.a();
    }

    @Override // defpackage.uq0, android.app.Dialog
    public final void setContentView(int i) {
        sn snVar = (sn) e();
        snVar.l();
        ViewGroup viewGroup = (ViewGroup) snVar.E.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(snVar.p).inflate(i, viewGroup);
        snVar.r.a(snVar.q.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        gn gnVarE = e();
        String string = getContext().getString(i);
        sn snVar = (sn) gnVarE;
        snVar.t = string;
        ActionBarOverlayLayout actionBarOverlayLayout = snVar.u;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(string);
            return;
        }
        yr7 yr7Var = snVar.s;
        if (yr7Var == null) {
            TextView textView = snVar.F;
            if (textView != null) {
                textView.setText(string);
                return;
            }
            return;
        }
        cb7 cb7Var = (cb7) yr7Var.e;
        if (cb7Var.g) {
            return;
        }
        Toolbar toolbar = cb7Var.a;
        cb7Var.h = string;
        if ((cb7Var.b & 8) != 0) {
            toolbar.setTitle(string);
            if (cb7Var.g) {
                vo7.f(toolbar.getRootView(), string);
            }
        }
    }

    @Override // defpackage.uq0, android.app.Dialog
    public final void setContentView(View view) {
        sn snVar = (sn) e();
        snVar.l();
        ViewGroup viewGroup = (ViewGroup) snVar.E.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        snVar.r.a(snVar.q.getCallback());
    }

    @Override // defpackage.uq0, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        sn snVar = (sn) e();
        snVar.l();
        ViewGroup viewGroup = (ViewGroup) snVar.E.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        snVar.r.a(snVar.q.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        sn snVar = (sn) e();
        snVar.t = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = snVar.u;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        yr7 yr7Var = snVar.s;
        if (yr7Var != null) {
            cb7 cb7Var = (cb7) yr7Var.e;
            if (cb7Var.g) {
                return;
            }
            Toolbar toolbar = cb7Var.a;
            cb7Var.h = charSequence;
            if ((cb7Var.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (cb7Var.g) {
                    vo7.f(toolbar.getRootView(), charSequence);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = snVar.F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
