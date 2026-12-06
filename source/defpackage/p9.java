package defpackage;

import android.content.Context;
import com.auditive.app.playback.PlayableTrack;
import com.metrolist.innertubex.sabr.SabrMediaStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class p9 extends ep7 {
    public final Context b;
    public final e9 c;
    public final wf5 d;
    public final zk4 e;
    public final iu6 f;
    public final rp5 g;
    public final iu6 h;
    public final rp5 i;
    public String j;
    public String k;
    public String l;
    public rt6 m;

    public p9(Context context, e9 e9Var, wf5 wf5Var, zk4 zk4Var, ve6 ve6Var) {
        e9Var.getClass();
        wf5Var.getClass();
        zk4Var.getClass();
        ve6Var.getClass();
        this.b = context;
        this.c = e9Var;
        this.d = wf5Var;
        this.e = zk4Var;
        vf1.M(ve6Var.c, fu4.Y(this), new du6(SabrMediaStream.RETRY_MAX_DELAY_MS, Long.MAX_VALUE), new ec4());
        iu6 iu6VarF = ua3.f(j9.a);
        this.f = iu6VarF;
        this.g = vf1.l(iu6VarF);
        iu6 iu6VarF2 = ua3.f(new f9(null, 7));
        this.h = iu6VarF2;
        this.i = vf1.l(iu6VarF2);
        this.j = VideoStream.RESOLUTION_UNKNOWN;
        this.k = VideoStream.RESOLUTION_UNKNOWN;
    }

    public static boolean e(j16 j16Var, List list) {
        if (list.isEmpty()) {
            return false;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((nk2) it.next()).b());
        }
        List list2 = j16Var.e;
        if (list2 != null && list2.isEmpty()) {
            return false;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            if (linkedHashSet.contains(((nk2) it2.next()).b())) {
                return true;
            }
        }
        return false;
    }

    public static nk2 i(PlayableTrack playableTrack) {
        String title = playableTrack.getTitle();
        String artist = playableTrack.getArtist();
        String artworkUrl = playableTrack.getArtworkUrl();
        String album = playableTrack.getAlbum();
        String videoId = playableTrack.getVideoId();
        String strConcat = videoId != null ? "https://music.youtube.com/watch?v=".concat(videoId) : null;
        if (strConcat == null) {
            strConcat = VideoStream.RESOLUTION_UNKNOWN;
        }
        return new nk2(title, artist, artworkUrl, strConcat, album, Token.ASSIGN_MOD);
    }

    public final void f(String str, String str2, String str3) {
        if (str.equals(this.j) && str2.equals(this.k) && ua3.m(str3, this.l) && (this.f.getValue() instanceof k9)) {
            return;
        }
        this.j = str;
        this.k = str2;
        this.l = str3;
        f9 f9Var = new f9(null, 7);
        iu6 iu6Var = this.h;
        iu6Var.getClass();
        iu6Var.j(null, f9Var);
        rt6 rt6Var = this.m;
        if (rt6Var != null) {
            rt6Var.e(null);
        }
        this.m = ua3.Y(fu4.Y(this), null, null, new m9(this, str, str2, str3, null), 3);
    }

    public final void g(int i) {
        Object value = this.f.getValue();
        k9 k9Var = value instanceof k9 ? (k9) value : null;
        if (k9Var == null) {
            return;
        }
        x8 x8Var = k9Var.a;
        List list = x8Var.k;
        if (list.isEmpty()) {
            return;
        }
        zk4.t0(this.e, list, zc1.m(i, 0, list.size() - 1), g21.A(x8Var.a, " — ", x8Var.b), false, 24);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(x8 x8Var, dy0 dy0Var) {
        n9 n9Var;
        Object dx5Var;
        if (dy0Var instanceof n9) {
            n9Var = (n9) dy0Var;
            int i = n9Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                n9Var.o = i - Integer.MIN_VALUE;
            } else {
                n9Var = new n9(this, dy0Var);
            }
        } else {
            n9Var = new n9(this, dy0Var);
        }
        Object objI = n9Var.m;
        int i2 = n9Var.o;
        iu6 iu6Var = this.h;
        try {
            if (i2 == 0) {
                mt.R(objI);
                if (!((f9) iu6Var.getValue()).a && !((f9) iu6Var.getValue()).b) {
                    String str = x8Var.a;
                    if (!wv6.f0(str)) {
                        wf5 wf5Var = this.d;
                        n9Var.i = x8Var;
                        n9Var.o = 1;
                        objI = wf5Var.i(str, "custom", n9Var);
                        vz0 vz0Var = vz0.i;
                        if (objI == vz0Var) {
                            return vz0Var;
                        }
                    }
                }
                return Unit.a;
            }
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x8Var = n9Var.i;
            mt.R(objI);
            dx5Var = (j16) objI;
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        if (dx5Var instanceof dx5) {
            dx5Var = null;
        }
        j16 j16Var = (j16) dx5Var;
        if (j16Var != null) {
            List list = x8Var.k;
            ArrayList arrayList = new ArrayList(pn0.S(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(i((PlayableTrack) it.next()));
            }
            if (e(j16Var, arrayList)) {
                f9 f9Var = new f9(null, 5);
                iu6Var.getClass();
                iu6Var.j(null, f9Var);
            }
        }
        return Unit.a;
    }
}
