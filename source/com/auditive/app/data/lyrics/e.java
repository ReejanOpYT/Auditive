package com.auditive.app.data.lyrics;

import defpackage.d50;
import defpackage.dw6;
import defpackage.dy0;
import defpackage.e50;
import defpackage.ed0;
import defpackage.eq;
import defpackage.f50;
import defpackage.g50;
import defpackage.hw4;
import defpackage.mt;
import defpackage.on0;
import defpackage.pn0;
import defpackage.pt1;
import defpackage.rd3;
import defpackage.sa2;
import defpackage.uv3;
import defpackage.vn;
import defpackage.vz0;
import defpackage.wv3;
import defpackage.xn0;
import defpackage.y81;
import defpackage.y91;
import defpackage.yp5;
import defpackage.yz2;
import defpackage.zz2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final d50 Companion = new d50();
    public final hw4 a;
    public final rd3 b;

    public e(hw4 hw4Var) {
        hw4Var.getClass();
        this.a = hw4Var;
        this.b = y81.m(new eq((byte) 25));
    }

    public static long a(BiniHit biniHit, Integer num) {
        if (num == null || num.intValue() <= 0) {
            return 0L;
        }
        Integer duration = biniHit.getDuration();
        if ((duration != null ? duration.intValue() : 0) <= 0) {
            return 0L;
        }
        Integer duration2 = biniHit.getDuration();
        return Math.abs((duration2 != null ? duration2.intValue() : 0) - num.intValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(List list, dy0 dy0Var) {
        e50 e50Var;
        if (dy0Var instanceof e50) {
            e50Var = (e50) dy0Var;
            int i = e50Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                e50Var.n = i - Integer.MIN_VALUE;
            } else {
                e50Var = new e50(this, dy0Var);
            }
        } else {
            e50Var = new e50(this, dy0Var);
        }
        Object objS = e50Var.i;
        int i2 = e50Var.n;
        pt1 pt1Var = pt1.i;
        zz2 zz2VarC = null;
        try {
            try {
                if (i2 == 0) {
                    mt.R(objS);
                    try {
                        yz2 yz2Var = new yz2();
                        yz2Var.e(null, "https://lyrics-api.binimum.org/");
                        zz2VarC = yz2Var.c();
                    } catch (IllegalArgumentException unused) {
                    }
                    if (zz2VarC != null) {
                        yz2 yz2VarF = zz2VarC.f();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            yz2VarF.b((String) pair.i, (String) pair.m);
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
                        e50Var.n = 1;
                        objS = y91.s(yp5Var, e50Var);
                        vz0 vz0Var = vz0.i;
                        if (objS == vz0Var) {
                            return vz0Var;
                        }
                    }
                }
                if (i2 != 1) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(objS);
                String str = (String) objS;
                return str == null ? pt1Var : ((BiniSearchResponse) this.b.b(BiniSearchResponse.Companion.serializer(), str)).getResults();
            } catch (CancellationException e) {
                throw e;
            }
        } catch (IOException | Exception unused2) {
            return pt1Var;
        }
    }

    public final BiniHit c(List list, String str, String str2, Integer num) {
        byte b;
        if (list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String str3 = VideoStream.RESOLUTION_UNKNOWN;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            uv3 uv3Var = wv3.Companion;
            String trackName = ((BiniHit) next).getTrackName();
            if (trackName != null) {
                str3 = trackName;
            }
            uv3Var.getClass();
            if (uv3.e(str, str3)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(pn0.S(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (true) {
            b = 0;
            if (!it2.hasNext()) {
                break;
            }
            BiniHit biniHit = (BiniHit) it2.next();
            Companion.getClass();
            biniHit.getClass();
            str.getClass();
            str2.getClass();
            uv3 uv3Var2 = wv3.Companion;
            String trackName2 = biniHit.getTrackName();
            if (trackName2 == null) {
                trackName2 = VideoStream.RESOLUTION_UNKNOWN;
            }
            uv3Var2.getClass();
            String strC = uv3.c(trackName2);
            String strC2 = uv3.c(str);
            int i = dw6.C(strC, strC2, true) ? 3 : uv3.g(strC, strC2) ? 1 : 0;
            String artistName = biniHit.getArtistName();
            if (artistName == null) {
                artistName = VideoStream.RESOLUTION_UNKNOWN;
            }
            if (uv3.a(uv3.b(artistName), uv3.b(str2))) {
                i += 2;
            }
            if (num != null && num.intValue() > 0) {
                Integer duration = biniHit.getDuration();
                if ((duration != null ? duration.intValue() : 0) > 0) {
                    Integer duration2 = biniHit.getDuration();
                    int iAbs = Math.abs((duration2 != null ? duration2.intValue() : 0) - num.intValue());
                    if (iAbs >= 0 && iAbs < 4) {
                        b = 3;
                    } else if (4 <= iAbs && iAbs < 11) {
                        b = 1;
                    }
                    i += b;
                }
            }
            arrayList2.add(new Pair(biniHit, Integer.valueOf(i)));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (((Number) ((Pair) obj).m).intValue() >= 5) {
                arrayList3.add(obj);
            }
        }
        Pair pair = (Pair) on0.m0(on0.L0(arrayList3, new f50(new g50(new sa2((byte) 17), b), this, num)));
        if (pair != null) {
            return (BiniHit) pair.i;
        }
        return null;
    }
}
