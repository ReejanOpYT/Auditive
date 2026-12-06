package defpackage;

import android.util.Log;
import com.auditive.app.data.genre.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gl2 {
    public final lg3 a;
    public final vb6 b;
    public final rd3 c;
    public final hw4 d;
    public final tc e;
    public final Object f;

    public gl2(lg3 lg3Var, vb6 vb6Var, hw4 hw4Var) {
        lg3Var.getClass();
        vb6Var.getClass();
        hw4Var.getClass();
        this.a = lg3Var;
        this.b = vb6Var;
        this.c = y81.m(new l32((byte) 13));
        gw4 gw4VarA = hw4Var.a();
        gw4VarA.a(6L, TimeUnit.SECONDS);
        this.d = new hw4(gw4VarA);
        this.e = new tc(16, 0.75f, true, (byte) 3);
        this.f = new Object();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x023c  */
    /* JADX WARN: Code duplicated, block: B:105:0x025a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0263 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x019d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x01d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0204 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x012c A[Catch: Exception -> 0x0131, TryCatch #3 {Exception -> 0x0131, blocks: (B:44:0x0124, B:46:0x012c, B:50:0x0135, B:53:0x013f, B:56:0x0147, B:58:0x015b, B:60:0x0169, B:62:0x0178, B:64:0x017c, B:65:0x0187, B:67:0x018d, B:69:0x0197, B:72:0x019d, B:77:0x01ac, B:78:0x01b5, B:80:0x01bb, B:82:0x01cb, B:85:0x01d1, B:88:0x01d9, B:89:0x01dd, B:90:0x01e6, B:92:0x01ec, B:94:0x0204, B:95:0x0208, B:97:0x0213, B:73:0x01a1, B:75:0x01a5, B:76:0x01aa, B:39:0x00c0, B:41:0x00ca, B:36:0x00aa), top: B:126:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0134  */
    /* JADX WARN: Code duplicated, block: B:55:0x0145  */
    /* JADX WARN: Code duplicated, block: B:56:0x0147 A[Catch: Exception -> 0x0131, TryCatch #3 {Exception -> 0x0131, blocks: (B:44:0x0124, B:46:0x012c, B:50:0x0135, B:53:0x013f, B:56:0x0147, B:58:0x015b, B:60:0x0169, B:62:0x0178, B:64:0x017c, B:65:0x0187, B:67:0x018d, B:69:0x0197, B:72:0x019d, B:77:0x01ac, B:78:0x01b5, B:80:0x01bb, B:82:0x01cb, B:85:0x01d1, B:88:0x01d9, B:89:0x01dd, B:90:0x01e6, B:92:0x01ec, B:94:0x0204, B:95:0x0208, B:97:0x0213, B:73:0x01a1, B:75:0x01a5, B:76:0x01aa, B:39:0x00c0, B:41:0x00ca, B:36:0x00aa), top: B:126:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0177  */
    /* JADX WARN: Code duplicated, block: B:64:0x017c A[Catch: Exception -> 0x0131, TryCatch #3 {Exception -> 0x0131, blocks: (B:44:0x0124, B:46:0x012c, B:50:0x0135, B:53:0x013f, B:56:0x0147, B:58:0x015b, B:60:0x0169, B:62:0x0178, B:64:0x017c, B:65:0x0187, B:67:0x018d, B:69:0x0197, B:72:0x019d, B:77:0x01ac, B:78:0x01b5, B:80:0x01bb, B:82:0x01cb, B:85:0x01d1, B:88:0x01d9, B:89:0x01dd, B:90:0x01e6, B:92:0x01ec, B:94:0x0204, B:95:0x0208, B:97:0x0213, B:73:0x01a1, B:75:0x01a5, B:76:0x01aa, B:39:0x00c0, B:41:0x00ca, B:36:0x00aa), top: B:126:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:67:0x018d A[Catch: Exception -> 0x0131, TryCatch #3 {Exception -> 0x0131, blocks: (B:44:0x0124, B:46:0x012c, B:50:0x0135, B:53:0x013f, B:56:0x0147, B:58:0x015b, B:60:0x0169, B:62:0x0178, B:64:0x017c, B:65:0x0187, B:67:0x018d, B:69:0x0197, B:72:0x019d, B:77:0x01ac, B:78:0x01b5, B:80:0x01bb, B:82:0x01cb, B:85:0x01d1, B:88:0x01d9, B:89:0x01dd, B:90:0x01e6, B:92:0x01ec, B:94:0x0204, B:95:0x0208, B:97:0x0213, B:73:0x01a1, B:75:0x01a5, B:76:0x01aa, B:39:0x00c0, B:41:0x00ca, B:36:0x00aa), top: B:126:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0197 A[Catch: Exception -> 0x0131, TryCatch #3 {Exception -> 0x0131, blocks: (B:44:0x0124, B:46:0x012c, B:50:0x0135, B:53:0x013f, B:56:0x0147, B:58:0x015b, B:60:0x0169, B:62:0x0178, B:64:0x017c, B:65:0x0187, B:67:0x018d, B:69:0x0197, B:72:0x019d, B:77:0x01ac, B:78:0x01b5, B:80:0x01bb, B:82:0x01cb, B:85:0x01d1, B:88:0x01d9, B:89:0x01dd, B:90:0x01e6, B:92:0x01ec, B:94:0x0204, B:95:0x0208, B:97:0x0213, B:73:0x01a1, B:75:0x01a5, B:76:0x01aa, B:39:0x00c0, B:41:0x00ca, B:36:0x00aa), top: B:126:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:70:0x019a  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a1 A[Catch: Exception -> 0x0131, TryCatch #3 {Exception -> 0x0131, blocks: (B:44:0x0124, B:46:0x012c, B:50:0x0135, B:53:0x013f, B:56:0x0147, B:58:0x015b, B:60:0x0169, B:62:0x0178, B:64:0x017c, B:65:0x0187, B:67:0x018d, B:69:0x0197, B:72:0x019d, B:77:0x01ac, B:78:0x01b5, B:80:0x01bb, B:82:0x01cb, B:85:0x01d1, B:88:0x01d9, B:89:0x01dd, B:90:0x01e6, B:92:0x01ec, B:94:0x0204, B:95:0x0208, B:97:0x0213, B:73:0x01a1, B:75:0x01a5, B:76:0x01aa, B:39:0x00c0, B:41:0x00ca, B:36:0x00aa), top: B:126:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01a5 A[Catch: Exception -> 0x0131, TryCatch #3 {Exception -> 0x0131, blocks: (B:44:0x0124, B:46:0x012c, B:50:0x0135, B:53:0x013f, B:56:0x0147, B:58:0x015b, B:60:0x0169, B:62:0x0178, B:64:0x017c, B:65:0x0187, B:67:0x018d, B:69:0x0197, B:72:0x019d, B:77:0x01ac, B:78:0x01b5, B:80:0x01bb, B:82:0x01cb, B:85:0x01d1, B:88:0x01d9, B:89:0x01dd, B:90:0x01e6, B:92:0x01ec, B:94:0x0204, B:95:0x0208, B:97:0x0213, B:73:0x01a1, B:75:0x01a5, B:76:0x01aa, B:39:0x00c0, B:41:0x00ca, B:36:0x00aa), top: B:126:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01aa A[Catch: Exception -> 0x0131, TryCatch #3 {Exception -> 0x0131, blocks: (B:44:0x0124, B:46:0x012c, B:50:0x0135, B:53:0x013f, B:56:0x0147, B:58:0x015b, B:60:0x0169, B:62:0x0178, B:64:0x017c, B:65:0x0187, B:67:0x018d, B:69:0x0197, B:72:0x019d, B:77:0x01ac, B:78:0x01b5, B:80:0x01bb, B:82:0x01cb, B:85:0x01d1, B:88:0x01d9, B:89:0x01dd, B:90:0x01e6, B:92:0x01ec, B:94:0x0204, B:95:0x0208, B:97:0x0213, B:73:0x01a1, B:75:0x01a5, B:76:0x01aa, B:39:0x00c0, B:41:0x00ca, B:36:0x00aa), top: B:126:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bb A[Catch: Exception -> 0x0131, TryCatch #3 {Exception -> 0x0131, blocks: (B:44:0x0124, B:46:0x012c, B:50:0x0135, B:53:0x013f, B:56:0x0147, B:58:0x015b, B:60:0x0169, B:62:0x0178, B:64:0x017c, B:65:0x0187, B:67:0x018d, B:69:0x0197, B:72:0x019d, B:77:0x01ac, B:78:0x01b5, B:80:0x01bb, B:82:0x01cb, B:85:0x01d1, B:88:0x01d9, B:89:0x01dd, B:90:0x01e6, B:92:0x01ec, B:94:0x0204, B:95:0x0208, B:97:0x0213, B:73:0x01a1, B:75:0x01a5, B:76:0x01aa, B:39:0x00c0, B:41:0x00ca, B:36:0x00aa), top: B:126:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01cb A[Catch: Exception -> 0x0131, TryCatch #3 {Exception -> 0x0131, blocks: (B:44:0x0124, B:46:0x012c, B:50:0x0135, B:53:0x013f, B:56:0x0147, B:58:0x015b, B:60:0x0169, B:62:0x0178, B:64:0x017c, B:65:0x0187, B:67:0x018d, B:69:0x0197, B:72:0x019d, B:77:0x01ac, B:78:0x01b5, B:80:0x01bb, B:82:0x01cb, B:85:0x01d1, B:88:0x01d9, B:89:0x01dd, B:90:0x01e6, B:92:0x01ec, B:94:0x0204, B:95:0x0208, B:97:0x0213, B:73:0x01a1, B:75:0x01a5, B:76:0x01aa, B:39:0x00c0, B:41:0x00ca, B:36:0x00aa), top: B:126:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d1 A[Catch: Exception -> 0x0131, TryCatch #3 {Exception -> 0x0131, blocks: (B:44:0x0124, B:46:0x012c, B:50:0x0135, B:53:0x013f, B:56:0x0147, B:58:0x015b, B:60:0x0169, B:62:0x0178, B:64:0x017c, B:65:0x0187, B:67:0x018d, B:69:0x0197, B:72:0x019d, B:77:0x01ac, B:78:0x01b5, B:80:0x01bb, B:82:0x01cb, B:85:0x01d1, B:88:0x01d9, B:89:0x01dd, B:90:0x01e6, B:92:0x01ec, B:94:0x0204, B:95:0x0208, B:97:0x0213, B:73:0x01a1, B:75:0x01a5, B:76:0x01aa, B:39:0x00c0, B:41:0x00ca, B:36:0x00aa), top: B:126:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ec A[Catch: Exception -> 0x0131, TryCatch #3 {Exception -> 0x0131, blocks: (B:44:0x0124, B:46:0x012c, B:50:0x0135, B:53:0x013f, B:56:0x0147, B:58:0x015b, B:60:0x0169, B:62:0x0178, B:64:0x017c, B:65:0x0187, B:67:0x018d, B:69:0x0197, B:72:0x019d, B:77:0x01ac, B:78:0x01b5, B:80:0x01bb, B:82:0x01cb, B:85:0x01d1, B:88:0x01d9, B:89:0x01dd, B:90:0x01e6, B:92:0x01ec, B:94:0x0204, B:95:0x0208, B:97:0x0213, B:73:0x01a1, B:75:0x01a5, B:76:0x01aa, B:39:0x00c0, B:41:0x00ca, B:36:0x00aa), top: B:126:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0213 A[Catch: Exception -> 0x0131, TRY_LEAVE, TryCatch #3 {Exception -> 0x0131, blocks: (B:44:0x0124, B:46:0x012c, B:50:0x0135, B:53:0x013f, B:56:0x0147, B:58:0x015b, B:60:0x0169, B:62:0x0178, B:64:0x017c, B:65:0x0187, B:67:0x018d, B:69:0x0197, B:72:0x019d, B:77:0x01ac, B:78:0x01b5, B:80:0x01bb, B:82:0x01cb, B:85:0x01d1, B:88:0x01d9, B:89:0x01dd, B:90:0x01e6, B:92:0x01ec, B:94:0x0204, B:95:0x0208, B:97:0x0213, B:73:0x01a1, B:75:0x01a5, B:76:0x01aa, B:39:0x00c0, B:41:0x00ca, B:36:0x00aa), top: B:126:0x00aa }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v24, types: [pt1] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [at5] */
    /* JADX WARN: Type inference failed for: r2v12, types: [at5] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [at5] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object a(String str, String str2, dy0 dy0Var) throws Throwable {
        fl2 fl2Var;
        String str3;
        ?? r3;
        Object obj;
        ?? r2;
        String str4;
        String str5;
        at5 at5Var;
        String str6;
        String lowerCase;
        at5 at5Var2;
        String str7;
        ?? r4;
        String str8;
        ?? r5;
        ?? r6;
        Object obj2;
        String str9;
        ?? r7;
        ?? r8;
        ?? r0;
        ?? r9;
        int length;
        sw5 sw5Var;
        vw5 vw5Var;
        String strN;
        JsonElement jsonElement;
        Object obj3;
        ?? D;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        List listM0;
        String lowerCase2;
        Object obj4;
        JsonPrimitive jsonPrimitive;
        String content;
        JsonObject jsonObject;
        JsonElement jsonElement2;
        String str10;
        String str11 = str;
        String str12 = str2;
        if (dy0Var instanceof fl2) {
            fl2Var = (fl2) dy0Var;
            int i = fl2Var.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                fl2Var.s = i - Integer.MIN_VALUE;
            } else {
                fl2Var = new fl2(this, dy0Var);
            }
        } else {
            fl2Var = new fl2(this, dy0Var);
        }
        Object objX0 = fl2Var.q;
        vz0 vz0Var = vz0.i;
        ?? r10 = fl2Var.s;
        if (r10 == 0) {
            mt.R(objX0);
            if (wv6.f0(str11) || wv6.f0(str12)) {
                return VideoStream.RESOLUTION_UNKNOWN;
            }
            lowerCase = g21.o(str11, "|", str12).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            synchronized (this.f) {
                str10 = (String) this.e.get(lowerCase);
            }
            if (str10 != null) {
                return str10;
            }
            at5Var2 = new at5();
            at5Var2.i = VideoStream.RESOLUTION_UNKNOWN;
            try {
                rp5 rp5Var = this.b.b;
                fl2Var.i = str11;
                fl2Var.m = str12;
                fl2Var.n = lowerCase;
                fl2Var.o = at5Var2;
                fl2Var.s = 1;
                objX0 = be1.V(rp5Var, fl2Var);
                str6 = str11;
                str5 = str12;
                str4 = lowerCase;
                at5Var = at5Var2;
                if (objX0 == vz0Var) {
                }
            } catch (Exception e) {
                e = e;
                r2 = str11;
                r3 = str12;
                str3 = lowerCase;
                obj = at5Var2;
                Log.d("GenreResolver", g21.p("track.getInfo toptags miss for ", r2, " / ", r3), e);
                r8 = r2;
                r7 = r3;
                str9 = str3;
                obj2 = obj;
            }
            return vz0Var;
        }
        try {
            if (r10 == 1) {
                at5 at5Var3 = fl2Var.o;
                String str13 = fl2Var.n;
                String str14 = fl2Var.m;
                String str15 = fl2Var.i;
                mt.R(objX0);
                str4 = str13;
                str5 = str14;
                at5Var = at5Var3;
                str6 = str15;
            } else {
                if (r10 == 2) {
                    at5 at5Var4 = fl2Var.o;
                    String str16 = fl2Var.n;
                    String str17 = fl2Var.m;
                    String str18 = fl2Var.i;
                    mt.R(objX0);
                    lowerCase = str16;
                    str12 = str17;
                    at5Var2 = at5Var4;
                    str11 = str18;
                    sw5Var = (sw5) objX0;
                    vw5Var = (vw5) sw5Var.b;
                    if (vw5Var != null) {
                        strN = vw5Var.n();
                    } else {
                        strN = null;
                    }
                    r8 = str11;
                    r8 = str11;
                    r7 = str12;
                    r7 = str12;
                    str9 = lowerCase;
                    str9 = lowerCase;
                    obj2 = at5Var2;
                    obj2 = at5Var2;
                    if (sw5Var.a.h() && strN != null) {
                        if (wv6.f0(strN)) {
                            r8 = str11;
                            r7 = str12;
                            str9 = lowerCase;
                            obj2 = at5Var2;
                        } else {
                            jsonElement = (JsonElement) kd3.h(this.c.d(strN)).get((Object) "track");
                            if (jsonElement != null || (jsonElement2 = (JsonElement) kd3.h(jsonElement).get((Object) "toptags")) == null) {
                                obj3 = null;
                            } else {
                                obj3 = (JsonElement) kd3.h(jsonElement2).get((Object) "tag");
                            }
                            if (obj3 instanceof JsonArray) {
                                D = new ArrayList();
                                for (JsonElement jsonElement3 : (Iterable) obj3) {
                                    if (jsonElement3 instanceof JsonObject) {
                                        jsonObject = (JsonObject) jsonElement3;
                                    } else {
                                        jsonObject = null;
                                    }
                                    if (jsonObject != null) {
                                        D.add(jsonObject);
                                    }
                                }
                            } else if (obj3 instanceof JsonObject) {
                                D = o90.D(obj3);
                            } else {
                                D = pt1.i;
                            }
                            arrayList = new ArrayList();
                            it = D.iterator();
                            while (it.hasNext()) {
                                obj4 = ((JsonObject) it.next()).get((Object) "name");
                                if (obj4 instanceof JsonPrimitive) {
                                    jsonPrimitive = (JsonPrimitive) obj4;
                                } else {
                                    jsonPrimitive = null;
                                }
                                if (jsonPrimitive != null) {
                                    content = jsonPrimitive.getContent();
                                } else {
                                    content = null;
                                }
                                if (content != null) {
                                    arrayList.add(content);
                                }
                            }
                            arrayList2 = new ArrayList();
                            for (Object obj5 : arrayList) {
                                lowerCase2 = ((String) obj5).toLowerCase(Locale.ROOT);
                                lowerCase2.getClass();
                                if (!lowerCase2.equals("seen live")) {
                                    arrayList2.add(obj5);
                                }
                            }
                            listM0 = on0.M0(arrayList2, 2);
                            r8 = str11;
                            r7 = str12;
                            str9 = lowerCase;
                            obj2 = at5Var2;
                            if (!listM0.isEmpty()) {
                                at5Var2.i = on0.s0(listM0, ", ", null, null, null, 62);
                                r8 = str11;
                                r7 = str12;
                                str9 = lowerCase;
                                obj2 = at5Var2;
                            }
                        }
                    }
                    r0 = r8;
                    r9 = obj2;
                    length = ((CharSequence) r9.i).length();
                    r4 = r9;
                    str7 = str9;
                    if (length == 0) {
                        n91 n91Var = wg1.a;
                        e81 e81Var = e81.n;
                        a aVar = new a(r0, r7, this, null);
                        fl2Var.i = null;
                        fl2Var.m = null;
                        fl2Var.n = str9;
                        fl2Var.o = r9;
                        fl2Var.p = r9;
                        fl2Var.s = 3;
                        objX0 = ua3.x0(e81Var, aVar, fl2Var);
                        if (objX0 != vz0Var) {
                            r5 = r9;
                            str8 = str9;
                            r6 = r9;
                        }
                        return vz0Var;
                    }
                    synchronized (this.f) {
                        this.e.put(str7, r4.i);
                    }
                    return r4.i;
                }
                if (r10 != 3) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                at5 at5Var5 = fl2Var.p;
                at5 at5Var6 = fl2Var.o;
                String str19 = fl2Var.n;
                mt.R(objX0);
                r6 = at5Var5;
                r5 = at5Var6;
                str8 = str19;
            }
        } catch (Exception e2) {
            e = e2;
            str3 = str12;
            r3 = r10;
            obj = str11;
            r2 = 1;
            Log.d("GenreResolver", g21.p("track.getInfo toptags miss for ", r2, " / ", r3), e);
            r8 = r2;
            r7 = r3;
            str9 = str3;
            obj2 = obj;
        }
        r6.i = objX0;
        r4 = r5;
        str7 = str8;
        synchronized (this.f) {
            this.e.put(str7, r4.i);
            return r4.i;
        }
        za6 za6Var = (za6) objX0;
        r8 = str6;
        r7 = str5;
        str9 = str4;
        obj2 = at5Var;
        if (wv6.f0(za6Var.a)) {
            r0 = r8;
            r9 = obj2;
            length = ((CharSequence) r9.i).length();
            r4 = r9;
            str7 = str9;
            if (length == 0) {
                n91 n91Var2 = wg1.a;
                e81 e81Var2 = e81.n;
                a aVar2 = new a(r0, r7, this, null);
                fl2Var.i = null;
                fl2Var.m = null;
                fl2Var.n = str9;
                fl2Var.o = r9;
                fl2Var.p = r9;
                fl2Var.s = 3;
                objX0 = ua3.x0(e81Var2, aVar2, fl2Var);
                if (objX0 != vz0Var) {
                    r5 = r9;
                    str8 = str9;
                    r6 = r9;
                    r6.i = objX0;
                    r4 = r5;
                    str7 = str8;
                }
            }
            synchronized (this.f) {
                this.e.put(str7, r4.i);
                return r4.i;
            }
        }
        lg3 lg3Var = this.a;
        Map<String, String> mapL = r04.L(new Pair("method", "track.getInfo"), new Pair("track", str6), new Pair("artist", str5), new Pair("autocorrect", "1"), new Pair("api_key", za6Var.a), new Pair("format", "json"));
        fl2Var.i = str6;
        fl2Var.m = str5;
        fl2Var.n = str4;
        fl2Var.o = at5Var;
        fl2Var.p = null;
        fl2Var.s = 2;
        objX0 = lg3Var.a(mapL, fl2Var);
        str11 = str6;
        str12 = str5;
        lowerCase = str4;
        at5Var2 = at5Var;
        if (objX0 != vz0Var) {
            sw5Var = (sw5) objX0;
            vw5Var = (vw5) sw5Var.b;
            if (vw5Var != null) {
                strN = vw5Var.n();
            } else {
                strN = null;
            }
            r8 = str11;
            r8 = str11;
            r7 = str12;
            r7 = str12;
            str9 = lowerCase;
            str9 = lowerCase;
            obj2 = at5Var2;
            obj2 = at5Var2;
            if (sw5Var.a.h()) {
                if (wv6.f0(strN)) {
                    r8 = str11;
                    r7 = str12;
                    str9 = lowerCase;
                    obj2 = at5Var2;
                } else {
                    jsonElement = (JsonElement) kd3.h(this.c.d(strN)).get((Object) "track");
                    if (jsonElement != null) {
                        obj3 = null;
                    } else {
                        obj3 = null;
                    }
                    if (obj3 instanceof JsonArray) {
                        D = new ArrayList();
                        while (r7.hasNext()) {
                            if (jsonElement3 instanceof JsonObject) {
                                jsonObject = (JsonObject) jsonElement3;
                            } else {
                                jsonObject = null;
                            }
                            if (jsonObject != null) {
                                D.add(jsonObject);
                            }
                        }
                    } else if (obj3 instanceof JsonObject) {
                        D = o90.D(obj3);
                    } else {
                        D = pt1.i;
                    }
                    arrayList = new ArrayList();
                    it = D.iterator();
                    while (it.hasNext()) {
                        obj4 = ((JsonObject) it.next()).get((Object) "name");
                        if (obj4 instanceof JsonPrimitive) {
                            jsonPrimitive = (JsonPrimitive) obj4;
                        } else {
                            jsonPrimitive = null;
                        }
                        if (jsonPrimitive != null) {
                            content = jsonPrimitive.getContent();
                        } else {
                            content = null;
                        }
                        if (content != null) {
                            arrayList.add(content);
                        }
                    }
                    arrayList2 = new ArrayList();
                    while (r7.hasNext()) {
                        lowerCase2 = ((String) obj5).toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        if (!lowerCase2.equals("seen live")) {
                            arrayList2.add(obj5);
                        }
                    }
                    listM0 = on0.M0(arrayList2, 2);
                    r8 = str11;
                    r7 = str12;
                    str9 = lowerCase;
                    obj2 = at5Var2;
                    if (!listM0.isEmpty()) {
                        at5Var2.i = on0.s0(listM0, ", ", null, null, null, 62);
                        r8 = str11;
                        r7 = str12;
                        str9 = lowerCase;
                        obj2 = at5Var2;
                    }
                }
            }
            r0 = r8;
            r9 = obj2;
            length = ((CharSequence) r9.i).length();
            r4 = r9;
            str7 = str9;
            if (length == 0) {
                n91 n91Var3 = wg1.a;
                e81 e81Var3 = e81.n;
                a aVar3 = new a(r0, r7, this, null);
                fl2Var.i = null;
                fl2Var.m = null;
                fl2Var.n = str9;
                fl2Var.o = r9;
                fl2Var.p = r9;
                fl2Var.s = 3;
                objX0 = ua3.x0(e81Var3, aVar3, fl2Var);
                if (objX0 != vz0Var) {
                    r5 = r9;
                    str8 = str9;
                    r6 = r9;
                    r6.i = objX0;
                    r4 = r5;
                    str7 = str8;
                }
            }
            synchronized (this.f) {
                this.e.put(str7, r4.i);
                return r4.i;
            }
        }
        return vz0Var;
    }
}
