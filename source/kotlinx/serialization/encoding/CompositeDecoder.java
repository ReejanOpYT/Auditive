package kotlinx.serialization.encoding;

import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface CompositeDecoder {
    float D(SerialDescriptor serialDescriptor, int i);

    SerializersModule a();

    void b(SerialDescriptor serialDescriptor);

    long h(SerialDescriptor serialDescriptor, int i);

    int l(SerialDescriptor serialDescriptor, int i);

    Object m(SerialDescriptor serialDescriptor, int i, DeserializationStrategy deserializationStrategy, Object obj);

    char o(SerialDescriptor serialDescriptor, int i);

    byte p(SerialDescriptor serialDescriptor, int i);

    boolean r(SerialDescriptor serialDescriptor, int i);

    String s(SerialDescriptor serialDescriptor, int i);

    Object u(SerialDescriptor serialDescriptor, int i, DeserializationStrategy deserializationStrategy, Object obj);

    short v(SerialDescriptor serialDescriptor, int i);

    int w(SerialDescriptor serialDescriptor);

    double y(SerialDescriptor serialDescriptor, int i);

    Decoder z(SerialDescriptor serialDescriptor, int i);
}
