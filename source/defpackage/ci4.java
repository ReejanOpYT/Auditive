package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.PowerManager;
import com.auditive.app.playback.NativeAudioEngine;
import com.auditive.app.playback.PersistedPlaybackSession;
import com.auditive.app.playback.PlayableTrack;
import com.metrolist.innertubex.models.YouTubeClient;
import com.metrolist.innertubex.sabr.SabrMediaStream;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ci4 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ zk4 m;

    public /* synthetic */ ci4(lj4 lj4Var, zk4 zk4Var) {
        this.i = (byte) 28;
        this.m = zk4Var;
    }

    /* JADX WARN: Code duplicated, block: B:261:0x054f  */
    /* JADX WARN: Code duplicated, block: B:283:0x05bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:284:0x05be  */
    /* JADX WARN: Code duplicated, block: B:287:0x05df  */
    /* JADX WARN: Code duplicated, block: B:290:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:298:0x0602  */
    /* JADX WARN: Code duplicated, block: B:300:0x0608  */
    /* JADX WARN: Code duplicated, block: B:301:0x060d  */
    /* JADX WARN: Code duplicated, block: B:306:0x0617  */
    /* JADX WARN: Code duplicated, block: B:309:0x061c  */
    /* JADX WARN: Code duplicated, block: B:314:0x0630  */
    /* JADX WARN: Code duplicated, block: B:399:0x0833  */
    /* JADX WARN: Code duplicated, block: B:401:0x083d  */
    /* JADX WARN: Code duplicated, block: B:404:0x084e  */
    /* JADX WARN: Code duplicated, block: B:433:0x08f1  */
    /* JADX WARN: Code duplicated, block: B:448:0x0941 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:449:0x0943  */
    /* JADX WARN: Code duplicated, block: B:451:0x0963  */
    /* JADX WARN: Code duplicated, block: B:452:0x0965  */
    /* JADX WARN: Code duplicated, block: B:462:0x0986  */
    /* JADX WARN: Code duplicated, block: B:464:0x098c  */
    /* JADX WARN: Code duplicated, block: B:469:0x0999  */
    /* JADX WARN: Code duplicated, block: B:472:0x099e  */
    /* JADX WARN: Code duplicated, block: B:477:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:557:0x05e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:559:0x05e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:563:0x0968 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v4 */
    @Override // defpackage.qf2
    public final Object b() {
        Integer numValueOf;
        int iJ0;
        Integer num;
        int iIntValue;
        int iE;
        Integer numValueOf2;
        PlayableTrack playableTrack;
        Object value;
        y44 y44Var;
        Uri uri;
        String str;
        y44 y44Var2;
        String str2;
        su5 su5Var;
        Integer numValueOf3;
        int iK;
        Integer numValueOf4;
        Integer num2;
        int iIntValue2;
        int iZ0;
        int iK2;
        rt6 rt6Var;
        Object value2;
        tg0 tg0Var;
        PowerManager.WakeLock wakeLockNewWakeLock;
        Object dx5Var;
        Object dx5Var2;
        Integer numC;
        Object value3;
        byte b = 3;
        ?? r10 = 0;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        boolean z = false;
        int i = 0;
        z = false;
        boolean z2 = false;
        boolean z3 = true;
        switch (this.i) {
            case 0:
                Object systemService = this.m.t.getSystemService("audio");
                if (systemService instanceof AudioManager) {
                    return (AudioManager) systemService;
                }
                return null;
            case 1:
                Context context = this.m.t;
                context.getClass();
                context.getClass();
                return new rz6();
            case 2:
                Context context2 = this.m.t;
                return new dm6(new File(context2.getCacheDir(), "media_stream_cache"), new am3(SabrMediaStream.MAX_RESPONSE_MEDIA_BYTES), new st6(context2));
            case 3:
                zk4 zk4Var = this.m;
                v71 v71Var = new v71();
                v71Var.n = YouTubeClient.USER_AGENT_WEB;
                v71Var.q = true;
                v71Var.o = (short) 20000;
                v71Var.p = (short) 20000;
                v71Var.m = y71.C;
                Map mapL = r04.L(new Pair("Accept", "audio/*,*/*;q=0.8"), new Pair("Accept-Encoding", "identity"));
                m71 m71Var = v71Var.i;
                synchronized (m71Var) {
                    m71Var.n = null;
                    ((HashMap) m71Var.m).clear();
                    ((HashMap) m71Var.m).putAll(mapL);
                }
                v63 v63Var = new v63(zk4Var.t, v71Var);
                xc0 xc0Var = new xc0();
                xc0Var.i = (dm6) zk4Var.z1.getValue();
                xc0Var.n = v63Var;
                xc0Var.o = (byte) 2;
                return xc0Var;
            case 4:
                zk4 zk4Var2 = this.m;
                oy1 oy1VarV = zk4Var2.v(new ci4(zk4Var2, (byte) 12), zk4Var2.m, true);
                zk4Var2.r0 = oy1VarV;
                lj4 lj4Var = zk4Var2.B1;
                kq3 kq3Var = oy1VarV.l;
                lj4Var.getClass();
                kq3Var.a(lj4Var);
                PersistedPlaybackSession persistedPlaybackSession = zk4Var2.C;
                zk4Var2.C = null;
                if (persistedPlaybackSession == null || persistedPlaybackSession.getQueue().isEmpty()) {
                    oy1VarV.V(((bl4) zk4Var2.F0.getValue()).m);
                    oy1VarV.W(((bl4) zk4Var2.F0.getValue()).l);
                } else {
                    int iN = zc1.n(persistedPlaybackSession.getCurrentIndex(), o90.A(persistedPlaybackSession.getQueue()));
                    List<PlayableTrack> queue = persistedPlaybackSession.getQueue();
                    ArrayList arrayList = new ArrayList(pn0.S(queue, 10));
                    Iterator it = queue.iterator();
                    while (it.hasNext()) {
                        arrayList.add(al4.e((PlayableTrack) it.next(), null));
                    }
                    long positionMs = persistedPlaybackSession.getPositionMs();
                    oy1VarV.R(arrayList, iN, positionMs >= 0 ? positionMs : 0L);
                    oy1VarV.W(persistedPlaybackSession.getShuffleEnabled());
                    int repeatMode = persistedPlaybackSession.getRepeatMode();
                    Integer numValueOf5 = (repeatMode < 0 || repeatMode >= 3) ? null : Integer.valueOf(repeatMode);
                    oy1VarV.V(numValueOf5 != null ? numValueOf5.intValue() : ((bl4) zk4Var2.F0.getValue()).m);
                    oy1VarV.U(new p85(zk4Var2.M0 ? 1.0f : zc1.l(persistedPlaybackSession.getSpeed(), 0.5f, 2.0f), oy1VarV.w().m));
                    oy1VarV.T(false);
                }
                return oy1VarV;
            case 5:
                zk4 zk4Var3 = this.m;
                Unit unit = Unit.a;
                boolean zR = zk4Var3.R();
                iu6 iu6Var = zk4Var3.F0;
                if (zR) {
                    zk4Var3.a1(zk4Var3.j0((bl4) iu6Var.getValue()));
                } else {
                    bl4 bl4Var = (bl4) iu6Var.getValue();
                    PlayableTrack playableTrack2 = bl4Var.b;
                    int i2 = bl4Var.d;
                    zk4Var3.D0(playableTrack2 != null ? al4.c(playableTrack2) : null);
                    u97 u97VarO = zk4Var3.N().o();
                    u97VarO.getClass();
                    int iL = (i2 < 0 || i2 >= zk4Var3.N().s()) ? zk4Var3.N().l() : i2;
                    oy1 oy1VarN = zk4Var3.N();
                    oy1VarN.g0();
                    if (oy1VarN.C != 1 && bl4Var.m != 1) {
                        z3 = false;
                    }
                    if (u97VarO.p() || iL < 0 || iL >= zk4Var3.N().s()) {
                        int iT = zk4Var3.N().t();
                        numValueOf = Integer.valueOf(iT);
                        if (iT == -1) {
                            numValueOf = null;
                        }
                    } else {
                        oy1 oy1VarN2 = zk4Var3.N();
                        oy1VarN2.g0();
                        int i3 = oy1VarN2.C;
                        oy1 oy1VarN3 = zk4Var3.N();
                        oy1VarN3.g0();
                        int iE2 = u97VarO.e(iL, i3, oy1VarN3.D);
                        numValueOf = Integer.valueOf(iE2);
                        if (iE2 == -1) {
                            numValueOf = null;
                        }
                    }
                    while (numValueOf != null) {
                        int i4 = r10 + 1;
                        if (r10 < zk4Var3.N().s()) {
                            if (numValueOf.intValue() != iL && numValueOf.intValue() != i2) {
                                int iS = zk4Var3.N().s();
                                int iIntValue3 = numValueOf.intValue();
                                if (iIntValue3 >= 0 && iIntValue3 < iS && zk4Var3.Y.contains(zk4Var3.N().r(numValueOf.intValue()).i)) {
                                    if (!z3) {
                                        int iIntValue4 = numValueOf.intValue();
                                        oy1 oy1VarN4 = zk4Var3.N();
                                        oy1VarN4.g0();
                                        int i5 = oy1VarN4.C;
                                        oy1 oy1VarN5 = zk4Var3.N();
                                        oy1VarN5.g0();
                                        iE = u97VarO.e(iIntValue4, i5, oy1VarN5.D);
                                        numValueOf2 = Integer.valueOf(iE);
                                        if (iE != -1) {
                                            numValueOf = numValueOf2;
                                        } else {
                                            numValueOf = null;
                                        }
                                        r10 = i4;
                                    }
                                }
                            } else if (!z3) {
                                int iIntValue5 = numValueOf.intValue();
                                oy1 oy1VarN6 = zk4Var3.N();
                                oy1VarN6.g0();
                                int i6 = oy1VarN6.C;
                                oy1 oy1VarN7 = zk4Var3.N();
                                oy1VarN7.g0();
                                iE = u97VarO.e(iIntValue5, i6, oy1VarN7.D);
                                numValueOf2 = Integer.valueOf(iE);
                                if (iE != -1) {
                                    numValueOf = numValueOf2;
                                } else {
                                    numValueOf = null;
                                }
                                r10 = i4;
                            }
                        }
                        if (numValueOf != null || numValueOf.intValue() == iL || numValueOf.intValue() == i2) {
                            iJ0 = zk4Var3.j0(bl4Var);
                            if (iJ0 != -1) {
                                numValueOf = Integer.valueOf(iJ0);
                            }
                        } else if (z3) {
                            if (numValueOf.intValue() == zk4Var3.N().l()) {
                                iJ0 = zk4Var3.j0(bl4Var);
                                if (iJ0 != -1) {
                                    numValueOf = Integer.valueOf(iJ0);
                                }
                            }
                        }
                        if (numValueOf == null && numValueOf.intValue() == -1) {
                            num = null;
                        } else {
                            num = numValueOf;
                        }
                        if (num != null) {
                            iIntValue = num.intValue();
                            if (iIntValue >= 0 || iIntValue >= zk4Var3.N().s()) {
                                zk4Var3.s0(iIntValue, bl4Var);
                            } else {
                                zk4Var3.M0(iIntValue);
                            }
                        }
                    }
                    if (numValueOf != null) {
                        iJ0 = zk4Var3.j0(bl4Var);
                        if (iJ0 != -1) {
                            numValueOf = Integer.valueOf(iJ0);
                        }
                    } else {
                        iJ0 = zk4Var3.j0(bl4Var);
                        if (iJ0 != -1) {
                            numValueOf = Integer.valueOf(iJ0);
                        }
                    }
                    if (numValueOf == null) {
                        num = numValueOf;
                    } else {
                        num = null;
                    }
                    if (num != null) {
                        iIntValue = num.intValue();
                        if (iIntValue >= 0) {
                            zk4Var3.s0(iIntValue, bl4Var);
                        } else {
                            zk4Var3.s0(iIntValue, bl4Var);
                        }
                    }
                }
                return unit;
            case 6:
                zk4 zk4Var4 = this.m;
                Unit unit2 = Unit.a;
                zk4Var4.U0 = false;
                zk4Var4.q.m(false);
                if (zk4Var4.R()) {
                    tg0 tg0Var2 = zk4Var4.x;
                    if (tg0Var2 != null) {
                        tg0Var2.j = true;
                        if (!tg0Var2.k) {
                            if (tg0Var2.i == null || (su5Var = tg0Var2.f) == null || !su5Var.h()) {
                                tg0Var2.d(bl4.a((bl4) tg0Var2.b.G0.i.getValue(), null, null, 0, null, false, false, false, 0L, 0L, 0L, false, 0, 0.0f, null, null, false, null, null, null, null, 2096895), true);
                            } else {
                                su5 su5Var2 = tg0Var2.f;
                                if (su5Var2 != null) {
                                    fd1.l();
                                    if (su5Var2.z()) {
                                        su5.B(new m38(su5Var2, (byte) 5, r10));
                                    } else {
                                        su5.y();
                                    }
                                }
                            }
                        }
                    }
                } else {
                    zk4Var4.C();
                    bl4 bl4Var2 = (bl4) zk4Var4.F0.getValue();
                    PlayableTrack playableTrack3 = bl4Var2.b;
                    if (playableTrack3 == null || bl4Var2.u == null || al4.b(playableTrack3)) {
                        PlayableTrack playableTrack4 = ((bl4) zk4Var4.F0.getValue()).b;
                        if (zk4Var4.N().s() != 0 || playableTrack4 == null) {
                            e54 e54VarK = zk4Var4.N().k();
                            si4 si4Var = (e54VarK == null || (y44Var2 = e54VarK.m) == null || (str2 = y44Var2.q) == null) ? null : (si4) zk4Var4.v1.get(str2);
                            if ((e54VarK != null && (str = e54VarK.i) != null && dw6.K(str, "local:", false)) || ((playableTrack = ((bl4) zk4Var4.F0.getValue()).b) != null && al4.b(playableTrack))) {
                                z2 = true;
                            }
                            if (ua3.m((e54VarK == null || (y44Var = e54VarK.m) == null || (uri = y44Var.i) == null) ? null : uri.getScheme(), "auditive") || ((si4Var != null && zk4.U(zk4Var4, si4Var)) || !((z2 || si4Var != null) && zk4Var4.N().y() == null && ((bl4) zk4Var4.F0.getValue()).u == null))) {
                                int iS2 = zk4Var4.N().s();
                                int iL2 = zk4Var4.N().l();
                                if (iL2 < 0 || iL2 >= iS2) {
                                    if (zk4Var4.N().x() == 1) {
                                        zk4Var4.N().G();
                                    }
                                    if (zk4Var4.N().x() == 4) {
                                        zk4Var4.Z0(0L);
                                        zk4Var4.N().G();
                                    }
                                    zk4Var4.N().T(true);
                                } else {
                                    iu6 iu6Var2 = zk4Var4.F0;
                                    do {
                                        value = iu6Var2.getValue();
                                    } while (!iu6Var2.c(value, bl4.a((bl4) value, null, null, 0, null, false, false, false, 0L, 0L, 0L, false, 0, 0.0f, null, null, false, null, null, null, null, 1048575)));
                                    zk4Var4.M0(zk4Var4.N().l());
                                }
                            } else {
                                if (zk4Var4.N().x() == 1) {
                                    zk4Var4.N().G();
                                }
                                if (zk4Var4.N().x() == 4) {
                                    zk4Var4.Z0(0L);
                                    zk4Var4.N().G();
                                }
                                zk4Var4.N().T(true);
                            }
                        } else {
                            List listD = ((bl4) zk4Var4.F0.getValue()).c;
                            if (listD.isEmpty()) {
                                listD = o90.D(playableTrack4);
                            }
                            List list = listD;
                            zk4Var4.f1(list, zc1.n(((bl4) zk4Var4.F0.getValue()).d, o90.A(list)), ((bl4) zk4Var4.F0.getValue()).i, ((bl4) zk4Var4.F0.getValue()).e, ((bl4) zk4Var4.F0.getValue()).f, ((bl4) zk4Var4.F0.getValue()).l);
                        }
                    } else {
                        zk4Var4.J0 = 0;
                        List listD2 = bl4Var2.c;
                        if (listD2.isEmpty()) {
                            listD2 = o90.D(playableTrack3);
                        }
                        List list2 = listD2;
                        zk4Var4.f1(list2, zc1.n(bl4Var2.d, o90.A(list2)), bl4Var2.i, bl4Var2.e, bl4Var2.f, bl4Var2.l);
                    }
                }
                return unit2;
            case 7:
                zk4 zk4Var5 = this.m;
                Unit unit3 = Unit.a;
                boolean zR2 = zk4Var5.R();
                iu6 iu6Var3 = zk4Var5.F0;
                if (!zR2) {
                    zk4Var5.i();
                    bl4 bl4Var3 = (bl4) iu6Var3.getValue();
                    int i7 = bl4Var3.d;
                    boolean z4 = bl4Var3.l;
                    if (((i7 != zk4Var5.N().l() || ((rt6Var = zk4Var5.F) != null && rt6Var.c())) ? 0L : zk4Var5.N().m()) > SabrMediaStream.RETRY_MAX_DELAY_MS) {
                        zk4Var5.Z0(0L);
                    } else {
                        if (z4) {
                            hr hrVar = zk4Var5.a0;
                            PlayableTrack playableTrack5 = bl4Var3.b;
                            String strC = playableTrack5 != null ? al4.c(playableTrack5) : null;
                            while (true) {
                                if (hrVar.isEmpty()) {
                                    numValueOf3 = null;
                                } else {
                                    String str3 = (String) hrVar.removeLast();
                                    if (!ua3.m(str3, strC)) {
                                        Iterator it2 = bl4Var3.c.iterator();
                                        int i8 = 0;
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                i8 = -1;
                                            } else if (!ua3.m(al4.c((PlayableTrack) it2.next()), str3)) {
                                                i8++;
                                            }
                                        }
                                        if (i8 >= 0) {
                                            numValueOf3 = Integer.valueOf(i8);
                                        }
                                    }
                                }
                            }
                        } else {
                            numValueOf3 = null;
                        }
                        if (numValueOf3 == null && z4) {
                            zk4Var5.Z0(0L);
                        } else {
                            u97 u97VarO2 = zk4Var5.N().o();
                            u97VarO2.getClass();
                            int iL3 = (i7 < 0 || i7 >= zk4Var5.N().s()) ? zk4Var5.N().l() : i7;
                            oy1 oy1VarN8 = zk4Var5.N();
                            oy1VarN8.g0();
                            boolean z5 = oy1VarN8.C == 1 || bl4Var3.m == 1;
                            if (u97VarO2.p() || iL3 < 0 || iL3 >= zk4Var5.N().s()) {
                                oy1 oy1VarN9 = zk4Var5.N();
                                u97 u97VarO3 = oy1VarN9.o();
                                if (u97VarO3.p()) {
                                    iK = -1;
                                } else {
                                    int iL4 = oy1VarN9.l();
                                    oy1VarN9.g0();
                                    int i9 = oy1VarN9.C;
                                    if (i9 == 1) {
                                        i9 = 0;
                                    }
                                    oy1VarN9.g0();
                                    iK = u97VarO3.k(iL4, i9, oy1VarN9.D);
                                }
                                numValueOf4 = Integer.valueOf(iK);
                                if (iK == -1) {
                                    numValueOf4 = null;
                                }
                            } else {
                                oy1 oy1VarN10 = zk4Var5.N();
                                oy1VarN10.g0();
                                int i10 = oy1VarN10.C;
                                oy1 oy1VarN11 = zk4Var5.N();
                                oy1VarN11.g0();
                                int iK3 = u97VarO2.k(iL3, i10, oy1VarN11.D);
                                numValueOf4 = Integer.valueOf(iK3);
                                if (iK3 == -1) {
                                    numValueOf4 = null;
                                }
                            }
                            while (numValueOf4 != null) {
                                int i11 = i + 1;
                                if (i < zk4Var5.N().s()) {
                                    if (numValueOf4.intValue() != iL3 && numValueOf4.intValue() != i7) {
                                        int iS3 = zk4Var5.N().s();
                                        int iIntValue6 = numValueOf4.intValue();
                                        if (iIntValue6 >= 0 && iIntValue6 < iS3 && zk4Var5.Y.contains(zk4Var5.N().r(numValueOf4.intValue()).i)) {
                                            if (!z5) {
                                                int iIntValue7 = numValueOf4.intValue();
                                                oy1 oy1VarN12 = zk4Var5.N();
                                                oy1VarN12.g0();
                                                int i12 = oy1VarN12.C;
                                                oy1 oy1VarN13 = zk4Var5.N();
                                                oy1VarN13.g0();
                                                iK2 = u97VarO2.k(iIntValue7, i12, oy1VarN13.D);
                                                numValueOf4 = Integer.valueOf(iK2);
                                                if (iK2 != -1) {
                                                    numValueOf4 = null;
                                                }
                                                i = i11;
                                            }
                                        }
                                    } else if (!z5) {
                                        int iIntValue8 = numValueOf4.intValue();
                                        oy1 oy1VarN14 = zk4Var5.N();
                                        oy1VarN14.g0();
                                        int i13 = oy1VarN14.C;
                                        oy1 oy1VarN15 = zk4Var5.N();
                                        oy1VarN15.g0();
                                        iK2 = u97VarO2.k(iIntValue8, i13, oy1VarN15.D);
                                        numValueOf4 = Integer.valueOf(iK2);
                                        if (iK2 != -1) {
                                            numValueOf4 = null;
                                        }
                                        i = i11;
                                    }
                                }
                                if (numValueOf3 == null) {
                                    if (numValueOf4 != null || numValueOf4.intValue() == iL3 || numValueOf4.intValue() == i7) {
                                        iZ0 = zk4Var5.z0(bl4Var3);
                                        if (iZ0 != -1) {
                                            numValueOf3 = Integer.valueOf(iZ0);
                                        } else {
                                            numValueOf3 = numValueOf4;
                                        }
                                    } else {
                                        if (z5) {
                                            if (numValueOf4.intValue() == zk4Var5.N().l()) {
                                                iZ0 = zk4Var5.z0(bl4Var3);
                                                if (iZ0 != -1) {
                                                    numValueOf3 = Integer.valueOf(iZ0);
                                                }
                                            }
                                        }
                                        numValueOf3 = numValueOf4;
                                    }
                                }
                                if (numValueOf3 == null && numValueOf3.intValue() == -1) {
                                    num2 = null;
                                } else {
                                    num2 = numValueOf3;
                                }
                                if (num2 != null) {
                                    iIntValue2 = num2.intValue();
                                    if (iIntValue2 >= 0 || iIntValue2 >= zk4Var5.N().s()) {
                                        zk4Var5.s0(iIntValue2, bl4Var3);
                                    } else {
                                        zk4Var5.M0(iIntValue2);
                                    }
                                }
                            }
                            if (numValueOf3 == null) {
                                if (numValueOf4 != null) {
                                    iZ0 = zk4Var5.z0(bl4Var3);
                                    if (iZ0 != -1) {
                                        numValueOf3 = Integer.valueOf(iZ0);
                                    } else {
                                        numValueOf3 = numValueOf4;
                                    }
                                } else {
                                    iZ0 = zk4Var5.z0(bl4Var3);
                                    if (iZ0 != -1) {
                                        numValueOf3 = Integer.valueOf(iZ0);
                                    } else {
                                        numValueOf3 = numValueOf4;
                                    }
                                }
                            }
                            if (numValueOf3 == null) {
                                num2 = numValueOf3;
                            } else {
                                num2 = null;
                            }
                            if (num2 != null) {
                                iIntValue2 = num2.intValue();
                                if (iIntValue2 >= 0) {
                                    zk4Var5.s0(iIntValue2, bl4Var3);
                                } else {
                                    zk4Var5.s0(iIntValue2, bl4Var3);
                                }
                            }
                        }
                    }
                } else if (((bl4) iu6Var3.getValue()).i > SabrMediaStream.RETRY_MAX_DELAY_MS) {
                    zk4Var5.Z0(0L);
                } else {
                    zk4Var5.a1(zk4Var5.z0((bl4) iu6Var3.getValue()));
                }
                return unit3;
            case 8:
                zk4 zk4Var6 = this.m;
                Unit unit4 = Unit.a;
                if (!zk4Var6.R()) {
                    rt6 rt6Var2 = zk4Var6.F;
                    if (rt6Var2 != null && rt6Var2.c() && ((bl4) zk4Var6.F0.getValue()).h) {
                        zk4Var6.m0();
                    } else {
                        rt6 rt6Var3 = zk4Var6.G;
                        if (rt6Var3 != null && rt6Var3.c() && ((bl4) zk4Var6.F0.getValue()).h) {
                            zk4Var6.H = true;
                            zk4Var6.V0();
                        } else {
                            boolean z6 = zk4Var6.q.d && !zk4Var6.q.A;
                            if (zk4Var6.C1.isInitialized() && zk4Var6.N().x() != 1 && zk4Var6.N().x() != 4 && zk4Var6.N().y() == null && ((bl4) zk4Var6.F0.getValue()).u == null && (zk4Var6.N().A() || zk4Var6.N().v())) {
                                z = true;
                            }
                            if ((((bl4) zk4Var6.F0.getValue()).g && ((bl4) zk4Var6.F0.getValue()).u == null) || z || z6) {
                                zk4Var6.m0();
                            } else {
                                zk4Var6.V0();
                            }
                        }
                    }
                } else if (((bl4) zk4Var6.F0.getValue()).g || ((bl4) zk4Var6.F0.getValue()).h) {
                    zk4Var6.m0();
                } else {
                    zk4Var6.V0();
                }
                return unit4;
            case 9:
                zk4 zk4Var7 = this.m;
                Unit unit5 = Unit.a;
                bl4 bl4Var4 = (bl4) zk4Var7.F0.getValue();
                PlayableTrack playableTrack6 = bl4Var4.b;
                if (playableTrack6 != null) {
                    List listD3 = bl4Var4.c;
                    if (listD3.isEmpty()) {
                        listD3 = o90.D(playableTrack6);
                    }
                    zk4Var7.Y.clear();
                    zk4Var7.J0 = 0;
                    zk4Var7.R.clear();
                    zk4Var7.f1(listD3, zc1.n(bl4Var4.d, o90.A(listD3)), bl4Var4.i, bl4Var4.e, bl4Var4.f, bl4Var4.l);
                }
                return unit5;
            case 10:
                zk4 zk4Var8 = this.m;
                zk4Var8.m1();
                if (un5.f(((bl4) zk4Var8.F0.getValue()).p)) {
                    zk4Var8.e(48000, null);
                }
                return Unit.a;
            case 11:
                zk4 zk4Var9 = this.m;
                zk4Var9.e(zk4Var9.w(), null);
                return Unit.a;
            case 12:
                return (NativeAudioEngine) this.m.l.get();
            case 13:
                zk4 zk4Var10 = this.m;
                zk4Var10.e(zk4Var10.w(), null);
                return Unit.a;
            case 14:
                zk4 zk4Var11 = this.m;
                zk4Var11.e(zk4Var11.w(), null);
                return Unit.a;
            case 15:
                zk4 zk4Var12 = this.m;
                int[] iArr = zk4.I1;
                zk4Var12.l0(new ei4(iArr[(zk4Var12.o0 + 1) % iArr.length], zk4Var12, b));
                return Unit.a;
            case 16:
                zk4 zk4Var13 = this.m;
                zk4Var13.q.m(true);
                if (zk4Var13.R() && (tg0Var = zk4Var13.x) != null) {
                    tg0Var.j = false;
                    su5 su5Var3 = tg0Var.f;
                    if (su5Var3 != null) {
                        su5Var3.p();
                    }
                }
                if (zk4Var13.C1.isInitialized()) {
                    zk4Var13.N().T(false);
                }
                iu6 iu6Var4 = zk4Var13.F0;
                do {
                    value2 = iu6Var4.getValue();
                } while (!iu6Var4.c(value2, bl4.a((bl4) value2, null, null, 0, null, false, false, false, 0L, 0L, 0L, false, 0, 0.0f, null, null, false, null, null, null, null, 2096959)));
                zk4Var13.p0();
                return Unit.a;
            case 17:
                Object systemService2 = this.m.t.getSystemService("power");
                PowerManager powerManager = systemService2 instanceof PowerManager ? (PowerManager) systemService2 : null;
                if (powerManager == null || (wakeLockNewWakeLock = powerManager.newWakeLock(1, "Auditive:StreamResolutionWakeLock")) == null) {
                    return null;
                }
                wakeLockNewWakeLock.setReferenceCounted(false);
                return wakeLockNewWakeLock;
            case 18:
                zk4 zk4Var14 = this.m;
                qi4 qi4Var = zk4.Companion;
                zk4Var14.e(zk4Var14.w(), null);
                zk4Var14.m1();
                return Unit.a;
            case 19:
                zk4 zk4Var15 = this.m;
                Float fValueOf = Float.valueOf(1.0f);
                if (!zk4Var15.p0 || zk4Var15.M0) {
                    zk4Var15.i();
                }
                if (zk4Var15.M0) {
                    try {
                        dx5Var = Float.valueOf(zk4Var15.N().w().i);
                    } catch (Throwable th) {
                        dx5Var = new dx5(th);
                    }
                    boolean z7 = dx5Var instanceof dx5;
                    Object obj = dx5Var;
                    if (z7) {
                        obj = fValueOf;
                    }
                    if (((Number) obj).floatValue() != 1.0f) {
                        try {
                            oy1 oy1VarN16 = zk4Var15.N();
                            oy1VarN16.U(new p85(1.0f, oy1VarN16.w().m));
                            break;
                        } catch (Throwable unused) {
                        }
                    }
                    try {
                        oy1 oy1VarN17 = zk4Var15.N();
                        oy1VarN17.g0();
                        dx5Var2 = Float.valueOf(oy1VarN17.U);
                    } catch (Throwable th2) {
                        dx5Var2 = new dx5(th2);
                    }
                    Object obj2 = fValueOf;
                    if (!(dx5Var2 instanceof dx5)) {
                        obj2 = dx5Var2;
                    }
                    if (((Number) obj2).floatValue() != 1.0f) {
                        try {
                            zk4Var15.N().Z(1.0f);
                            break;
                        } catch (Throwable unused2) {
                        }
                    }
                    break;
                }
                return Unit.a;
            case 20:
                zk4 zk4Var16 = this.m;
                qi4 qi4Var2 = zk4.Companion;
                zk4Var16.e(zk4Var16.w(), null);
                zk4Var16.m1();
                return Unit.a;
            case 21:
                zk4 zk4Var17 = this.m;
                qi4 qi4Var3 = zk4.Companion;
                zk4Var17.e(zk4Var17.w(), null);
                zk4Var17.m1();
                return Unit.a;
            case 22:
                zk4 zk4Var18 = this.m;
                qi4 qi4Var4 = zk4.Companion;
                zk4Var18.e(zk4Var18.w(), null);
                zk4Var18.m1();
                return Unit.a;
            case 23:
                zk4 zk4Var19 = this.m;
                qi4 qi4Var5 = zk4.Companion;
                zk4Var19.m1();
                return Unit.a;
            case 24:
                zk4 zk4Var20 = this.m;
                qi4 qi4Var6 = zk4.Companion;
                zk4Var20.e(zk4Var20.w(), null);
                zk4Var20.m1();
                return Unit.a;
            case 25:
                zk4 zk4Var21 = this.m;
                qi4 qi4Var7 = zk4.Companion;
                zk4Var21.e(48000, null);
                return Unit.a;
            case 26:
                zk4 zk4Var22 = this.m;
                bl4 bl4Var5 = (bl4) zk4Var22.F0.getValue();
                Double d = bl4Var5.s;
                double dDoubleValue = d != null ? d.doubleValue() : zk4Var22.N0 > 0 ? ((double) zk4Var22.N0) / 1000.0d : 0.0d;
                Integer num3 = bl4Var5.r;
                Integer num4 = (num3 == null || num3.intValue() <= 0) ? null : num3;
                String strG = un5.g(bl4Var5.p);
                if (strG == null || (numC = dw6.M(10, wv6.C0(strG, '/'))) == null) {
                    if (num4 != null) {
                        return num4;
                    }
                    numC = un5.c(bl4.a(bl4Var5, null, null, 0, null, false, false, false, 0L, 0L, 0L, false, 0, 0.0f, null, null, false, num4, null, null, null, 1966079), true);
                    if (numC == null) {
                        if (dDoubleValue > 192.0d) {
                            return 32;
                        }
                        return dDoubleValue > 48.0d ? 24 : null;
                    }
                }
                return numC;
            case 27:
                zk4 zk4Var23 = this.m;
                qi4 qi4Var8 = zk4.Companion;
                qf2 qf2Var = zk4Var23.J;
                if (qf2Var != null) {
                    zk4Var23.J = null;
                    qf2Var.b();
                }
                return Unit.a;
            case 28:
                zk4 zk4Var24 = this.m;
                iu6 iu6Var5 = zk4Var24.F0;
                try {
                    qi4 qi4Var9 = zk4.Companion;
                    zk4Var24.N().O(zk4Var24.N().l(), 0L);
                    zk4Var24.N().G();
                    zk4Var24.N().T(true);
                    break;
                } catch (Throwable unused3) {
                }
                PlayableTrack playableTrack7 = ((bl4) iu6Var5.getValue()).b;
                zk4Var24.L0(0L, playableTrack7 != null ? al4.c(playableTrack7) : null);
                do {
                    value3 = iu6Var5.getValue();
                } while (!iu6Var5.c(value3, bl4.a((bl4) value3, null, null, 0, null, false, true, false, 0L, 0L, 0L, false, 0, 0.0f, null, null, false, null, null, null, null, 2096831)));
                return Unit.a;
            default:
                zk4 zk4Var25 = this.m;
                qi4 qi4Var10 = zk4.Companion;
                zk4Var25.O();
                return Unit.a;
        }
    }

    public /* synthetic */ ci4(zk4 zk4Var, byte b) {
        this.i = b;
        this.m = zk4Var;
    }

    public /* synthetic */ ci4(zk4 zk4Var, Object obj, byte b) {
        this.i = b;
        this.m = zk4Var;
    }
}
