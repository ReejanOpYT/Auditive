package defpackage;

import android.content.Context;
import com.auditive.app.data.model.RecentTrack;
import com.auditive.app.playback.PlayableTrack;
import com.metrolist.innertubex.sabr.SabrMediaStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class n42 extends ep7 {
    private static final j42 Companion = new j42();
    public final Context b;
    public final l22 c;
    public final vb6 d;
    public final zk4 e;
    public final o63 f;
    public final fu5 g;
    public final gy7 h;
    public final us2 i;
    public final if1 j;
    public final iu6 k;
    public final rp5 l;
    public final iu6 m;
    public final rp5 n;
    public final rp5 o;
    public rt6 p;
    public long q;

    /* JADX WARN: Multi-variable type inference failed */
    public n42(Context context, l22 l22Var, vb6 vb6Var, ve6 ve6Var, zk4 zk4Var, o63 o63Var, fu5 fu5Var, gy7 gy7Var, us2 us2Var, if1 if1Var) {
        l22Var.getClass();
        vb6Var.getClass();
        ve6Var.getClass();
        zk4Var.getClass();
        o63Var.getClass();
        fu5Var.getClass();
        gy7Var.getClass();
        us2Var.getClass();
        if1Var.getClass();
        this.b = context;
        this.c = l22Var;
        this.d = vb6Var;
        this.e = zk4Var;
        this.f = o63Var;
        this.g = fu5Var;
        this.h = gy7Var;
        this.i = us2Var;
        this.j = if1Var;
        iu6 iu6VarF = ua3.f(new h42(false, null, 63));
        this.k = iu6VarF;
        this.l = vf1.l(iu6VarF);
        iu6 iu6VarF2 = ua3.f(pt1.i);
        this.m = iu6VarF2;
        this.n = vf1.l(iu6VarF2);
        this.o = vf1.M(o90.t(new yc(ve6Var.c, (byte) 11)), fu4.Y(this), new du6(SabrMediaStream.RETRY_MAX_DELAY_MS, Long.MAX_VALUE), wt1.i);
        um0 um0VarY = fu4.Y(this);
        n91 n91Var = wg1.a;
        ua3.Y(um0VarY, e81.n, null, new i42(this, 0 == true ? 1 : 0, (byte) 1), 2);
        ua3.Y(fu4.Y(this), null, null, new i42(this, 0 == true ? 1 : 0, 0 == true ? 1 : 0), 3);
        ua3.Y(fu4.Y(this), null, null, new tq6((Object) this, (cy0) (0 == true ? 1 : 0), (byte) 10), 3);
    }

    public static PlayableTrack l(kw7 kw7Var) {
        String str = kw7Var.b;
        String str2 = kw7Var.c;
        String str3 = kw7Var.d;
        String str4 = kw7Var.e;
        String str5 = kw7Var.a;
        Long lValueOf = null;
        String str6 = !wv6.f0(str5) ? str5 : null;
        Integer num = kw7Var.f;
        if (num != null) {
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num != null) {
                lValueOf = Long.valueOf(((long) num.intValue()) * 1000);
            }
        }
        return new PlayableTrack(str, str2, str3, str4, str6, (String) null, (String) null, (String) null, lValueOf, 224, (DefaultConstructorMarker) null);
    }

    public final void e(boolean z) {
        rt6 rt6Var = this.p;
        if (rt6Var != null) {
            rt6Var.e(null);
        }
        this.p = ua3.Y(fu4.Y(this), null, null, new k42(this, z, null), 3);
    }

    public final void f(int i, List list) {
        list.getClass();
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(pn0.S(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nk2 nk2Var = (nk2) it.next();
            arrayList.add(new PlayableTrack(nk2Var.a, nk2Var.b, nk2Var.h, nk2Var.c, qk2.h(nk2Var), (String) null, (String) null, (String) null, (Long) null, 480, (DefaultConstructorMarker) null));
        }
        int size = arrayList.size() - 1;
        if (size < 0) {
            size = 0;
        }
        zk4.t0(this.e, arrayList, zc1.m(i, 0, size), "Heavy Rotation", false, 8);
    }

    public final void g() {
        c12 c12Var = ((h42) this.k.getValue()).f;
        kw7 kw7Var = (kw7) on0.E0(on0.B0(c12Var.v, on0.B0(c12Var.s, c12Var.k)), uo5.i);
        if (kw7Var != null) {
            i(kw7Var, "Infinite Radio");
        }
    }

    public final void h(int i, List list) {
        list.getClass();
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(pn0.S(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            RecentTrack recentTrack = (RecentTrack) it.next();
            arrayList.add(new PlayableTrack(recentTrack.getName(), recentTrack.getArtist().getDisplayName(), recentTrack.getAlbum().getDisplayName(), recentTrack.getArtworkUrl(), qk2.h(new nk2(recentTrack.getName(), recentTrack.getArtist().getDisplayName(), recentTrack.getArtworkUrl(), recentTrack.getUrl(), null, 240)), (String) null, (String) null, (String) null, (Long) null, 480, (DefaultConstructorMarker) null));
        }
        int size = arrayList.size() - 1;
        if (size < 0) {
            size = 0;
        }
        zk4.t0(this.e, arrayList, zc1.m(i, 0, size), "Jump Back In", false, 8);
    }

    public final void i(kw7 kw7Var, String str) {
        kw7Var.getClass();
        this.e.r0(l(kw7Var), str);
    }

    public final void j(List list, int i, String str) {
        list.getClass();
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(pn0.S(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(l((kw7) it.next()));
        }
        int size = arrayList.size() - 1;
        if (size < 0) {
            size = 0;
        }
        zk4.t0(this.e, arrayList, zc1.m(i, 0, size), str, false, 8);
    }

    public final void k(String str, List list) {
        list.getClass();
        if (list.isEmpty()) {
            return;
        }
        List listU0 = on0.U0(list);
        Collections.shuffle(listU0);
        ArrayList arrayList = new ArrayList(pn0.S(listU0, 10));
        Iterator it = ((ArrayList) listU0).iterator();
        while (it.hasNext()) {
            arrayList.add(l((kw7) it.next()));
        }
        zk4.t0(this.e, arrayList, 0, str.concat(" Shuffle"), false, 8);
    }
}
