package com.auditive.app.data.lyrics;

import defpackage.af;
import defpackage.an4;
import defpackage.cj0;
import defpackage.cl4;
import defpackage.cn4;
import defpackage.dl4;
import defpackage.dx5;
import defpackage.dy0;
import defpackage.ed0;
import defpackage.el4;
import defpackage.fl4;
import defpackage.g21;
import defpackage.gl4;
import defpackage.hl4;
import defpackage.hw4;
import defpackage.il4;
import defpackage.jf4;
import defpackage.jl4;
import defpackage.mt;
import defpackage.oj5;
import defpackage.pn0;
import defpackage.rd3;
import defpackage.sf2;
import defpackage.ui1;
import defpackage.vn;
import defpackage.vz0;
import defpackage.wv6;
import defpackage.xn0;
import defpackage.y81;
import defpackage.y91;
import defpackage.yp5;
import defpackage.yz2;
import defpackage.zz2;
import java.io.Serializable;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.JsonElement;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static final cl4 Companion = new cl4();
    public final hw4 a;
    public final rd3 b;
    public final cn4 c;
    public final AtomicReference d;

    public k(hw4 hw4Var) {
        hw4Var.getClass();
        this.a = hw4Var;
        this.b = y81.m(new jf4((byte) 10));
        this.c = new cn4();
        this.d = new AtomicReference(null);
    }

    public static double f(MxmTrack mxmTrack, String str, String str2, int i) {
        double d;
        String string = wv6.I0(mxmTrack.getTrackName()).toString();
        Locale locale = Locale.ROOT;
        String strQ = oj5.q(locale, string, locale);
        String lowerCase = wv6.I0(str).toString().toLowerCase(locale);
        lowerCase.getClass();
        double d2 = 0.0d;
        if (strQ.equals(lowerCase)) {
            d = 80.0d;
        } else {
            d = (wv6.P(strQ, lowerCase, false) || wv6.P(lowerCase, strQ, false)) ? 40.0d : 0.0d;
        }
        double d3 = d + 0.0d;
        String lowerCase2 = wv6.I0(mxmTrack.getArtistName()).toString().toLowerCase(locale);
        lowerCase2.getClass();
        String lowerCase3 = wv6.I0(str2).toString().toLowerCase(locale);
        lowerCase3.getClass();
        if (wv6.P(lowerCase2, lowerCase3, false)) {
            d3 += 40.0d;
        }
        Integer trackLength = mxmTrack.getTrackLength();
        if (trackLength == null) {
            return d3;
        }
        int iAbs = Math.abs(trackLength.intValue() - i);
        if (i > 0) {
            if (iAbs <= 2) {
                d2 = 30.0d;
            } else if (iAbs <= 5) {
                d2 = 15.0d;
            } else {
                d2 = iAbs <= 10 ? 5.0d : -20.0d;
            }
        }
        return d3 + d2;
    }

    public static String h(String str) throws NoSuchAlgorithmException, InvalidKeyException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str2 = simpleDateFormat.format(new Date());
        Mac mac = Mac.getInstance("HmacSHA256");
        Charset charset = cj0.a;
        byte[] bytes = "RJDefUswhwjkZDeM".getBytes(charset);
        bytes.getClass();
        mac.init(new SecretKeySpec(bytes, "HmacSHA256"));
        byte[] bytes2 = (str + str2).getBytes(charset);
        bytes2.getClass();
        return g21.p(str, "&signature=", URLEncoder.encode(Base64.getEncoder().encodeToString(mac.doFinal(bytes2)), "UTF-8"), "&signature_protocol=sha256");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i, dy0 dy0Var, String str, String str2) throws Throwable {
        dl4 dl4Var;
        Object next;
        if (dy0Var instanceof dl4) {
            dl4Var = (dl4) dy0Var;
            int i2 = dl4Var.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dl4Var.q = i2 - Integer.MIN_VALUE;
            } else {
                dl4Var = new dl4(this, dy0Var);
            }
        } else {
            dl4Var = new dl4(this, dy0Var);
        }
        Object objG = dl4Var.o;
        int i3 = dl4Var.q;
        if (i3 == 0) {
            mt.R(objG);
            dl4Var.i = str;
            dl4Var.m = str2;
            dl4Var.n = i;
            dl4Var.q = 1;
            objG = g(str, str2, dl4Var);
            Object obj = vz0.i;
            if (objG == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = dl4Var.n;
            str2 = dl4Var.m;
            str = dl4Var.i;
            mt.R(objG);
        }
        List list = (List) objG;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    double dF = f((MxmTrack) next, str, str2, i);
                    do {
                        Object next2 = it.next();
                        double dF2 = f((MxmTrack) next2, str, str2, i);
                        if (Double.compare(dF, dF2) < 0) {
                            next = next2;
                            dF = dF2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            MxmTrack mxmTrack = (MxmTrack) next;
            if (mxmTrack != null) {
                if (!wv6.f0(str2)) {
                    String string = wv6.I0(mxmTrack.getArtistName()).toString();
                    Locale locale = Locale.ROOT;
                    String strQ = oj5.q(locale, string, locale);
                    String lowerCase = wv6.I0(str2).toString().toLowerCase(locale);
                    lowerCase.getClass();
                    if (wv6.P(strQ, lowerCase, false)) {
                        if (f(mxmTrack, str, str2, i) >= 80.0d) {
                            return mxmTrack;
                        }
                    }
                } else if (f(mxmTrack, str, str2, i) >= 80.0d) {
                    return mxmTrack;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, dy0 dy0Var) throws Throwable {
        el4 el4Var;
        Object dx5Var;
        MxmMessage message;
        MxmSubtitleBody mxmSubtitleBody;
        MxmSubtitle subtitle;
        if (dy0Var instanceof el4) {
            el4Var = (el4) dy0Var;
            int i = el4Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                el4Var.n = i - Integer.MIN_VALUE;
            } else {
                el4Var = new el4(this, dy0Var);
            }
        } else {
            el4Var = new el4(this, dy0Var);
        }
        Object objI = el4Var.i;
        int i2 = el4Var.n;
        if (i2 == 0) {
            mt.R(objI);
            sf2 afVar = new af(j, (byte) 11);
            el4Var.n = 1;
            objI = i(afVar, el4Var);
            Object obj = vz0.i;
            if (objI == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objI);
        }
        String str = (String) objI;
        if (str == null) {
            return null;
        }
        try {
            dx5Var = (MxmEnvelope) this.b.b(MxmEnvelope.Companion.serializer(MxmSubtitleBody.Companion.serializer()), str);
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        if (dx5Var instanceof dx5) {
            dx5Var = null;
        }
        MxmEnvelope mxmEnvelope = (MxmEnvelope) dx5Var;
        if (mxmEnvelope == null || (message = mxmEnvelope.getMessage()) == null || (mxmSubtitleBody = (MxmSubtitleBody) message.getBody()) == null || (subtitle = mxmSubtitleBody.getSubtitle()) == null) {
            return null;
        }
        return subtitle.getSubtitleBody();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(dy0 dy0Var) throws NoSuchAlgorithmException, InvalidKeyException {
        fl4 fl4Var;
        zz2 zz2VarC;
        Object dx5Var;
        MxmMessage message;
        MxmTokenBody mxmTokenBody;
        String userToken;
        if (dy0Var instanceof fl4) {
            fl4Var = (fl4) dy0Var;
            int i = fl4Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                fl4Var.n = i - Integer.MIN_VALUE;
            } else {
                fl4Var = new fl4(this, dy0Var);
            }
        } else {
            fl4Var = new fl4(this, dy0Var);
        }
        Object objE = fl4Var.i;
        int i2 = fl4Var.n;
        if (i2 == 0) {
            mt.R(objE);
            try {
                yz2 yz2Var = new yz2();
                yz2Var.e(null, "https://apic.musixmatch.com/ws/1.1/token.get");
                zz2VarC = yz2Var.c();
            } catch (IllegalArgumentException unused) {
                zz2VarC = null;
            }
            zz2VarC.getClass();
            yz2 yz2VarF = zz2VarC.f();
            yz2VarF.b("app_id", "web-desktop-app-v1.0");
            String strH = h(yz2VarF.c().i);
            fl4Var.n = 1;
            objE = e(strH, fl4Var);
            Object obj = vz0.i;
            if (objE == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objE);
        }
        String str = (String) objE;
        if (str == null) {
            return null;
        }
        try {
            dx5Var = (MxmEnvelope) this.b.b(MxmEnvelope.Companion.serializer(MxmTokenBody.Companion.serializer()), str);
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        if (dx5Var instanceof dx5) {
            dx5Var = null;
        }
        MxmEnvelope mxmEnvelope = (MxmEnvelope) dx5Var;
        if (mxmEnvelope == null || (message = mxmEnvelope.getMessage()) == null || (mxmTokenBody = (MxmTokenBody) message.getBody()) == null || (userToken = mxmTokenBody.getUserToken()) == null || wv6.f0(userToken)) {
            return null;
        }
        return userToken;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[Catch: all -> 0x002f, TRY_LEAVE, TryCatch #1 {all -> 0x002f, blocks: (B:13:0x002b, B:31:0x006c, B:33:0x0071), top: B:45:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0076  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(dy0 dy0Var) throws Throwable {
        gl4 gl4Var;
        an4 an4Var;
        Throwable th;
        an4 an4Var2;
        String str;
        if (dy0Var instanceof gl4) {
            gl4Var = (gl4) dy0Var;
            int i = gl4Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                gl4Var.o = i - Integer.MIN_VALUE;
            } else {
                gl4Var = new gl4(this, dy0Var);
            }
        } else {
            gl4Var = new gl4(this, dy0Var);
        }
        Object obj = gl4Var.m;
        int i2 = gl4Var.o;
        AtomicReference atomicReference = this.d;
        Object obj2 = vz0.i;
        try {
            if (i2 == 0) {
                mt.R(obj);
                String str2 = (String) atomicReference.get();
                if (str2 != null) {
                    return str2;
                }
                an4Var = this.c;
                gl4Var.i = an4Var;
                gl4Var.o = 1;
                if (an4Var.c(gl4Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                an4Var2 = gl4Var.i;
                try {
                    mt.R(obj);
                    str = (String) obj;
                    if (str != null) {
                        atomicReference.set(str);
                        an4Var = an4Var2;
                    } else {
                        an4Var = an4Var2;
                        str = null;
                    }
                    an4Var.e(null);
                    return str;
                } catch (Throwable th2) {
                    th = th2;
                    an4Var2.e(null);
                    throw th;
                }
            }
            an4 an4Var3 = gl4Var.i;
            mt.R(obj);
            an4Var = an4Var3;
            str = (String) atomicReference.get();
            if (str == null) {
                gl4Var.i = an4Var;
                gl4Var.o = 2;
                Object objC = c(gl4Var);
                if (objC != obj2) {
                    an4 an4Var4 = an4Var;
                    obj = objC;
                    an4Var2 = an4Var4;
                    str = (String) obj;
                    if (str != null) {
                        atomicReference.set(str);
                        an4Var = an4Var2;
                    } else {
                        an4Var = an4Var2;
                        str = null;
                    }
                }
                return obj2;
            }
            an4Var.e(null);
            return str;
        } catch (Throwable th3) {
            an4 an4Var5 = an4Var;
            th = th3;
            an4Var2 = an4Var5;
            an4Var2.e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, dy0 dy0Var) {
        hl4 hl4Var;
        if (dy0Var instanceof hl4) {
            hl4Var = (hl4) dy0Var;
            int i = hl4Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                hl4Var.n = i - Integer.MIN_VALUE;
            } else {
                hl4Var = new hl4(this, dy0Var);
            }
        } else {
            hl4Var = new hl4(this, dy0Var);
        }
        Object objS = hl4Var.i;
        int i2 = hl4Var.n;
        try {
            if (i2 == 0) {
                mt.R(objS);
                xn0 xn0Var = new xn0((byte) 6);
                xn0Var.N(str);
                xn0Var.A("User-Agent", "LastWave-Android/1.0 (https://github.com/clash-projects/lastwave)");
                xn0Var.A("Accept", "application/json");
                xn0Var.u();
                vn vnVarM = xn0Var.m();
                hw4 hw4Var = this.a;
                hw4Var.getClass();
                yp5 yp5Var = new yp5(hw4Var, vnVarM);
                hl4Var.n = 1;
                objS = y91.s(yp5Var, hl4Var);
                vz0 vz0Var = vz0.i;
                if (objS == vz0Var) {
                    return vz0Var;
                }
            } else {
                if (i2 != 1) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(objS);
            }
            return (String) objS;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable g(String str, String str2, dy0 dy0Var) throws Throwable {
        il4 il4Var;
        Object dx5Var;
        MxmMessage message;
        MxmTrackSearchBody mxmTrackSearchBody;
        List<MxmTrackWrapper> trackList;
        if (dy0Var instanceof il4) {
            il4Var = (il4) dy0Var;
            int i = il4Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                il4Var.n = i - Integer.MIN_VALUE;
            } else {
                il4Var = new il4(this, dy0Var);
            }
        } else {
            il4Var = new il4(this, dy0Var);
        }
        Object objI = il4Var.i;
        int i2 = il4Var.n;
        ArrayList arrayList = null;
        if (i2 == 0) {
            mt.R(objI);
            sf2 ui1Var = new ui1(str, str2, (byte) 3);
            il4Var.n = 1;
            objI = i(ui1Var, il4Var);
            vz0 vz0Var = vz0.i;
            if (objI == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objI);
        }
        String str3 = (String) objI;
        if (str3 == null) {
            return null;
        }
        try {
            dx5Var = (MxmEnvelope) this.b.b(MxmEnvelope.Companion.serializer(MxmTrackSearchBody.Companion.serializer()), str3);
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        if (dx5Var instanceof dx5) {
            dx5Var = null;
        }
        MxmEnvelope mxmEnvelope = (MxmEnvelope) dx5Var;
        if (mxmEnvelope != null && (message = mxmEnvelope.getMessage()) != null && (mxmTrackSearchBody = (MxmTrackSearchBody) message.getBody()) != null && (trackList = mxmTrackSearchBody.getTrackList()) != null) {
            arrayList = new ArrayList(pn0.S(trackList, 10));
            Iterator<T> it = trackList.iterator();
            while (it.hasNext()) {
                arrayList.add(((MxmTrackWrapper) it.next()).getTrack());
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(sf2 sf2Var, dy0 dy0Var) throws Throwable {
        jl4 jl4Var;
        String str;
        Object dx5Var;
        MxmEnvelope mxmEnvelope;
        MxmMessage message;
        MxmHeader header;
        int statusCode;
        String str2;
        Object objE;
        if (dy0Var instanceof jl4) {
            jl4Var = (jl4) dy0Var;
            int i = jl4Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                jl4Var.o = i - Integer.MIN_VALUE;
            } else {
                jl4Var = new jl4(this, dy0Var);
            }
        } else {
            jl4Var = new jl4(this, dy0Var);
        }
        Object objD = jl4Var.m;
        int i2 = jl4Var.o;
        Object obj = vz0.i;
        if (i2 == 0) {
            mt.R(objD);
            jl4Var.i = sf2Var;
            jl4Var.o = 1;
            objD = d(jl4Var);
            if (objD != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            sf2Var = jl4Var.i;
            mt.R(objD);
        } else {
            if (i2 == 2) {
                sf2Var = jl4Var.i;
                mt.R(objD);
                str = (String) objD;
                if (str != null) {
                    try {
                        dx5Var = (MxmEnvelope) this.b.b(MxmEnvelope.Companion.serializer(JsonElement.Companion.serializer()), str);
                    } catch (Throwable th) {
                        dx5Var = new dx5(th);
                    }
                    if (dx5Var instanceof dx5) {
                        dx5Var = null;
                    }
                    mxmEnvelope = (MxmEnvelope) dx5Var;
                    if (mxmEnvelope != null || (message = mxmEnvelope.getMessage()) == null || (header = message.getHeader()) == null || ((statusCode = header.getStatusCode()) != 401 && statusCode != 402)) {
                        return str;
                    }
                }
                this.d.set(null);
                jl4Var.i = sf2Var;
                jl4Var.o = 3;
                objD = d(jl4Var);
                if (objD != obj) {
                }
                return obj;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    mt.R(objD);
                    return objD;
                }
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sf2Var = jl4Var.i;
            mt.R(objD);
        }
        str2 = (String) objD;
        if (str2 != null) {
            String strH = h(((zz2) sf2Var.invoke(str2)).i);
            jl4Var.i = null;
            jl4Var.o = 4;
            objE = e(strH, jl4Var);
            if (objE != obj) {
                return obj;
            }
            return objE;
        }
        return null;
        String str3 = (String) objD;
        if (str3 != null) {
            String strH2 = h(((zz2) sf2Var.invoke(str3)).i);
            jl4Var.i = sf2Var;
            jl4Var.o = 2;
            objD = e(strH2, jl4Var);
            if (objD != obj) {
                str = (String) objD;
                if (str != null) {
                    dx5Var = (MxmEnvelope) this.b.b(MxmEnvelope.Companion.serializer(JsonElement.Companion.serializer()), str);
                    if (dx5Var instanceof dx5) {
                        dx5Var = null;
                    }
                    mxmEnvelope = (MxmEnvelope) dx5Var;
                    if (mxmEnvelope != null) {
                    }
                    return str;
                }
                this.d.set(null);
                jl4Var.i = sf2Var;
                jl4Var.o = 3;
                objD = d(jl4Var);
                if (objD != obj) {
                    str2 = (String) objD;
                    if (str2 != null) {
                        String strH3 = h(((zz2) sf2Var.invoke(str2)).i);
                        jl4Var.i = null;
                        jl4Var.o = 4;
                        objE = e(strH3, jl4Var);
                        if (objE != obj) {
                            return objE;
                        }
                    }
                }
            }
            return obj;
        }
        return null;
    }

    public final String j(String str) {
        Object dx5Var;
        try {
            dx5Var = (List) this.b.b(new ArrayListSerializer(MxmSubtitleLine.Companion.serializer()), str);
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        if (dx5Var instanceof dx5) {
            dx5Var = null;
        }
        List<MxmSubtitleLine> list = (List) dx5Var;
        if (list == null) {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
        StringBuilder sb = new StringBuilder();
        for (MxmSubtitleLine mxmSubtitleLine : list) {
            if (!wv6.f0(mxmSubtitleLine.getText())) {
                long total = (long) (mxmSubtitleLine.getTime().getTotal() * 1000.0d);
                long j = total / 1000;
                sb.append("[" + String.format(Locale.US, "%02d:%02d.%03d", Arrays.copyOf(new Object[]{Long.valueOf(j / 60), Long.valueOf(j % 60), Long.valueOf(total % 1000)}, 3)) + "]" + mxmSubtitleLine.getText());
                sb.append('\n');
            }
        }
        return wv6.I0(sb.toString()).toString();
    }
}
