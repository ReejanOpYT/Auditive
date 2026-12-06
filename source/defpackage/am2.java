package defpackage;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class am2 extends r2 {
    public final int i;
    public final int m;
    public final int n;
    public String o;
    public IBinder p;
    public Scope[] q;
    public Bundle r;
    public Account s;
    public z02[] t;
    public z02[] u;
    public final boolean v;
    public final int w;
    public boolean x;
    public final String y;
    public static final Parcelable.Creator<am2> CREATOR = new v58(26);
    public static final Scope[] z = new Scope[0];
    public static final z02[] A = new z02[0];

    public am2(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, z02[] z02VarArr, z02[] z02VarArr2, boolean z2, int i4, boolean z3, String str2) {
        Account account2;
        Scope[] scopeArr2 = scopeArr == null ? z : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        z02[] z02VarArr3 = A;
        z02[] z02VarArr4 = z02VarArr == null ? z02VarArr3 : z02VarArr;
        z02VarArr3 = z02VarArr2 != null ? z02VarArr2 : z02VarArr3;
        this.i = i;
        this.m = i2;
        this.n = i3;
        if ("com.google.android.gms".equals(str)) {
            this.o = "com.google.android.gms";
        } else {
            this.o = str;
        }
        if (i < 2) {
            account2 = null;
            if (iBinder != null) {
                int i5 = h4.e;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                IInterface tb8Var = iInterfaceQueryLocalInterface instanceof d03 ? (d03) iInterfaceQueryLocalInterface : new tb8(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 2);
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        tb8 tb8Var2 = (tb8) tb8Var;
                        Parcel parcelA = tb8Var2.a(tb8Var2.e(), 2);
                        Account account3 = (Account) b68.a(parcelA, Account.CREATOR);
                        parcelA.recycle();
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Log.w("AccountAccessor", "Remote account accessor probably died");
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                } catch (Throwable th) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    throw th;
                }
            }
        } else {
            this.p = iBinder;
            account2 = account;
        }
        this.s = account2;
        this.q = scopeArr2;
        this.r = bundle2;
        this.t = z02VarArr4;
        this.u = z02VarArr3;
        this.v = z2;
        this.w = i4;
        this.x = z3;
        this.y = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        v58.a(this, parcel, i);
    }
}
