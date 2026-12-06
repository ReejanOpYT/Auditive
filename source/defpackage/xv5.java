package defpackage;

import com.auditive.app.data.local.db.SavedPlaylistEntity;
import com.metrolist.innertubex.cipher.RestrictedHttpFetchKt;
import com.metrolist.innertubex.models.response.PlayerResponse;
import com.metrolist.innertubex.sabr.ProtoWriter;
import com.metrolist.innertubex.sabr.SabrAudioStreamKt;
import com.metrolist.innertubex.sabr.SabrBootstrapFactoryKt;
import com.metrolist.innertubex.sabr.SabrMediaHeader;
import com.metrolist.innertubex.sabr.SabrProtoCodec;
import com.metrolist.innertubex.sabr.SabrUmpProcessor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xv5 implements sf2 {
    public final /* synthetic */ byte i;

    public /* synthetic */ xv5(byte b) {
        this.i = b;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) throws Exception {
        byte b = this.i;
        Unit unit = Unit.a;
        as6 as6Var = null;
        w67Var = null;
        w67 w67Var = null;
        as6Var = null;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                th.getClass();
                return th.getClass().getSimpleName();
            case 1:
                return RestrictedHttpFetchKt.getTextWithoutRedirects$lambda$1((rw2) obj);
            case 2:
                return RestrictedHttpFetchKt.getTextWithoutRedirects$lambda$0((ky2) obj);
            case 3:
                return unit;
            case 4:
                return SabrAudioStreamKt.withRedirectsDisabled$lambda$0((uy2) obj);
            case 5:
                return Boolean.valueOf(SabrBootstrapFactoryKt.toSabrBootstrap$lambda$5((PlayerResponse.StreamingData.Format) obj));
            case 6:
                return SabrBootstrapFactoryKt.toSabrBootstrap$lambda$6((PlayerResponse.StreamingData.Format) obj);
            case 7:
                return SabrBootstrapFactoryKt.toSabrBootstrap$lambda$7((PlayerResponse.StreamingData.Format) obj);
            case 8:
                return SabrProtoCodec.discardRange$lambda$1((ProtoWriter) obj);
            case 9:
                return Boolean.valueOf(SabrUmpProcessor._init_$lambda$0((SabrMediaHeader) obj));
            case 10:
                return new b16((Map) obj);
            case 11:
                uz5 uz5Var = (uz5) obj;
                uz5Var.getClass();
                b06 b06VarB0 = uz5Var.b0("SELECT * FROM saved_playlists ORDER BY createdAtMillis ASC");
                try {
                    int iC = zc1.C(b06VarB0, "id");
                    int iC2 = zc1.C(b06VarB0, "title");
                    int iC3 = zc1.C(b06VarB0, "subtitle");
                    int iC4 = zc1.C(b06VarB0, "mode");
                    int iC5 = zc1.C(b06VarB0, "tracksJson");
                    int iC6 = zc1.C(b06VarB0, "createdAtMillis");
                    int iC7 = zc1.C(b06VarB0, "discoverSignature");
                    int iC8 = zc1.C(b06VarB0, "customCoverUri");
                    int iC9 = zc1.C(b06VarB0, "isPinned");
                    ArrayList arrayList = new ArrayList();
                    while (b06VarB0.Y()) {
                        arrayList.add(new SavedPlaylistEntity(b06VarB0.getLong(iC), b06VarB0.O(iC2), b06VarB0.O(iC3), b06VarB0.O(iC4), b06VarB0.O(iC5), b06VarB0.getLong(iC6), b06VarB0.isNull(iC7) ? null : b06VarB0.O(iC7), b06VarB0.isNull(iC8) ? null : b06VarB0.O(iC8), ((int) b06VarB0.getLong(iC9)) != 0));
                        break;
                    }
                    return arrayList;
                } finally {
                    b06VarB0.close();
                }
            case 12:
                uz5 uz5Var2 = (uz5) obj;
                uz5Var2.getClass();
                b06 b06VarB1 = uz5Var2.b0("SELECT id FROM saved_playlists WHERE mode NOT IN ('custom', 'liked', 'local') AND isPinned = 0 ORDER BY createdAtMillis DESC");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    while (b06VarB1.Y()) {
                        arrayList2.add(Long.valueOf(b06VarB1.getLong(0)));
                    }
                    b06VarB1.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    b06VarB1.close();
                    throw th2;
                }
            case 13:
                uz5 uz5Var3 = (uz5) obj;
                uz5Var3.getClass();
                b06 b06VarB2 = uz5Var3.b0("DELETE FROM saved_playlists");
                try {
                    b06VarB2.Y();
                    return unit;
                } finally {
                    b06VarB2.close();
                }
            case 14:
                return obj;
            case 15:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                sf2 sf2Var = (sf2) e26.h.n;
                Boolean bool = Boolean.FALSE;
                as6 as6Var2 = (ua3.m(obj2, bool) || obj2 == null) ? null : (as6) sf2Var.invoke(obj2);
                Object obj3 = list.get(1);
                as6 as6Var3 = (ua3.m(obj3, bool) || obj3 == null) ? null : (as6) sf2Var.invoke(obj3);
                Object obj4 = list.get(2);
                as6 as6Var4 = (ua3.m(obj4, bool) || obj4 == null) ? null : (as6) sf2Var.invoke(obj4);
                Object obj5 = list.get(3);
                if (!ua3.m(obj5, bool) && obj5 != null) {
                    as6Var = (as6) sf2Var.invoke(obj5);
                }
                return new w67(as6Var2, as6Var3, as6Var4, as6Var);
            case 16:
                obj.getClass();
                List list2 = (List) obj;
                Object obj6 = list2.get(1);
                List list3 = (ua3.m(obj6, Boolean.FALSE) || obj6 == null) ? null : (List) ((sf2) e26.a.n).invoke(obj6);
                Object obj7 = list2.get(0);
                String str = obj7 != null ? (String) obj7 : null;
                str.getClass();
                return new ul(list3, str);
            case 17:
                obj.getClass();
                return new k47(((Integer) obj).intValue());
            case 18:
                obj.getClass();
                List list4 = (List) obj;
                return new e67(((Number) list4.get(0)).floatValue(), ((Number) list4.get(1)).floatValue());
            case 19:
                obj.getClass();
                List list5 = (List) obj;
                Object obj8 = list5.get(0);
                p77[] p77VarArr = o77.b;
                sf2 sf2Var2 = e26.v.m;
                Boolean bool2 = Boolean.FALSE;
                ua3.m(obj8, bool2);
                o77 o77Var = obj8 != null ? (o77) sf2Var2.invoke(obj8) : null;
                o77Var.getClass();
                long j = o77Var.a;
                Object obj9 = list5.get(1);
                ua3.m(obj9, bool2);
                o77 o77Var2 = obj9 != null ? (o77) sf2Var2.invoke(obj9) : null;
                o77Var2.getClass();
                return new f67(j, o77Var2.a);
            case 20:
                obj.getClass();
                return new ac2(((Integer) obj).intValue());
            case 21:
                obj.getClass();
                return new e30(((Float) obj).floatValue());
            case 22:
                obj.getClass();
                List list6 = (List) obj;
                Object obj10 = list6.get(0);
                Integer num = obj10 != null ? (Integer) obj10 : null;
                num.getClass();
                int iIntValue = num.intValue();
                Object obj11 = list6.get(1);
                Integer num2 = obj11 != null ? (Integer) obj11 : null;
                num2.getClass();
                return new b77(jk6.c(iIntValue, num2.intValue()));
            case 23:
                obj.getClass();
                List list7 = (List) obj;
                Object obj12 = list7.get(0);
                int i = vn0.h;
                Boolean bool3 = Boolean.FALSE;
                ua3.m(obj12, bool3);
                vn0 vn0Var = obj12 != null ? ua3.m(obj12, Boolean.FALSE) ? new vn0(vn0.g) : new vn0(l13.b(((Integer) obj12).intValue())) : null;
                vn0Var.getClass();
                long j2 = vn0Var.a;
                Object obj13 = list7.get(1);
                d26 d26Var = e26.x;
                ua3.m(obj13, bool3);
                pv4 pv4Var = obj13 != null ? (pv4) d26Var.m.invoke(obj13) : null;
                pv4Var.getClass();
                long j3 = pv4Var.a;
                Object obj14 = list7.get(2);
                Float f = obj14 != null ? (Float) obj14 : null;
                f.getClass();
                return new bj6(f.floatValue(), j2, j3);
            case 24:
                obj.getClass();
                return new h37(((Integer) obj).intValue());
            case 25:
                obj.getClass();
                List list8 = (List) obj;
                Object obj15 = list8.get(0);
                String str2 = obj15 != null ? (String) obj15 : null;
                str2.getClass();
                Object obj16 = list8.get(1);
                pb4 pb4Var = e26.i;
                if (!ua3.m(obj16, Boolean.FALSE) && obj16 != null) {
                    w67Var = (w67) ((sf2) pb4Var.n).invoke(obj16);
                }
                return new lo3(str2, w67Var);
            case 26:
                obj.getClass();
                return new m47(((Integer) obj).intValue());
            case 27:
                obj.getClass();
                return new c03(((Integer) obj).intValue());
            case 28:
                obj.getClass();
                List list9 = (List) obj;
                ArrayList arrayList3 = new ArrayList(list9.size());
                int size = list9.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Object obj17 = list9.get(i2);
                    tl tlVar = (ua3.m(obj17, Boolean.FALSE) || obj17 == null) ? null : (tl) ((sf2) e26.b.n).invoke(obj17);
                    tlVar.getClass();
                    arrayList3.add(tlVar);
                }
                return arrayList3;
            default:
                obj.getClass();
                return new ub2(((Integer) obj).intValue());
        }
    }
}
