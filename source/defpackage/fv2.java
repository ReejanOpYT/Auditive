package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fv2 {
    public static final op2[] a;
    public static final Map b;

    static {
        op2 op2Var = new op2(op2.i, VideoStream.RESOLUTION_UNKNOWN);
        zb0 zb0Var = op2.f;
        op2 op2Var2 = new op2(zb0Var, "GET");
        op2 op2Var3 = new op2(zb0Var, "POST");
        zb0 zb0Var2 = op2.g;
        op2 op2Var4 = new op2(zb0Var2, "/");
        op2 op2Var5 = new op2(zb0Var2, "/index.html");
        zb0 zb0Var3 = op2.h;
        op2 op2Var6 = new op2(zb0Var3, "http");
        op2 op2Var7 = new op2(zb0Var3, "https");
        zb0 zb0Var4 = op2.e;
        op2[] op2VarArr = {op2Var, op2Var2, op2Var3, op2Var4, op2Var5, op2Var6, op2Var7, new op2(zb0Var4, "200"), new op2(zb0Var4, "204"), new op2(zb0Var4, "206"), new op2(zb0Var4, "304"), new op2(zb0Var4, "400"), new op2(zb0Var4, "404"), new op2(zb0Var4, "500"), new op2("accept-charset", VideoStream.RESOLUTION_UNKNOWN), new op2("accept-encoding", "gzip, deflate"), new op2("accept-language", VideoStream.RESOLUTION_UNKNOWN), new op2("accept-ranges", VideoStream.RESOLUTION_UNKNOWN), new op2("accept", VideoStream.RESOLUTION_UNKNOWN), new op2("access-control-allow-origin", VideoStream.RESOLUTION_UNKNOWN), new op2("age", VideoStream.RESOLUTION_UNKNOWN), new op2("allow", VideoStream.RESOLUTION_UNKNOWN), new op2("authorization", VideoStream.RESOLUTION_UNKNOWN), new op2("cache-control", VideoStream.RESOLUTION_UNKNOWN), new op2("content-disposition", VideoStream.RESOLUTION_UNKNOWN), new op2("content-encoding", VideoStream.RESOLUTION_UNKNOWN), new op2("content-language", VideoStream.RESOLUTION_UNKNOWN), new op2("content-length", VideoStream.RESOLUTION_UNKNOWN), new op2("content-location", VideoStream.RESOLUTION_UNKNOWN), new op2("content-range", VideoStream.RESOLUTION_UNKNOWN), new op2("content-type", VideoStream.RESOLUTION_UNKNOWN), new op2("cookie", VideoStream.RESOLUTION_UNKNOWN), new op2("date", VideoStream.RESOLUTION_UNKNOWN), new op2("etag", VideoStream.RESOLUTION_UNKNOWN), new op2("expect", VideoStream.RESOLUTION_UNKNOWN), new op2("expires", VideoStream.RESOLUTION_UNKNOWN), new op2("from", VideoStream.RESOLUTION_UNKNOWN), new op2("host", VideoStream.RESOLUTION_UNKNOWN), new op2("if-match", VideoStream.RESOLUTION_UNKNOWN), new op2("if-modified-since", VideoStream.RESOLUTION_UNKNOWN), new op2("if-none-match", VideoStream.RESOLUTION_UNKNOWN), new op2("if-range", VideoStream.RESOLUTION_UNKNOWN), new op2("if-unmodified-since", VideoStream.RESOLUTION_UNKNOWN), new op2("last-modified", VideoStream.RESOLUTION_UNKNOWN), new op2("link", VideoStream.RESOLUTION_UNKNOWN), new op2("location", VideoStream.RESOLUTION_UNKNOWN), new op2("max-forwards", VideoStream.RESOLUTION_UNKNOWN), new op2("proxy-authenticate", VideoStream.RESOLUTION_UNKNOWN), new op2("proxy-authorization", VideoStream.RESOLUTION_UNKNOWN), new op2("range", VideoStream.RESOLUTION_UNKNOWN), new op2("referer", VideoStream.RESOLUTION_UNKNOWN), new op2("refresh", VideoStream.RESOLUTION_UNKNOWN), new op2("retry-after", VideoStream.RESOLUTION_UNKNOWN), new op2("server", VideoStream.RESOLUTION_UNKNOWN), new op2("set-cookie", VideoStream.RESOLUTION_UNKNOWN), new op2("strict-transport-security", VideoStream.RESOLUTION_UNKNOWN), new op2("transfer-encoding", VideoStream.RESOLUTION_UNKNOWN), new op2("user-agent", VideoStream.RESOLUTION_UNKNOWN), new op2("vary", VideoStream.RESOLUTION_UNKNOWN), new op2("via", VideoStream.RESOLUTION_UNKNOWN), new op2("www-authenticate", VideoStream.RESOLUTION_UNKNOWN)};
        a = op2VarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(op2VarArr[i].a)) {
                linkedHashMap.put(op2VarArr[i].a, Integer.valueOf(i));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        b = mapUnmodifiableMap;
    }

    public static void a(zb0 zb0Var) {
        zb0Var.getClass();
        int iD = zb0Var.d();
        for (int i = 0; i < iD; i++) {
            byte bI = zb0Var.i(i);
            if (65 <= bI && bI < 91) {
                gc2.k("PROTOCOL_ERROR response malformed: mixed case name: ".concat(zb0Var.q()));
                return;
            }
        }
    }
}
