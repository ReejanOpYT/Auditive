package kotlinx.serialization.internal;

import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class FloatArraySerializer extends PrimitiveArraySerializer<Float, float[], FloatArrayBuilder> {
    public static final FloatArraySerializer INSTANCE = new FloatArraySerializer();

    private FloatArraySerializer() {
        super(FloatSerializer.INSTANCE);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public void readElement(CompositeDecoder compositeDecoder, int i, FloatArrayBuilder floatArrayBuilder, boolean z) {
        compositeDecoder.getClass();
        floatArrayBuilder.getClass();
        float fD = compositeDecoder.D(getDescriptor(), i);
        floatArrayBuilder.b(floatArrayBuilder.d() + 1);
        float[] fArr = floatArrayBuilder.a;
        int i2 = floatArrayBuilder.b;
        floatArrayBuilder.b = i2 + 1;
        fArr[i2] = fD;
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public FloatArrayBuilder toBuilder(float[] fArr) {
        fArr.getClass();
        FloatArrayBuilder floatArrayBuilder = new FloatArrayBuilder();
        floatArrayBuilder.a = fArr;
        floatArrayBuilder.b = fArr.length;
        floatArrayBuilder.b(10);
        return floatArrayBuilder;
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public void writeContent(CompositeEncoder compositeEncoder, float[] fArr, int i) {
        compositeEncoder.getClass();
        fArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.n(getDescriptor(), i2, fArr[i2]);
        }
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public float[] empty() {
        return new float[0];
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public int collectionSize(float[] fArr) {
        fArr.getClass();
        return fArr.length;
    }
}
