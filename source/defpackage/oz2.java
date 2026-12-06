package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class oz2 implements Comparable {
    public static final oz2 n;
    public static final oz2 o;
    public static final oz2 p;
    public static final oz2 q;
    public static final oz2 r;
    public static final oz2 s;
    public static final oz2 t;
    public static final oz2 u;
    public static final oz2 v;
    public static final oz2 w;
    public static final List x;
    public final int i;
    public final String m;

    static {
        oz2 oz2Var = new oz2(100, "Continue");
        n = oz2Var;
        oz2 oz2Var2 = new oz2(Token.ASSIGN_LOGICAL_OR, "Switching Protocols");
        o = oz2Var2;
        oz2 oz2Var3 = new oz2(Token.ASSIGN_BITXOR, "Processing");
        oz2 oz2Var4 = new oz2(Context.VERSION_ES6, "OK");
        oz2 oz2Var5 = new oz2(201, "Created");
        oz2 oz2Var6 = new oz2(202, "Accepted");
        oz2 oz2Var7 = new oz2(203, "Non-Authoritative Information");
        oz2 oz2Var8 = new oz2(204, "No Content");
        p = oz2Var8;
        oz2 oz2Var9 = new oz2(205, "Reset Content");
        oz2 oz2Var10 = new oz2(206, "Partial Content");
        oz2 oz2Var11 = new oz2(207, "Multi-Status");
        oz2 oz2Var12 = new oz2(300, "Multiple Choices");
        oz2 oz2Var13 = new oz2(301, "Moved Permanently");
        q = oz2Var13;
        oz2 oz2Var14 = new oz2(302, "Found");
        r = oz2Var14;
        oz2 oz2Var15 = new oz2(303, "See Other");
        s = oz2Var15;
        oz2 oz2Var16 = new oz2(304, "Not Modified");
        t = oz2Var16;
        oz2 oz2Var17 = new oz2(305, "Use Proxy");
        oz2 oz2Var18 = new oz2(306, "Switch Proxy");
        oz2 oz2Var19 = new oz2(307, "Temporary Redirect");
        u = oz2Var19;
        oz2 oz2Var20 = new oz2(308, "Permanent Redirect");
        v = oz2Var20;
        oz2 oz2Var21 = new oz2(400, "Bad Request");
        oz2 oz2Var22 = new oz2(401, "Unauthorized");
        oz2 oz2Var23 = new oz2(402, "Payment Required");
        oz2 oz2Var24 = new oz2(403, "Forbidden");
        oz2 oz2Var25 = new oz2(404, "Not Found");
        oz2 oz2Var26 = new oz2(405, "Method Not Allowed");
        oz2 oz2Var27 = new oz2(406, "Not Acceptable");
        oz2 oz2Var28 = new oz2(407, "Proxy Authentication Required");
        oz2 oz2Var29 = new oz2(408, "Request Timeout");
        oz2 oz2Var30 = new oz2(409, "Conflict");
        oz2 oz2Var31 = new oz2(410, "Gone");
        oz2 oz2Var32 = new oz2(411, "Length Required");
        oz2 oz2Var33 = new oz2(412, "Precondition Failed");
        oz2 oz2Var34 = new oz2(413, "Payload Too Large");
        oz2 oz2Var35 = new oz2(414, "Request-URI Too Long");
        oz2 oz2Var36 = new oz2(415, "Unsupported Media Type");
        oz2 oz2Var37 = new oz2(416, "Requested Range Not Satisfiable");
        oz2 oz2Var38 = new oz2(417, "Expectation Failed");
        w = oz2Var38;
        List listE = o90.E(oz2Var, oz2Var2, oz2Var3, oz2Var4, oz2Var5, oz2Var6, oz2Var7, oz2Var8, oz2Var9, oz2Var10, oz2Var11, oz2Var12, oz2Var13, oz2Var14, oz2Var15, oz2Var16, oz2Var17, oz2Var18, oz2Var19, oz2Var20, oz2Var21, oz2Var22, oz2Var23, oz2Var24, oz2Var25, oz2Var26, oz2Var27, oz2Var28, oz2Var29, oz2Var30, oz2Var31, oz2Var32, oz2Var33, oz2Var34, oz2Var35, oz2Var36, oz2Var37, oz2Var38, new oz2(422, "Unprocessable Entity"), new oz2(423, "Locked"), new oz2(424, "Failed Dependency"), new oz2(425, "Too Early"), new oz2(426, "Upgrade Required"), new oz2(429, "Too Many Requests"), new oz2(431, "Request Header Fields Too Large"), new oz2(500, "Internal Server Error"), new oz2(501, "Not Implemented"), new oz2(502, "Bad Gateway"), new oz2(503, "Service Unavailable"), new oz2(504, "Gateway Timeout"), new oz2(505, "HTTP Version Not Supported"), new oz2(506, "Variant Also Negotiates"), new oz2(507, "Insufficient Storage"));
        x = listE;
        int iJ = r04.J(pn0.S(listE, 10));
        if (iJ < 16) {
            iJ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ);
        for (Object obj : listE) {
            linkedHashMap.put(Integer.valueOf(((oz2) obj).i), obj);
        }
    }

    public oz2(int i, String str) {
        str.getClass();
        this.i = i;
        this.m = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        oz2 oz2Var = (oz2) obj;
        oz2Var.getClass();
        return this.i - oz2Var.i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof oz2) && ((oz2) obj).i == this.i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.i);
    }

    public final String toString() {
        return this.i + ' ' + this.m;
    }
}
