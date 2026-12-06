package kotlinx.serialization.json;

import defpackage.fd1;
import defpackage.jd3;
import defpackage.mt;
import defpackage.ra6;
import defpackage.vf1;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class JsonNullSerializer implements KSerializer {
    public static final JsonNullSerializer INSTANCE = new JsonNullSerializer();
    private static final SerialDescriptor descriptor = fd1.j("kotlinx.serialization.json.JsonNull", ra6.e, new SerialDescriptor[0]);

    private JsonNullSerializer() {
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public JsonNull deserialize(Decoder decoder) {
        decoder.getClass();
        vf1.j(decoder);
        if (decoder.t()) {
            throw new jd3(mt.D(-1, "Expected 'null' literal", null, null, null));
        }
        return JsonNull.INSTANCE;
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, JsonNull jsonNull) {
        encoder.getClass();
        jsonNull.getClass();
        vf1.k(encoder);
        encoder.f();
    }
}
