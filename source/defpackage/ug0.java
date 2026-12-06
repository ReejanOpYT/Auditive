package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ug0 extends ya6 {
    public static final rt3 m = new rt3("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final b48 e;
    public final og0 f;
    public final x58 g;
    public final eb8 h;
    public r58 i;
    public su5 j;
    public CastDevice k;
    public vc8 l;

    public ug0(Context context, String str, String str2, og0 og0Var, x58 x58Var, eb8 eb8Var) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = og0Var;
        this.g = x58Var;
        this.h = eb8Var;
        r03 r03VarD = d();
        l58 l58Var = new l58(this);
        rt3 rt3Var = w48.a;
        b48 b48VarP = null;
        if (r03VarD != null) {
            try {
                b48VarP = w48.b(context).p(og0Var, r03VarD, l58Var);
            } catch (RemoteException | gf4 e) {
                w48.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", g58.class.getSimpleName());
            }
        }
        this.e = b48VarP;
    }

    public final void e(String str, sc0 sc0Var) {
        rt3 rt3Var = m;
        b48 b48Var = this.e;
        if (b48Var == null) {
            return;
        }
        try {
            if (!sc0Var.k()) {
                Exception excG = sc0Var.g();
                if (!(excG instanceof qm)) {
                    y38 y38Var = (y38) b48Var;
                    Parcel parcelE = y38Var.e();
                    parcelE.writeInt(2476);
                    y38Var.m(parcelE, 5);
                    return;
                }
                int i = ((qm) excG).i.i;
                y38 y38Var2 = (y38) b48Var;
                Parcel parcelE2 = y38Var2.e();
                parcelE2.writeInt(i);
                y38Var2.m(parcelE2, 5);
                return;
            }
            ma8 ma8Var = (ma8) sc0Var.h();
            Status status = ma8Var.i;
            if (!(status.i <= 0)) {
                rt3Var.b("%s() -> failure result", str);
                int i2 = status.i;
                y38 y38Var3 = (y38) b48Var;
                Parcel parcelE3 = y38Var3.e();
                parcelE3.writeInt(i2);
                y38Var3.m(parcelE3, 5);
                return;
            }
            rt3Var.b("%s() -> success result", str);
            su5 su5Var = new su5(new l48());
            this.j = su5Var;
            su5Var.u(this.i);
            this.j.q(new qg0(this));
            this.j.v();
            eb8 eb8Var = this.h;
            su5 su5Var2 = this.j;
            fd1.l();
            eb8Var.a(su5Var2, this.k);
            sq sqVar = ma8Var.m;
            fd1.o(sqVar);
            String str2 = ma8Var.n;
            String str3 = ma8Var.o;
            fd1.o(str3);
            boolean z = ma8Var.p;
            y38 y38Var4 = (y38) b48Var;
            Parcel parcelE4 = y38Var4.e();
            a68.b(parcelE4, sqVar);
            parcelE4.writeString(str2);
            parcelE4.writeString(str3);
            parcelE4.writeInt(z ? 1 : 0);
            y38Var4.m(parcelE4, 4);
        } catch (RemoteException e) {
            rt3Var.a(e, "Unable to call %s on %s.", "methods", b48.class.getSimpleName());
        }
    }

    public final void f(int i) {
        eb8 eb8Var = this.h;
        if (eb8Var.q) {
            eb8Var.q = false;
            su5 su5Var = eb8Var.n;
            if (su5Var != null) {
                qg0 qg0Var = eb8Var.m;
                fd1.l();
                if (qg0Var != null) {
                    su5Var.h.remove(qg0Var);
                }
            }
            AudioManager audioManager = (AudioManager) eb8Var.a.getSystemService("audio");
            if (audioManager != null) {
                audioManager.abandonAudioFocus(null);
            }
            eb8Var.c.p(null);
            xn0 xn0Var = eb8Var.h;
            if (xn0Var != null) {
                xn0Var.Q();
                xn0Var.p = null;
            }
            xn0 xn0Var2 = eb8Var.i;
            if (xn0Var2 != null) {
                xn0Var2.Q();
                xn0Var2.p = null;
            }
            q84 q84Var = eb8Var.p;
            if (q84Var != null) {
                q84Var.K(null, null);
                eb8Var.p.L(new MediaMetadataCompat(new Bundle()));
                eb8Var.d(0, null);
            }
            q84 q84Var2 = eb8Var.p;
            if (q84Var2 != null) {
                q84Var2.J(false);
                eb8Var.p.H();
                eb8Var.p = null;
            }
            eb8Var.n = null;
            eb8Var.o = null;
            eb8Var.h();
            if (i == 0) {
                eb8Var.j();
            }
        }
        r58 r58Var = this.i;
        if (r58Var != null) {
            m27 m27VarB = m27.b();
            m27VarB.d = m17.i;
            m27VarB.c = (short) 8403;
            r58Var.c(1, m27VarB.a());
            r58Var.h();
            r58Var.g(r58Var.k);
            this.i = null;
        }
        this.k = null;
        su5 su5Var2 = this.j;
        if (su5Var2 != null) {
            su5Var2.u(null);
            this.j = null;
        }
    }

    public final void g(Bundle bundle) {
        CastDevice castDeviceB = CastDevice.b(bundle);
        this.k = castDeviceB;
        boolean z = true;
        boolean z2 = false;
        if (castDeviceB == null) {
            fd1.l();
            r48 r48Var = this.a;
            if (r48Var != null) {
                try {
                    n48 n48Var = (n48) r48Var;
                    Parcel parcelF = n48Var.f(n48Var.e(), 9);
                    int i = a68.a;
                    if (parcelF.readInt() == 0) {
                        z = false;
                    }
                    parcelF.recycle();
                    z2 = z;
                } catch (RemoteException e) {
                    ya6.b.a(e, "Unable to call %s on %s.", "isResuming", r48.class.getSimpleName());
                }
            }
            r48 r48Var2 = this.a;
            if (z2) {
                if (r48Var2 == null) {
                    return;
                }
                try {
                    n48 n48Var2 = (n48) r48Var2;
                    Parcel parcelE = n48Var2.e();
                    parcelE.writeInt(2153);
                    n48Var2.m(parcelE, 15);
                    return;
                } catch (RemoteException e2) {
                    ya6.b.a(e2, "Unable to call %s on %s.", "notifyFailedToResumeSession", r48.class.getSimpleName());
                    return;
                }
            }
            if (r48Var2 == null) {
                return;
            }
            try {
                n48 n48Var3 = (n48) r48Var2;
                Parcel parcelE2 = n48Var3.e();
                parcelE2.writeInt(2151);
                n48Var3.m(parcelE2, 12);
                return;
            } catch (RemoteException e3) {
                ya6.b.a(e3, "Unable to call %s on %s.", "notifyFailedToStartSession", r48.class.getSimpleName());
                return;
            }
        }
        r58 r58Var = this.i;
        if (r58Var != null) {
            m27 m27VarB = m27.b();
            m27VarB.d = m17.i;
            m27VarB.c = (short) 8403;
            r58Var.c(1, m27VarB.a());
            r58Var.h();
            r58Var.g(r58Var.k);
            this.i = null;
        }
        m.b("Acquiring a connection to Google Play Services for %s", this.k);
        CastDevice castDevice = this.k;
        fd1.o(castDevice);
        Bundle bundle2 = new Bundle();
        og0 og0Var = this.f;
        ng0 ng0Var = og0Var == null ? null : og0Var.q;
        nu4 nu4Var = ng0Var != null ? ng0Var.o : null;
        boolean z3 = ng0Var != null && ng0Var.p;
        bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", nu4Var != null);
        bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z3);
        x58 x58Var = this.g;
        bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", x58Var.o());
        bundle2.putBoolean("com.google.android.gms.cast.EXTRA_USE_ROUTE_CONNECTION", x58Var.l);
        q84 q84Var = new q84(castDevice, new kd8(this));
        q84Var.o = bundle2;
        jg0 jg0Var = new jg0(q84Var);
        Context context = this.c;
        int i2 = kg0.a;
        r58 r58Var2 = new r58(context, jg0Var);
        r58Var2.E.add(new ze8(this));
        this.i = r58Var2;
        fq3 fq3VarB = r58Var2.b(r58Var2.k);
        qt5 qt5Var = new qt5();
        dx6 dx6Var = new dx6((Object) r58Var2, (byte) 28);
        a17 a17Var = a17.m;
        r58Var2.F = (byte) 2;
        qt5Var.c = fq3VarB;
        qt5Var.a = dx6Var;
        qt5Var.b = a17Var;
        qt5Var.d = new z02[]{j90.i0};
        qt5Var.e = (short) 8428;
        eq3 eq3Var = fq3VarB.a;
        fd1.p(eq3Var, "Key must not be null");
        fq3 fq3Var = qt5Var.c;
        z02[] z02VarArr = qt5Var.d;
        short s = qt5Var.e;
        dm0 dm0Var = new dm0(qt5Var, fq3Var, z02VarArr, s);
        dx6 dx6Var2 = new dx6(qt5Var, eq3Var);
        fd1.p(fq3Var.a, "Listener has already been released.");
        ln2 ln2Var = r58Var2.j;
        ln2Var.getClass();
        n27 n27Var = new n27();
        ln2Var.b(n27Var, s, r58Var2);
        u18 u18Var = new u18(new c28(new v18(dm0Var, dx6Var2), n27Var), ln2Var.t.get(), r58Var2);
        lt5 lt5Var = ln2Var.x;
        lt5Var.sendMessage(lt5Var.obtainMessage(8, u18Var));
    }
}
