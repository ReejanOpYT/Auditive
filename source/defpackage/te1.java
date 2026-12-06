package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.auditive.app.playback.PlayableTrack;
import java.util.Map;
import kotlin.Unit;
import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.utils.Utils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class te1 {
    private static final pe1 Companion = new pe1();
    public final zk4 a;
    public final af1 b;
    public final lu c;
    public final uz0 d;
    public final Context e;
    public final cn4 f;
    public oe1 g;
    public boolean h;
    public volatile boolean i;
    public long j;
    public String k;
    public long l;
    public final er1 m;

    public te1(zk4 zk4Var, af1 af1Var, lu luVar, uz0 uz0Var, Context context) {
        zk4Var.getClass();
        af1Var.getClass();
        luVar.getClass();
        uz0Var.getClass();
        this.a = zk4Var;
        this.b = af1Var;
        this.c = luVar;
        this.d = uz0Var;
        this.e = context;
        this.f = new cn4();
        this.i = true;
        this.k = VideoStream.RESOLUTION_UNKNOWN;
        this.m = new er1(uz0Var, "discord", new b0(this, (byte) 24), new lb((Object) this, (cy0) null, (byte) 1));
    }

    public final void a() {
        Object dx5Var;
        this.k = VideoStream.RESOLUTION_UNKNOWN;
        oe1 oe1Var = this.g;
        if (oe1Var == null) {
            return;
        }
        try {
            dx5Var = Boolean.valueOf(oe1Var.a());
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        Throwable thA = ex5.a(dx5Var);
        if (thA != null) {
            Log.d("DiscordPresence", "Discord presence clear ignored", thA);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, dy0 dy0Var) {
        qe1 qe1Var;
        if (dy0Var instanceof qe1) {
            qe1Var = (qe1) dy0Var;
            int i = qe1Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                qe1Var.n = i - Integer.MIN_VALUE;
            } else {
                qe1Var = new qe1(this, dy0Var);
            }
        } else {
            qe1Var = new qe1(this, dy0Var);
        }
        Object objA = qe1Var.i;
        int i2 = qe1Var.n;
        if (i2 == 0) {
            mt.R(objA);
            oe1 oe1Var = this.g;
            if (oe1Var != null && oe1Var.c()) {
                return oe1Var;
            }
            if (oe1Var != null && !oe1Var.c()) {
                Log.d("DiscordPresence", "Discord transport dead; reconnecting");
                try {
                    oe1Var.b();
                } catch (Throwable unused) {
                }
                this.g = null;
            }
            if (j - this.j < 15000) {
                return null;
            }
            if (oe1Var != null) {
                try {
                    oe1Var.b();
                } catch (Throwable unused2) {
                }
            }
            this.g = null;
            this.j = j;
            ne1 ne1Var = oe1.Companion;
            qe1Var.n = 1;
            objA = ne1Var.a(this.e, 3000L, qe1Var);
            vz0 vz0Var = vz0.i;
            if (objA == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objA);
        }
        oe1 oe1Var2 = (oe1) objA;
        if (oe1Var2 == null) {
            Log.w("DiscordPresence", "Discord connect failed (app missing/signed-out/refusing?); retry in 15s");
        }
        if (oe1Var2 == null) {
            return null;
        }
        this.g = oe1Var2;
        return oe1Var2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d5 A[Catch: all -> 0x01ae, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x01ae, blocks: (B:76:0x017e, B:84:0x01a0, B:87:0x01a8, B:90:0x01b1, B:93:0x01b8, B:95:0x01c0, B:98:0x01c9, B:101:0x01d5, B:83:0x019a, B:80:0x0188), top: B:122:0x017e, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0188 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0183  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a8 A[Catch: all -> 0x01ae, TRY_ENTER, TryCatch #4 {all -> 0x01ae, blocks: (B:76:0x017e, B:84:0x01a0, B:87:0x01a8, B:90:0x01b1, B:93:0x01b8, B:95:0x01c0, B:98:0x01c9, B:101:0x01d5, B:83:0x019a, B:80:0x0188), top: B:122:0x017e, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c0 A[Catch: all -> 0x01ae, TRY_LEAVE, TryCatch #4 {all -> 0x01ae, blocks: (B:76:0x017e, B:84:0x01a0, B:87:0x01a8, B:90:0x01b1, B:93:0x01b8, B:95:0x01c0, B:98:0x01c9, B:101:0x01d5, B:83:0x019a, B:80:0x0188), top: B:122:0x017e, inners: #3 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:101:0x01d5, please report this as an issue */
    public final Object c(bl4 bl4Var, Map map, cy0 cy0Var) throws Throwable {
        re1 re1Var;
        bl4 bl4Var2;
        long j;
        Map map2;
        an4 an4Var;
        an4 an4Var2;
        String string;
        bl4 bl4VarA;
        long j2;
        String str;
        oe1 oe1Var;
        Object dx5Var;
        Throwable thA;
        Boolean bool;
        y06 y06Var = y06.x;
        Unit unit = Unit.a;
        if (cy0Var instanceof re1) {
            re1Var = (re1) cy0Var;
            int i = re1Var.t;
            if ((i & Integer.MIN_VALUE) != 0) {
                re1Var.t = i - Integer.MIN_VALUE;
            } else {
                re1Var = new re1(this, cy0Var);
            }
        } else {
            re1Var = new re1(this, cy0Var);
        }
        Object obj = re1Var.r;
        Object obj2 = vz0.i;
        int i2 = re1Var.t;
        Object obj3 = null;
        try {
            try {
                if (i2 == 0) {
                    mt.R(obj);
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    cn4 cn4Var = this.f;
                    re1Var.i = bl4Var;
                    re1Var.m = map;
                    re1Var.n = cn4Var;
                    re1Var.q = jElapsedRealtime;
                    re1Var.t = 1;
                    if (cn4Var.c(re1Var) != obj2) {
                        bl4Var2 = bl4Var;
                        j = jElapsedRealtime;
                        map2 = map;
                        an4Var = cn4Var;
                    }
                    return obj2;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        ed0.l("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j2 = re1Var.q;
                    str = re1Var.p;
                    bl4VarA = re1Var.o;
                    an4Var2 = re1Var.n;
                    try {
                        mt.R(obj);
                        try {
                            oe1Var = (oe1) obj;
                            if (oe1Var == null) {
                                an4Var2.e(null);
                                return unit;
                            }
                            try {
                                dx5Var = Boolean.valueOf(oe1Var.e(y06Var.b(bl4VarA, System.currentTimeMillis())));
                            } catch (Throwable th) {
                                dx5Var = new dx5(th);
                            }
                            thA = ex5.a(dx5Var);
                            if (thA != null) {
                                Log.w("DiscordPresence", "Discord presence push failed", thA);
                            }
                            bool = Boolean.FALSE;
                            if (dx5Var instanceof dx5) {
                                dx5Var = bool;
                            }
                            if (!((Boolean) dx5Var).booleanValue()) {
                                Log.w("DiscordPresence", "Discord push rejected; dropping connection");
                                try {
                                    oe1Var.b();
                                } catch (Throwable unused) {
                                }
                                this.g = null;
                                this.j = SystemClock.elapsedRealtime();
                                an4Var2.e(null);
                                return unit;
                            }
                            this.k = str;
                            this.l = j2;
                            Log.d("DiscordPresence", "Discord presence pushed: " + str);
                            an4Var2.e(null);
                            return unit;
                        } catch (Throwable th2) {
                            th = th2;
                            obj3 = null;
                            an4Var2.e(obj3);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        an4Var2.e(obj3);
                        throw th;
                    }
                }
                j = re1Var.q;
                an4Var = re1Var.n;
                map2 = re1Var.m;
                bl4Var2 = re1Var.i;
                mt.R(obj);
                if (!this.i) {
                    this.m.b();
                    a();
                    an4Var.e(null);
                    return unit;
                }
                try {
                    PlayableTrack playableTrack = bl4Var2.b;
                    if (playableTrack != null && !wv6.f0(playableTrack.getTitle())) {
                        String artworkUrl = playableTrack.getArtworkUrl();
                        if (artworkUrl == null || (string = wv6.I0(artworkUrl).toString()) == null || (!dw6.K(string, Utils.HTTP, false) && !dw6.K(string, Utils.HTTPS, false))) {
                            string = null;
                        }
                        gt5 gt5Var = wt.a;
                        String str2 = string;
                        String str3 = (String) map2.get(wt.b(playableTrack.getTitle(), playableTrack.getArtist()));
                        if (str3 == null || (!dw6.K(str3, Utils.HTTP, false) && !dw6.K(str3, Utils.HTTPS, false))) {
                            str3 = null;
                        }
                        if (str2 == null && str3 == null) {
                            this.m.k(playableTrack.getTitle(), playableTrack.getArtist());
                        }
                        bl4VarA = (str3 == null || str3.equals(playableTrack.getArtworkUrl())) ? bl4Var2 : bl4.a(bl4Var2, PlayableTrack.copy$default(playableTrack, null, null, null, str3, null, null, null, null, null, 503, null), null, 0, null, false, false, false, 0L, 0L, 0L, false, 0, 0.0f, null, null, false, null, null, null, null, 2097149);
                        String strP = y06.p(bl4VarA);
                        if (strP.equals(this.k) && j - this.l < 15000) {
                            an4Var.e(null);
                            return unit;
                        }
                        re1Var.i = null;
                        re1Var.m = null;
                        re1Var.n = an4Var;
                        re1Var.o = bl4VarA;
                        re1Var.p = strP;
                        re1Var.q = j;
                        re1Var.t = 2;
                        Object objB = b(j, re1Var);
                        if (objB != obj2) {
                            j2 = j;
                            str = strP;
                            obj = objB;
                            an4Var2 = an4Var;
                            oe1Var = (oe1) obj;
                            if (oe1Var == null) {
                                an4Var2.e(null);
                                return unit;
                            }
                            dx5Var = Boolean.valueOf(oe1Var.e(y06Var.b(bl4VarA, System.currentTimeMillis())));
                            thA = ex5.a(dx5Var);
                            if (thA != null) {
                                Log.w("DiscordPresence", "Discord presence push failed", thA);
                            }
                            bool = Boolean.FALSE;
                            if (dx5Var instanceof dx5) {
                                dx5Var = bool;
                            }
                            if (!((Boolean) dx5Var).booleanValue()) {
                                Log.w("DiscordPresence", "Discord push rejected; dropping connection");
                                oe1Var.b();
                                this.g = null;
                                this.j = SystemClock.elapsedRealtime();
                                an4Var2.e(null);
                                return unit;
                            }
                            this.k = str;
                            this.l = j2;
                            Log.d("DiscordPresence", "Discord presence pushed: " + str);
                            an4Var2.e(null);
                            return unit;
                        }
                        return obj2;
                    }
                    this.m.b();
                    a();
                    an4Var.e(null);
                    return unit;
                } catch (Throwable th4) {
                    th = th4;
                    an4Var2 = an4Var;
                    obj3 = null;
                    an4Var2.e(obj3);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                obj3 = null;
                an4Var2 = an4Var;
                an4Var2.e(obj3);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public final synchronized void d() {
        if (this.h) {
            return;
        }
        this.h = true;
        uz0 uz0Var = this.d;
        n91 n91Var = wg1.a;
        cy0 cy0Var = null;
        ua3.Y(uz0Var, n91Var, null, new tq6((Object) this, cy0Var, (byte) 9), 2);
        ua3.Y(this.d, n91Var, null, new x6(this, cy0Var, (byte) 6), 2);
    }
}
