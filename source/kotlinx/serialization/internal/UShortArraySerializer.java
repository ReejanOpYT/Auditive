package kotlinx.serialization.internal;

import defpackage.li7;
import defpackage.mi7;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class UShortArraySerializer extends PrimitiveArraySerializer<li7, mi7, UShortArrayBuilder> {
    public static final UShortArraySerializer INSTANCE = new UShortArraySerializer();

    private UShortArraySerializer() {
        super(UShortSerializer.INSTANCE);
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public /* synthetic */ int collectionSize(Object obj) {
        return m177collectionSizerL5Bavg(((mi7) obj).i);
    }

    /* JADX INFO: renamed from: collectionSize-rL5Bavg, reason: not valid java name */
    public int m177collectionSizerL5Bavg(short[] sArr) {
        sArr.getClass();
        return sArr.length;
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public /* synthetic */ mi7 empty() {
        return new mi7(m178emptyamswpOA());
    }

    /* JADX INFO: renamed from: empty-amswpOA, reason: not valid java name */
    public short[] m178emptyamswpOA() {
        return new short[0];
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public void readElement(CompositeDecoder compositeDecoder, int i, UShortArrayBuilder uShortArrayBuilder, boolean z) {
        compositeDecoder.getClass();
        uShortArrayBuilder.getClass();
        short sB = compositeDecoder.z(getDescriptor(), i).B();
        uShortArrayBuilder.b(uShortArrayBuilder.d() + 1);
        short[] sArr = uShortArrayBuilder.a;
        int i2 = uShortArrayBuilder.b;
        uShortArrayBuilder.b = i2 + 1;
        sArr[i2] = sB;
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public /* synthetic */ Object toBuilder(Object obj) {
        return m179toBuilderrL5Bavg(((mi7) obj).i);
    }

    /* JADX INFO: renamed from: toBuilder-rL5Bavg, reason: not valid java name */
    public UShortArrayBuilder m179toBuilderrL5Bavg(short[] sArr) {
        sArr.getClass();
        UShortArrayBuilder uShortArrayBuilder = new UShortArrayBuilder();
        uShortArrayBuilder.a = sArr;
        uShortArrayBuilder.b = sArr.length;
        uShortArrayBuilder.b(10);
        return uShortArrayBuilder;
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public /* synthetic */ void writeContent(CompositeEncoder compositeEncoder, mi7 mi7Var, int i) {
        m180writeContenteny0XGE(compositeEncoder, mi7Var.i, i);
    }

    /* JADX INFO: renamed from: writeContent-eny0XGE, reason: not valid java name */
    public void m180writeContenteny0XGE(CompositeEncoder compositeEncoder, short[] sArr, int i) {
        compositeEncoder.getClass();
        sArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.h(getDescriptor(), i2).j(sArr[i2]);
        }
    }
}
