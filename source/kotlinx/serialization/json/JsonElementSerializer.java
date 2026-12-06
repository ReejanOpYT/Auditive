package kotlinx.serialization.json;

import defpackage.bm2;
import defpackage.ed0;
import defpackage.gw6;
import defpackage.md3;
import defpackage.oa6;
import defpackage.qr;
import defpackage.vf1;
import defpackage.wv6;
import defpackage.xh5;
import kotlin.Unit;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class JsonElementSerializer implements KSerializer {
    public static final JsonElementSerializer INSTANCE = new JsonElementSerializer();
    private static final SerialDescriptor descriptor;

    static {
        xh5 xh5Var = xh5.f;
        SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[0];
        if (wv6.f0("kotlinx.serialization.json.JsonElement")) {
            ed0.j("Blank serial names are prohibited");
            return;
        }
        if (xh5Var == gw6.e) {
            ed0.j("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return;
        }
        ClassSerialDescriptorBuilder classSerialDescriptorBuilder = new ClassSerialDescriptorBuilder("kotlinx.serialization.json.JsonElement");
        descriptor$lambda$0(classSerialDescriptorBuilder);
        descriptor = new oa6("kotlinx.serialization.json.JsonElement", xh5Var, classSerialDescriptorBuilder.c.size(), qr.l0(serialDescriptorArr), classSerialDescriptorBuilder);
    }

    private JsonElementSerializer() {
    }

    private static final Unit descriptor$lambda$0(ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
        classSerialDescriptorBuilder.getClass();
        classSerialDescriptorBuilder.a("JsonPrimitive", new md3(new bm2((byte) 17)), false);
        classSerialDescriptorBuilder.a("JsonNull", new md3(new bm2((byte) 18)), false);
        classSerialDescriptorBuilder.a("JsonLiteral", new md3(new bm2((byte) 19)), false);
        classSerialDescriptorBuilder.a("JsonObject", new md3(new bm2((byte) 20)), false);
        classSerialDescriptorBuilder.a("JsonArray", new md3(new bm2((byte) 21)), false);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SerialDescriptor descriptor$lambda$0$0() {
        return JsonPrimitiveSerializer.INSTANCE.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SerialDescriptor descriptor$lambda$0$1() {
        return JsonNullSerializer.INSTANCE.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SerialDescriptor descriptor$lambda$0$2() {
        return JsonLiteralSerializer.INSTANCE.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SerialDescriptor descriptor$lambda$0$3() {
        return JsonObjectSerializer.INSTANCE.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SerialDescriptor descriptor$lambda$0$4() {
        return JsonArraySerializer.INSTANCE.getDescriptor();
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public JsonElement deserialize(Decoder decoder) {
        decoder.getClass();
        return vf1.j(decoder).i();
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, JsonElement jsonElement) {
        encoder.getClass();
        jsonElement.getClass();
        vf1.k(encoder);
        if (jsonElement instanceof JsonPrimitive) {
            encoder.e(JsonPrimitiveSerializer.INSTANCE, jsonElement);
            return;
        }
        if (jsonElement instanceof JsonObject) {
            encoder.e(JsonObjectSerializer.INSTANCE, jsonElement);
        } else if (jsonElement instanceof JsonArray) {
            encoder.e(JsonArraySerializer.INSTANCE, jsonElement);
        } else {
            ed0.b();
        }
    }
}
