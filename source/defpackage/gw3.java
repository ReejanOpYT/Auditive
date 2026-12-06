package defpackage;

import com.auditive.app.data.lyrics.LyricsPlusLine;
import com.auditive.app.data.lyrics.LyricsPlusResponse;
import com.auditive.app.data.lyrics.LyricsPlusSyllable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import org.schabi.newpipe.extractor.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gw3 {
    public static final cw3 Companion = new cw3();
    public static final List d = o90.E("https://lyricsplus.prjktla.my.id", "https://lyricsplus.atomix.one", "https://lyricsplus.binimum.org", "https://lyricsplus.prjktla.workers.dev", "https://lyricsplus-seven.vercel.app", "https://lyrics-plus-backend.vercel.app");
    public final hw4 a;
    public final rd3 b;
    public final AtomicReference c;

    public gw3(hw4 hw4Var) {
        hw4Var.getClass();
        this.a = hw4Var;
        this.b = y81.m(new tv3((byte) 1));
        this.c = new AtomicReference(null);
    }

    public static final void b(StringBuilder sb, ArrayList arrayList, zs5 zs5Var, zs5 zs5Var2) {
        if (sb.length() > 0) {
            long j = zs5Var.i;
            long jMax = Math.max(j, zs5Var2.i) - zs5Var.i;
            if (jMax < 0) {
                jMax = 0;
            }
            arrayList.add(new zv3(j, jMax, sb.toString(), false, 24));
        }
        sb.setLength(0);
    }

    /* JADX WARN: Code duplicated, block: B:69:0x014d  */
    /* JADX WARN: Code duplicated, block: B:74:0x016a  */
    /* JADX WARN: Code duplicated, block: B:80:0x016d A[SYNTHETIC] */
    public static List c(LyricsPlusResponse lyricsPlusResponse) {
        Iterator it;
        pt1 pt1Var;
        yv3 yv3Var;
        long jLongValue;
        List<LyricsPlusLine> lyrics = lyricsPlusResponse.getLyrics();
        pt1 pt1Var2 = pt1.i;
        if (lyrics == null) {
            lyrics = pt1Var2;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = lyrics.iterator();
        while (it2.hasNext()) {
            LyricsPlusLine lyricsPlusLine = (LyricsPlusLine) it2.next();
            Long time = lyricsPlusLine.getTime();
            if (time != null) {
                long jLongValue2 = time.longValue();
                List<LyricsPlusSyllable> syllabus = lyricsPlusLine.getSyllabus();
                if (syllabus == null) {
                    syllabus = pt1Var2;
                }
                ArrayList arrayList2 = new ArrayList();
                StringBuilder sb = new StringBuilder();
                zs5 zs5Var = new zs5();
                zs5 zs5Var2 = new zs5();
                for (LyricsPlusSyllable lyricsPlusSyllable : syllabus) {
                    String text = lyricsPlusSyllable.getText();
                    if (text != null) {
                        String string = wv6.I0(text).toString();
                        if (string.length() == 0) {
                            b(sb, arrayList2, zs5Var, zs5Var2);
                        } else {
                            Long time2 = lyricsPlusSyllable.getTime();
                            if (time2 != null) {
                                long jLongValue3 = time2.longValue();
                                if (sb.length() <= 0 || kh7.C(wv6.W(text)) || y81.L(wv6.g0(sb)) || y81.L(wv6.W(string))) {
                                    b(sb, arrayList2, zs5Var, zs5Var2);
                                }
                                if (sb.length() == 0) {
                                    zs5Var.i = jLongValue3;
                                    zs5Var2.i = jLongValue3;
                                }
                                sb.append(string);
                                Iterator it3 = it2;
                                pt1 pt1Var3 = pt1Var2;
                                long j = zs5Var2.i;
                                Long duration = lyricsPlusSyllable.getDuration();
                                zs5Var2.i = Math.max(j, jLongValue3 + (duration != null ? duration.longValue() : 0L));
                                if (kh7.C(wv6.g0(text))) {
                                    b(sb, arrayList2, zs5Var, zs5Var2);
                                }
                                pt1Var2 = pt1Var3;
                                it2 = it3;
                            }
                        }
                    }
                }
                it = it2;
                pt1Var = pt1Var2;
                long jLongValue4 = 0;
                b(sb, arrayList2, zs5Var, zs5Var2);
                if (arrayList2.isEmpty()) {
                    String text2 = lyricsPlusLine.getText();
                    if (text2 != null && !wv6.f0(text2)) {
                        Long duration2 = lyricsPlusLine.getDuration();
                        if (duration2 == null) {
                            jLongValue = 0;
                        } else {
                            if (duration2.longValue() <= 0) {
                                duration2 = null;
                            }
                            if (duration2 != null) {
                                jLongValue = duration2.longValue();
                            } else {
                                jLongValue = 0;
                            }
                        }
                        yv3Var = new yv3(jLongValue2, jLongValue, wv6.I0(lyricsPlusLine.getText()).toString(), (List) null, 56);
                    }
                } else {
                    long jMin = Math.min(jLongValue2, ((zv3) on0.k0(arrayList2)).a);
                    Long duration3 = lyricsPlusLine.getDuration();
                    if (duration3 != null) {
                        if (duration3.longValue() <= 0) {
                            duration3 = null;
                        }
                        if (duration3 != null) {
                            jLongValue4 = duration3.longValue();
                        }
                    }
                    yv3Var = new yv3(jMin, jLongValue4, on0.s0(arrayList2, Stream.ID_UNKNOWN, null, null, new tv3((byte) 2), 30), arrayList2, 48);
                }
                if (yv3Var != null) {
                    arrayList.add(yv3Var);
                }
                pt1Var2 = pt1Var;
                it2 = it;
            } else {
                it = it2;
                pt1Var = pt1Var2;
            }
            yv3Var = null;
            if (yv3Var != null) {
                arrayList.add(yv3Var);
            }
            pt1Var2 = pt1Var;
            it2 = it;
        }
        return on0.L0(arrayList, new ay2((byte) 18));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(dy0 dy0Var, Integer num, String str, String str2, String str3, String str4, String str5) {
        dw3 dw3Var;
        zz2 zz2VarC;
        Object dx5Var;
        if (dy0Var instanceof dw3) {
            dw3Var = (dw3) dy0Var;
            int i = dw3Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                dw3Var.n = i - Integer.MIN_VALUE;
            } else {
                dw3Var = new dw3(this, dy0Var);
            }
        } else {
            dw3Var = new dw3(this, dy0Var);
        }
        Object objS = dw3Var.i;
        int i2 = dw3Var.n;
        try {
            if (i2 == 0) {
                mt.R(objS);
                String str6 = str + "/v2/lyrics/get";
                try {
                    yz2 yz2Var = new yz2();
                    yz2Var.e(null, str6);
                    zz2VarC = yz2Var.c();
                } catch (IllegalArgumentException unused) {
                    zz2VarC = null;
                }
                if (zz2VarC != null) {
                    yz2 yz2VarF = zz2VarC.f();
                    yz2VarF.b("title", wv6.I0(str2).toString());
                    yz2VarF.b("artist", wv6.I0(str3).toString());
                    if (num == null || num.intValue() <= 0) {
                        num = null;
                    }
                    if (num != null) {
                        yz2VarF.b("duration", String.valueOf(num.intValue()));
                    }
                    if (str4 != null && !wv6.f0(str4)) {
                        yz2VarF.b("album", wv6.I0(str4).toString());
                    }
                    if (str5 != null && !wv6.f0(str5)) {
                        yz2VarF.b("isrc", wv6.I0(str5).toString());
                    }
                    xn0 xn0Var = new xn0((byte) 6);
                    xn0Var.m = yz2VarF.c();
                    xn0Var.A("User-Agent", "LastWave-Android/1.0 (https://github.com/clash-projects/lastwave)");
                    xn0Var.A("Accept", "application/json");
                    xn0Var.u();
                    vn vnVarM = xn0Var.m();
                    hw4 hw4Var = this.a;
                    hw4Var.getClass();
                    yp5 yp5Var = new yp5(hw4Var, vnVarM);
                    dw3Var.n = 1;
                    objS = y91.s(yp5Var, dw3Var);
                    vz0 vz0Var = vz0.i;
                    if (objS == vz0Var) {
                        return vz0Var;
                    }
                }
                return null;
            }
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objS);
            String str7 = (String) objS;
            if (str7 != null) {
                try {
                    dx5Var = (LyricsPlusResponse) this.b.b(LyricsPlusResponse.Companion.serializer(), str7);
                } catch (Throwable th) {
                    dx5Var = new dx5(th);
                }
                if (dx5Var instanceof dx5) {
                    dx5Var = null;
                }
                LyricsPlusResponse lyricsPlusResponse = (LyricsPlusResponse) dx5Var;
                if (lyricsPlusResponse != null) {
                    List listC = c(lyricsPlusResponse);
                    if (listC.isEmpty()) {
                        return null;
                    }
                    return listC;
                }
            }
            return null;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused2) {
            return null;
        }
    }
}
