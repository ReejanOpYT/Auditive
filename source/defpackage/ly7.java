package defpackage;

import android.os.SystemClock;
import android.util.Log;
import com.auditive.app.playback.PlayableTrack;
import com.metrolist.innertubex.sabr.SabrMediaStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ly7 {
    private static final hy7 Companion = new hy7();
    public static final gt5 q = new gt5("[A-Za-z0-9_-]{11}");
    public static final gt5 r = new gt5("[^a-z0-9]+");
    public static final Set s = qr.m0(new String[]{"live", "remix", "karaoke", "cover", "instrumental", "slowed", "acoustic", "demo", "edit", "remaster", "remastered", "mono", "stereo", "unplugged", "stripped"});
    public final zk4 a;
    public final o63 b;
    public final gy7 c;
    public final f08 d;
    public final uz0 e;
    public volatile boolean f;
    public String g;
    public long h;
    public long i;
    public long j;
    public String k;
    public boolean l;
    public zx7 m;
    public long n;
    public boolean o;
    public final ConcurrentHashMap.KeySetView p;

    public ly7(zk4 zk4Var, o63 o63Var, gy7 gy7Var, f08 f08Var, uz0 uz0Var) {
        zk4Var.getClass();
        o63Var.getClass();
        gy7Var.getClass();
        f08Var.getClass();
        uz0Var.getClass();
        this.a = zk4Var;
        this.b = o63Var;
        this.c = gy7Var;
        this.d = f08Var;
        this.e = uz0Var;
        this.l = true;
        zx7.Companion.getClass();
        this.m = zx7.i;
        this.p = ConcurrentHashMap.newKeySet();
    }

    public static ac6 d(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        List listH = r.h(0, lowerCase);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (!wv6.f0((String) obj)) {
                arrayList.add(obj);
            }
        }
        Set setW0 = on0.W0(arrayList);
        ac6 ac6Var = new ac6();
        for (String str2 : s) {
            if (setW0.contains(str2)) {
                if (ua3.m(str2, "remastered")) {
                    str2 = "remaster";
                }
                ac6Var.add(str2);
            }
        }
        if (wv6.P(lowerCase, "nightcore", false)) {
            ac6Var.add("nightcore");
        }
        if (setW0.contains("sped") || wv6.P(lowerCase, "sped-up", false) || wv6.P(lowerCase, "sped up", false) || wv6.P(lowerCase, "speed up", false)) {
            ac6Var.add("sped");
        }
        return ic6.f(ac6Var);
    }

    public final void a(bl4 bl4Var) {
        String strO;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.n;
        if (j < 0) {
            j = 0;
        }
        this.n = jElapsedRealtime;
        boolean z = bl4Var.g && !bl4Var.h;
        boolean z2 = this.o;
        this.o = z;
        PlayableTrack playableTrack = bl4Var.b;
        cy0 cy0Var = null;
        if (playableTrack != null) {
            int i = bl4Var.d;
            String title = playableTrack.getTitle();
            String artist = playableTrack.getArtist();
            String album = playableTrack.getAlbum();
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append("|");
            sb.append(title);
            sb.append("|");
            sb.append(artist);
            strO = oj5.o(sb, "|", album);
        } else {
            strO = null;
        }
        long j2 = bl4Var.i;
        boolean z3 = j2 < 3000 && this.i > 10000;
        long j3 = j2 - this.i;
        this.i = j2;
        if (strO == null || !strO.equals(this.g) || z3) {
            this.g = strO;
            this.h++;
            this.j = 0L;
            this.k = null;
            return;
        }
        if (this.l && this.m.a()) {
            String str = this.h + "|" + strO;
            if (ua3.m(this.k, str)) {
                return;
            }
            if (z && z2 && 1 <= j3 && j3 < 2501 && j3 <= 250 + j) {
                this.j = Math.min(j3, j) + this.j;
            }
            if (playableTrack == null || !z) {
                return;
            }
            long j4 = this.j;
            hy7 hy7Var = Companion;
            long j5 = bl4Var.k;
            hy7Var.getClass();
            if (j4 < Math.max(j5 > 0 ? Math.min(j5 / 2, 240000L) : 90000L, SabrMediaStream.MAX_BACKOFF_MS)) {
                return;
            }
            this.k = str;
            Log.d("YtHistorySync", "Listen qualified after " + (this.j / 1000) + "s; preparing history submission");
            iy7 iy7Var = new iy7(playableTrack.getTitle(), playableTrack.getArtist(), playableTrack.getAlbum(), playableTrack.getVideoId(), bl4Var.k, this.m, str);
            n91 n91Var = wg1.a;
            rt6 rt6VarX = ua3.X(this.e, e81.n, xz0.m, new ui7((Object) this, (Object) iy7Var, cy0Var, (byte) 5));
            this.p.add(rt6VarX);
            rt6VarX.W(new lf7(this, rt6VarX, (byte) 10));
            rt6VarX.start();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(iy7 iy7Var, dy0 dy0Var) {
        jy7 jy7Var;
        kw7 kw7Var;
        if (dy0Var instanceof jy7) {
            jy7Var = (jy7) dy0Var;
            int i = jy7Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                jy7Var.o = i - Integer.MIN_VALUE;
            } else {
                jy7Var = new jy7(this, dy0Var);
            }
        } else {
            jy7Var = new jy7(this, dy0Var);
        }
        Object objY = jy7Var.m;
        int i2 = jy7Var.o;
        try {
            if (i2 == 0) {
                mt.R(objY);
                if (!wv6.f0(iy7Var.b)) {
                    o63 o63Var = this.b;
                    String str = iy7Var.a;
                    String str2 = iy7Var.b;
                    jy7Var.i = iy7Var;
                    jy7Var.o = 1;
                    objY = o63Var.y(str, str2, jy7Var);
                    vz0 vz0Var = vz0.i;
                    if (objY == vz0Var) {
                        return vz0Var;
                    }
                }
                return null;
            }
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iy7Var = jy7Var.i;
            mt.R(objY);
            kw7Var = (kw7) objY;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            kw7Var = null;
        }
        if (kw7Var != null) {
            String str3 = kw7Var.a;
            if (!wv6.f0(str3)) {
                ac6 ac6VarD = d(kw7Var.b);
                String str4 = iy7Var.a;
                long j = iy7Var.e;
                if (ua3.m(ac6VarD, d(str4))) {
                    Integer num = kw7Var.f;
                    Long l = num != null ? new Long(((long) num.intValue()) * 1000) : null;
                    if (j > 0 && l != null && l.longValue() > 0) {
                        if (Math.abs(l.longValue() - j) > Math.max(7000L, (5 * j) / 100)) {
                        }
                    }
                    return str3;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Removed unreachable split cross block B:265:0x043e */
    /* JADX WARN: Can't wrap try/catch for region: R(5:119|252|120|(2:125|(6:128|245|129|130|266|(2:141|(6:145|263|173|174|261|175)(2:146|(7:259|157|158|257|159|160|(2:224|(4:227|228|229|(2:73|(3:76|77|(3:79|81|(1:(6:246|85|86|255|87|(1:89)(2:90|(5:92|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))(2:93|94)))(5:114|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))))))(2:240|241)))(3:230|229|(2:73|(3:76|77|(3:79|81|(1:(6:246|85|86|255|87|(1:89)(2:90|(5:92|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))(2:93|94)))(5:114|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))))))(2:240|241)))(1:155)))(1:134)))|204) */
    /* JADX WARN: Can't wrap try/catch for region: R(5:92|248|115|116|(5:119|252|120|(2:125|(6:128|245|129|130|266|(2:141|(6:145|263|173|174|261|175)(2:146|(7:259|157|158|257|159|160|(2:224|(4:227|228|229|(2:73|(3:76|77|(3:79|81|(1:(6:246|85|86|255|87|(1:89)(2:90|(5:92|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))(2:93|94)))(5:114|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))))))(2:240|241)))(3:230|229|(2:73|(3:76|77|(3:79|81|(1:(6:246|85|86|255|87|(1:89)(2:90|(5:92|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))(2:93|94)))(5:114|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))))))(2:240|241)))(1:155)))(1:134)))|204)) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:128|245|129|130|266|(2:141|(6:145|263|173|174|261|175)(2:146|(7:259|157|158|257|159|160|(2:224|(4:227|228|229|(2:73|(3:76|77|(3:79|81|(1:(6:246|85|86|255|87|(1:89)(2:90|(5:92|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))(2:93|94)))(5:114|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))))))(2:240|241)))(3:230|229|(2:73|(3:76|77|(3:79|81|(1:(6:246|85|86|255|87|(1:89)(2:90|(5:92|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))(2:93|94)))(5:114|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))))))(2:240|241)))(1:155)))(1:134)) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:145|263|173|174|261|175) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:246|85|86|255|87|(1:89)(2:90|(5:92|248|115|116|(5:119|252|120|(2:125|(6:128|245|129|130|266|(2:141|(6:145|263|173|174|261|175)(2:146|(7:259|157|158|257|159|160|(2:224|(4:227|228|229|(2:73|(3:76|77|(3:79|81|(1:(6:246|85|86|255|87|(1:89)(2:90|(5:92|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))(2:93|94)))(5:114|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))))))(2:240|241)))(3:230|229|(2:73|(3:76|77|(3:79|81|(1:(6:246|85|86|255|87|(1:89)(2:90|(5:92|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))(2:93|94)))(5:114|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))))))(2:240|241)))(1:155)))(1:134)))|204))(2:93|94))) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:259|157|158|257|159|160|(2:224|(4:227|228|229|(2:73|(3:76|77|(3:79|81|(1:(6:246|85|86|255|87|(1:89)(2:90|(5:92|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))(2:93|94)))(5:114|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))))))(2:240|241)))(3:230|229|(2:73|(3:76|77|(3:79|81|(1:(6:246|85|86|255|87|(1:89)(2:90|(5:92|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))(2:93|94)))(5:114|248|115|116|(4:119|252|120|(3:122|125|(6:128|245|129|130|266|(3:132|141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))(2:141|(7:143|145|263|173|174|261|175)(6:145|263|173|174|261|175))))))))))(2:240|241))) */
    /* JADX WARN: Code duplicated, block: B:114:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:122:0x02e0 A[Catch: SocketTimeoutException -> 0x029b, Exception -> 0x041f, IOException -> 0x0429, q43 -> 0x0433, CancellationException -> 0x0548, TryCatch #15 {SocketTimeoutException -> 0x029b, blocks: (B:85:0x023e, B:87:0x0247, B:90:0x025f, B:116:0x02c0, B:120:0x02d8, B:122:0x02e0, B:125:0x02f0, B:93:0x0266, B:94:0x027c), top: B:246:0x023e }] */
    /* JADX WARN: Code duplicated, block: B:128:0x030c  */
    /* JADX WARN: Code duplicated, block: B:132:0x031a  */
    /* JADX WARN: Code duplicated, block: B:141:0x034d  */
    /* JADX WARN: Code duplicated, block: B:143:0x0351  */
    /* JADX WARN: Code duplicated, block: B:145:0x0355  */
    /* JADX WARN: Code duplicated, block: B:214:0x0487  */
    /* JADX WARN: Code duplicated, block: B:216:0x049e  */
    /* JADX WARN: Code duplicated, block: B:219:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:224:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:227:0x050b  */
    /* JADX WARN: Code duplicated, block: B:230:0x0514  */
    /* JADX WARN: Code duplicated, block: B:240:0x0556  */
    /* JADX WARN: Code duplicated, block: B:246:0x023e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0128  */
    /* JADX WARN: Code duplicated, block: B:41:0x0134  */
    /* JADX WARN: Code duplicated, block: B:63:0x0189  */
    /* JADX WARN: Code duplicated, block: B:64:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c7 A[LOOP:0: B:69:0x01c5->B:70:0x01c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:76:0x0211  */
    /* JADX WARN: Code duplicated, block: B:79:0x0221  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:84:0x023c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x025d  */
    /* JADX WARN: Code duplicated, block: B:90:0x025f A[Catch: Exception -> 0x027d, IOException -> 0x0287, q43 -> 0x0291, SocketTimeoutException -> 0x029b, CancellationException -> 0x0548, PHI: r0 r1 r2 r3 r7 r10 r13 r14 r15 r16 r17 r18
      0x025f: PHI (r0v9 java.lang.Object) = (r0v104 java.lang.Object), (r0v141 java.lang.Object) binds: [B:88:0x025b, B:29:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x025f: PHI (r1v4 ly7) = (r1v39 ly7), (r1v0 ly7) binds: [B:88:0x025b, B:29:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x025f: PHI (r2v6 ky7) = (r2v36 ky7), (r2v2 ky7) binds: [B:88:0x025b, B:29:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x025f: PHI (r3v10 ??) = (r3v108 ??), (r3v109 ??) binds: [B:88:0x025b, B:29:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x025f: PHI (r7v3 java.lang.String) = (r7v28 java.lang.String), (r7v48 java.lang.String) binds: [B:88:0x025b, B:29:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x025f: PHI (r10v3 java.lang.String) = (r10v23 java.lang.String), (r10v34 java.lang.String) binds: [B:88:0x025b, B:29:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x025f: PHI (r13v8 int) = (r13v35 int), (r13v51 int) binds: [B:88:0x025b, B:29:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x025f: PHI (r14v5 java.lang.String) = (r14v32 java.lang.String), (r14v41 java.lang.String) binds: [B:88:0x025b, B:29:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x025f: PHI (r15v5 java.lang.String) = (r15v24 java.lang.String), (r15v0 java.lang.String) binds: [B:88:0x025b, B:29:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x025f: PHI (r16v8 kotlin.Unit) = (r16v29 kotlin.Unit), (r16v44 kotlin.Unit) binds: [B:88:0x025b, B:29:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x025f: PHI (r17v3 java.lang.String) = (r17v16 java.lang.String), (r17v20 java.lang.String) binds: [B:88:0x025b, B:29:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x025f: PHI (r18v3 java.lang.String) = (r18v13 java.lang.String), (r18v15 java.lang.String) binds: [B:88:0x025b, B:29:0x00c9] A[DONT_GENERATE, DONT_INLINE], TryCatch #15 {SocketTimeoutException -> 0x029b, blocks: (B:85:0x023e, B:87:0x0247, B:90:0x025f, B:116:0x02c0, B:120:0x02d8, B:122:0x02e0, B:125:0x02f0, B:93:0x0266, B:94:0x027c), top: B:246:0x023e }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0263  */
    /* JADX WARN: Code duplicated, block: B:93:0x0266 A[Catch: Exception -> 0x027d, IOException -> 0x0287, q43 -> 0x0291, SocketTimeoutException -> 0x029b, CancellationException -> 0x0548, TryCatch #15 {SocketTimeoutException -> 0x029b, blocks: (B:85:0x023e, B:87:0x0247, B:90:0x025f, B:116:0x02c0, B:120:0x02d8, B:122:0x02e0, B:125:0x02f0, B:93:0x0266, B:94:0x027c), top: B:246:0x023e }] */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x028b, code lost:
    
        r1 = r17;
        r5 = r18;
        r3 = r3;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0291, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0292, code lost:
    
        r4 = r3;
        r3 = r13;
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0295, code lost:
    
        r1 = r17;
        r5 = r18;
        r3 = r3;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x029e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x029f, code lost:
    
        r4 = r3;
        r3 = r13;
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x02a4, code lost:
    
        r1 = r17;
        r3 = r3;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02a8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x02a9, code lost:
    
        r4 = r3;
        r3 = r13;
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x02ae, code lost:
    
        r1 = r17;
        r3 = r3;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x02b2, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x02b3, code lost:
    
        r4 = r3;
        r3 = r13;
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x02b8, code lost:
    
        r1 = r17;
        r3 = r3;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0341, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0342, code lost:
    
        r4 = r1;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0345, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0346, code lost:
    
        r4 = r1;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0349, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x034a, code lost:
    
        r4 = r1;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x03bc, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x03bd, code lost:
    
        r4 = r1;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x03c0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x03c1, code lost:
    
        r4 = r1;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x03c4, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x03c5, code lost:
    
        r4 = r1;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x03c8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x03c9, code lost:
    
        r5 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x03cc, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x03cd, code lost:
    
        r5 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x03d0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x03d1, code lost:
    
        r5 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x03f2, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x03f3, code lost:
    
        r4 = r1;
        r1 = r14;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x03f7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x03f8, code lost:
    
        r4 = r1;
        r1 = r14;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x03fc, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03fd, code lost:
    
        r4 = r1;
        r1 = r14;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0401, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0402, code lost:
    
        r14 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0405, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0406, code lost:
    
        r14 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0409, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x040a, code lost:
    
        r14 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x040d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x040e, code lost:
    
        r14 = r17;
        r5 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0413, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0414, code lost:
    
        r14 = r17;
        r5 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0419, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x041a, code lost:
    
        r14 = r17;
        r5 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x041f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0420, code lost:
    
        r1 = r17;
        r5 = r18;
        r7 = r4;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0425, code lost:
    
        r4 = r3;
        r3 = r13;
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0429, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x042a, code lost:
    
        r1 = r17;
        r5 = r18;
        r7 = r4;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x042f, code lost:
    
        r4 = r3;
        r3 = r13;
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0433, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0434, code lost:
    
        r1 = r17;
        r5 = r18;
        r7 = r4;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0439, code lost:
    
        r4 = r3;
        r3 = r13;
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x043f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0440, code lost:
    
        r1 = r17;
        r5 = r18;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0445, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0446, code lost:
    
        r1 = r17;
        r5 = r18;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x044b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x044c, code lost:
    
        r1 = r17;
        r5 = r18;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x04c7, code lost:
    
        r21 = r2;
        android.util.Log.w(r15, "History player HTTP " + r0 + " for " + r13 + " (attempt " + r3 + r5);
        r3 = r3;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x027d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x027e, code lost:
    
        r4 = r3;
        r3 = r13;
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0281, code lost:
    
        r1 = r17;
        r5 = r18;
        r3 = r3;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0287, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0288, code lost:
    
        r4 = r3;
        r3 = r13;
        r13 = r14;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:214:0x0487, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:240:0x0556, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x0189, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x0266, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v105, types: [iy7] */
    /* JADX WARN: Type inference failed for: r0v109 */
    /* JADX WARN: Type inference failed for: r0v110 */
    /* JADX WARN: Type inference failed for: r0v126 */
    /* JADX WARN: Type inference failed for: r0v147 */
    /* JADX WARN: Type inference failed for: r0v148 */
    /* JADX WARN: Type inference failed for: r0v149 */
    /* JADX WARN: Type inference failed for: r0v150 */
    /* JADX WARN: Type inference failed for: r0v151 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v38, types: [iy7] */
    /* JADX WARN: Type inference failed for: r0v69 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v39, types: [int] */
    /* JADX WARN: Type inference failed for: r13v41 */
    /* JADX WARN: Type inference failed for: r13v42 */
    /* JADX WARN: Type inference failed for: r13v45 */
    /* JADX WARN: Type inference failed for: r13v56 */
    /* JADX WARN: Type inference failed for: r13v58 */
    /* JADX WARN: Type inference failed for: r13v59 */
    /* JADX WARN: Type inference failed for: r13v60 */
    /* JADX WARN: Type inference failed for: r13v61 */
    /* JADX WARN: Type inference failed for: r14v14, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v102 */
    /* JADX WARN: Type inference failed for: r3v103 */
    /* JADX WARN: Type inference failed for: r3v104 */
    /* JADX WARN: Type inference failed for: r3v105 */
    /* JADX WARN: Type inference failed for: r3v106 */
    /* JADX WARN: Type inference failed for: r3v107 */
    /* JADX WARN: Type inference failed for: r3v108 */
    /* JADX WARN: Type inference failed for: r3v109 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20, types: [int] */
    /* JADX WARN: Type inference failed for: r3v22, types: [int] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v26, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v32, types: [iy7] */
    /* JADX WARN: Type inference failed for: r3v34, types: [iy7] */
    /* JADX WARN: Type inference failed for: r3v35, types: [iy7] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v66 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v80 */
    /* JADX WARN: Type inference failed for: r3v81 */
    /* JADX WARN: Type inference failed for: r3v82 */
    /* JADX WARN: Type inference failed for: r3v83 */
    /* JADX WARN: Type inference failed for: r3v85 */
    /* JADX WARN: Type inference failed for: r3v86 */
    /* JADX WARN: Type inference failed for: r3v87 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v90 */
    /* JADX WARN: Type inference failed for: r3v92 */
    /* JADX WARN: Type inference failed for: r3v93 */
    /* JADX WARN: Type inference failed for: r3v94 */
    /* JADX WARN: Type inference failed for: r3v96 */
    /* JADX WARN: Type inference failed for: r3v97 */
    /* JADX WARN: Type inference failed for: r3v98 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r4v68 */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r4v71 */
    /* JADX WARN: Type inference failed for: r4v72 */
    /* JADX WARN: Type inference failed for: r4v73 */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:227:0x050b -> B:228:0x050d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:230:0x0514 -> B:229:0x050f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.iy7 r21, defpackage.dy0 r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly7.c(iy7, dy0):java.lang.Object");
    }
}
