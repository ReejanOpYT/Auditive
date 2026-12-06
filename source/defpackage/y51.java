package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import com.auditive.app.data.plugin.SegmentedStreamDescriptor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextAction;
import org.mozilla.javascript.ES6Iterator;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.optimizer.OptRuntime;
import org.schabi.newpipe.extractor.StreamingService;
import org.schabi.newpipe.extractor.kiosk.KioskExtractor;
import org.schabi.newpipe.extractor.kiosk.KioskList;
import org.schabi.newpipe.extractor.services.media_ccc.MediaCCCService;
import org.schabi.newpipe.extractor.services.media_ccc.linkHandler.MediaCCCConferencesListLinkHandlerFactory;
import org.schabi.newpipe.extractor.services.media_ccc.linkHandler.MediaCCCLiveListLinkHandlerFactory;
import org.schabi.newpipe.extractor.services.media_ccc.linkHandler.MediaCCCRecentListLinkHandlerFactory;
import org.schabi.newpipe.extractor.services.media_ccc.linkHandler.MediaCCCSearchQueryHandlerFactory;
import org.schabi.newpipe.extractor.services.peertube.PeertubeService;
import org.schabi.newpipe.extractor.services.peertube.linkHandler.PeertubeTrendingLinkHandlerFactory;
import org.schabi.newpipe.extractor.services.soundcloud.SoundcloudService;
import org.schabi.newpipe.extractor.services.soundcloud.linkHandler.SoundcloudChartsLinkHandlerFactory;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y51 implements hq3, iq3, sa1, KioskList.KioskExtractorFactory, cq1, ContextAction, hl6, yz5, kz6 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ y51(qa qaVar, pc2 pc2Var, s51 s51Var) {
        this.i = (byte) 2;
        this.m = qaVar;
        this.n = pc2Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    @Override // defpackage.sa1
    public rt5 a(int i, pd7 pd7Var, int[] iArr) {
        int i2;
        int i3;
        Object[] objArrCopyOf;
        int i4;
        int i5;
        int i6;
        Object[] objArrCopyOf2;
        pd7 pd7Var2 = pd7Var;
        byte b = this.i;
        int i7 = 4;
        Object obj = this.n;
        na1 na1Var = (na1) this.m;
        switch (b) {
            case 3:
                int i8 = ((int[]) obj)[i];
                int i9 = na1Var.t;
                int i10 = na1Var.u;
                boolean z = na1Var.v;
                if (i9 == Integer.MAX_VALUE || i10 == Integer.MAX_VALUE) {
                    i2 = 4;
                    i3 = ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
                } else {
                    i3 = Integer.MAX_VALUE;
                    int i11 = 0;
                    while (i11 < pd7Var2.i) {
                        pc2 pc2Var = pd7Var2.o[i11];
                        int i12 = pc2Var.B;
                        int i13 = pc2Var.C;
                        if (i12 > 0 && i13 > 0) {
                            if (z) {
                                if ((i12 > i13) != (i9 > i10)) {
                                    i6 = i9;
                                    i5 = i10;
                                } else {
                                    i5 = i9;
                                    i6 = i10;
                                }
                            } else {
                                i5 = i9;
                                i6 = i10;
                            }
                            int i14 = i12 * i6;
                            int i15 = i13 * i5;
                            Point point = i14 >= i15 ? new Point(i5, nl7.g(i15, i12)) : new Point(nl7.g(i14, i13), i6);
                            int i16 = pc2Var.B;
                            int i17 = i16 * i13;
                            if (i16 >= ((int) (point.x * 0.98f)) && i13 >= ((int) (point.y * 0.98f)) && i17 < i3) {
                                i3 = i17;
                            }
                        }
                        i11++;
                        i7 = 4;
                    }
                    i2 = i7;
                }
                b70.g(i2, "initialCapacity");
                Object[] objArr = new Object[i2];
                int i18 = 0;
                int i19 = 0;
                boolean z2 = false;
                while (i18 < pd7Var2.i) {
                    pc2 pc2Var2 = pd7Var2.o[i18];
                    int i20 = pc2Var2.B;
                    int i21 = (i20 == -1 || (i4 = pc2Var2.C) == -1) ? -1 : i20 * i4;
                    boolean z3 = i3 == Integer.MAX_VALUE || (i21 != -1 && i21 <= i3);
                    na1 na1Var2 = na1Var;
                    ua1 ua1Var = new ua1(i, pd7Var2, i18, na1Var2, iArr[i18], i8, z3);
                    int i22 = i19 + 1;
                    if (objArr.length < i22) {
                        objArrCopyOf = Arrays.copyOf(objArr, f23.e(objArr.length, i22));
                    } else {
                        if (z2) {
                            objArrCopyOf = (Object[]) objArr.clone();
                        }
                        objArr[i19] = ua1Var;
                        i18++;
                        pd7Var2 = pd7Var;
                        i19++;
                        na1Var = na1Var2;
                    }
                    objArr = objArrCopyOf;
                    z2 = false;
                    objArr[i19] = ua1Var;
                    i18++;
                    pd7Var2 = pd7Var;
                    i19++;
                    na1Var = na1Var2;
                }
                return m23.j(i19, objArr);
            default:
                String str = (String) obj;
                j23 j23Var = m23.m;
                b70.g(4, "initialCapacity");
                Object[] objArr2 = new Object[4];
                int i23 = 0;
                int i24 = 0;
                boolean z4 = false;
                while (i23 < pd7Var2.i) {
                    na1 na1Var3 = na1Var;
                    ra1 ra1Var = new ra1(i, pd7Var2, i23, na1Var3, iArr[i23], str);
                    int i25 = i24 + 1;
                    if (objArr2.length < i25) {
                        objArrCopyOf2 = Arrays.copyOf(objArr2, f23.e(objArr2.length, i25));
                    } else {
                        if (z4) {
                            objArrCopyOf2 = (Object[]) objArr2.clone();
                        }
                        objArr2[i24] = ra1Var;
                        i23++;
                        i24++;
                        na1Var = na1Var3;
                    }
                    objArr2 = objArrCopyOf2;
                    z4 = false;
                    objArr2[i24] = ra1Var;
                    i23++;
                    i24++;
                    na1Var = na1Var3;
                }
                return m23.j(i24, objArr2);
        }
    }

    @Override // defpackage.yz5
    public Object apply(Object obj) {
        a06 a06Var = (a06) this.m;
        l00 l00Var = (l00) this.n;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        a06Var.getClass();
        ArrayList arrayList = new ArrayList();
        Long lE = a06.e(sQLiteDatabase, l00Var);
        byte b = 2;
        if (lE != null) {
            a06.w(sQLiteDatabase.query(MediaCCCSearchQueryHandlerFactory.EVENTS, new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lE.toString()}, null, null, null, String.valueOf(a06Var.o.b)), new m91(a06Var, (Object) arrayList, l00Var, b));
        }
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < arrayList.size(); i++) {
            sb.append(((i00) arrayList.get(i)).a);
            if (i < arrayList.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", ES6Iterator.VALUE_PROPERTY}, sb.toString(), null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                long j = cursorQuery.getLong(0);
                Set hashSet = (Set) map.get(Long.valueOf(j));
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(Long.valueOf(j), hashSet);
                }
                hashSet.add(new zz5(cursorQuery.getString(1), cursorQuery.getString(2)));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        ListIterator listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            i00 i00Var = (i00) listIterator.next();
            long j2 = i00Var.a;
            if (map.containsKey(Long.valueOf(j2))) {
                vn vnVarC = i00Var.c.c();
                for (zz5 zz5Var : (Set) map.get(Long.valueOf(j2))) {
                    vnVarC.a(zz5Var.a, zz5Var.b);
                }
                listIterator.set(new i00(j2, i00Var.b, vnVarC.d()));
            }
        }
        return arrayList;
    }

    @Override // defpackage.hl6
    public boolean b() {
        sj5 sj5Var = (sj5) this.m;
        t00 t00Var = (t00) this.n;
        boolean z = sj5Var.q;
        if (z) {
            return z;
        }
        sj5Var.h();
        long jA = t00.a(sj5Var.o, t00Var.a);
        t00Var.a = jA;
        boolean z2 = !sj5Var.g(sj5Var.n, jA + t00Var.b);
        sj5Var.q = z2;
        return z2;
    }

    @Override // defpackage.cq1
    public bq1 c(e54 e54Var) {
        af4 af4Var = (af4) this.m;
        SegmentedStreamDescriptor segmentedStreamDescriptor = (SegmentedStreamDescriptor) this.n;
        e54Var.getClass();
        ue4 ue4Var = af4Var.b;
        ue4Var.getClass();
        segmentedStreamDescriptor.getClass();
        return segmentedStreamDescriptor.getDrm() == null ? bq1.a : ue4Var.a(segmentedStreamDescriptor);
    }

    @Override // org.schabi.newpipe.extractor.kiosk.KioskList.KioskExtractorFactory
    public KioskExtractor createNewKiosk(StreamingService streamingService, String str, String str2) {
        byte b = this.i;
        Object obj = this.n;
        Object obj2 = this.m;
        switch (b) {
            case 5:
                return ((MediaCCCService) obj2).lambda$getKioskList$0((MediaCCCConferencesListLinkHandlerFactory) obj, streamingService, str, str2);
            case 6:
                return ((MediaCCCService) obj2).lambda$getKioskList$1((MediaCCCRecentListLinkHandlerFactory) obj, streamingService, str, str2);
            case 7:
                return ((MediaCCCService) obj2).lambda$getKioskList$2((MediaCCCLiveListLinkHandlerFactory) obj, streamingService, str, str2);
            case 8:
            case 9:
            default:
                return ((SoundcloudService) obj2).lambda$getKioskList$0((SoundcloudChartsLinkHandlerFactory) obj, streamingService, str, str2);
            case 10:
                return ((PeertubeService) obj2).lambda$getKioskList$0((PeertubeTrendingLinkHandlerFactory) obj, streamingService, str, str2);
        }
    }

    @Override // defpackage.iq3
    public void d(Object obj, c72 c72Var) {
        ra raVar = (ra) obj;
        raVar.h((oy1) this.n, new v63(c72Var, ((a61) this.m).p));
    }

    @Override // defpackage.kz6
    public Object execute() {
        byte b = this.i;
        Object obj = this.n;
        jk7 jk7Var = (jk7) this.m;
        switch (b) {
            case 15:
                Iterable iterable = (Iterable) obj;
                a06 a06Var = (a06) jk7Var.c;
                a06Var.getClass();
                if (iterable.iterator().hasNext()) {
                    a06Var.c().compileStatement("DELETE FROM events WHERE _id in ".concat(a06.r(iterable))).execute();
                }
                break;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((a06) jk7Var.e).j(((Integer) entry.getValue()).intValue(), ct3.INVALID_PAYLOD, (String) entry.getKey());
                }
                break;
        }
        return null;
    }

    @Override // defpackage.hq3
    public void invoke(Object obj) {
        byte b = this.i;
        Object obj2 = this.n;
        qa qaVar = (qa) this.m;
        switch (b) {
            case 0:
                ((ra) obj).i(qaVar, (h54) obj2);
                break;
            default:
                ((ra) obj).f(qaVar, (pc2) obj2);
                break;
        }
    }

    @Override // org.mozilla.javascript.ContextAction
    public Object run(Context context) {
        return OptRuntime.lambda$main$0((String[]) this.m, (Script) this.n, context);
    }

    public /* synthetic */ y51(Object obj, Object obj2, byte b) {
        this.i = b;
        this.m = obj;
        this.n = obj2;
    }
}
