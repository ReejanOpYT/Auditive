package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class n56 {
    private static final j56 Companion = new j56();
    public final lg3 a;
    public final vb6 b;
    public final o63 c;
    public final hw4 d;
    public final rd3 e;
    public final tc f;
    public final Object g;

    static {
        Pattern.compile("\\s*[\\[(][^)\\]]*\\b(?:official|video|audio|lyrics?|cover|karaoke|remaster(?:ed)?|live|version|edit|mix|slowed|reverb)[^)\\]]*[])]", nb1.o(2)).getClass();
        Pattern.compile("[^\\p{L}\\p{N}]+").getClass();
    }

    public n56(lg3 lg3Var, vb6 vb6Var, o63 o63Var, fu5 fu5Var, hw4 hw4Var) {
        lg3Var.getClass();
        vb6Var.getClass();
        o63Var.getClass();
        fu5Var.getClass();
        hw4Var.getClass();
        this.a = lg3Var;
        this.b = vb6Var;
        this.c = o63Var;
        this.d = hw4Var;
        this.e = y81.m(new b26((byte) 26));
        this.f = new tc(80, 0.75f, true, (byte) 6);
        this.g = new Object();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, pt1] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.ArrayList] */
    public final Object a(String str, String str2, dy0 dy0Var) throws IOException {
        k56 k56Var;
        JsonElement jsonElement;
        ?? D;
        Object objPrevious;
        String content;
        JsonElement jsonElement2;
        String content2;
        if (dy0Var instanceof k56) {
            k56Var = (k56) dy0Var;
            int i = k56Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                k56Var.n = i - Integer.MIN_VALUE;
            } else {
                k56Var = new k56(this, dy0Var);
            }
        } else {
            k56Var = new k56(this, dy0Var);
        }
        Object objA = k56Var.i;
        int i2 = k56Var.n;
        if (i2 == 0) {
            mt.R(objA);
            Map<String, String> mapL = r04.L(new Pair("method", "user.getinfo"), new Pair("user", wv6.I0(str2).toString()), new Pair("api_key", str), new Pair("format", "json"));
            k56Var.n = 1;
            objA = this.a.a(mapL, k56Var);
            vz0 vz0Var = vz0.i;
            if (objA == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objA);
        }
        sw5 sw5Var = (sw5) objA;
        vw5 vw5Var = (vw5) sw5Var.b;
        ?? r3 = pt1.i;
        if (vw5Var != null) {
            String strN = vw5Var.n();
            if (sw5Var.a.h() && (jsonElement = (JsonElement) kd3.h(this.e.d(strN)).get((Object) "user")) != null) {
                JsonObject jsonObjectH = kd3.h(jsonElement);
                Object obj = jsonObjectH.get((Object) "name");
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                String content3 = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
                String str3 = content3 == null ? VideoStream.RESOLUTION_UNKNOWN : content3;
                if (!wv6.f0(str3)) {
                    Object obj2 = (JsonElement) jsonObjectH.get((Object) "image");
                    if (obj2 == null) {
                        D = 0;
                    } else if (obj2 instanceof JsonArray) {
                        D = new ArrayList();
                        for (JsonElement jsonElement3 : (Iterable) obj2) {
                            JsonObject jsonObject = jsonElement3 instanceof JsonObject ? (JsonObject) jsonElement3 : null;
                            if (jsonObject != null) {
                                D.add(jsonObject);
                            }
                        }
                    } else {
                        D = obj2 instanceof JsonObject ? o90.D(obj2) : r3;
                    }
                    if (D != 0) {
                        r3 = D;
                    }
                    ListIterator listIterator = r3.listIterator(r3.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            objPrevious = null;
                            break;
                        }
                        objPrevious = listIterator.previous();
                        Object obj3 = ((JsonObject) objPrevious).get((Object) "#text");
                        JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                        if (jsonPrimitive2 != null && (content2 = jsonPrimitive2.getContent()) != null && (!wv6.f0(content2))) {
                            break;
                        }
                    }
                    JsonObject jsonObject2 = (JsonObject) objPrevious;
                    if (jsonObject2 == null || (jsonElement2 = (JsonElement) jsonObject2.get((Object) "#text")) == null) {
                        content = null;
                    } else {
                        JsonPrimitive jsonPrimitive3 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                        content = jsonPrimitive3 != null ? jsonPrimitive3.getContent() : null;
                    }
                    Object obj4 = jsonObjectH.get((Object) "realname");
                    JsonPrimitive jsonPrimitive4 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                    String content4 = jsonPrimitive4 != null ? jsonPrimitive4.getContent() : null;
                    Object obj5 = jsonObjectH.get((Object) "playcount");
                    JsonPrimitive jsonPrimitive5 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                    String content5 = jsonPrimitive5 != null ? jsonPrimitive5.getContent() : null;
                    String str4 = (content4 == null || wv6.f0(content4)) ? null : content4;
                    Object obj6 = jsonObjectH.get((Object) "url");
                    JsonPrimitive jsonPrimitive6 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
                    String content6 = jsonPrimitive6 != null ? jsonPrimitive6.getContent() : null;
                    return o90.D(new o56(str3, str4, content6 == null ? VideoStream.RESOLUTION_UNKNOWN : content6, content5, content, null, null, null, 224));
                }
            }
        }
        return r3;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0283  */
    /* JADX WARN: Code duplicated, block: B:111:0x0290 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:117:0x0286 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0279 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0264 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:59:0x0129  */
    /* JADX WARN: Code duplicated, block: B:61:0x0137  */
    /* JADX WARN: Code duplicated, block: B:63:0x013d  */
    /* JADX WARN: Code duplicated, block: B:64:0x013f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0145  */
    /* JADX WARN: Code duplicated, block: B:78:0x019b A[LOOP:2: B:76:0x0195->B:78:0x019b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f6 A[LOOP:3: B:84:0x01f0->B:86:0x01f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x023d A[LOOP:4: B:92:0x0237->B:94:0x023d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x026a  */
    public final Object b(h66 h66Var, String str, dy0 dy0Var) {
        l56 l56Var;
        String str2;
        String str3;
        String str4;
        ArrayList arrayList;
        Iterable iterable;
        String str5;
        String str6;
        String str7;
        String str8;
        ArrayList arrayList2;
        if (dy0Var instanceof l56) {
            l56Var = (l56) dy0Var;
            int i = l56Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                l56Var.p = i - Integer.MIN_VALUE;
            } else {
                l56Var = new l56(this, dy0Var);
            }
        } else {
            l56Var = new l56(this, dy0Var);
        }
        Object objA = l56Var.n;
        Object obj = vz0.i;
        switch (l56Var.p) {
            case 0:
                mt.R(objA);
                String string = wv6.I0(str).toString();
                if (wv6.f0(string)) {
                    return pt1.i;
                }
                String strName = h66Var.name();
                String lowerCase = string.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                String str9 = strName + ":" + lowerCase;
                synchronized (this.g) {
                    List list = (List) this.f.get(str9);
                    if (list != null) {
                        return list;
                    }
                    int iOrdinal = h66Var.ordinal();
                    if (iOrdinal == 0) {
                        o63 o63Var = this.c;
                        l56Var.i = null;
                        l56Var.m = str9;
                        l56Var.p = 1;
                        Object objU0 = o63.u0(o63Var, string, 0, l56Var, 6);
                        if (objU0 != obj) {
                            str2 = str9;
                            objA = objU0;
                            Iterable<kw7> iterable2 = (Iterable) objA;
                            arrayList = new ArrayList(pn0.S(iterable2, 10));
                            for (kw7 kw7Var : iterable2) {
                                String str10 = kw7Var.b;
                                String str11 = kw7Var.c;
                                String str12 = kw7Var.e;
                                String str13 = kw7Var.d;
                                String str14 = kw7Var.a;
                                arrayList.add(new o56(str10, str11, null, null, str12, str13, str14, str14, 12));
                            }
                            str3 = str2;
                            iterable = arrayList;
                            arrayList2 = new ArrayList();
                            for (Object obj2 : iterable) {
                                if (!wv6.f0(((o56) obj2).a)) {
                                    arrayList2.add(obj2);
                                }
                            }
                            if (arrayList2.isEmpty()) {
                                return arrayList2;
                            }
                            synchronized (this.g) {
                                this.f.put(str3, arrayList2);
                                return arrayList2;
                            }
                        }
                    } else if (iOrdinal == 1) {
                        o63 o63Var2 = this.c;
                        l56Var.i = null;
                        l56Var.m = str9;
                        l56Var.p = 2;
                        Set set = o63.s;
                        o63Var2.getClass();
                        jw7 jw7Var = jw7.i;
                        n91 n91Var = wg1.a;
                        Object objX0 = ua3.x0(e81.n, new k63(string, o63Var2, 30, jw7Var, "EgWKAQIgAWoKEAkQBRAKEAMQBA==", null), l56Var);
                        if (objX0 != obj) {
                            str2 = str9;
                            objA = objX0;
                            Iterable<iw7> iterable3 = (Iterable) objA;
                            arrayList = new ArrayList(pn0.S(iterable3, 10));
                            for (iw7 iw7Var : iterable3) {
                                arrayList.add(new o56(iw7Var.b, null, null, null, iw7Var.g, iw7Var.d, null, iw7Var.e, 78));
                            }
                            str3 = str2;
                            iterable = arrayList;
                            arrayList2 = new ArrayList();
                            while (r1.hasNext()) {
                                if (!wv6.f0(((o56) obj2).a)) {
                                    arrayList2.add(obj2);
                                }
                            }
                            if (arrayList2.isEmpty()) {
                                return arrayList2;
                            }
                            synchronized (this.g) {
                                this.f.put(str3, arrayList2);
                                return arrayList2;
                            }
                        }
                    } else if (iOrdinal == 2) {
                        o63 o63Var3 = this.c;
                        l56Var.i = null;
                        l56Var.m = str9;
                        l56Var.p = 3;
                        Set set2 = o63.s;
                        o63Var3.getClass();
                        jw7 jw7Var2 = jw7.m;
                        n91 n91Var2 = wg1.a;
                        Object objX1 = ua3.x0(e81.n, new k63(string, o63Var3, 30, jw7Var2, "EgWKAQIYAWoKEAkQBRAKEAMQBA==", null), l56Var);
                        if (objX1 != obj) {
                            str2 = str9;
                            objA = objX1;
                            Iterable<iw7> iterable4 = (Iterable) objA;
                            arrayList = new ArrayList(pn0.S(iterable4, 10));
                            for (iw7 iw7Var2 : iterable4) {
                                arrayList.add(new o56(iw7Var2.b, iw7Var2.c, null, null, iw7Var2.g, iw7Var2.d, null, iw7Var2.e, 76));
                            }
                            str3 = str2;
                            iterable = arrayList;
                            arrayList2 = new ArrayList();
                            while (r1.hasNext()) {
                                if (!wv6.f0(((o56) obj2).a)) {
                                    arrayList2.add(obj2);
                                }
                            }
                            if (arrayList2.isEmpty()) {
                                return arrayList2;
                            }
                            synchronized (this.g) {
                                this.f.put(str3, arrayList2);
                                return arrayList2;
                            }
                        }
                    } else if (iOrdinal == 3) {
                        o63 o63Var4 = this.c;
                        l56Var.i = null;
                        l56Var.m = str9;
                        l56Var.p = 4;
                        Set set3 = o63.s;
                        o63Var4.getClass();
                        n91 n91Var3 = wg1.a;
                        Object objX2 = ua3.x0(e81.n, new b53(string, o63Var4, (cy0) null), l56Var);
                        if (objX2 != obj) {
                            str2 = str9;
                            objA = objX2;
                            Iterable<ex7> iterable5 = (Iterable) objA;
                            arrayList = new ArrayList(pn0.S(iterable5, 10));
                            for (ex7 ex7Var : iterable5) {
                                String str15 = ex7Var.b;
                                str5 = ex7Var.c;
                                String str16 = ex7Var.e;
                                if (str5 == null) {
                                    str6 = "YouTube Music playlist";
                                } else {
                                    if (wv6.f0(str5)) {
                                        str6 = null;
                                    } else {
                                        str6 = str5;
                                    }
                                    if (str6 == null) {
                                        str6 = "YouTube Music playlist";
                                    }
                                }
                                arrayList.add(new o56(str15, str5, null, null, str16, str6, null, ex7Var.a, 76));
                            }
                            str3 = str2;
                            iterable = arrayList;
                            arrayList2 = new ArrayList();
                            while (r1.hasNext()) {
                                if (!wv6.f0(((o56) obj2).a)) {
                                    arrayList2.add(obj2);
                                }
                            }
                            if (arrayList2.isEmpty()) {
                                return arrayList2;
                            }
                            synchronized (this.g) {
                                this.f.put(str3, arrayList2);
                                return arrayList2;
                            }
                        }
                    } else {
                        if (iOrdinal != 4) {
                            ed0.b();
                            return null;
                        }
                        rp5 rp5Var = this.b.b;
                        l56Var.i = string;
                        l56Var.m = str9;
                        l56Var.p = 5;
                        Object objV = be1.V(rp5Var, l56Var);
                        if (objV != obj) {
                            str3 = str9;
                            objA = objV;
                            str4 = string;
                            str7 = ((za6) objA).a;
                            if (!wv6.f0(str7)) {
                                iterable = pt1.i;
                            } else {
                                l56Var.i = null;
                                l56Var.m = str3;
                                l56Var.p = 6;
                                objA = a(str7, str4, l56Var);
                                if (objA != obj) {
                                    str8 = str3;
                                    iterable = (List) objA;
                                    str3 = str8;
                                }
                            }
                            arrayList2 = new ArrayList();
                            while (r1.hasNext()) {
                                if (!wv6.f0(((o56) obj2).a)) {
                                    arrayList2.add(obj2);
                                }
                            }
                            if (arrayList2.isEmpty()) {
                                return arrayList2;
                            }
                            synchronized (this.g) {
                                this.f.put(str3, arrayList2);
                            }
                            return arrayList2;
                        }
                    }
                    return obj;
                }
            case 1:
                str2 = l56Var.m;
                mt.R(objA);
                Iterable<kw7> iterable6 = (Iterable) objA;
                arrayList = new ArrayList(pn0.S(iterable6, 10));
                while (r1.hasNext()) {
                    String str17 = kw7Var.b;
                    String str18 = kw7Var.c;
                    String str19 = kw7Var.e;
                    String str110 = kw7Var.d;
                    String str111 = kw7Var.a;
                    arrayList.add(new o56(str17, str18, null, null, str19, str110, str111, str111, 12));
                }
                str3 = str2;
                iterable = arrayList;
                arrayList2 = new ArrayList();
                while (r1.hasNext()) {
                    if (!wv6.f0(((o56) obj2).a)) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.isEmpty()) {
                    return arrayList2;
                }
                synchronized (this.g) {
                    this.f.put(str3, arrayList2);
                    return arrayList2;
                }
            case 2:
                str2 = l56Var.m;
                mt.R(objA);
                Iterable<iw7> iterable7 = (Iterable) objA;
                arrayList = new ArrayList(pn0.S(iterable7, 10));
                while (r1.hasNext()) {
                    arrayList.add(new o56(iw7Var.b, null, null, null, iw7Var.g, iw7Var.d, null, iw7Var.e, 78));
                }
                str3 = str2;
                iterable = arrayList;
                arrayList2 = new ArrayList();
                while (r1.hasNext()) {
                    if (!wv6.f0(((o56) obj2).a)) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.isEmpty()) {
                    return arrayList2;
                }
                synchronized (this.g) {
                    this.f.put(str3, arrayList2);
                    return arrayList2;
                }
            case 3:
                str2 = l56Var.m;
                mt.R(objA);
                Iterable<iw7> iterable8 = (Iterable) objA;
                arrayList = new ArrayList(pn0.S(iterable8, 10));
                while (r1.hasNext()) {
                    arrayList.add(new o56(iw7Var2.b, iw7Var2.c, null, null, iw7Var2.g, iw7Var2.d, null, iw7Var2.e, 76));
                }
                str3 = str2;
                iterable = arrayList;
                arrayList2 = new ArrayList();
                while (r1.hasNext()) {
                    if (!wv6.f0(((o56) obj2).a)) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.isEmpty()) {
                    return arrayList2;
                }
                synchronized (this.g) {
                    this.f.put(str3, arrayList2);
                    return arrayList2;
                }
            case 4:
                str2 = l56Var.m;
                mt.R(objA);
                Iterable<ex7> iterable9 = (Iterable) objA;
                arrayList = new ArrayList(pn0.S(iterable9, 10));
                while (r1.hasNext()) {
                    String str112 = ex7Var.b;
                    str5 = ex7Var.c;
                    String str113 = ex7Var.e;
                    if (str5 == null) {
                        str6 = "YouTube Music playlist";
                    } else {
                        if (wv6.f0(str5)) {
                            str6 = str5;
                        } else {
                            str6 = null;
                        }
                        if (str6 == null) {
                            str6 = "YouTube Music playlist";
                        }
                    }
                    arrayList.add(new o56(str112, str5, null, null, str113, str6, null, ex7Var.a, 76));
                }
                str3 = str2;
                iterable = arrayList;
                arrayList2 = new ArrayList();
                while (r1.hasNext()) {
                    if (!wv6.f0(((o56) obj2).a)) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.isEmpty()) {
                    return arrayList2;
                }
                synchronized (this.g) {
                    this.f.put(str3, arrayList2);
                    return arrayList2;
                }
            case 5:
                str3 = l56Var.m;
                str4 = l56Var.i;
                mt.R(objA);
                str7 = ((za6) objA).a;
                if (!wv6.f0(str7)) {
                    l56Var.i = null;
                    l56Var.m = str3;
                    l56Var.p = 6;
                    objA = a(str7, str4, l56Var);
                    if (objA != obj) {
                        str8 = str3;
                        iterable = (List) objA;
                        str3 = str8;
                    }
                    return obj;
                }
                iterable = pt1.i;
                arrayList2 = new ArrayList();
                while (r1.hasNext()) {
                    if (!wv6.f0(((o56) obj2).a)) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.isEmpty()) {
                    return arrayList2;
                }
                synchronized (this.g) {
                    this.f.put(str3, arrayList2);
                    return arrayList2;
                }
            case 6:
                str8 = l56Var.m;
                mt.R(objA);
                iterable = (List) objA;
                str3 = str8;
                arrayList2 = new ArrayList();
                while (r1.hasNext()) {
                    if (!wv6.f0(((o56) obj2).a)) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.isEmpty()) {
                    return arrayList2;
                }
                synchronized (this.g) {
                    this.f.put(str3, arrayList2);
                    return arrayList2;
                }
            default:
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(o56 o56Var, dy0 dy0Var) throws Throwable {
        m56 m56Var;
        List list;
        if (dy0Var instanceof m56) {
            m56Var = (m56) dy0Var;
            int i = m56Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                m56Var.n = i - Integer.MIN_VALUE;
            } else {
                m56Var = new m56(this, dy0Var);
            }
        } else {
            m56Var = new m56(this, dy0Var);
        }
        Object objX0 = m56Var.i;
        int i2 = m56Var.n;
        if (i2 == 0) {
            mt.R(objX0);
            String str = o56Var.h;
            list = null;
            if (str != null) {
                String str2 = !wv6.f0(str) ? str : null;
                if (str2 != null) {
                    m56Var.n = 1;
                    Set set = o63.s;
                    o63 o63Var = this.c;
                    o63Var.getClass();
                    n91 n91Var = wg1.a;
                    objX0 = ua3.x0(e81.n, new o9((Object) str2, (Object) o63Var, (Object) list, (Object) list, (cy0) null, (byte) 13), m56Var);
                    vz0 vz0Var = vz0.i;
                    if (objX0 == vz0Var) {
                        return vz0Var;
                    }
                }
            }
            if (list == null) {
                return pt1.i;
            }
            return list;
        }
        if (i2 != 1) {
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mt.R(objX0);
        list = (List) objX0;
        if (list == null) {
            return pt1.i;
        }
        return list;
    }
}
