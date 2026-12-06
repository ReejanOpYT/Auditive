package com.metrolist.innertubex.cipher;

import defpackage.d14;
import defpackage.dw6;
import defpackage.dx5;
import defpackage.f14;
import defpackage.g21;
import defpackage.gn4;
import defpackage.go2;
import defpackage.gt5;
import defpackage.kd3;
import defpackage.nc1;
import defpackage.o90;
import defpackage.on0;
import defpackage.pn0;
import defpackage.pt1;
import defpackage.ua3;
import defpackage.vc3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class RemotePlayerConfigParser {
    public static final int SUPPORTED_SCHEMA_VERSION = 1;
    public static final RemotePlayerConfigParser INSTANCE = new RemotePlayerConfigParser();
    private static final gt5 SIG_RE = new gt5("^[A-Za-z0-9$_]{1,8}\\(\\d+,\\d+,INPUT\\)$");
    private static final gt5 NCLASS_RE = new gt5("^[A-Za-z0-9$_]{1,8}$");
    private static final gt5 HASH_RE = new gt5("^[a-f0-9]{8}$");
    private static final List<gt5> PLAYER_HASH_PATTERNS = o90.E(new gt5("/player/([a-f0-9]{8})/"), new gt5("player_ias\\.vflset/[^/]+/([a-f0-9]{8})/"), new gt5("/s/player/([a-f0-9]{8})/"));

    private RemotePlayerConfigParser() {
    }

    private final Pair parseEntry(String str, JsonObject jsonObject) {
        String content;
        String content2;
        Integer numN;
        int iIntValue;
        Object obj;
        String content3;
        if (jsonObject == null || !HASH_RE.e(str)) {
            return null;
        }
        Object obj2 = jsonObject.get("sig");
        JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        if (jsonPrimitive == null) {
            return null;
        }
        if (!jsonPrimitive.isString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null || !SIG_RE.e(content)) {
            return null;
        }
        Object obj3 = jsonObject.get("nClass");
        JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
        if (jsonPrimitive2 == null) {
            return null;
        }
        if (!jsonPrimitive2.isString()) {
            jsonPrimitive2 = null;
        }
        if (jsonPrimitive2 == null || (content2 = jsonPrimitive2.getContent()) == null || !NCLASS_RE.e(content2)) {
            return null;
        }
        Object obj4 = jsonObject.get("sts");
        JsonPrimitive jsonPrimitive3 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
        if (jsonPrimitive3 == null) {
            return null;
        }
        if (jsonPrimitive3.isString()) {
            jsonPrimitive3 = null;
        }
        if (jsonPrimitive3 == null || (numN = dw6.N(jsonPrimitive3.getContent())) == null || (iIntValue = numN.intValue()) <= 0) {
            return null;
        }
        JsonElement jsonElement = (JsonElement) jsonObject.get("aliases");
        if (jsonElement == null) {
            obj = pt1.i;
        } else {
            try {
                JsonArray jsonArrayG = kd3.g(jsonElement);
                ArrayList arrayList = new ArrayList(pn0.S(jsonArrayG, 10));
                for (JsonElement jsonElement2 : jsonArrayG) {
                    JsonPrimitive jsonPrimitive4 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                    if (jsonPrimitive4 == null) {
                        return null;
                    }
                    if (!jsonPrimitive4.isString()) {
                        jsonPrimitive4 = null;
                    }
                    if (jsonPrimitive4 == null || (content3 = jsonPrimitive4.getContent()) == null || !HASH_RE.e(content3)) {
                        return null;
                    }
                    arrayList.add(content3);
                }
                obj = arrayList;
            } catch (Exception unused) {
                return null;
            }
        }
        return new Pair(new HardcodedPlayerConfig("_expr_sig", null, null, null, null, content, "_expr_n", null, null, buildNJsExpression(content2), iIntValue, 28, null), obj);
    }

    private final Integer positiveInt(JsonObject jsonObject, String str) {
        String content;
        Integer numM;
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null || (numM = dw6.M(10, content)) == null || numM.intValue() <= 0) {
            return null;
        }
        return numM;
    }

    public final String buildNJsExpression(String str) {
        str.getClass();
        return "(function(n){try{var u=new g." + str + "('https://x.googlevideo.com/videoplayback?n='+n,true);var t=u.get('n');return(t&&t!==n)?t:n;}catch(e){return n;}})(INPUT)";
    }

    public final String extractPlayerHash(String str) {
        str.getClass();
        Iterator<gt5> it = PLAYER_HASH_PATTERNS.iterator();
        while (it.hasNext()) {
            f14 f14VarB = gt5.b(it.next(), str);
            if (f14VarB != null) {
                return (String) ((d14) f14VarB.a()).get(1);
            }
        }
        return null;
    }

    public final ParseResult parse(String str) {
        String content;
        Integer numM;
        Object next;
        Object next2;
        str.getClass();
        try {
            JsonElement jsonElementD = vc3.d.d(str);
            JsonObject jsonObject = jsonElementD instanceof JsonObject ? (JsonObject) jsonElementD : null;
            if (jsonObject == null) {
                return new ParseResult.Failure("root is not a JSON object");
            }
            Object obj = jsonObject.get((Object) "schemaVersion");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive != null) {
                if (jsonPrimitive.isString()) {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null && (content = jsonPrimitive.getContent()) != null && (numM = dw6.M(10, content)) != null) {
                    int iIntValue = numM.intValue();
                    if (iIntValue <= 0) {
                        return new ParseResult.Failure("schemaVersion must be positive");
                    }
                    if (iIntValue > 1) {
                        return new ParseResult.Failure(gn4.m(iIntValue, "unsupported schemaVersion ", " (supported: 1)"));
                    }
                    Object obj2 = jsonObject.get((Object) "players");
                    JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                    if (jsonObject2 == null) {
                        return new ParseResult.Failure("players missing or not an object");
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, JsonElement> entry : jsonObject2.entrySet()) {
                        String key = entry.getKey();
                        JsonElement value = entry.getValue();
                        Pair entry2 = parseEntry(key, value instanceof JsonObject ? (JsonObject) value : null);
                        if (entry2 == null) {
                            arrayList.add(key);
                        } else {
                            HardcodedPlayerConfig hardcodedPlayerConfig = (HardcodedPlayerConfig) entry2.i;
                            List list = (List) entry2.m;
                            final ArrayList arrayListB0 = on0.B0(list, o90.D(key));
                            Iterator it = arrayListB0.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!linkedHashMap.containsKey((String) next));
                            String str2 = (String) next;
                            if (str2 == null) {
                                Iterator it2 = nc1.p(new go2() { // from class: com.metrolist.innertubex.cipher.RemotePlayerConfigParser$parse$$inlined$groupingBy$1
                                    @Override // defpackage.go2
                                    public String keyOf(String str3) {
                                        return str3;
                                    }

                                    @Override // defpackage.go2
                                    public Iterator<String> sourceIterator() {
                                        return arrayListB0.iterator();
                                    }
                                }).entrySet().iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it2.next();
                                } while (((Number) ((Map.Entry) next2).getValue()).intValue() <= 1);
                                Map.Entry entry3 = (Map.Entry) next2;
                                str2 = entry3 != null ? (String) entry3.getKey() : null;
                            }
                            if (str2 != null) {
                                return new ParseResult.Failure(gn4.q("duplicate hash/alias '", str2, "' (entry ", key, ")"));
                            }
                            linkedHashMap.put(key, hardcodedPlayerConfig);
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                linkedHashMap.put((String) it3.next(), hardcodedPlayerConfig);
                            }
                        }
                    }
                    return new ParseResult.Success(linkedHashMap, arrayList);
                }
            }
            return new ParseResult.Failure("schemaVersion missing or not an int");
        } catch (Exception unused) {
            return new ParseResult.Failure("malformed JSON");
        }
    }

    public final Integer parseLegacySignatureTimestamp$com_github_MetrolistGroup_innertubex(String str, String str2) {
        Object dx5Var;
        str.getClass();
        str2.getClass();
        try {
            Object objD = vc3.d.d(str);
            dx5Var = objD instanceof JsonObject ? (JsonObject) objD : null;
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        if (dx5Var instanceof dx5) {
            dx5Var = null;
        }
        JsonObject jsonObject = (JsonObject) dx5Var;
        if (jsonObject == null) {
            return null;
        }
        Object obj = jsonObject.get("playerHash");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String content = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
        if (content != null && !content.equals(str2)) {
            return null;
        }
        Object obj2 = jsonObject.get("player");
        JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
        Integer numPositiveInt = positiveInt(jsonObject, "signatureTimestamp");
        if (numPositiveInt != null) {
            return numPositiveInt;
        }
        Integer numPositiveInt2 = positiveInt(jsonObject, "sts");
        if (numPositiveInt2 == null) {
            numPositiveInt2 = jsonObject2 != null ? positiveInt(jsonObject2, "signatureTimestamp") : null;
            if (numPositiveInt2 == null) {
                if (jsonObject2 != null) {
                    return positiveInt(jsonObject2, "sts");
                }
                return null;
            }
        }
        return numPositiveInt2;
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static abstract class ParseResult {

        /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
        public static final class Failure extends ParseResult {
            private final String reason;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(String str) {
                super(null);
                str.getClass();
                this.reason = str;
            }

            public static /* synthetic */ Failure copy$default(Failure failure, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = failure.reason;
                }
                return failure.copy(str);
            }

            public final String component1() {
                return this.reason;
            }

            public final Failure copy(String str) {
                str.getClass();
                return new Failure(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Failure) && ua3.m(this.reason, ((Failure) obj).reason);
            }

            public final String getReason() {
                return this.reason;
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return g21.o("Failure(reason=", this.reason, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
        public static final class Success extends ParseResult {
            private final Map<String, HardcodedPlayerConfig> configs;
            private final List<String> skippedEntries;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(Map<String, HardcodedPlayerConfig> map, List<String> list) {
                super(null);
                map.getClass();
                list.getClass();
                this.configs = map;
                this.skippedEntries = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Success copy$default(Success success, Map map, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = success.configs;
                }
                if ((i & 2) != 0) {
                    list = success.skippedEntries;
                }
                return success.copy(map, list);
            }

            public final Map<String, HardcodedPlayerConfig> component1() {
                return this.configs;
            }

            public final List<String> component2() {
                return this.skippedEntries;
            }

            public final Success copy(Map<String, HardcodedPlayerConfig> map, List<String> list) {
                map.getClass();
                list.getClass();
                return new Success(map, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Success)) {
                    return false;
                }
                Success success = (Success) obj;
                return ua3.m(this.configs, success.configs) && ua3.m(this.skippedEntries, success.skippedEntries);
            }

            public final Map<String, HardcodedPlayerConfig> getConfigs() {
                return this.configs;
            }

            public final List<String> getSkippedEntries() {
                return this.skippedEntries;
            }

            public int hashCode() {
                return this.skippedEntries.hashCode() + (this.configs.hashCode() * 31);
            }

            public String toString() {
                return "Success(configs=" + this.configs + ", skippedEntries=" + this.skippedEntries + ")";
            }
        }

        public /* synthetic */ ParseResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ParseResult() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class HardcodedPlayerConfig {
        private final Integer nArrayIndex;
        private final List<Integer> nConstantArgs;
        private final String nFuncName;
        private final String nJsExpression;
        private final Integer sigConstantArg;
        private final List<Integer> sigConstantArgs;
        private final String sigFuncName;
        private final String sigJsExpression;
        private final List<Integer> sigPreprocessArgs;
        private final String sigPreprocessFunc;
        private final int signatureTimestamp;

        public HardcodedPlayerConfig(String str, Integer num, List<Integer> list, String str2, List<Integer> list2, String str3, String str4, Integer num2, List<Integer> list3, String str5, int i) {
            str.getClass();
            str4.getClass();
            this.sigFuncName = str;
            this.sigConstantArg = num;
            this.sigConstantArgs = list;
            this.sigPreprocessFunc = str2;
            this.sigPreprocessArgs = list2;
            this.sigJsExpression = str3;
            this.nFuncName = str4;
            this.nArrayIndex = num2;
            this.nConstantArgs = list3;
            this.nJsExpression = str5;
            this.signatureTimestamp = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HardcodedPlayerConfig copy$default(HardcodedPlayerConfig hardcodedPlayerConfig, String str, Integer num, List list, String str2, List list2, String str3, String str4, Integer num2, List list3, String str5, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = hardcodedPlayerConfig.sigFuncName;
            }
            if ((i2 & 2) != 0) {
                num = hardcodedPlayerConfig.sigConstantArg;
            }
            if ((i2 & 4) != 0) {
                list = hardcodedPlayerConfig.sigConstantArgs;
            }
            if ((i2 & 8) != 0) {
                str2 = hardcodedPlayerConfig.sigPreprocessFunc;
            }
            if ((i2 & 16) != 0) {
                list2 = hardcodedPlayerConfig.sigPreprocessArgs;
            }
            if ((i2 & 32) != 0) {
                str3 = hardcodedPlayerConfig.sigJsExpression;
            }
            if ((i2 & 64) != 0) {
                str4 = hardcodedPlayerConfig.nFuncName;
            }
            if ((i2 & Token.CASE) != 0) {
                num2 = hardcodedPlayerConfig.nArrayIndex;
            }
            if ((i2 & 256) != 0) {
                list3 = hardcodedPlayerConfig.nConstantArgs;
            }
            if ((i2 & 512) != 0) {
                str5 = hardcodedPlayerConfig.nJsExpression;
            }
            if ((i2 & 1024) != 0) {
                i = hardcodedPlayerConfig.signatureTimestamp;
            }
            String str6 = str5;
            int i3 = i;
            Integer num3 = num2;
            List list4 = list3;
            String str7 = str3;
            String str8 = str4;
            List list5 = list2;
            List list6 = list;
            return hardcodedPlayerConfig.copy(str, num, list6, str2, list5, str7, str8, num3, list4, str6, i3);
        }

        public final String component1() {
            return this.sigFuncName;
        }

        public final String component10() {
            return this.nJsExpression;
        }

        public final int component11() {
            return this.signatureTimestamp;
        }

        public final Integer component2() {
            return this.sigConstantArg;
        }

        public final List<Integer> component3() {
            return this.sigConstantArgs;
        }

        public final String component4() {
            return this.sigPreprocessFunc;
        }

        public final List<Integer> component5() {
            return this.sigPreprocessArgs;
        }

        public final String component6() {
            return this.sigJsExpression;
        }

        public final String component7() {
            return this.nFuncName;
        }

        public final Integer component8() {
            return this.nArrayIndex;
        }

        public final List<Integer> component9() {
            return this.nConstantArgs;
        }

        public final HardcodedPlayerConfig copy(String str, Integer num, List<Integer> list, String str2, List<Integer> list2, String str3, String str4, Integer num2, List<Integer> list3, String str5, int i) {
            str.getClass();
            str4.getClass();
            return new HardcodedPlayerConfig(str, num, list, str2, list2, str3, str4, num2, list3, str5, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HardcodedPlayerConfig)) {
                return false;
            }
            HardcodedPlayerConfig hardcodedPlayerConfig = (HardcodedPlayerConfig) obj;
            return ua3.m(this.sigFuncName, hardcodedPlayerConfig.sigFuncName) && ua3.m(this.sigConstantArg, hardcodedPlayerConfig.sigConstantArg) && ua3.m(this.sigConstantArgs, hardcodedPlayerConfig.sigConstantArgs) && ua3.m(this.sigPreprocessFunc, hardcodedPlayerConfig.sigPreprocessFunc) && ua3.m(this.sigPreprocessArgs, hardcodedPlayerConfig.sigPreprocessArgs) && ua3.m(this.sigJsExpression, hardcodedPlayerConfig.sigJsExpression) && ua3.m(this.nFuncName, hardcodedPlayerConfig.nFuncName) && ua3.m(this.nArrayIndex, hardcodedPlayerConfig.nArrayIndex) && ua3.m(this.nConstantArgs, hardcodedPlayerConfig.nConstantArgs) && ua3.m(this.nJsExpression, hardcodedPlayerConfig.nJsExpression) && this.signatureTimestamp == hardcodedPlayerConfig.signatureTimestamp;
        }

        public final Integer getNArrayIndex() {
            return this.nArrayIndex;
        }

        public final List<Integer> getNConstantArgs() {
            return this.nConstantArgs;
        }

        public final String getNFuncName() {
            return this.nFuncName;
        }

        public final String getNJsExpression() {
            return this.nJsExpression;
        }

        public final Integer getSigConstantArg() {
            return this.sigConstantArg;
        }

        public final List<Integer> getSigConstantArgs() {
            return this.sigConstantArgs;
        }

        public final String getSigFuncName() {
            return this.sigFuncName;
        }

        public final String getSigJsExpression() {
            return this.sigJsExpression;
        }

        public final List<Integer> getSigPreprocessArgs() {
            return this.sigPreprocessArgs;
        }

        public final String getSigPreprocessFunc() {
            return this.sigPreprocessFunc;
        }

        public final int getSignatureTimestamp() {
            return this.signatureTimestamp;
        }

        public int hashCode() {
            int iHashCode = this.sigFuncName.hashCode() * 31;
            Integer num = this.sigConstantArg;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            List<Integer> list = this.sigConstantArgs;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            String str = this.sigPreprocessFunc;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            List<Integer> list2 = this.sigPreprocessArgs;
            int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
            String str2 = this.sigJsExpression;
            int iD = gn4.d((iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.nFuncName);
            Integer num2 = this.nArrayIndex;
            int iHashCode6 = (iD + (num2 == null ? 0 : num2.hashCode())) * 31;
            List<Integer> list3 = this.nConstantArgs;
            int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
            String str3 = this.nJsExpression;
            return Integer.hashCode(this.signatureTimestamp) + ((iHashCode7 + (str3 != null ? str3.hashCode() : 0)) * 31);
        }

        public String toString() {
            String str = this.sigFuncName;
            Integer num = this.sigConstantArg;
            List<Integer> list = this.sigConstantArgs;
            String str2 = this.sigPreprocessFunc;
            List<Integer> list2 = this.sigPreprocessArgs;
            String str3 = this.sigJsExpression;
            String str4 = this.nFuncName;
            Integer num2 = this.nArrayIndex;
            List<Integer> list3 = this.nConstantArgs;
            String str5 = this.nJsExpression;
            int i = this.signatureTimestamp;
            StringBuilder sb = new StringBuilder("HardcodedPlayerConfig(sigFuncName=");
            sb.append(str);
            sb.append(", sigConstantArg=");
            sb.append(num);
            sb.append(", sigConstantArgs=");
            sb.append(list);
            sb.append(", sigPreprocessFunc=");
            sb.append(str2);
            sb.append(", sigPreprocessArgs=");
            sb.append(list2);
            sb.append(", sigJsExpression=");
            sb.append(str3);
            sb.append(", nFuncName=");
            sb.append(str4);
            sb.append(", nArrayIndex=");
            sb.append(num2);
            sb.append(", nConstantArgs=");
            sb.append(list3);
            sb.append(", nJsExpression=");
            sb.append(str5);
            sb.append(", signatureTimestamp=");
            return gn4.n(i, ")", sb);
        }

        public /* synthetic */ HardcodedPlayerConfig(String str, Integer num, List list, String str2, List list2, String str3, String str4, Integer num2, List list3, String str5, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, num, (i2 & 4) != 0 ? null : list, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : list2, (i2 & 32) != 0 ? null : str3, str4, num2, list3, (i2 & 512) != 0 ? null : str5, i);
        }
    }
}
