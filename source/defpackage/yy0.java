package defpackage;

import com.auditive.app.data.local.db.DownloadedTrackEntity;
import com.auditive.app.data.model.RecentTrack;
import com.metrolist.innertubex.cipher.EjsChallengeSolver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yy0 implements sf2 {
    public final /* synthetic */ byte i;

    public /* synthetic */ yy0(rw2 rw2Var) {
        this.i = (byte) 5;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) throws Exception {
        boolean z;
        Long lValueOf;
        byte b = this.i;
        Unit unit = Unit.a;
        switch (b) {
            case 0:
                return unit;
            case 1:
                jz0 jz0Var = (jz0) obj;
                if (jz0Var instanceof nz0) {
                    return (nz0) jz0Var;
                }
                return null;
            case 2:
                String str = (String) obj;
                str.getClass();
                if (wv6.f0(str) || wv6.w0(str, '#')) {
                    z = false;
                } else {
                    z = false;
                    if (!dw6.K(str, "//", false) && !dw6.K(str, "sep=", true)) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 3:
                ((a01) obj).getClass();
                return nb1.l();
            case 4:
                List list = (List) obj;
                Object obj2 = list.get(0);
                obj2.getClass();
                int iIntValue = ((Integer) obj2).intValue();
                Object obj3 = list.get(1);
                obj3.getClass();
                return new d91(iIntValue, ((Float) obj3).floatValue(), new un0(list, (byte) 1));
            case 5:
                ew2 ew2Var = (ew2) obj;
                ew2Var.getClass();
                ew2Var.c = false;
                ew2Var.a.add(new o41(2, null));
                return unit;
            case 6:
                q96.m((s96) obj);
                return unit;
            case 7:
                xf3 xf3Var = (xf3) obj;
                xf3Var.getClass();
                xf3Var.a = (short) 2200;
                Float fValueOf = Float.valueOf(-400.0f);
                wf3 wf3VarA = xf3Var.a(0, fValueOf);
                lo0 lo0Var = nr1.c;
                wf3VarA.b = lo0Var;
                xf3Var.a(500, fValueOf).b = lo0Var;
                Float fValueOf2 = Float.valueOf(1200.0f);
                xf3Var.a(2000, fValueOf2).b = lo0Var;
                xf3Var.a(2200, fValueOf2);
                return unit;
            case 8:
                return Boolean.valueOf(j90.h(obj));
            case 9:
                cm0 cm0Var = (cm0) obj;
                cm0Var.getClass();
                cm0Var.a.r.f(dy2.f, new p7(3, null));
                return unit;
            case 10:
                uz5 uz5Var = (uz5) obj;
                uz5Var.getClass();
                b06 b06VarB0 = uz5Var.b0("DELETE FROM downloaded_tracks");
                try {
                    b06VarB0.Y();
                    return unit;
                } finally {
                    b06VarB0.close();
                }
            case 11:
                uz5 uz5Var2 = (uz5) obj;
                uz5Var2.getClass();
                b06 b06VarB1 = uz5Var2.b0("SELECT * FROM downloaded_tracks ORDER BY downloadedAtMillis DESC");
                try {
                    int iC = zc1.C(b06VarB1, "id");
                    int iC2 = zc1.C(b06VarB1, "trackKey");
                    int iC3 = zc1.C(b06VarB1, "title");
                    int iC4 = zc1.C(b06VarB1, "artist");
                    int iC5 = zc1.C(b06VarB1, "album");
                    int iC6 = zc1.C(b06VarB1, "artworkUrl");
                    int iC7 = zc1.C(b06VarB1, "filePath");
                    int iC8 = zc1.C(b06VarB1, "mediaStoreUri");
                    int iC9 = zc1.C(b06VarB1, "fileSizeBytes");
                    int iC10 = zc1.C(b06VarB1, "formatBadge");
                    int iC11 = zc1.C(b06VarB1, "durationMs");
                    int iC12 = zc1.C(b06VarB1, "bitrateKbps");
                    int iC13 = zc1.C(b06VarB1, "isLossless");
                    int iC14 = zc1.C(b06VarB1, "hasLyrics");
                    int iC15 = zc1.C(b06VarB1, "syncedLyrics");
                    int iC16 = zc1.C(b06VarB1, "plainLyrics");
                    int iC17 = zc1.C(b06VarB1, "lrcFilePath");
                    int iC18 = zc1.C(b06VarB1, "downloadedAtMillis");
                    ArrayList arrayList = new ArrayList();
                    while (b06VarB1.Y()) {
                        long j = b06VarB1.getLong(iC);
                        String strO = b06VarB1.O(iC2);
                        String strO2 = b06VarB1.O(iC3);
                        String strO3 = b06VarB1.O(iC4);
                        String strO4 = b06VarB1.O(iC5);
                        String strO5 = b06VarB1.isNull(iC6) ? null : b06VarB1.O(iC6);
                        String strO6 = b06VarB1.O(iC7);
                        String strO7 = b06VarB1.isNull(iC8) ? null : b06VarB1.O(iC8);
                        long j2 = b06VarB1.getLong(iC9);
                        String strO8 = b06VarB1.O(iC10);
                        long j3 = b06VarB1.getLong(iC11);
                        Integer numValueOf = b06VarB1.isNull(iC12) ? null : Integer.valueOf((int) b06VarB1.getLong(iC12));
                        boolean z2 = ((int) b06VarB1.getLong(iC13)) != 0;
                        boolean z3 = ((int) b06VarB1.getLong(iC14)) != 0;
                        int i = iC15;
                        String strO9 = b06VarB1.isNull(i) ? null : b06VarB1.O(i);
                        int i2 = iC16;
                        String strO10 = b06VarB1.isNull(i2) ? null : b06VarB1.O(i2);
                        int i3 = iC;
                        int i4 = iC17;
                        String strO11 = b06VarB1.isNull(i4) ? null : b06VarB1.O(i4);
                        iC17 = i4;
                        int i5 = iC18;
                        iC18 = i5;
                        arrayList.add(new DownloadedTrackEntity(j, strO, strO2, strO3, strO4, strO5, strO6, strO7, j2, strO8, j3, numValueOf, z2, z3, strO9, strO10, strO11, b06VarB1.getLong(i5)));
                        iC = i3;
                        iC15 = i;
                        iC16 = i2;
                        iC10 = iC10;
                        iC11 = iC11;
                        break;
                    }
                    return arrayList;
                } finally {
                    b06VarB1.close();
                }
            case 12:
                uz5 uz5Var3 = (uz5) obj;
                uz5Var3.getClass();
                b06 b06VarB2 = uz5Var3.b0("SELECT * FROM downloaded_tracks ORDER BY downloadedAtMillis DESC");
                try {
                    int iC19 = zc1.C(b06VarB2, "id");
                    int iC20 = zc1.C(b06VarB2, "trackKey");
                    int iC21 = zc1.C(b06VarB2, "title");
                    int iC22 = zc1.C(b06VarB2, "artist");
                    int iC23 = zc1.C(b06VarB2, "album");
                    int iC24 = zc1.C(b06VarB2, "artworkUrl");
                    int iC25 = zc1.C(b06VarB2, "filePath");
                    int iC26 = zc1.C(b06VarB2, "mediaStoreUri");
                    int iC27 = zc1.C(b06VarB2, "fileSizeBytes");
                    int iC28 = zc1.C(b06VarB2, "formatBadge");
                    int iC29 = zc1.C(b06VarB2, "durationMs");
                    int iC30 = zc1.C(b06VarB2, "bitrateKbps");
                    int iC31 = zc1.C(b06VarB2, "isLossless");
                    int iC32 = zc1.C(b06VarB2, "hasLyrics");
                    int iC33 = zc1.C(b06VarB2, "syncedLyrics");
                    int iC34 = zc1.C(b06VarB2, "plainLyrics");
                    int iC35 = zc1.C(b06VarB2, "lrcFilePath");
                    int iC36 = zc1.C(b06VarB2, "downloadedAtMillis");
                    ArrayList arrayList2 = new ArrayList();
                    while (b06VarB2.Y()) {
                        long j4 = b06VarB2.getLong(iC19);
                        String strO12 = b06VarB2.O(iC20);
                        String strO13 = b06VarB2.O(iC21);
                        String strO14 = b06VarB2.O(iC22);
                        String strO15 = b06VarB2.O(iC23);
                        String strO16 = b06VarB2.isNull(iC24) ? null : b06VarB2.O(iC24);
                        String strO17 = b06VarB2.O(iC25);
                        String strO18 = b06VarB2.isNull(iC26) ? null : b06VarB2.O(iC26);
                        long j5 = b06VarB2.getLong(iC27);
                        String strO19 = b06VarB2.O(iC28);
                        long j6 = b06VarB2.getLong(iC29);
                        Integer numValueOf2 = b06VarB2.isNull(iC30) ? null : Integer.valueOf((int) b06VarB2.getLong(iC30));
                        boolean z4 = ((int) b06VarB2.getLong(iC31)) != 0;
                        boolean z5 = ((int) b06VarB2.getLong(iC32)) != 0;
                        int i6 = iC33;
                        String strO20 = b06VarB2.isNull(i6) ? null : b06VarB2.O(i6);
                        int i7 = iC34;
                        String strO21 = b06VarB2.isNull(i7) ? null : b06VarB2.O(i7);
                        int i8 = iC19;
                        int i9 = iC35;
                        String strO22 = b06VarB2.isNull(i9) ? null : b06VarB2.O(i9);
                        iC35 = i9;
                        int i10 = iC36;
                        iC36 = i10;
                        arrayList2.add(new DownloadedTrackEntity(j4, strO12, strO13, strO14, strO15, strO16, strO17, strO18, j5, strO19, j6, numValueOf2, z4, z5, strO20, strO21, strO22, b06VarB2.getLong(i10)));
                        iC19 = i8;
                        iC33 = i6;
                        iC34 = i7;
                        iC28 = iC28;
                        iC29 = iC29;
                        break;
                    }
                    return arrayList2;
                } finally {
                    b06VarB2.close();
                }
            case 13:
                uz5 uz5Var4 = (uz5) obj;
                uz5Var4.getClass();
                b06 b06VarB3 = uz5Var4.b0("SELECT SUM(fileSizeBytes) FROM downloaded_tracks");
                try {
                    if (b06VarB3.Y() && !b06VarB3.isNull(0)) {
                        lValueOf = Long.valueOf(b06VarB3.getLong(0));
                        break;
                    } else {
                        lValueOf = null;
                    }
                    return lValueOf;
                } finally {
                    b06VarB3.close();
                }
            case 14:
                uz5 uz5Var5 = (uz5) obj;
                uz5Var5.getClass();
                b06 b06VarB4 = uz5Var5.b0("SELECT COUNT(*) FROM downloaded_tracks");
                try {
                    int i11 = b06VarB4.Y() ? (int) b06VarB4.getLong(0) : 0;
                    b06VarB4.close();
                    return Integer.valueOf(i11);
                } catch (Throwable th) {
                    b06VarB4.close();
                    throw th;
                }
            case 15:
                ri1 ri1Var = (ri1) obj;
                ri1Var.getClass();
                return ri1Var.a;
            case 16:
                ii1 ii1Var = (ii1) obj;
                ii1Var.getClass();
                return ii1Var.a;
            case 17:
                return unit;
            case 18:
                return Boolean.TRUE;
            case 19:
                return EjsChallengeSolver.payloadJson$lambda$0((zc3) obj);
            case 20:
                return unit;
            case 21:
                float fFloatValue = ((Float) obj).floatValue();
                return String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(Math.abs(fFloatValue) <= Float.MAX_VALUE ? zc1.l(fFloatValue, -8.0f, 8.0f) : 0.0f)}, 1));
            case 22:
                ((aw1) obj).getClass();
                return new ss3();
            case 23:
                return Integer.valueOf(((Integer) obj).intValue() / 12);
            case 24:
                return Integer.valueOf((-((Integer) obj).intValue()) / 12);
            case 25:
                return Integer.valueOf(((Integer) obj).intValue() / 10);
            case 26:
                return ((RecentTrack) obj).getArtist().getDisplayName();
            case 27:
                String str2 = (String) obj;
                str2.getClass();
                if (str2.length() <= 0) {
                    return str2;
                }
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(str2.charAt(0));
                strValueOf.getClass();
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                sb.append((Object) upperCase);
                sb.append(str2.substring(1));
                return sb.toString();
            case 28:
                s96 s96Var = (s96) obj;
                s96Var.getClass();
                cf3[] cf3VarArr = q96.a;
                s96Var.a(p96.h, unit);
                return unit;
            default:
                String str3 = (String) obj;
                str3.getClass();
                return str3;
        }
    }

    public /* synthetic */ yy0(byte b) {
        this.i = b;
    }
}
