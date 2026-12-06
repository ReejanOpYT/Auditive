package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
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
public final class qq {
    private static final nq Companion = new nq();
    public static final gt5 d;
    public static final gt5 e;
    public static final gt5 f;
    public static final gt5 g;
    public static final gt5 h;
    public static final gt5 i;
    public final o63 a;
    public final hw4 b;
    public final rd3 c;

    static {
        ht5 ht5Var = ht5.DOT_MATCHES_ALL;
        ht5 ht5Var2 = ht5.IGNORE_CASE;
        d = new gt5("<script[^>]*\\bid\\s*=\\s*[\"']?serialized-server-data[\"']?[^>]*>(.*?)</script>", qr.m0(new ht5[]{ht5Var, ht5Var2}));
        e = new gt5("<script[^>]*\\bid\\s*=\\s*[\"']?schema:music-playlist[\"']?[^>]*>(.*?)</script>", qr.m0(new ht5[]{ht5Var, ht5Var2}));
        f = new gt5("<title[^>]*>(.*?)</title>", qr.m0(new ht5[]{ht5Var, ht5Var2}));
        g = new gt5("\\s+");
        h = new gt5("[\\u200E\\u200F\\u202A-\\u202E\\u2066-\\u2069\\uFEFF]");
        i = new gt5("\\s*[-–—]\\s*(?:Playlist\\s*[-–—]\\s*)?Apple\\s*Music\\s*$", ht5Var2);
    }

    public qq(hw4 hw4Var, o63 o63Var) {
        hw4Var.getClass();
        o63Var.getClass();
        this.a = o63Var;
        gw4 gw4VarA = hw4Var.a();
        gw4VarA.a(20L, TimeUnit.SECONDS);
        this.b = new hw4(gw4VarA);
        this.c = y81.m(new eq((byte) 6));
    }

    public static String a(JsonElement jsonElement) {
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null) {
            return null;
        }
        z33 z33Var = kd3.a;
        if (jsonPrimitive instanceof JsonNull) {
            return null;
        }
        return jsonPrimitive.getContent();
    }

    public static String b(String str) {
        String string = wv6.I0(i.g(wv6.I0(g.g(h.g(str, VideoStream.RESOLUTION_UNKNOWN), Stream.ID_UNKNOWN)).toString(), VideoStream.RESOLUTION_UNKNOWN)).toString();
        return string.length() == 0 ? "Apple Music Playlist" : string;
    }

    public static void c(JsonElement jsonElement, int i2, ArrayList arrayList, HashSet hashSet) {
        if (i2 > 256) {
            return;
        }
        if (!(jsonElement instanceof JsonObject)) {
            if (jsonElement instanceof JsonArray) {
                Iterator<JsonElement> it = ((JsonArray) jsonElement).iterator();
                while (it.hasNext()) {
                    c(it.next(), i2 + 1, arrayList, hashSet);
                }
                return;
            }
            return;
        }
        JsonObject jsonObject = (JsonObject) jsonElement;
        JsonElement jsonElement2 = (JsonElement) jsonObject.get((Object) "title");
        String strA = jsonElement2 != null ? a(jsonElement2) : null;
        JsonElement jsonElement3 = (JsonElement) jsonObject.get((Object) "artistName");
        String strA2 = jsonElement3 != null ? a(jsonElement3) : null;
        if (strA != null && strA2 != null && !wv6.f0(strA)) {
            i02 i02Var = new i02(wv6.I0(strA).toString(), wv6.I0(strA2).toString());
            if (hashSet.add(d(i02Var))) {
                arrayList.add(i02Var);
            }
        }
        Iterator<JsonElement> it2 = jsonObject.values().iterator();
        while (it2.hasNext()) {
            c(it2.next(), i2 + 1, arrayList, hashSet);
        }
    }

    public static Pair d(i02 i02Var) {
        String str = i02Var.a;
        Locale locale = Locale.ROOT;
        String strQ = oj5.q(locale, str, locale);
        String lowerCase = i02Var.b.toLowerCase(locale);
        lowerCase.getClass();
        return new Pair(strQ, lowerCase);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static JsonArray f(int i2, JsonElement jsonElement) {
        if (i2 <= 256) {
            if (jsonElement instanceof JsonObject) {
                JsonObject jsonObject = (JsonObject) jsonElement;
                Object obj = jsonObject.get((Object) "track");
                JsonArray jsonArrayF = obj instanceof JsonArray ? (JsonArray) obj : null;
                if (jsonArrayF == null) {
                    Iterator<T> it = jsonObject.values().iterator();
                    while (it.hasNext()) {
                        jsonArrayF = f(i2 + 1, (JsonElement) it.next());
                        if (jsonArrayF != null) {
                        }
                    }
                }
                return jsonArrayF;
            }
            if (jsonElement instanceof JsonArray) {
                Iterator it2 = ((Iterable) jsonElement).iterator();
                while (it2.hasNext()) {
                    JsonArray jsonArrayF2 = f(i2 + 1, (JsonElement) it2.next());
                    if (jsonArrayF2 != null) {
                        return jsonArrayF2;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String g(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            JsonElement jsonElement2 = (JsonElement) ((JsonObject) jsonElement).get((Object) "name");
            if (jsonElement2 != null) {
                return a(jsonElement2);
            }
            return null;
        }
        if (!(jsonElement instanceof JsonArray)) {
            return null;
        }
        Iterator it = ((Iterable) jsonElement).iterator();
        while (it.hasNext()) {
            String strG = g((JsonElement) it.next());
            if (strG != null) {
                return strG;
            }
        }
        return null;
    }

    public static String h(String str, gt5 gt5Var) {
        String str2;
        String string;
        f14 f14VarB = gt5.b(gt5Var, str);
        if (f14VarB == null || (str2 = (String) on0.n0(1, f14VarB.a())) == null || (string = wv6.I0(str2).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, dy0 dy0Var) {
        pq pqVar;
        if (dy0Var instanceof pq) {
            pqVar = (pq) dy0Var;
            int i2 = pqVar.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pqVar.n = i2 - Integer.MIN_VALUE;
            } else {
                pqVar = new pq(this, dy0Var);
            }
        } else {
            pqVar = new pq(this, dy0Var);
        }
        Object objS = pqVar.i;
        int i3 = pqVar.n;
        try {
            if (i3 == 0) {
                mt.R(objS);
                xn0 xn0Var = new xn0((byte) 6);
                xn0Var.N(str);
                xn0Var.A("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36");
                xn0Var.A("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
                xn0Var.A("Accept-Language", "en-US,en;q=0.9");
                yp5 yp5Var = new yp5(this.b, xn0Var.m());
                pqVar.n = 1;
                objS = y91.s(yp5Var, pqVar);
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
}
