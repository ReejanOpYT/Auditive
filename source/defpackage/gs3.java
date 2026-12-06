package defpackage;

import com.auditive.app.data.local.db.DownloadedTrackDao;
import com.auditive.app.data.local.db.DownloadedTrackEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gs3 {
    public final wf5 a;
    public final DownloadedTrackDao b;

    public gs3(wf5 wf5Var, DownloadedTrackDao downloadedTrackDao) {
        wf5Var.getClass();
        downloadedTrackDao.getClass();
        this.a = wf5Var;
        this.b = downloadedTrackDao;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:120:0x0212  */
    /* JADX WARN: Code duplicated, block: B:122:0x0215  */
    /* JADX WARN: Code duplicated, block: B:127:0x0235  */
    /* JADX WARN: Code duplicated, block: B:130:0x024e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0253  */
    /* JADX WARN: Code duplicated, block: B:134:0x025d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0260  */
    /* JADX WARN: Code duplicated, block: B:141:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:144:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:147:0x02d7 A[LOOP:8: B:142:0x02bc->B:147:0x02d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:151:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:152:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:154:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:159:0x0333  */
    /* JADX WARN: Code duplicated, block: B:161:0x0351  */
    /* JADX WARN: Code duplicated, block: B:164:0x0358  */
    /* JADX WARN: Code duplicated, block: B:168:0x0363  */
    /* JADX WARN: Code duplicated, block: B:170:0x0388  */
    /* JADX WARN: Code duplicated, block: B:178:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:179:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:184:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:186:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:195:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:201:0x0412  */
    /* JADX WARN: Code duplicated, block: B:204:0x042b  */
    /* JADX WARN: Code duplicated, block: B:206:0x042e  */
    /* JADX WARN: Code duplicated, block: B:207:0x0430  */
    /* JADX WARN: Code duplicated, block: B:209:0x0442  */
    /* JADX WARN: Code duplicated, block: B:212:0x0449  */
    /* JADX WARN: Code duplicated, block: B:214:0x044c  */
    /* JADX WARN: Code duplicated, block: B:221:0x0470  */
    /* JADX WARN: Code duplicated, block: B:223:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:228:0x04da  */
    /* JADX WARN: Code duplicated, block: B:231:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:239:0x0511  */
    /* JADX WARN: Code duplicated, block: B:240:0x0516  */
    /* JADX WARN: Code duplicated, block: B:253:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x00ed A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x01d6 A[EDGE_INSN: B:265:0x01d6->B:107:0x01d6 BREAK  A[LOOP:4: B:95:0x01a0->B:106:0x01d2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x01d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x0263 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x0302 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x02de A[EDGE_INSN: B:277:0x02de->B:149:0x02de BREAK  A[LOOP:8: B:142:0x02bc->B:147:0x02d7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x02da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x0399 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:0x0392 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x03ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x03c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x0459 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x040c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:0x04aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x050c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:0x0505 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x04f4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x008a A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #3 {all -> 0x004e, blocks: (B:21:0x004a, B:44:0x0086, B:46:0x008a, B:41:0x0079), top: B:246:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00af  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d4 A[LOOP:0: B:70:0x00ce->B:72:0x00d4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:76:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:86:0x0131 A[LOOP:2: B:84:0x012b->B:86:0x0131, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x015b  */
    /* JADX WARN: Code duplicated, block: B:92:0x017b  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c0  */
    /* JADX WARN: Instruction removed from duplicated block: B:221:0x0470, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v7 */
    public final Object a(dy0 dy0Var) {
        es3 es3Var;
        Object dx5Var;
        Object dx5Var2;
        List list;
        ?? r2;
        List list2;
        j16 j16Var;
        Object dx5Var3;
        ?? r3;
        ArrayList arrayList;
        Iterator it;
        ArrayList<nk2> arrayList2;
        Iterator it2;
        int iIntValue;
        long j;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        Iterator it3;
        boolean zHasNext;
        String str;
        ArrayList arrayList3;
        Iterator it4;
        ArrayList arrayList4;
        Iterator it5;
        long jMax;
        long size;
        ArrayList arrayList5;
        ArrayList arrayList6;
        Iterator it6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        LinkedHashMap linkedHashMap3;
        ArrayList arrayList9;
        Iterator it7;
        Iterator it8;
        Object next;
        fs3 fs3Var;
        String str2;
        String str3;
        String str4;
        Object arrayList10;
        String string;
        String string2;
        fs3 fs3Var2;
        String str5;
        fs3 fs3Var3;
        String string3;
        String str6;
        String str7;
        Iterator it9;
        Iterator it10;
        long j2;
        Object next2;
        nk2 nk2Var;
        String str8;
        String lowerCase;
        String str9;
        String str10;
        int iIntValue2;
        Iterator it11;
        long j3;
        Object next3;
        nk2 nk2Var2;
        ut2 ut2Var;
        String string4;
        String lowerCase2;
        String str11;
        String lowerCase3;
        String string5;
        nk2 nk2Var3;
        String string6;
        String str12;
        String lowerCase4;
        Object arrayList11;
        String str13;
        if (dy0Var instanceof es3) {
            es3Var = (es3) dy0Var;
            int i = es3Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                es3Var.p = i - Integer.MIN_VALUE;
            } else {
                es3Var = new es3(this, dy0Var);
            }
        } else {
            es3Var = new es3(this, dy0Var);
        }
        Object objL = es3Var.n;
        ?? r4 = es3Var.p;
        wf5 wf5Var = this.a;
        byte b = 3;
        byte b2 = 2;
        Object obj = pt1.i;
        String str14 = null;
        vz0 vz0Var = vz0.i;
        try {
            try {
                if (r4 == 0) {
                    mt.R(objL);
                    es3Var.i = null;
                    es3Var.p = 1;
                    objL = wf5Var.j(es3Var);
                    if (objL == vz0Var) {
                    }
                    return vz0Var;
                }
                if (r4 == 1) {
                    mt.R(objL);
                } else {
                    if (r4 != 2) {
                        if (r4 != 3) {
                            ed0.l("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        list2 = es3Var.m;
                        r2 = es3Var.i;
                        try {
                            mt.R(objL);
                            r2 = r2;
                            dx5Var3 = (List) objL;
                            r3 = r2;
                            while (true) {
                                zHasNext = it3.hasNext();
                                str = VideoStream.RESOLUTION_UNKNOWN;
                                if (!zHasNext) {
                                    break;
                                }
                                Map.Entry entry = (Map.Entry) it3.next();
                                Object key = entry.getKey();
                                nk2Var3 = (nk2) on0.m0((List) entry.getValue());
                                if (nk2Var3 != null || (str12 = nk2Var3.b) == null) {
                                    string6 = null;
                                } else {
                                    string6 = wv6.I0(str12).toString();
                                }
                                if (string6 != null) {
                                    str = string6;
                                }
                                linkedHashMap2.put(key, str);
                            }
                        } catch (Throwable th) {
                            th = th;
                            dx5Var3 = new dx5(th);
                            r3 = r2;
                        }
                        if (!(dx5Var3 instanceof dx5)) {
                            obj = dx5Var3;
                        }
                        List<DownloadedTrackEntity> list3 = (List) obj;
                        arrayList = new ArrayList();
                        it = r3.iterator();
                        while (it.hasNext()) {
                            tn0.W(((j16) it.next()).e, arrayList);
                        }
                        ArrayList arrayListB0 = on0.B0(list2, arrayList);
                        arrayList2 = new ArrayList();
                        for (Object obj2 : arrayListB0) {
                            nk2 nk2Var4 = (nk2) obj2;
                            str13 = nk2Var4.a;
                            String str15 = nk2Var4.b;
                            if (wv6.f0(str13) && !wv6.f0(str15) && !vs.a(str15)) {
                                arrayList2.add(obj2);
                            }
                        }
                        Map mapP = nc1.p(new o11(arrayList2, b2));
                        Collection collectionValues = mapP.values();
                        collectionValues.getClass();
                        it2 = collectionValues.iterator();
                        iIntValue = 0;
                        while (it2.hasNext()) {
                            iIntValue += ((Number) it2.next()).intValue();
                        }
                        j = iIntValue;
                        long size2 = mapP.size();
                        Map mapP2 = nc1.p(new o11(arrayList2, b));
                        linkedHashMap = new LinkedHashMap();
                        for (Object obj3 : arrayList2) {
                            lowerCase4 = wv6.I0(((nk2) obj3).b).toString().toLowerCase(Locale.ROOT);
                            lowerCase4.getClass();
                            arrayList11 = linkedHashMap.get(lowerCase4);
                            if (arrayList11 == null) {
                                arrayList11 = new ArrayList();
                                linkedHashMap.put(lowerCase4, arrayList11);
                            }
                            ((List) arrayList11).add(obj3);
                        }
                        linkedHashMap2 = new LinkedHashMap(r04.J(linkedHashMap.size()));
                        it3 = linkedHashMap.entrySet().iterator();
                        long size3 = mapP2.size();
                        arrayList3 = new ArrayList();
                        it4 = arrayList2.iterator();
                        while (it4.hasNext()) {
                            str11 = ((nk2) it4.next()).h;
                            if (str11 != null || (string5 = wv6.I0(str11).toString()) == null) {
                                lowerCase3 = null;
                            } else {
                                if (wv6.f0(string5)) {
                                    string5 = str14;
                                }
                                if (string5 != null) {
                                    lowerCase3 = string5.toLowerCase(Locale.ROOT);
                                    lowerCase3.getClass();
                                } else {
                                    lowerCase3 = null;
                                }
                            }
                            if (lowerCase3 != null) {
                                arrayList3.add(lowerCase3);
                            }
                            str14 = null;
                        }
                        long size4 = on0.W0(arrayList3).size();
                        arrayList4 = new ArrayList();
                        it5 = list3.iterator();
                        while (it5.hasNext()) {
                            string4 = wv6.I0(((DownloadedTrackEntity) it5.next()).getAlbum()).toString();
                            if (wv6.f0(string4)) {
                                string4 = null;
                            }
                            long j4 = j;
                            if (string4 != null) {
                                lowerCase2 = string4.toLowerCase(Locale.ROOT);
                                lowerCase2.getClass();
                            } else {
                                lowerCase2 = null;
                            }
                            if (lowerCase2 != null) {
                                arrayList4.add(lowerCase2);
                            }
                            j = j4;
                        }
                        jMax = Math.max(size4, on0.W0(arrayList4).size());
                        size = j + ((long) list3.size());
                        List<Map.Entry> listM0 = on0.M0(on0.L0(mapP.entrySet(), new ay2((byte) 11)), 50);
                        arrayList5 = new ArrayList();
                        for (Map.Entry entry2 : listM0) {
                            str10 = (String) entry2.getKey();
                            iIntValue2 = ((Number) entry2.getValue()).intValue();
                            it11 = arrayList2.iterator();
                            while (true) {
                                if (!it11.hasNext()) {
                                    j3 = jMax;
                                    next3 = null;
                                    break;
                                }
                                next3 = it11.next();
                                j3 = jMax;
                                if (((nk2) next3).b().equals(str10)) {
                                    break;
                                }
                                jMax = j3;
                            }
                            nk2Var2 = (nk2) next3;
                            if (nk2Var2 == null) {
                                ut2Var = null;
                            } else {
                                ut2Var = new ut2(nk2Var2.a, nk2Var2.b, nk2Var2.c, null, iIntValue2, 96);
                            }
                            if (ut2Var != null) {
                                arrayList5.add(ut2Var);
                            }
                            jMax = j3;
                        }
                        long j5 = jMax;
                        List listM1 = on0.M0(on0.L0(mapP2.entrySet(), new ay2((byte) 12)), 30);
                        arrayList6 = new ArrayList(pn0.S(listM1, 10));
                        it6 = listM1.iterator();
                        while (it6.hasNext()) {
                            Map.Entry entry3 = (Map.Entry) it6.next();
                            str6 = (String) entry3.getKey();
                            int iIntValue3 = ((Number) entry3.getValue()).intValue();
                            str7 = (String) linkedHashMap2.get(str6);
                            if (str7 == null) {
                                str7 = VideoStream.RESOLUTION_UNKNOWN;
                            }
                            if (wv6.f0(str7)) {
                                str7 = str6;
                            }
                            it9 = arrayList2.iterator();
                            while (true) {
                                if (!it9.hasNext()) {
                                    it10 = it6;
                                    j2 = size;
                                    next2 = null;
                                    break;
                                }
                                next2 = it9.next();
                                nk2 nk2Var5 = (nk2) next2;
                                it10 = it6;
                                j2 = size;
                                lowerCase = wv6.I0(nk2Var5.b).toString().toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                                if (!lowerCase.equals(str6) && (str9 = nk2Var5.c) != null && !wv6.f0(str9)) {
                                    break;
                                }
                                it6 = it10;
                                size = j2;
                            }
                            nk2Var = (nk2) next2;
                            if (nk2Var != null) {
                                str8 = nk2Var.c;
                            } else {
                                str8 = null;
                            }
                            arrayList6.add(new ds2(iIntValue3, str7, str8));
                            it6 = it10;
                            size = j2;
                        }
                        long j6 = size;
                        arrayList7 = new ArrayList();
                        for (nk2 nk2Var6 : arrayList2) {
                            str5 = nk2Var6.h;
                            if (str5 != null || (string3 = wv6.I0(str5).toString()) == null) {
                                fs3Var3 = null;
                            } else {
                                if (wv6.f0(string3)) {
                                    string3 = null;
                                }
                                if (string3 == null) {
                                    fs3Var3 = null;
                                } else {
                                    fs3Var3 = new fs3(wv6.I0(nk2Var6.b).toString(), string3, nk2Var6.c);
                                }
                            }
                            if (fs3Var3 != null) {
                                arrayList7.add(fs3Var3);
                            }
                        }
                        arrayList8 = new ArrayList();
                        for (DownloadedTrackEntity downloadedTrackEntity : list3) {
                            string = wv6.I0(downloadedTrackEntity.getAlbum()).toString();
                            if (wv6.f0(string)) {
                                string = null;
                            }
                            if (string == null) {
                                fs3Var2 = null;
                            } else {
                                string2 = wv6.I0(downloadedTrackEntity.getArtist()).toString();
                                if (vs.a(string2) || wv6.f0(string2)) {
                                    string2 = null;
                                }
                                if (string2 == null) {
                                    string2 = "Unknown artist";
                                }
                                fs3Var2 = new fs3(string2, string, downloadedTrackEntity.getArtworkUrl());
                            }
                            if (fs3Var2 != null) {
                                arrayList8.add(fs3Var2);
                            }
                        }
                        ArrayList arrayListB1 = on0.B0(arrayList8, arrayList7);
                        linkedHashMap3 = new LinkedHashMap();
                        for (Object obj4 : arrayListB1) {
                            fs3 fs3Var4 = (fs3) obj4;
                            String str16 = fs3Var4.a;
                            Locale locale = Locale.ROOT;
                            String lowerCase5 = str16.toLowerCase(locale);
                            lowerCase5.getClass();
                            String lowerCase6 = fs3Var4.b.toLowerCase(locale);
                            lowerCase6.getClass();
                            str4 = lowerCase5 + "|" + lowerCase6;
                            arrayList10 = linkedHashMap3.get(str4);
                            if (arrayList10 == null) {
                                arrayList10 = new ArrayList();
                                linkedHashMap3.put(str4, arrayList10);
                            }
                            ((List) arrayList10).add(obj4);
                        }
                        List listM2 = on0.M0(on0.L0(linkedHashMap3.entrySet(), new ay2((byte) 13)), 10);
                        arrayList9 = new ArrayList(pn0.S(listM2, 10));
                        it7 = listM2.iterator();
                        while (it7.hasNext()) {
                            List list4 = (List) ((Map.Entry) it7.next()).getValue();
                            fs3 fs3Var5 = (fs3) on0.k0(list4);
                            String str17 = fs3Var5.b;
                            String str18 = fs3Var5.a;
                            it8 = list4.iterator();
                            while (true) {
                                if (!it8.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it8.next();
                                str3 = ((fs3) next).c;
                                if (str3 == null && !wv6.f0(str3)) {
                                    break;
                                }
                            }
                            fs3Var = (fs3) next;
                            if (fs3Var != null) {
                                str2 = fs3Var.c;
                            } else {
                                str2 = null;
                            }
                            arrayList9.add(new cs2(str17, str18, str2, list4.size()));
                        }
                        return new ds3(new tt2(j6, size2, size3, j5, null), arrayList5, arrayList6, arrayList9);
                    }
                    List list5 = es3Var.i;
                    mt.R(objL);
                    r4 = list5;
                    j16Var = (j16) objL;
                    if (j16Var != null) {
                        dx5Var = j16Var.e;
                    } else {
                        dx5Var = null;
                    }
                    if (dx5Var == null) {
                        dx5Var = obj;
                    }
                    if (dx5Var instanceof dx5) {
                        dx5Var = obj;
                    }
                    list = (List) dx5Var;
                    try {
                        DownloadedTrackDao downloadedTrackDao = this.b;
                        es3Var.i = r4;
                        es3Var.m = list;
                        es3Var.p = 3;
                        objL = downloadedTrackDao.b(es3Var);
                        if (objL != vz0Var) {
                            r2 = r4;
                            list2 = list;
                            dx5Var3 = (List) objL;
                            r3 = r2;
                            if (!(dx5Var3 instanceof dx5)) {
                                obj = dx5Var3;
                            }
                            List<DownloadedTrackEntity> list6 = (List) obj;
                            arrayList = new ArrayList();
                            it = r3.iterator();
                            while (it.hasNext()) {
                                tn0.W(((j16) it.next()).e, arrayList);
                            }
                            ArrayList arrayListB2 = on0.B0(list2, arrayList);
                            arrayList2 = new ArrayList();
                            while (r0.hasNext()) {
                                nk2 nk2Var7 = (nk2) obj2;
                                str13 = nk2Var7.a;
                                String str19 = nk2Var7.b;
                                if (wv6.f0(str13)) {
                                }
                            }
                            Map mapP3 = nc1.p(new o11(arrayList2, b2));
                            Collection collectionValues2 = mapP3.values();
                            collectionValues2.getClass();
                            it2 = collectionValues2.iterator();
                            iIntValue = 0;
                            while (it2.hasNext()) {
                                iIntValue += ((Number) it2.next()).intValue();
                            }
                            j = iIntValue;
                            long size5 = mapP3.size();
                            Map mapP4 = nc1.p(new o11(arrayList2, b));
                            linkedHashMap = new LinkedHashMap();
                            while (r6.hasNext()) {
                                lowerCase4 = wv6.I0(((nk2) obj3).b).toString().toLowerCase(Locale.ROOT);
                                lowerCase4.getClass();
                                arrayList11 = linkedHashMap.get(lowerCase4);
                                if (arrayList11 == null) {
                                    arrayList11 = new ArrayList();
                                    linkedHashMap.put(lowerCase4, arrayList11);
                                }
                                ((List) arrayList11).add(obj3);
                            }
                            linkedHashMap2 = new LinkedHashMap(r04.J(linkedHashMap.size()));
                            it3 = linkedHashMap.entrySet().iterator();
                            while (true) {
                                zHasNext = it3.hasNext();
                                str = VideoStream.RESOLUTION_UNKNOWN;
                                if (!zHasNext) {
                                    break;
                                    break;
                                }
                                Map.Entry entry4 = (Map.Entry) it3.next();
                                Object key2 = entry4.getKey();
                                nk2Var3 = (nk2) on0.m0((List) entry4.getValue());
                                if (nk2Var3 != null) {
                                    string6 = null;
                                } else {
                                    string6 = null;
                                }
                                if (string6 != null) {
                                    str = string6;
                                }
                                linkedHashMap2.put(key2, str);
                            }
                            long size6 = mapP4.size();
                            arrayList3 = new ArrayList();
                            it4 = arrayList2.iterator();
                            while (it4.hasNext()) {
                                str11 = ((nk2) it4.next()).h;
                                if (str11 != null) {
                                    lowerCase3 = null;
                                } else {
                                    lowerCase3 = null;
                                }
                                if (lowerCase3 != null) {
                                    arrayList3.add(lowerCase3);
                                }
                                str14 = null;
                            }
                            long size7 = on0.W0(arrayList3).size();
                            arrayList4 = new ArrayList();
                            it5 = list6.iterator();
                            while (it5.hasNext()) {
                                string4 = wv6.I0(((DownloadedTrackEntity) it5.next()).getAlbum()).toString();
                                if (wv6.f0(string4)) {
                                    string4 = null;
                                }
                                long j7 = j;
                                if (string4 != null) {
                                    lowerCase2 = string4.toLowerCase(Locale.ROOT);
                                    lowerCase2.getClass();
                                } else {
                                    lowerCase2 = null;
                                }
                                if (lowerCase2 != null) {
                                    arrayList4.add(lowerCase2);
                                }
                                j = j7;
                            }
                            jMax = Math.max(size7, on0.W0(arrayList4).size());
                            size = j + ((long) list6.size());
                            List<Map.Entry> listM3 = on0.M0(on0.L0(mapP3.entrySet(), new ay2((byte) 11)), 50);
                            arrayList5 = new ArrayList();
                            while (r5.hasNext()) {
                                str10 = (String) entry2.getKey();
                                iIntValue2 = ((Number) entry2.getValue()).intValue();
                                it11 = arrayList2.iterator();
                                while (true) {
                                    if (!it11.hasNext()) {
                                        j3 = jMax;
                                        next3 = null;
                                        break;
                                    }
                                    next3 = it11.next();
                                    j3 = jMax;
                                    if (((nk2) next3).b().equals(str10)) {
                                        break;
                                        break;
                                    }
                                    jMax = j3;
                                }
                                nk2Var2 = (nk2) next3;
                                if (nk2Var2 == null) {
                                    ut2Var = null;
                                } else {
                                    ut2Var = new ut2(nk2Var2.a, nk2Var2.b, nk2Var2.c, null, iIntValue2, 96);
                                }
                                if (ut2Var != null) {
                                    arrayList5.add(ut2Var);
                                }
                                jMax = j3;
                            }
                            long j8 = jMax;
                            List listM4 = on0.M0(on0.L0(mapP4.entrySet(), new ay2((byte) 12)), 30);
                            arrayList6 = new ArrayList(pn0.S(listM4, 10));
                            it6 = listM4.iterator();
                            while (it6.hasNext()) {
                                Map.Entry entry5 = (Map.Entry) it6.next();
                                str6 = (String) entry5.getKey();
                                int iIntValue4 = ((Number) entry5.getValue()).intValue();
                                str7 = (String) linkedHashMap2.get(str6);
                                if (str7 == null) {
                                    str7 = VideoStream.RESOLUTION_UNKNOWN;
                                }
                                if (wv6.f0(str7)) {
                                    str7 = str6;
                                }
                                it9 = arrayList2.iterator();
                                while (true) {
                                    if (!it9.hasNext()) {
                                        it10 = it6;
                                        j2 = size;
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it9.next();
                                    nk2 nk2Var8 = (nk2) next2;
                                    it10 = it6;
                                    j2 = size;
                                    lowerCase = wv6.I0(nk2Var8.b).toString().toLowerCase(Locale.ROOT);
                                    lowerCase.getClass();
                                    if (!lowerCase.equals(str6)) {
                                    }
                                    it6 = it10;
                                    size = j2;
                                }
                                nk2Var = (nk2) next2;
                                if (nk2Var != null) {
                                    str8 = nk2Var.c;
                                } else {
                                    str8 = null;
                                }
                                arrayList6.add(new ds2(iIntValue4, str7, str8));
                                it6 = it10;
                                size = j2;
                            }
                            long j9 = size;
                            arrayList7 = new ArrayList();
                            while (r2.hasNext()) {
                                str5 = nk2Var6.h;
                                if (str5 != null) {
                                    fs3Var3 = null;
                                } else {
                                    fs3Var3 = null;
                                }
                                if (fs3Var3 != null) {
                                    arrayList7.add(fs3Var3);
                                }
                            }
                            arrayList8 = new ArrayList();
                            while (r3.hasNext()) {
                                string = wv6.I0(downloadedTrackEntity.getAlbum()).toString();
                                if (wv6.f0(string)) {
                                    string = null;
                                }
                                if (string == null) {
                                    fs3Var2 = null;
                                } else {
                                    string2 = wv6.I0(downloadedTrackEntity.getArtist()).toString();
                                    if (vs.a(string2)) {
                                        string2 = null;
                                    } else {
                                        string2 = null;
                                    }
                                    if (string2 == null) {
                                        string2 = "Unknown artist";
                                    }
                                    fs3Var2 = new fs3(string2, string, downloadedTrackEntity.getArtworkUrl());
                                }
                                if (fs3Var2 != null) {
                                    arrayList8.add(fs3Var2);
                                }
                            }
                            ArrayList arrayListB3 = on0.B0(arrayList8, arrayList7);
                            linkedHashMap3 = new LinkedHashMap();
                            while (r0.hasNext()) {
                                fs3 fs3Var6 = (fs3) obj4;
                                String str110 = fs3Var6.a;
                                Locale locale2 = Locale.ROOT;
                                String lowerCase7 = str110.toLowerCase(locale2);
                                lowerCase7.getClass();
                                String lowerCase8 = fs3Var6.b.toLowerCase(locale2);
                                lowerCase8.getClass();
                                str4 = lowerCase7 + "|" + lowerCase8;
                                arrayList10 = linkedHashMap3.get(str4);
                                if (arrayList10 == null) {
                                    arrayList10 = new ArrayList();
                                    linkedHashMap3.put(str4, arrayList10);
                                }
                                ((List) arrayList10).add(obj4);
                            }
                            List listM5 = on0.M0(on0.L0(linkedHashMap3.entrySet(), new ay2((byte) 13)), 10);
                            arrayList9 = new ArrayList(pn0.S(listM5, 10));
                            it7 = listM5.iterator();
                            while (it7.hasNext()) {
                                List list7 = (List) ((Map.Entry) it7.next()).getValue();
                                fs3 fs3Var7 = (fs3) on0.k0(list7);
                                String str111 = fs3Var7.b;
                                String str112 = fs3Var7.a;
                                it8 = list7.iterator();
                                while (true) {
                                    if (!it8.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it8.next();
                                    str3 = ((fs3) next).c;
                                    if (str3 == null) {
                                    }
                                }
                                fs3Var = (fs3) next;
                                if (fs3Var != null) {
                                    str2 = fs3Var.c;
                                } else {
                                    str2 = null;
                                }
                                arrayList9.add(new cs2(str111, str112, str2, list7.size()));
                            }
                            return new ds3(new tt2(j9, size5, size6, j8, null), arrayList5, arrayList6, arrayList9);
                        }
                        return vz0Var;
                    } catch (Throwable th2) {
                        th = th2;
                        r2 = r4;
                        list2 = list;
                        dx5Var3 = new dx5(th);
                        r3 = r2;
                    }
                }
                dx5Var2 = (List) objL;
            } catch (Throwable th3) {
                dx5Var2 = new dx5(th3);
            }
            if (dx5Var2 instanceof dx5) {
                dx5Var2 = obj;
            }
            List list8 = (List) dx5Var2;
            es3Var.i = list8;
            es3Var.m = null;
            es3Var.p = 2;
            objL = wf5Var.l(es3Var);
            r4 = list8;
            if (objL != vz0Var) {
                j16Var = (j16) objL;
                if (j16Var != null) {
                    dx5Var = j16Var.e;
                } else {
                    dx5Var = null;
                }
                if (dx5Var == null) {
                    dx5Var = obj;
                }
                if (dx5Var instanceof dx5) {
                    dx5Var = obj;
                }
                list = (List) dx5Var;
                DownloadedTrackDao downloadedTrackDao2 = this.b;
                es3Var.i = r4;
                es3Var.m = list;
                es3Var.p = 3;
                objL = downloadedTrackDao2.b(es3Var);
                if (objL != vz0Var) {
                    r2 = r4;
                    list2 = list;
                    dx5Var3 = (List) objL;
                    r3 = r2;
                    if (!(dx5Var3 instanceof dx5)) {
                        obj = dx5Var3;
                    }
                    List<DownloadedTrackEntity> list9 = (List) obj;
                    arrayList = new ArrayList();
                    it = r3.iterator();
                    while (it.hasNext()) {
                        tn0.W(((j16) it.next()).e, arrayList);
                    }
                    ArrayList arrayListB4 = on0.B0(list2, arrayList);
                    arrayList2 = new ArrayList();
                    while (r0.hasNext()) {
                        nk2 nk2Var9 = (nk2) obj2;
                        str13 = nk2Var9.a;
                        String str113 = nk2Var9.b;
                        if (wv6.f0(str13)) {
                        }
                    }
                    Map mapP5 = nc1.p(new o11(arrayList2, b2));
                    Collection collectionValues3 = mapP5.values();
                    collectionValues3.getClass();
                    it2 = collectionValues3.iterator();
                    iIntValue = 0;
                    while (it2.hasNext()) {
                        iIntValue += ((Number) it2.next()).intValue();
                    }
                    j = iIntValue;
                    long size8 = mapP5.size();
                    Map mapP6 = nc1.p(new o11(arrayList2, b));
                    linkedHashMap = new LinkedHashMap();
                    while (r6.hasNext()) {
                        lowerCase4 = wv6.I0(((nk2) obj3).b).toString().toLowerCase(Locale.ROOT);
                        lowerCase4.getClass();
                        arrayList11 = linkedHashMap.get(lowerCase4);
                        if (arrayList11 == null) {
                            arrayList11 = new ArrayList();
                            linkedHashMap.put(lowerCase4, arrayList11);
                        }
                        ((List) arrayList11).add(obj3);
                    }
                    linkedHashMap2 = new LinkedHashMap(r04.J(linkedHashMap.size()));
                    it3 = linkedHashMap.entrySet().iterator();
                    while (true) {
                        zHasNext = it3.hasNext();
                        str = VideoStream.RESOLUTION_UNKNOWN;
                        if (!zHasNext) {
                            break;
                            break;
                        }
                        Map.Entry entry6 = (Map.Entry) it3.next();
                        Object key3 = entry6.getKey();
                        nk2Var3 = (nk2) on0.m0((List) entry6.getValue());
                        if (nk2Var3 != null) {
                            string6 = null;
                        } else {
                            string6 = null;
                        }
                        if (string6 != null) {
                            str = string6;
                        }
                        linkedHashMap2.put(key3, str);
                    }
                    long size9 = mapP6.size();
                    arrayList3 = new ArrayList();
                    it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        str11 = ((nk2) it4.next()).h;
                        if (str11 != null) {
                            lowerCase3 = null;
                        } else {
                            lowerCase3 = null;
                        }
                        if (lowerCase3 != null) {
                            arrayList3.add(lowerCase3);
                        }
                        str14 = null;
                    }
                    long size10 = on0.W0(arrayList3).size();
                    arrayList4 = new ArrayList();
                    it5 = list9.iterator();
                    while (it5.hasNext()) {
                        string4 = wv6.I0(((DownloadedTrackEntity) it5.next()).getAlbum()).toString();
                        if (wv6.f0(string4)) {
                            string4 = null;
                        }
                        long j10 = j;
                        if (string4 != null) {
                            lowerCase2 = string4.toLowerCase(Locale.ROOT);
                            lowerCase2.getClass();
                        } else {
                            lowerCase2 = null;
                        }
                        if (lowerCase2 != null) {
                            arrayList4.add(lowerCase2);
                        }
                        j = j10;
                    }
                    jMax = Math.max(size10, on0.W0(arrayList4).size());
                    size = j + ((long) list9.size());
                    List<Map.Entry> listM6 = on0.M0(on0.L0(mapP5.entrySet(), new ay2((byte) 11)), 50);
                    arrayList5 = new ArrayList();
                    while (r5.hasNext()) {
                        str10 = (String) entry2.getKey();
                        iIntValue2 = ((Number) entry2.getValue()).intValue();
                        it11 = arrayList2.iterator();
                        while (true) {
                            if (!it11.hasNext()) {
                                j3 = jMax;
                                next3 = null;
                                break;
                            }
                            next3 = it11.next();
                            j3 = jMax;
                            if (((nk2) next3).b().equals(str10)) {
                                break;
                                break;
                            }
                            jMax = j3;
                        }
                        nk2Var2 = (nk2) next3;
                        if (nk2Var2 == null) {
                            ut2Var = null;
                        } else {
                            ut2Var = new ut2(nk2Var2.a, nk2Var2.b, nk2Var2.c, null, iIntValue2, 96);
                        }
                        if (ut2Var != null) {
                            arrayList5.add(ut2Var);
                        }
                        jMax = j3;
                    }
                    long j11 = jMax;
                    List listM7 = on0.M0(on0.L0(mapP6.entrySet(), new ay2((byte) 12)), 30);
                    arrayList6 = new ArrayList(pn0.S(listM7, 10));
                    it6 = listM7.iterator();
                    while (it6.hasNext()) {
                        Map.Entry entry7 = (Map.Entry) it6.next();
                        str6 = (String) entry7.getKey();
                        int iIntValue5 = ((Number) entry7.getValue()).intValue();
                        str7 = (String) linkedHashMap2.get(str6);
                        if (str7 == null) {
                            str7 = VideoStream.RESOLUTION_UNKNOWN;
                        }
                        if (wv6.f0(str7)) {
                            str7 = str6;
                        }
                        it9 = arrayList2.iterator();
                        while (true) {
                            if (!it9.hasNext()) {
                                it10 = it6;
                                j2 = size;
                                next2 = null;
                                break;
                            }
                            next2 = it9.next();
                            nk2 nk2Var10 = (nk2) next2;
                            it10 = it6;
                            j2 = size;
                            lowerCase = wv6.I0(nk2Var10.b).toString().toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                            if (!lowerCase.equals(str6)) {
                            }
                            it6 = it10;
                            size = j2;
                        }
                        nk2Var = (nk2) next2;
                        if (nk2Var != null) {
                            str8 = nk2Var.c;
                        } else {
                            str8 = null;
                        }
                        arrayList6.add(new ds2(iIntValue5, str7, str8));
                        it6 = it10;
                        size = j2;
                    }
                    long j12 = size;
                    arrayList7 = new ArrayList();
                    while (r2.hasNext()) {
                        str5 = nk2Var6.h;
                        if (str5 != null) {
                            fs3Var3 = null;
                        } else {
                            fs3Var3 = null;
                        }
                        if (fs3Var3 != null) {
                            arrayList7.add(fs3Var3);
                        }
                    }
                    arrayList8 = new ArrayList();
                    while (r3.hasNext()) {
                        string = wv6.I0(downloadedTrackEntity.getAlbum()).toString();
                        if (wv6.f0(string)) {
                            string = null;
                        }
                        if (string == null) {
                            fs3Var2 = null;
                        } else {
                            string2 = wv6.I0(downloadedTrackEntity.getArtist()).toString();
                            if (vs.a(string2)) {
                                string2 = null;
                            } else {
                                string2 = null;
                            }
                            if (string2 == null) {
                                string2 = "Unknown artist";
                            }
                            fs3Var2 = new fs3(string2, string, downloadedTrackEntity.getArtworkUrl());
                        }
                        if (fs3Var2 != null) {
                            arrayList8.add(fs3Var2);
                        }
                    }
                    ArrayList arrayListB5 = on0.B0(arrayList8, arrayList7);
                    linkedHashMap3 = new LinkedHashMap();
                    while (r0.hasNext()) {
                        fs3 fs3Var8 = (fs3) obj4;
                        String str114 = fs3Var8.a;
                        Locale locale3 = Locale.ROOT;
                        String lowerCase9 = str114.toLowerCase(locale3);
                        lowerCase9.getClass();
                        String lowerCase10 = fs3Var8.b.toLowerCase(locale3);
                        lowerCase10.getClass();
                        str4 = lowerCase9 + "|" + lowerCase10;
                        arrayList10 = linkedHashMap3.get(str4);
                        if (arrayList10 == null) {
                            arrayList10 = new ArrayList();
                            linkedHashMap3.put(str4, arrayList10);
                        }
                        ((List) arrayList10).add(obj4);
                    }
                    List listM8 = on0.M0(on0.L0(linkedHashMap3.entrySet(), new ay2((byte) 13)), 10);
                    arrayList9 = new ArrayList(pn0.S(listM8, 10));
                    it7 = listM8.iterator();
                    while (it7.hasNext()) {
                        List list10 = (List) ((Map.Entry) it7.next()).getValue();
                        fs3 fs3Var9 = (fs3) on0.k0(list10);
                        String str115 = fs3Var9.b;
                        String str116 = fs3Var9.a;
                        it8 = list10.iterator();
                        while (true) {
                            if (!it8.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it8.next();
                            str3 = ((fs3) next).c;
                            if (str3 == null) {
                            }
                        }
                        fs3Var = (fs3) next;
                        if (fs3Var != null) {
                            str2 = fs3Var.c;
                        } else {
                            str2 = null;
                        }
                        arrayList9.add(new cs2(str115, str116, str2, list10.size()));
                    }
                    return new ds3(new tt2(j12, size8, size9, j11, null), arrayList5, arrayList6, arrayList9);
                }
            }
        } catch (Throwable th4) {
            dx5Var = new dx5(th4);
        }
        return vz0Var;
    }
}
