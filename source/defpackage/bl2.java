package defpackage;

import java.io.Serializable;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.schabi.newpipe.extractor.stream.Stream;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bl2 {
    public static final wk2 Companion = new wk2();
    public static final gt5 c = new gt5("\\s*[-–—:]\\s*");
    public static final gt5 d = new gt5("[♪♫★☆【】《》「」~_]");
    public static final gt5 e = new gt5("(?i)\\b(?:prod(?:uced)?\\.?(?:\\s+by)?)\\s+.*$");
    public static final gt5 f;
    public static final gt5 g;
    public static final gt5 h;
    public static final gt5 i;
    public static final gt5 j;
    public static final gt5 k;
    public final hw4 a;
    public final rd3 b;

    static {
        ht5 ht5Var = ht5.IGNORE_CASE;
        f = new gt5("\\s*[(\\[]\\s*(?:from|feat\\.?|ft\\.?|featuring|with|prod\\.?|produced by|official|lyrical|video|audio|remix|music video|visualizer|mv|hd|4k|hq|full song)[^)\\]]*[)\\]]|\\s*\\b(?:official\\s+(?:music\\s+)?(?:video|audio)|lyrical(?:\\s+video)?|full\\s+song|4k\\s+video|hd\\s+video|music\\s+video)\\b", ht5Var);
        g = new gt5("\\s*[\\(\\[].*?[\\)\\]]");
        h = new gt5("[^\\p{L}\\p{N}\\s]");
        i = new gt5("\\s+");
        j = new gt5("\\d*You might also like", ht5Var);
        k = new gt5("\\d*Embed\\s*$", ht5Var);
    }

    public bl2(hw4 hw4Var) {
        hw4Var.getClass();
        this.a = hw4Var;
        this.b = y81.m(new l32((byte) 12));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b6  */
    public static JsonObject a(String str, String str2, ArrayList arrayList) {
        Object next;
        String lowerCase;
        String lowerCase2;
        int i2;
        Pair pair;
        if (!arrayList.isEmpty()) {
            Locale locale = Locale.ROOT;
            String lowerCase3 = str.toLowerCase(locale);
            lowerCase3.getClass();
            String lowerCase4 = str2.toLowerCase(locale);
            lowerCase4.getClass();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                JsonObject jsonObject = (JsonObject) it.next();
                JsonElement jsonElement = (JsonElement) jsonObject.get((Object) "title");
                String str3 = VideoStream.RESOLUTION_UNKNOWN;
                if (jsonElement != null) {
                    JsonPrimitive jsonPrimitiveI = kd3.i(jsonElement);
                    String content = jsonPrimitiveI instanceof JsonNull ? null : jsonPrimitiveI.getContent();
                    if (content != null) {
                        lowerCase = content.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                    } else {
                        lowerCase = VideoStream.RESOLUTION_UNKNOWN;
                    }
                } else {
                    lowerCase = VideoStream.RESOLUTION_UNKNOWN;
                }
                JsonElement jsonElement2 = (JsonElement) jsonObject.get((Object) "artist_names");
                if (jsonElement2 != null) {
                    JsonPrimitive jsonPrimitiveI2 = kd3.i(jsonElement2);
                    String content2 = jsonPrimitiveI2 instanceof JsonNull ? null : jsonPrimitiveI2.getContent();
                    if (content2 != null) {
                        lowerCase2 = content2.toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                    } else {
                        lowerCase2 = VideoStream.RESOLUTION_UNKNOWN;
                    }
                } else {
                    lowerCase2 = VideoStream.RESOLUTION_UNKNOWN;
                }
                boolean z = !wv6.f0(lowerCase3) && (lowerCase.equals(lowerCase3) || wv6.P(lowerCase, lowerCase3, false) || wv6.P(lowerCase3, lowerCase, false));
                boolean z2 = !wv6.f0(lowerCase4) && (lowerCase2.equals(lowerCase4) || wv6.P(lowerCase2, lowerCase4, false) || wv6.P(lowerCase4, lowerCase2, false));
                if (z || z2) {
                    if (lowerCase.equals(lowerCase3)) {
                        i2 = 50;
                    } else {
                        i2 = z ? 25 : 0;
                    }
                    if (z2) {
                        i2 += lowerCase2.equals(lowerCase4) ? 40 : 20;
                    }
                    JsonElement jsonElement3 = (JsonElement) jsonObject.get((Object) "path");
                    if (jsonElement3 != null) {
                        JsonPrimitive jsonPrimitiveI3 = kd3.i(jsonElement3);
                        String content3 = jsonPrimitiveI3 instanceof JsonNull ? null : jsonPrimitiveI3.getContent();
                        if (content3 != null) {
                            str3 = content3;
                        }
                    }
                    if (wv6.P(str3, "translation", true) && !wv6.P(lowerCase3, "translation", false)) {
                        i2 -= 30;
                    }
                    if (wv6.P(str3, "türkçe", true) || wv6.P(str3, "polskie-tlumaczenie", true)) {
                        i2 -= 40;
                    }
                    if (wv6.P(str3, "tracklist", true) || wv6.P(str3, "album-art", true)) {
                        i2 -= 50;
                    }
                    if (i2 <= 0) {
                        pair = null;
                    } else {
                        pair = new Pair(jsonObject, Integer.valueOf(i2));
                    }
                } else {
                    pair = null;
                }
                if (pair != null) {
                    arrayList2.add(pair);
                }
            }
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    int iIntValue = ((Number) ((Pair) next).m).intValue();
                    do {
                        Object next2 = it2.next();
                        int iIntValue2 = ((Number) ((Pair) next2).m).intValue();
                        if (iIntValue < iIntValue2) {
                            next = next2;
                            iIntValue = iIntValue2;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next = null;
            }
            Pair pair2 = (Pair) next;
            if (pair2 != null) {
                return (JsonObject) pair2.i;
            }
        }
        return null;
    }

    public static String b(String str) {
        String string = wv6.I0(i.g(wv6.D0(e.g(f.g(d.g(str, Stream.ID_UNKNOWN), Stream.ID_UNKNOWN), Stream.ID_UNKNOWN), " | "), Stream.ID_UNKNOWN)).toString();
        return wv6.f0(string) ? wv6.I0(str).toString() : string;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, dy0 dy0Var) {
        yk2 yk2Var;
        if (dy0Var instanceof yk2) {
            yk2Var = (yk2) dy0Var;
            int i2 = yk2Var.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yk2Var.n = i2 - Integer.MIN_VALUE;
            } else {
                yk2Var = new yk2(this, dy0Var);
            }
        } else {
            yk2Var = new yk2(this, dy0Var);
        }
        Object objS = yk2Var.i;
        int i3 = yk2Var.n;
        try {
            if (i3 == 0) {
                mt.R(objS);
                xn0 xn0Var = new xn0((byte) 6);
                xn0Var.N(str);
                xn0Var.A("User-Agent", "Auditive");
                xn0Var.A("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,application/json,*/*;q=0.8");
                xn0Var.A("Accept-Language", "en-US,en;q=0.9");
                xn0Var.u();
                vn vnVarM = xn0Var.m();
                hw4 hw4Var = this.a;
                hw4Var.getClass();
                yp5 yp5Var = new yp5(hw4Var, vnVarM);
                yk2Var.n = 1;
                objS = y91.s(yp5Var, yk2Var);
                vz0 vz0Var = vz0.i;
                if (objS == vz0Var) {
                    return vz0Var;
                }
            } else {
                if (i3 != 1) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(objS);
            }
            return (String) objS;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0273  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0212  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:85:0x022e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0233  */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0226, code lost:
    
        if (r15 == r5) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x023b, code lost:
    
        if (r15 == r5) goto L90;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0226 -> B:82:0x0229). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.lang.String r13, java.lang.String r14, defpackage.dy0 r15) {
        /*
            Method dump skipped, instruction units count: 831
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl2.d(java.lang.String, java.lang.String, dy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:69:0x011e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable e(String str, String str2, String str3, dy0 dy0Var) {
        al2 al2Var;
        Serializable dx5Var;
        JsonElement jsonElement;
        JsonElement next;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        String content;
        JsonElement jsonElement5;
        if (dy0Var instanceof al2) {
            al2Var = (al2) dy0Var;
            int i2 = al2Var.p;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                al2Var.p = i2 - Integer.MIN_VALUE;
            } else {
                al2Var = new al2(this, dy0Var);
            }
        } else {
            al2Var = new al2(this, dy0Var);
        }
        Object objC = al2Var.n;
        int i3 = al2Var.p;
        if (i3 == 0) {
            mt.R(objC);
            String strP = gn4.p("https://genius.com/api/search/multi?q=", URLEncoder.encode(str, "UTF-8"));
            al2Var.i = str2;
            al2Var.m = str3;
            al2Var.p = 1;
            objC = c(strP, al2Var);
            vz0 vz0Var = vz0.i;
            if (objC == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i3 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str3 = al2Var.m;
            str2 = al2Var.i;
            mt.R(objC);
        }
        String str4 = (String) objC;
        if (str4 != null) {
            try {
                JsonElement jsonElement6 = (JsonElement) kd3.h(this.b.d(str4)).get((Object) "response");
                if (jsonElement6 != null && (jsonElement = (JsonElement) kd3.h(jsonElement6).get((Object) "sections")) != null) {
                    Iterator<JsonElement> it = kd3.g(jsonElement).iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        JsonElement jsonElement7 = next;
                        JsonObject jsonObject = jsonElement7 instanceof JsonObject ? (JsonObject) jsonElement7 : null;
                        if (jsonObject != null && (jsonElement5 = (JsonElement) jsonObject.get((Object) "type")) != null) {
                            JsonPrimitive jsonPrimitiveI = kd3.i(jsonElement5);
                            content = jsonPrimitiveI instanceof JsonNull ? null : jsonPrimitiveI.getContent();
                        }
                    } while (!ua3.m(content, "song"));
                    JsonElement jsonElement8 = next;
                    if (jsonElement8 != null && (jsonElement2 = (JsonElement) kd3.h(jsonElement8).get((Object) "hits")) != null) {
                        JsonArray jsonArrayG = kd3.g(jsonElement2);
                        ArrayList arrayList = new ArrayList();
                        for (JsonElement jsonElement9 : jsonArrayG) {
                            JsonObject jsonObject2 = jsonElement9 instanceof JsonObject ? (JsonObject) jsonElement9 : null;
                            JsonObject jsonObjectH = (jsonObject2 == null || (jsonElement4 = (JsonElement) jsonObject2.get((Object) "result")) == null) ? null : kd3.h(jsonElement4);
                            if (jsonObjectH != null) {
                                arrayList.add(jsonObjectH);
                            }
                        }
                        JsonObject jsonObjectA = a(str2, str3, arrayList);
                        if (jsonObjectA == null || (jsonElement3 = (JsonElement) jsonObjectA.get((Object) "url")) == null) {
                            dx5Var = null;
                        } else {
                            JsonPrimitive jsonPrimitiveI2 = kd3.i(jsonElement3);
                            if (jsonPrimitiveI2 instanceof JsonNull) {
                                dx5Var = null;
                            } else {
                                dx5Var = jsonPrimitiveI2.getContent();
                            }
                        }
                        if (dx5Var instanceof dx5) {
                            return null;
                        }
                        return dx5Var;
                    }
                }
            } catch (Throwable th) {
                dx5Var = new dx5(th);
            }
        }
        return null;
    }
}
