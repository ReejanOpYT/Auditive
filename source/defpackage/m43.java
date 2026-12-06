package defpackage;

import java.util.Map;
import kotlin.Unit;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m43 implements sf2 {
    public final /* synthetic */ byte i;

    public /* synthetic */ m43(byte b) {
        this.i = b;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        String strN;
        byte b = this.i;
        Unit unit = Unit.a;
        boolean z = false;
        switch (b) {
            case 0:
                JsonElement jsonElement = (JsonElement) obj;
                jsonElement.getClass();
                JsonObject jsonObjectE = jb1.e(jsonElement);
                strN = jsonObjectE != null ? jb1.N(jsonObjectE, "text") : null;
                return strN == null ? VideoStream.RESOLUTION_UNKNOWN : strN;
            case 1:
                JsonObject jsonObjectE2 = jb1.e((JsonElement) obj);
                strN = jsonObjectE2 != null ? jb1.N(jsonObjectE2, "text") : null;
                return strN == null ? VideoStream.RESOLUTION_UNKNOWN : strN;
            case 2:
                JsonObject jsonObjectE3 = jb1.e((JsonElement) obj);
                strN = jsonObjectE3 != null ? jb1.N(jsonObjectE3, "text") : null;
                return strN == null ? VideoStream.RESOLUTION_UNKNOWN : strN;
            case 3:
                JsonObject jsonObjectE4 = jb1.e((JsonElement) obj);
                strN = jsonObjectE4 != null ? jb1.N(jsonObjectE4, "text") : null;
                return strN == null ? VideoStream.RESOLUTION_UNKNOWN : strN;
            case 4:
                JsonObject jsonObjectE5 = jb1.e((JsonElement) obj);
                strN = jsonObjectE5 != null ? jb1.N(jsonObjectE5, "text") : null;
                return strN == null ? VideoStream.RESOLUTION_UNKNOWN : strN;
            case 5:
                JsonObject jsonObjectE6 = jb1.e((JsonElement) obj);
                strN = jsonObjectE6 != null ? jb1.N(jsonObjectE6, "text") : null;
                return strN == null ? VideoStream.RESOLUTION_UNKNOWN : strN;
            case 6:
                JsonObject jsonObjectE7 = jb1.e((JsonElement) obj);
                strN = jsonObjectE7 != null ? jb1.N(jsonObjectE7, "text") : null;
                return strN == null ? VideoStream.RESOLUTION_UNKNOWN : strN;
            case 7:
                JsonObject jsonObjectE8 = jb1.e((JsonElement) obj);
                strN = jsonObjectE8 != null ? jb1.N(jsonObjectE8, "text") : null;
                return strN == null ? VideoStream.RESOLUTION_UNKNOWN : strN;
            case 8:
                JsonObject jsonObjectE9 = jb1.e((JsonElement) obj);
                strN = jsonObjectE9 != null ? jb1.N(jsonObjectE9, "text") : null;
                return strN == null ? VideoStream.RESOLUTION_UNKNOWN : strN;
            case 9:
                JsonObject jsonObjectE10 = jb1.e((JsonElement) obj);
                strN = jsonObjectE10 != null ? jb1.N(jsonObjectE10, "text") : null;
                return strN == null ? VideoStream.RESOLUTION_UNKNOWN : strN;
            case 10:
                JsonObject jsonObjectE11 = jb1.e((JsonElement) obj);
                strN = jsonObjectE11 != null ? jb1.N(jsonObjectE11, "text") : null;
                return strN == null ? VideoStream.RESOLUTION_UNKNOWN : strN;
            case 11:
                JsonObject jsonObjectE12 = jb1.e((JsonElement) obj);
                strN = jsonObjectE12 != null ? jb1.N(jsonObjectE12, "text") : null;
                return strN == null ? VideoStream.RESOLUTION_UNKNOWN : strN;
            case 12:
                JsonObject jsonObjectE13 = jb1.e((JsonElement) obj);
                strN = jsonObjectE13 != null ? jb1.N(jsonObjectE13, "text") : null;
                return strN == null ? VideoStream.RESOLUTION_UNKNOWN : strN;
            case 13:
                JsonObject jsonObjectE14 = jb1.e((JsonElement) obj);
                strN = jsonObjectE14 != null ? jb1.N(jsonObjectE14, "text") : null;
                return strN == null ? VideoStream.RESOLUTION_UNKNOWN : strN;
            case 14:
                kw7 kw7Var = (kw7) obj;
                return kw7Var.b + "|" + kw7Var.c + "|" + kw7Var.a;
            case 15:
                JsonElement jsonElement2 = (JsonElement) obj;
                jsonElement2.getClass();
                JsonObject jsonObjectE15 = jb1.e(jsonElement2);
                strN = jsonObjectE15 != null ? jb1.N(jsonObjectE15, "text") : null;
                return strN == null ? VideoStream.RESOLUTION_UNKNOWN : strN;
            case 16:
                JsonElement jsonElement3 = (JsonElement) obj;
                jsonElement3.getClass();
                JsonObject jsonObjectE16 = jb1.e(jsonElement3);
                strN = jsonObjectE16 != null ? jb1.N(jsonObjectE16, "text") : null;
                return strN == null ? VideoStream.RESOLUTION_UNKNOWN : strN;
            case 17:
                JsonElement jsonElement4 = (JsonElement) obj;
                jsonElement4.getClass();
                JsonObject jsonObjectE17 = jb1.e(jsonElement4);
                strN = jsonObjectE17 != null ? jb1.N(jsonObjectE17, "text") : null;
                return strN == null ? VideoStream.RESOLUTION_UNKNOWN : strN;
            case 19:
            case 18:
                return unit;
            case 20:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 21:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 22:
                char cCharValue = ((Character) obj).charValue();
                return Boolean.valueOf(cCharValue == 'T' || cCharValue == 't');
            case 23:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 24:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 25:
                char cCharValue2 = ((Character) obj).charValue();
                if ('0' <= cCharValue2 && cCharValue2 < ':') {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 26:
                return JsonObject.toString$lambda$0((Map.Entry) obj);
            case 27:
                zv3 zv3Var = (zv3) obj;
                zv3Var.getClass();
                return zv3Var.c;
            case 28:
                zc3 zc3Var = (zc3) obj;
                zc3Var.getClass();
                zc3Var.c = true;
                zc3Var.d = true;
                zc3Var.g = true;
                return unit;
            default:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return oj5.l((String) entry.getKey(), (String) entry.getValue());
        }
    }
}
