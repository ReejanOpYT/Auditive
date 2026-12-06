package kotlinx.serialization.internal;

import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class DoubleArraySerializer extends PrimitiveArraySerializer<Double, double[], DoubleArrayBuilder> {
    public static final DoubleArraySerializer INSTANCE = new DoubleArraySerializer();

    private DoubleArraySerializer() {
        super(DoubleSerializer.INSTANCE);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public void readElement(CompositeDecoder compositeDecoder, int i, DoubleArrayBuilder doubleArrayBuilder, boolean z) {
        compositeDecoder.getClass();
        doubleArrayBuilder.getClass();
        double dY = compositeDecoder.y(getDescriptor(), i);
        doubleArrayBuilder.b(doubleArrayBuilder.d() + 1);
        double[] dArr = doubleArrayBuilder.a;
        int i2 = doubleArrayBuilder.b;
        doubleArrayBuilder.b = i2 + 1;
        dArr[i2] = dY;
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public DoubleArrayBuilder toBuilder(double[] dArr) {
        dArr.getClass();
        DoubleArrayBuilder doubleArrayBuilder = new DoubleArrayBuilder();
        doubleArrayBuilder.a = dArr;
        doubleArrayBuilder.b = dArr.length;
        doubleArrayBuilder.b(10);
        return doubleArrayBuilder;
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public void writeContent(CompositeEncoder compositeEncoder, double[] dArr, int i) {
        compositeEncoder.getClass();
        dArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.A(getDescriptor(), i2, dArr[i2]);
        }
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public double[] empty() {
        return new double[0];
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public int collectionSize(double[] dArr) {
        dArr.getClass();
        return dArr.length;
    }
}
