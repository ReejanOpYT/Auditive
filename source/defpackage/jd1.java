package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.auditive.app.R;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class jd1 extends ad2 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public final gd1 d0;
    public final hd1 e0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public final c81 l0;
    public Dialog m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;

    public jd1() {
        new xd((Object) this, (byte) 5);
        this.d0 = new gd1(this);
        this.e0 = new hd1(this);
        this.f0 = 0;
        this.g0 = 0;
        this.h0 = true;
        this.i0 = true;
        this.j0 = -1;
        this.l0 = new c81(this, (byte) 4);
        this.q0 = false;
    }

    public Dialog D() {
        if (od2.G(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new uq0(A(), this.g0);
    }

    @Override // defpackage.ad2
    public final y81 a() {
        return new id1(this, new id1(this));
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.n0) {
            return;
        }
        if (od2.G(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        if (this.o0) {
            return;
        }
        this.o0 = true;
        this.p0 = false;
        Dialog dialog = this.m0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.m0.dismiss();
        }
        this.n0 = true;
        if (this.j0 >= 0) {
            od2 od2VarL = l();
            int i = this.j0;
            if (i < 0) {
                ed0.j(gn4.l(i, "Bad id: "));
                return;
            } else {
                od2VarL.w(new nd2(od2VarL, i), true);
                this.j0 = -1;
                return;
            }
        }
        l10 l10Var = new l10(l());
        l10Var.o = true;
        od2 od2Var = this.C;
        if (od2Var == null || od2Var == l10Var.p) {
            l10Var.b(new zd2(3, this));
            l10Var.d(true);
        } else {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
    }

    @Override // defpackage.ad2
    public final void r(rq2 rq2Var) {
        Object obj;
        super.r(rq2Var);
        sl4 sl4Var = this.X;
        sl4Var.getClass();
        sl4.a("observeForever");
        c81 c81Var = this.l0;
        lq3 lq3Var = new lq3(sl4Var, c81Var);
        q06 q06Var = sl4Var.b;
        n06 n06VarA = q06Var.a(c81Var);
        if (n06VarA != null) {
            obj = n06VarA.m;
        } else {
            n06 n06Var = new n06(c81Var, lq3Var);
            q06Var.o++;
            n06 n06Var2 = q06Var.m;
            if (n06Var2 == null) {
                q06Var.i = n06Var;
                q06Var.m = n06Var;
            } else {
                n06Var2.n = n06Var;
                n06Var.o = n06Var2;
                q06Var.m = n06Var;
            }
            obj = null;
        }
        if (((lq3) obj) == null) {
            lq3Var.a(true);
        }
        if (this.p0) {
            return;
        }
        this.o0 = false;
    }

    @Override // defpackage.ad2
    public final void s(Bundle bundle) {
        Parcelable parcelable;
        this.N = true;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.E.Q(parcelable);
            pd2 pd2Var = this.E;
            pd2Var.E = false;
            pd2Var.F = false;
            pd2Var.L.g = false;
            pd2Var.t(1);
        }
        pd2 pd2Var2 = this.E;
        if (pd2Var2.s < 1) {
            pd2Var2.E = false;
            pd2Var2.F = false;
            pd2Var2.L.g = false;
            pd2Var2.t(1);
        }
        new Handler();
        this.i0 = this.H == 0;
        if (bundle != null) {
            this.f0 = bundle.getInt("android:style", 0);
            this.g0 = bundle.getInt("android:theme", 0);
            this.h0 = bundle.getBoolean("android:cancelable", true);
            this.i0 = bundle.getBoolean("android:showsDialog", this.i0);
            this.j0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // defpackage.ad2
    public final void t() {
        this.N = true;
        Dialog dialog = this.m0;
        if (dialog != null) {
            this.n0 = true;
            dialog.setOnDismissListener(null);
            this.m0.dismiss();
            if (!this.o0) {
                onDismiss(this.m0);
            }
            this.m0 = null;
            this.q0 = false;
        }
    }

    @Override // defpackage.ad2
    public final void u() {
        this.N = true;
        if (!this.p0 && !this.o0) {
            this.o0 = true;
        }
        sl4 sl4Var = this.X;
        sl4Var.getClass();
        sl4.a("removeObserver");
        lq3 lq3Var = (lq3) sl4Var.b.b(this.l0);
        if (lq3Var == null) {
            return;
        }
        lq3Var.a(false);
    }

    @Override // defpackage.ad2
    public final LayoutInflater v(Bundle bundle) {
        LayoutInflater layoutInflaterV = super.v(bundle);
        boolean z = this.i0;
        if (z && !this.k0) {
            if (z && !this.q0) {
                try {
                    this.k0 = true;
                    Dialog dialogD = D();
                    this.m0 = dialogD;
                    if (this.i0) {
                        int i = this.f0;
                        if (i == 1 || i == 2) {
                            dialogD.requestWindowFeature(1);
                        } else if (i == 3) {
                            Window window = dialogD.getWindow();
                            if (window != null) {
                                window.addFlags(24);
                            }
                            dialogD.requestWindowFeature(1);
                        }
                        Context contextJ = j();
                        if (contextJ != null) {
                            this.m0.setOwnerActivity((Activity) contextJ);
                        }
                        this.m0.setCancelable(this.h0);
                        this.m0.setOnCancelListener(this.d0);
                        this.m0.setOnDismissListener(this.e0);
                        this.q0 = true;
                    } else {
                        this.m0 = null;
                    }
                    this.k0 = false;
                } catch (Throwable th) {
                    this.k0 = false;
                    throw th;
                }
            }
            if (od2.G(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.m0;
            if (dialog != null) {
                return layoutInflaterV.cloneInContext(dialog.getContext());
            }
        } else if (od2.G(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.i0) {
                Log.d("FragmentManager", "mShowsDialog = false: ".concat(str));
                return layoutInflaterV;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: ".concat(str));
        }
        return layoutInflaterV;
    }

    @Override // defpackage.ad2
    public final void w(Bundle bundle) {
        Dialog dialog = this.m0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.f0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.g0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.h0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.i0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.j0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // defpackage.ad2
    public final void x() {
        this.N = true;
        Dialog dialog = this.m0;
        if (dialog != null) {
            this.n0 = false;
            dialog.show();
            View decorView = this.m0.getWindow().getDecorView();
            decorView.getClass();
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // defpackage.ad2
    public void y() {
        this.N = true;
        Dialog dialog = this.m0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // defpackage.ad2
    public final void z(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.z(layoutInflater, viewGroup, bundle);
        if (this.m0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.m0.onRestoreInstanceState(bundle2);
    }
}
