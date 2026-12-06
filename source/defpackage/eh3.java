package defpackage;

import com.auditive.app.data.lyrics.LastWaveLyricsSearchItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.schabi.newpipe.extractor.stream.Stream;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class eh3 {
    public static final bh3 Companion = new bh3();
    public final hw4 a;
    public final rd3 b;

    public eh3(hw4 hw4Var) {
        hw4Var.getClass();
        this.a = hw4Var;
        this.b = y81.m(new rg3((byte) 2));
    }

    public static int a(String str, String str2) {
        if (wv6.f0(str2) || wv6.f0(str)) {
            return 0;
        }
        wv3.Companion.getClass();
        return uv3.a(uv3.b(str), uv3.b(str2)) ? 2 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String b(JsonElement jsonElement) {
        String strB;
        if (jsonElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
            if (jsonPrimitive.isString()) {
                String content = jsonPrimitive.getContent();
                Locale locale = Locale.ROOT;
                String lowerCase = content.toLowerCase(locale);
                lowerCase.getClass();
                if (!wv6.P(lowerCase, "<p", false)) {
                    String lowerCase2 = content.toLowerCase(locale);
                    lowerCase2.getClass();
                    if (wv6.P(lowerCase2, "<tt", false)) {
                    }
                }
                return content;
            }
        } else if (jsonElement instanceof JsonArray) {
            Iterator it = ((Iterable) jsonElement).iterator();
            while (it.hasNext()) {
                String strB2 = b((JsonElement) it.next());
                if (strB2 != null) {
                    return strB2;
                }
            }
        } else {
            if (!(jsonElement instanceof JsonObject)) {
                ed0.b();
                return null;
            }
            Iterator it2 = o90.E("content", "ttml", "ttmlContent", "lyrics", "lrc", "text", "data", "result").iterator();
            do {
                if (!it2.hasNext()) {
                    strB = null;
                    break;
                }
                JsonElement jsonElement2 = (JsonElement) ((JsonObject) jsonElement).get(it2.next());
                strB = jsonElement2 != null ? b(jsonElement2) : null;
            } while (strB == null);
            if (strB != null) {
                return strB;
            }
            Iterator<T> it3 = ((JsonObject) jsonElement).values().iterator();
            while (it3.hasNext()) {
                String strB3 = b((JsonElement) it3.next());
                if (strB3 != null) {
                    return strB3;
                }
            }
        }
        return null;
    }

    public static int d(LastWaveLyricsSearchItem lastWaveLyricsSearchItem, String str, String str2, Long l) {
        int i;
        String name = lastWaveLyricsSearchItem.getName();
        String str3 = VideoStream.RESOLUTION_UNKNOWN;
        if (name == null) {
            name = VideoStream.RESOLUTION_UNKNOWN;
        }
        int iF = f(name, str);
        String artistName = lastWaveLyricsSearchItem.getArtistName();
        if (artistName != null) {
            str3 = artistName;
        }
        int iA = a(str3, str2) + iF;
        Long durationInMillis = lastWaveLyricsSearchItem.getDurationInMillis();
        if (l == null || l.longValue() <= 0 || durationInMillis == null || durationInMillis.longValue() <= 0) {
            return iA;
        }
        long jAbs = Math.abs(durationInMillis.longValue() - l.longValue());
        if (0 > jAbs || jAbs >= 3001) {
            i = (3001 > jAbs || jAbs >= 6001) ? 0 : 1;
        } else {
            i = 3;
        }
        return iA + i;
    }

    public static int f(String str, String str2) {
        wv3.Companion.getClass();
        String strC = uv3.c(str);
        String strC2 = uv3.c(str2);
        if (dw6.C(strC, strC2, true)) {
            return 3;
        }
        return uv3.g(strC, strC2) ? 1 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, dy0 dy0Var) {
        ch3 ch3Var;
        if (dy0Var instanceof ch3) {
            ch3Var = (ch3) dy0Var;
            int i = ch3Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ch3Var.n = i - Integer.MIN_VALUE;
            } else {
                ch3Var = new ch3(this, dy0Var);
            }
        } else {
            ch3Var = new ch3(this, dy0Var);
        }
        Object objS = ch3Var.i;
        int i2 = ch3Var.n;
        pt1 pt1Var = pt1.i;
        zz2 zz2VarC = null;
        try {
            if (i2 == 0) {
                mt.R(objS);
                String strL = oj5.l(wv6.L0("https://lyricify-backend-for-lastwave.amanraajaryan.workers.dev", '/'), "/search");
                try {
                    yz2 yz2Var = new yz2();
                    yz2Var.e(null, strL);
                    zz2VarC = yz2Var.c();
                } catch (IllegalArgumentException unused) {
                }
                if (zz2VarC != null) {
                    yz2 yz2VarF = zz2VarC.f();
                    yz2VarF.b("q", wv6.I0(str).toString());
                    zz2 zz2VarC2 = yz2VarF.c();
                    xn0 xn0Var = new xn0((byte) 6);
                    xn0Var.m = zz2VarC2;
                    xn0Var.A("X-Lyrics-Token", "lyrics-for-lustwave-native");
                    xn0Var.A("User-Agent", "LastWave-Android/1.0");
                    xn0Var.A("Accept", "application/json");
                    xn0Var.u();
                    vn vnVarM = xn0Var.m();
                    hw4 hw4Var = this.a;
                    hw4Var.getClass();
                    yp5 yp5Var = new yp5(hw4Var, vnVarM);
                    ch3Var.n = 1;
                    objS = y91.s(yp5Var, ch3Var);
                    vz0 vz0Var = vz0.i;
                    if (objS == vz0Var) {
                        return vz0Var;
                    }
                }
                return pt1Var;
            }
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objS);
            String str2 = (String) objS;
            if (str2 != null) {
                try {
                    return (List) this.b.b(new ArrayListSerializer(LastWaveLyricsSearchItem.Companion.serializer()), str2);
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused2) {
                    return pt1Var;
                }
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused3) {
        }
        return pt1Var;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:107:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x011b A[EDGE_INSN: B:120:0x011b->B:61:0x011b BREAK  A[LOOP:1: B:52:0x00f5->B:122:0x00f5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:57:0x010d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0123  */
    /* JADX WARN: Code duplicated, block: B:71:0x0136  */
    /* JADX WARN: Code duplicated, block: B:77:0x0155 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x0177  */
    /* JADX WARN: Code duplicated, block: B:82:0x017f  */
    /* JADX WARN: Code duplicated, block: B:86:0x018a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0190  */
    /* JADX WARN: Code duplicated, block: B:92:0x0198  */
    /* JADX WARN: Code duplicated, block: B:94:0x019f  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a6  */
    public final Object e(dy0 dy0Var, Integer num, String str, String str2, String str3) {
        dh3 dh3Var;
        String str4;
        String str5;
        Integer num2;
        Collection collection;
        String str6;
        String str7;
        String str8;
        String str9;
        List list;
        Long l;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it;
        boolean zHasNext;
        String str10;
        LastWaveLyricsSearchItem lastWaveLyricsSearchItem;
        String name;
        String name2;
        String artistName;
        String name3;
        Iterator it2;
        Object next;
        LastWaveLyricsSearchItem lastWaveLyricsSearchItem2;
        Object next2;
        String name4;
        String str11 = str;
        if (dy0Var instanceof dh3) {
            dh3Var = (dh3) dy0Var;
            int i = dh3Var.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                dh3Var.r = i - Integer.MIN_VALUE;
            } else {
                dh3Var = new dh3(this, dy0Var);
            }
        } else {
            dh3Var = new dh3(this, dy0Var);
        }
        Object objC = dh3Var.p;
        int i2 = dh3Var.r;
        Object obj = vz0.i;
        if (i2 == 0) {
            mt.R(objC);
            String strA = !wv6.f0(str2) ? g21.A(str11, Stream.ID_UNKNOWN, str2) : str11;
            dh3Var.i = str11;
            dh3Var.m = str2;
            dh3Var.n = num;
            str4 = str3;
            dh3Var.o = str4;
            dh3Var.r = 1;
            objC = c(strA, dh3Var);
            if (objC != obj) {
                str5 = str2;
                num2 = num;
            }
            return obj;
        }
        if (i2 == 1) {
            String str12 = dh3Var.o;
            num2 = dh3Var.n;
            str5 = dh3Var.m;
            String str13 = dh3Var.i;
            mt.R(objC);
            str4 = str12;
            str11 = str13;
        } else {
            if (i2 != 2) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str7 = dh3Var.o;
            num2 = dh3Var.n;
            str5 = dh3Var.m;
            str6 = dh3Var.i;
            mt.R(objC);
        }
        collection = (List) objC;
        str4 = str7;
        str11 = str6;
        str8 = str11;
        str9 = str5;
        list = (List) collection;
        if (!list.isEmpty()) {
            if (num2 == null) {
                l = null;
            } else {
                if (num2.intValue() <= 0) {
                    num2 = null;
                }
                if (num2 != null) {
                    l = new Long(((long) num2.intValue()) * 1000);
                } else {
                    l = null;
                }
            }
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!wv6.f0(((LastWaveLyricsSearchItem) obj2).getId())) {
                    arrayList.add(obj2);
                }
            }
            arrayList2 = new ArrayList();
            it = arrayList.iterator();
            while (true) {
                zHasNext = it.hasNext();
                str10 = VideoStream.RESOLUTION_UNKNOWN;
                if (zHasNext) {
                    break;
                }
                next2 = it.next();
                uv3 uv3Var = wv3.Companion;
                name4 = ((LastWaveLyricsSearchItem) next2).getName();
                if (name4 != null) {
                    str10 = name4;
                }
                uv3Var.getClass();
                if (uv3.e(str8, str10)) {
                    arrayList2.add(next2);
                }
            }
            if (!arrayList2.isEmpty()) {
                if (str4 != null && !wv6.f0(str4)) {
                    it2 = arrayList2.iterator();
                    do {
                        if (it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!dw6.C(((LastWaveLyricsSearchItem) next).getIsrc(), wv6.I0(str4).toString(), true));
                    lastWaveLyricsSearchItem2 = (LastWaveLyricsSearchItem) next;
                    if (lastWaveLyricsSearchItem2 != null) {
                        return lastWaveLyricsSearchItem2;
                    }
                }
                lastWaveLyricsSearchItem = (LastWaveLyricsSearchItem) on0.x0(arrayList2, kh7.m(new qj((Object) this, (Object) str8, (Object) str9, (Object) l, (byte) 5), new g32(this, l, (byte) 14)));
                if (lastWaveLyricsSearchItem != null) {
                    uv3 uv3Var2 = wv3.Companion;
                    name = lastWaveLyricsSearchItem.getName();
                    if (name == null) {
                        name = VideoStream.RESOLUTION_UNKNOWN;
                    }
                    uv3Var2.getClass();
                    if (uv3.e(str8, name)) {
                        name2 = lastWaveLyricsSearchItem.getName();
                        if (name2 == null) {
                            name2 = VideoStream.RESOLUTION_UNKNOWN;
                        }
                        if (f(name2, str8) > 0) {
                            if (wv6.f0(str9)) {
                                name3 = lastWaveLyricsSearchItem.getName();
                                if (name3 != null) {
                                    str10 = name3;
                                }
                                if (f(str10, str8) >= 3 && d(lastWaveLyricsSearchItem, str8, str9, l) >= 1) {
                                    return lastWaveLyricsSearchItem;
                                }
                            } else {
                                artistName = lastWaveLyricsSearchItem.getArtistName();
                                if (artistName != null) {
                                    str10 = artistName;
                                }
                                if (a(str10, str9) > 0 && d(lastWaveLyricsSearchItem, str8, str9, l) >= 3) {
                                    return lastWaveLyricsSearchItem;
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
        collection = (Collection) objC;
        if (collection.isEmpty()) {
            if (!wv6.f0(str5)) {
                dh3Var.i = str11;
                dh3Var.m = str5;
                dh3Var.n = num2;
                dh3Var.o = str4;
                dh3Var.r = 2;
                objC = c(str11, dh3Var);
                if (objC != obj) {
                    str6 = str11;
                    str7 = str4;
                    collection = (List) objC;
                    str4 = str7;
                    str11 = str6;
                }
                return obj;
            }
            collection = pt1.i;
        }
        str8 = str11;
        str9 = str5;
        list = (List) collection;
        if (!list.isEmpty()) {
            if (num2 == null) {
                l = null;
            } else {
                if (num2.intValue() <= 0) {
                    num2 = null;
                }
                if (num2 != null) {
                    l = new Long(((long) num2.intValue()) * 1000);
                } else {
                    l = null;
                }
            }
            arrayList = new ArrayList();
            while (r0.hasNext()) {
                if (!wv6.f0(((LastWaveLyricsSearchItem) obj2).getId())) {
                    arrayList.add(obj2);
                }
            }
            arrayList2 = new ArrayList();
            it = arrayList.iterator();
            while (true) {
                zHasNext = it.hasNext();
                str10 = VideoStream.RESOLUTION_UNKNOWN;
                if (zHasNext) {
                    break;
                    break;
                }
                next2 = it.next();
                uv3 uv3Var3 = wv3.Companion;
                name4 = ((LastWaveLyricsSearchItem) next2).getName();
                if (name4 != null) {
                    str10 = name4;
                }
                uv3Var3.getClass();
                if (uv3.e(str8, str10)) {
                    arrayList2.add(next2);
                }
            }
            if (!arrayList2.isEmpty()) {
                if (str4 != null) {
                    it2 = arrayList2.iterator();
                    do {
                        if (it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!dw6.C(((LastWaveLyricsSearchItem) next).getIsrc(), wv6.I0(str4).toString(), true));
                    lastWaveLyricsSearchItem2 = (LastWaveLyricsSearchItem) next;
                    if (lastWaveLyricsSearchItem2 != null) {
                        return lastWaveLyricsSearchItem2;
                    }
                }
                lastWaveLyricsSearchItem = (LastWaveLyricsSearchItem) on0.x0(arrayList2, kh7.m(new qj((Object) this, (Object) str8, (Object) str9, (Object) l, (byte) 5), new g32(this, l, (byte) 14)));
                if (lastWaveLyricsSearchItem != null) {
                    uv3 uv3Var4 = wv3.Companion;
                    name = lastWaveLyricsSearchItem.getName();
                    if (name == null) {
                        name = VideoStream.RESOLUTION_UNKNOWN;
                    }
                    uv3Var4.getClass();
                    if (uv3.e(str8, name)) {
                        name2 = lastWaveLyricsSearchItem.getName();
                        if (name2 == null) {
                            name2 = VideoStream.RESOLUTION_UNKNOWN;
                        }
                        if (f(name2, str8) > 0) {
                            if (wv6.f0(str9)) {
                                name3 = lastWaveLyricsSearchItem.getName();
                                if (name3 != null) {
                                    str10 = name3;
                                }
                                if (f(str10, str8) >= 3) {
                                    return lastWaveLyricsSearchItem;
                                }
                            } else {
                                artistName = lastWaveLyricsSearchItem.getArtistName();
                                if (artistName != null) {
                                    str10 = artistName;
                                }
                                if (a(str10, str9) > 0) {
                                    return lastWaveLyricsSearchItem;
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }
}
