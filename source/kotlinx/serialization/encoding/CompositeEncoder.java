package kotlinx.serialization.encoding;

import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface CompositeEncoder {
    void A(SerialDescriptor serialDescriptor, int i, double d);

    void C(SerialDescriptor serialDescriptor, int i, long j);

    default boolean D(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return true;
    }

    void E(SerialDescriptor serialDescriptor, int i, char c);

    void b(SerialDescriptor serialDescriptor);

    void g(SerialDescriptor serialDescriptor, int i, byte b);

    Encoder h(SerialDescriptor serialDescriptor, int i);

    void m(SerialDescriptor serialDescriptor, int i, SerializationStrategy serializationStrategy, Object obj);

    void n(SerialDescriptor serialDescriptor, int i, float f);

    void o(int i, int i2, SerialDescriptor serialDescriptor);

    void r(SerialDescriptor serialDescriptor, int i, boolean z);

    void s(SerialDescriptor serialDescriptor, int i, String str);

    void x(SerialDescriptor serialDescriptor, int i, SerializationStrategy serializationStrategy, Object obj);

    void z(SerialDescriptor serialDescriptor, int i, short s);
}
