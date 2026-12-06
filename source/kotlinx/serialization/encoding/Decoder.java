package kotlinx.serialization.encoding;

import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface Decoder {
    byte A();

    short B();

    float C();

    double E();

    SerializersModule a();

    CompositeDecoder c(SerialDescriptor serialDescriptor);

    boolean e();

    char f();

    int g(SerialDescriptor serialDescriptor);

    int j();

    default Object k(DeserializationStrategy deserializationStrategy) {
        deserializationStrategy.getClass();
        return deserializationStrategy.deserialize(this);
    }

    String n();

    long q();

    boolean t();

    Decoder x(SerialDescriptor serialDescriptor);
}
