package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class su5 {
    public static final rt3 k = new rt3("RemoteMediaClient", null);
    public final l48 c;
    public final q84 d;
    public final t54 e;
    public r58 f;
    public final CopyOnWriteArrayList g = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final ConcurrentHashMap i = new ConcurrentHashMap();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final lt5 b = new lt5(Looper.getMainLooper(), (byte) 3);

    static {
        String str = l48.v;
    }

    public su5(l48 l48Var) {
        q84 q84Var = new q84(this);
        this.d = q84Var;
        this.c = l48Var;
        l48Var.h = new dx6((Object) this, (byte) 29);
        l48Var.c = q84Var;
        this.e = new t54(this);
    }

    public static final void B(h58 h58Var) {
        try {
            h58Var.k();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            h58Var.e(new v48(h58Var, new Status(2100, null, null, null)));
        }
    }

    public static y48 y() {
        y48 y48Var = new y48();
        y48Var.e(new v48(y48Var, new Status(17, null, null, null)));
        return y48Var;
    }

    public final void A(Set set) {
        HashSet<pg0> hashSet = new HashSet(set);
        if (m() || l() || i() || w()) {
            for (pg0 pg0Var : hashSet) {
                a();
                g();
                pg0Var.a.e();
            }
            return;
        }
        if (!k()) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((pg0) it.next()).a.e();
            }
            return;
        }
        w54 w54VarC = c();
        if (w54VarC == null || w54VarC.i == null) {
            return;
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            ((pg0) it2.next()).a.e();
        }
    }

    public final long a() {
        long jO;
        synchronized (this.a) {
            fd1.l();
            jO = this.c.o();
        }
        return jO;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            try {
                fd1.l();
                h94 h94VarE = e();
                i = h94VarE != null ? h94VarE.q : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public final w54 c() {
        fd1.l();
        h94 h94VarE = e();
        if (h94VarE == null) {
            return null;
        }
        Integer num = (Integer) h94VarE.I.get(h94VarE.w);
        if (num == null) {
            return null;
        }
        return (w54) h94VarE.B.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            fd1.l();
            h94 h94Var = this.c.f;
            mediaInfo = h94Var == null ? null : h94Var.i;
        }
        return mediaInfo;
    }

    public final h94 e() {
        h94 h94Var;
        synchronized (this.a) {
            fd1.l();
            h94Var = this.c.f;
        }
        return h94Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            try {
                fd1.l();
                h94 h94VarE = e();
                i = h94VarE != null ? h94VarE.p : 1;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public final long g() {
        long j;
        synchronized (this.a) {
            fd1.l();
            h94 h94Var = this.c.f;
            MediaInfo mediaInfo = h94Var == null ? null : h94Var.i;
            j = mediaInfo != null ? mediaInfo.p : 0L;
        }
        return j;
    }

    public final boolean h() {
        fd1.l();
        return i() || w() || m() || l() || k();
    }

    public final boolean i() {
        fd1.l();
        h94 h94VarE = e();
        return h94VarE != null && h94VarE.p == 4;
    }

    public final boolean j() {
        fd1.l();
        MediaInfo mediaInfoD = d();
        return mediaInfoD != null && mediaInfoD.m == 2;
    }

    public final boolean k() {
        fd1.l();
        h94 h94VarE = e();
        return (h94VarE == null || h94VarE.w == 0) ? false : true;
    }

    public final boolean l() {
        fd1.l();
        h94 h94VarE = e();
        if (h94VarE == null) {
            return false;
        }
        if (h94VarE.p != 3) {
            return j() && b() == 2;
        }
        return true;
    }

    public final boolean m() {
        fd1.l();
        h94 h94VarE = e();
        return h94VarE != null && h94VarE.p == 2;
    }

    public final boolean n() {
        fd1.l();
        h94 h94VarE = e();
        return h94VarE != null && h94VarE.C;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void o(String str) {
        int i;
        int iB;
        boolean z;
        h94 h94Var;
        int[] iArrE;
        l48 l48Var = this.c;
        q48 q48Var = l48Var.j;
        List list = l48Var.d;
        rt3 rt3Var = l48Var.a;
        rt3Var.b("message received: %s", str);
        String str2 = rt3Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            long jOptLong = jSONObject.optLong("requestId", -1L);
            switch (string.hashCode()) {
                case -1830647528:
                    if (string.equals("LOAD_CANCELLED")) {
                        q48Var.d(jOptLong, 2101, l48.k(jSONObject));
                    }
                    break;
                case -1790231854:
                    if (string.equals("QUEUE_ITEMS")) {
                        l48Var.t.d(jOptLong, 0, null);
                        l48Var.d(jSONObject, "QUEUE_ITEMS");
                        if (l48Var.h != null) {
                            JSONArray jSONArray = jSONObject.getJSONArray("items");
                            w54[] w54VarArr = new w54[jSONArray.length()];
                            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                w54VarArr[i2] = new p44(jSONArray.getJSONObject(i2)).v();
                            }
                            Iterator it = ((su5) l48Var.h.m).h.iterator();
                            while (it.hasNext()) {
                                ((qg0) it.next()).o(w54VarArr);
                            }
                        }
                    }
                    break;
                case -1125000185:
                    if (string.equals("INVALID_REQUEST")) {
                        Log.w(str2, rt3Var.c("received unexpected error: Invalid Request.", new Object[0]));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((q48) it2.next()).d(jOptLong, 2001, l48.k(jSONObject));
                        }
                    }
                    break;
                case -262628938:
                    if (string.equals("LOAD_FAILED")) {
                        q48Var.d(jOptLong, 2100, l48.k(jSONObject));
                    }
                    break;
                case 66247144:
                    if (string.equals("ERROR")) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            ((q48) it3.next()).d(jOptLong, 2100, l48.k(jSONObject));
                        }
                        if (l48Var.h != null) {
                            MediaError.b(jSONObject);
                            Iterator it4 = ((su5) l48Var.h.m).h.iterator();
                            while (it4.hasNext()) {
                                ((qg0) it4.next()).getClass();
                            }
                        }
                    }
                    break;
                case 154411710:
                    if (string.equals("QUEUE_CHANGE")) {
                        l48Var.u.d(jOptLong, 0, null);
                        l48Var.d(jSONObject, "QUEUE_CHANGE");
                        if (l48Var.h != null) {
                            String string2 = jSONObject.getString("changeType");
                            int[] iArrE2 = l48.e(jSONObject.getJSONArray("itemIds"));
                            int iOptInt = jSONObject.optInt("insertBefore", 0);
                            if (iArrE2 != null) {
                                switch (string2.hashCode()) {
                                    case -2130463047:
                                        if (string2.equals("INSERT")) {
                                            Iterator it5 = ((su5) l48Var.h.m).h.iterator();
                                            while (it5.hasNext()) {
                                                ((qg0) it5.next()).i(iArrE2, iOptInt);
                                            }
                                        }
                                        break;
                                    case -1881281404:
                                        if (string2.equals("REMOVE")) {
                                            Iterator it6 = ((su5) l48Var.h.m).h.iterator();
                                            while (it6.hasNext()) {
                                                ((qg0) it6.next()).m(iArrE2);
                                            }
                                        }
                                        break;
                                    case -1785516855:
                                        if (string2.equals("UPDATE")) {
                                            int[] iArrE3 = l48.e(jSONObject.getJSONArray("itemIds"));
                                            fd1.p(iArrE3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                            if (jSONArrayOptJSONArray != null) {
                                                ArrayList arrayListE = zg0.e(iArrE3);
                                                int iOptInt2 = jSONObject.optInt("insertBefore", 0);
                                                int[] iArrE4 = l48.e(jSONArrayOptJSONArray);
                                                fd1.o(iArrE4);
                                                ArrayList arrayListE2 = zg0.e(iArrE4);
                                                Iterator it7 = ((su5) l48Var.h.m).h.iterator();
                                                while (it7.hasNext()) {
                                                    ((qg0) it7.next()).q(arrayListE, arrayListE2, iOptInt2);
                                                }
                                            } else {
                                                Iterator it8 = ((su5) l48Var.h.m).h.iterator();
                                                while (it8.hasNext()) {
                                                    ((qg0) it8.next()).g(iArrE3);
                                                }
                                            }
                                        }
                                        break;
                                    case 1122976047:
                                        if (string2.equals("ITEMS_CHANGE")) {
                                            Iterator it9 = ((su5) l48Var.h.m).h.iterator();
                                            while (it9.hasNext()) {
                                                ((qg0) it9.next()).k(iArrE2);
                                            }
                                        }
                                        break;
                                }
                            }
                        }
                    }
                    break;
                case 431600379:
                    if (string.equals("INVALID_PLAYER_STATE")) {
                        Log.w(str2, rt3Var.c("received unexpected error: Invalid Player State.", new Object[0]));
                        Iterator it10 = list.iterator();
                        while (it10.hasNext()) {
                            ((q48) it10.next()).d(jOptLong, 2100, l48.k(jSONObject));
                        }
                    }
                    break;
                case 823510221:
                    if (string.equals("MEDIA_STATUS")) {
                        JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                        if (jSONArray2.length() > 0) {
                            JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                            boolean zC = q48Var.c(jOptLong);
                            q48 q48Var2 = l48Var.o;
                            boolean z2 = true;
                            if (!q48Var2.b() || q48Var2.c(jOptLong)) {
                                q48 q48Var3 = l48Var.p;
                                i = (!q48Var3.b() || q48Var3.c(jOptLong)) ? 0 : 1;
                            }
                            if (zC || (h94Var = l48Var.f) == null) {
                                h94 h94Var2 = new h94(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                h94Var2.b(jSONObject2, 0);
                                l48Var.f = h94Var2;
                                l48Var.e = SystemClock.elapsedRealtime();
                                iB = Token.SWITCH;
                            } else {
                                iB = h94Var.b(jSONObject2, i);
                            }
                            if ((iB & 1) != 0) {
                                l48Var.e = SystemClock.elapsedRealtime();
                                l48Var.i = -1;
                                z = true;
                            } else {
                                z = false;
                            }
                            if ((iB & 2) != 0) {
                                l48Var.e = SystemClock.elapsedRealtime();
                            } else {
                                z2 = z;
                            }
                            if ((iB & Token.CASE) != 0) {
                                l48Var.e = SystemClock.elapsedRealtime();
                            }
                            if ((iB & 4) != 0) {
                                l48Var.g();
                            }
                            if ((iB & 8) != 0) {
                                l48Var.h();
                            }
                            if ((iB & 16) != 0) {
                                l48Var.i();
                            }
                            if ((iB & 32) != 0) {
                                l48Var.e = SystemClock.elapsedRealtime();
                                dx6 dx6Var = l48Var.h;
                                if (dx6Var != null) {
                                    dx6Var.s();
                                }
                            }
                            if ((iB & 64) != 0) {
                                l48Var.e = SystemClock.elapsedRealtime();
                            } else if (z2) {
                            }
                            l48Var.f();
                        } else {
                            l48Var.f = null;
                            l48Var.f();
                            l48Var.g();
                            l48Var.h();
                            l48Var.i();
                        }
                        Iterator it11 = list.iterator();
                        while (it11.hasNext()) {
                            ((q48) it11.next()).d(jOptLong, 0, null);
                        }
                    }
                    break;
                case 2107149050:
                    if (string.equals("QUEUE_ITEM_IDS")) {
                        l48Var.s.d(jOptLong, 0, null);
                        l48Var.d(jSONObject, "QUEUE_ITEM_IDS");
                        if (l48Var.h != null && (iArrE = l48.e(jSONObject.getJSONArray("itemIds"))) != null) {
                            Iterator it12 = ((su5) l48Var.h.m).h.iterator();
                            while (it12.hasNext()) {
                                ((qg0) it12.next()).g(iArrE);
                            }
                            break;
                        }
                    }
                    break;
            }
        } catch (JSONException e) {
            Log.w(str2, rt3Var.c("Message is malformed (%s); ignoring: %s", e.getMessage(), str));
        }
    }

    public final void p() {
        fd1.l();
        if (z()) {
            B(new m38(this, (byte) 3, false));
        } else {
            y();
        }
    }

    public final void q(qg0 qg0Var) {
        fd1.l();
        if (qg0Var != null) {
            this.h.add(qg0Var);
        }
    }

    public final void r(pg0 pg0Var) {
        fd1.l();
        m58 m58Var = (m58) this.i.remove(pg0Var);
        if (m58Var != null) {
            HashSet hashSet = m58Var.a;
            hashSet.remove(pg0Var);
            if (hashSet.isEmpty()) {
                this.j.remove(Long.valueOf(m58Var.b));
                m58Var.e.b.removeCallbacks(m58Var.c);
                m58Var.d = false;
            }
        }
    }

    public final BasePendingResult s(k84 k84Var) {
        fd1.l();
        if (!z()) {
            return y();
        }
        c48 c48Var = new c48(this, k84Var, (byte) 2);
        B(c48Var);
        return c48Var;
    }

    public final void t() {
        fd1.l();
        int iF = f();
        if (iF == 4 || iF == 2) {
            p();
            return;
        }
        fd1.l();
        if (z()) {
            B(new m38(this, (byte) 5, false));
        } else {
            y();
        }
    }

    public final void u(r58 r58Var) {
        su5 su5Var;
        r58 r58Var2 = this.f;
        if (r58Var2 == r58Var) {
            return;
        }
        if (r58Var2 != null) {
            l48 l48Var = this.c;
            List list = l48Var.d;
            synchronized (list) {
                try {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((q48) it.next()).e(2002);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            l48Var.j();
            this.e.a();
            fd1.l();
            String str = this.c.b;
            if (TextUtils.isEmpty(str)) {
                ed0.j("Channel namespace cannot be null or empty");
                return;
            }
            HashMap map = r58Var2.C;
            synchronized (map) {
                su5Var = (su5) map.remove(str);
            }
            m27 m27VarB = m27.b();
            m27VarB.d = new q84((Object) r58Var2, (Object) su5Var, (Object) str, (byte) 28);
            m27VarB.c = (short) 8414;
            r58Var2.c(1, m27VarB.a());
            this.d.m = null;
            this.b.removeCallbacksAndMessages(null);
        }
        this.f = r58Var;
        if (r58Var != null) {
            this.d.m = r58Var;
        }
    }

    public final void v() {
        r58 r58Var = this.f;
        if (r58Var == null) {
            return;
        }
        fd1.l();
        String str = this.c.b;
        zg0.b(str);
        HashMap map = r58Var.C;
        synchronized (map) {
            map.put(str, this);
        }
        m27 m27VarB = m27.b();
        m27VarB.d = new u48(r58Var, str, this, (byte) 1);
        m27VarB.c = (short) 8413;
        r58Var.c(1, m27VarB.a());
        fd1.l();
        if (z()) {
            B(new m38(this, (byte) 6));
        } else {
            y();
        }
    }

    public final boolean w() {
        fd1.l();
        h94 h94VarE = e();
        return h94VarE != null && h94VarE.p == 5;
    }

    public final int x() {
        w54 w54VarC;
        if (d() != null && h()) {
            if (i()) {
                return 6;
            }
            if (m()) {
                return 3;
            }
            if (l()) {
                return 2;
            }
            if (k() && (w54VarC = c()) != null && w54VarC.i != null) {
                return 6;
            }
        }
        return 0;
    }

    public final boolean z() {
        return this.f != null;
    }
}
