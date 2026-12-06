package kotlinx.serialization.internal;

import defpackage.cf2;
import defpackage.ec1;
import defpackage.ed0;
import defpackage.gn4;
import defpackage.gw6;
import defpackage.oa6;
import defpackage.pt1;
import defpackage.qr;
import defpackage.ua6;
import defpackage.wv6;
import defpackage.xl3;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ObjectSerializer<T> implements KSerializer {
    private List<? extends Annotation> _annotations;
    private final Lazy descriptor$delegate;
    private final T objectInstance;

    public ObjectSerializer(String str, T t) {
        str.getClass();
        t.getClass();
        this.objectInstance = t;
        this._annotations = pt1.i;
        this.descriptor$delegate = ec1.g0(xl3.m, new cf2((Object) str, (Object) this, (byte) 23));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SerialDescriptor descriptor_delegate$lambda$0(String str, ObjectSerializer objectSerializer) {
        gw6 gw6Var = gw6.h;
        SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[0];
        str.getClass();
        if (wv6.f0(str)) {
            ed0.j("Blank serial names are prohibited");
            return null;
        }
        if (gw6Var == gw6.e) {
            ed0.j("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        ClassSerialDescriptorBuilder classSerialDescriptorBuilder = new ClassSerialDescriptorBuilder(str);
        descriptor_delegate$lambda$0$0(objectSerializer, classSerialDescriptorBuilder);
        return new oa6(str, gw6Var, classSerialDescriptorBuilder.c.size(), qr.l0(serialDescriptorArr), classSerialDescriptorBuilder);
    }

    private static final Unit descriptor_delegate$lambda$0$0(ObjectSerializer objectSerializer, ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
        classSerialDescriptorBuilder.getClass();
        List<? extends Annotation> list = objectSerializer._annotations;
        list.getClass();
        classSerialDescriptorBuilder.b = list;
        return Unit.a;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public T deserialize(Decoder decoder) {
        decoder.getClass();
        SerialDescriptor descriptor = getDescriptor();
        CompositeDecoder compositeDecoderC = decoder.c(descriptor);
        int iW = compositeDecoderC.w(getDescriptor());
        if (iW != -1) {
            throw new ua6(gn4.l(iW, "Unexpected index "));
        }
        compositeDecoderC.b(descriptor);
        return this.objectInstance;
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.descriptor$delegate.getValue();
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, T t) {
        encoder.getClass();
        t.getClass();
        encoder.c(getDescriptor()).b(getDescriptor());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ObjectSerializer(String str, T t, Annotation[] annotationArr) {
        this(str, t);
        str.getClass();
        t.getClass();
        annotationArr.getClass();
        List<? extends Annotation> listAsList = Arrays.asList(annotationArr);
        listAsList.getClass();
        this._annotations = listAsList;
    }
}
