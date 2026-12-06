package defpackage;

import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementSerializer;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.modules.SerializersModule;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vc3 {
    public static final uc3 d = new uc3(new cd3(false, false, false, false, true, "    ", false, "type", true, el0.n, true), vx4.l0);
    public final cd3 a;
    public final SerializersModule b;
    public final c81 c = new c81((byte) 3);

    public vc3(cd3 cd3Var, SerializersModule serializersModule) {
        this.a = cd3Var;
        this.b = serializersModule;
    }

    public final Object a(DeserializationStrategy deserializationStrategy, JsonElement jsonElement) {
        Decoder xd3Var;
        deserializationStrategy.getClass();
        jsonElement.getClass();
        if (jsonElement instanceof JsonObject) {
            xd3Var = new ce3(this, (JsonObject) jsonElement, (String) null, 12);
        } else if (jsonElement instanceof JsonArray) {
            xd3Var = new de3(this, (JsonArray) jsonElement);
        } else {
            if (!(jsonElement instanceof JsonLiteral) && !jsonElement.equals(JsonNull.INSTANCE)) {
                ed0.b();
                return null;
            }
            xd3Var = new xd3(this, (JsonPrimitive) jsonElement, null);
        }
        return xd3Var.k(deserializationStrategy);
    }

    public final Object b(DeserializationStrategy deserializationStrategy, String str) {
        deserializationStrategy.getClass();
        str.getClass();
        bn bnVarA = yi6.a(this, str);
        Object objK = new kv6(this, ov7.OBJ, bnVarA, deserializationStrategy.getDescriptor(), null).k(deserializationStrategy);
        if (bnVarA.f() == 10) {
            return objK;
        }
        bn.n(bnVarA, "Expected EOF after parsing, but had " + ((String) bnVarA.g).charAt(bnVarA.b - 1) + " instead", 0, null, 6);
        throw null;
    }

    public final String c(SerializationStrategy serializationStrategy, Object obj) {
        char[] cArr;
        serializationStrategy.getClass();
        v9 v9Var = new v9((byte) 3, false);
        ri0 ri0Var = ri0.c;
        synchronized (ri0Var) {
            hr hrVar = ri0Var.a;
            cArr = null;
            char[] cArr2 = (char[]) (hrVar.isEmpty() ? null : hrVar.removeLast());
            if (cArr2 != null) {
                ri0Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[Token.CASE];
        }
        v9Var.n = cArr;
        try {
            new lv6(this.a.d ? new ht0(v9Var, this) : new jk0(v9Var), this, ov7.OBJ, new nd3[ov7.s.a()]).e(serializationStrategy, obj);
            return v9Var.toString();
        } finally {
            v9Var.n();
        }
    }

    public final JsonElement d(String str) {
        str.getClass();
        return (JsonElement) b(JsonElementSerializer.INSTANCE, str);
    }
}
