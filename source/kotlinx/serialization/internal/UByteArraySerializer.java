package kotlinx.serialization.internal;

import defpackage.ei7;
import kotlin.UByteArray;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class UByteArraySerializer extends PrimitiveArraySerializer<ei7, UByteArray, UByteArrayBuilder> {
    public static final UByteArraySerializer INSTANCE = new UByteArraySerializer();

    private UByteArraySerializer() {
        super(UByteSerializer.INSTANCE);
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public /* synthetic */ int collectionSize(Object obj) {
        return m159collectionSizeGBYM_sE(((UByteArray) obj).i);
    }

    /* JADX INFO: renamed from: collectionSize-GBYM_sE, reason: not valid java name */
    public int m159collectionSizeGBYM_sE(byte[] bArr) {
        bArr.getClass();
        return bArr.length;
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public /* synthetic */ UByteArray empty() {
        return new UByteArray(m160emptyTcUX1vc());
    }

    /* JADX INFO: renamed from: empty-TcUX1vc, reason: not valid java name */
    public byte[] m160emptyTcUX1vc() {
        return new byte[0];
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public void readElement(CompositeDecoder compositeDecoder, int i, UByteArrayBuilder uByteArrayBuilder, boolean z) {
        compositeDecoder.getClass();
        uByteArrayBuilder.getClass();
        byte bA = compositeDecoder.z(getDescriptor(), i).A();
        uByteArrayBuilder.b(uByteArrayBuilder.d() + 1);
        byte[] bArr = uByteArrayBuilder.a;
        int i2 = uByteArrayBuilder.b;
        uByteArrayBuilder.b = i2 + 1;
        bArr[i2] = bA;
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public /* synthetic */ Object toBuilder(Object obj) {
        return m161toBuilderGBYM_sE(((UByteArray) obj).i);
    }

    /* JADX INFO: renamed from: toBuilder-GBYM_sE, reason: not valid java name */
    public UByteArrayBuilder m161toBuilderGBYM_sE(byte[] bArr) {
        bArr.getClass();
        UByteArrayBuilder uByteArrayBuilder = new UByteArrayBuilder();
        uByteArrayBuilder.a = bArr;
        uByteArrayBuilder.b = bArr.length;
        uByteArrayBuilder.b(10);
        return uByteArrayBuilder;
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public /* synthetic */ void writeContent(CompositeEncoder compositeEncoder, UByteArray uByteArray, int i) {
        m162writeContentCoi6ktg(compositeEncoder, uByteArray.i, i);
    }

    /* JADX INFO: renamed from: writeContent-Coi6ktg, reason: not valid java name */
    public void m162writeContentCoi6ktg(CompositeEncoder compositeEncoder, byte[] bArr, int i) {
        compositeEncoder.getClass();
        bArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.h(getDescriptor(), i2).k(bArr[i2]);
        }
    }
}
