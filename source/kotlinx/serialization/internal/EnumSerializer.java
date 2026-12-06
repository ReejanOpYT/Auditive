package kotlinx.serialization.internal;

import defpackage.iv1;
import defpackage.lz6;
import defpackage.md;
import defpackage.qr;
import defpackage.ua6;
import java.lang.Enum;
import java.util.Arrays;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumSerializer<T extends Enum<T>> implements KSerializer {
    private final Lazy descriptor$delegate;
    private SerialDescriptor overriddenDescriptor;
    private final T[] values;

    public EnumSerializer(String str, T[] tArr) {
        str.getClass();
        tArr.getClass();
        this.values = tArr;
        this.descriptor$delegate = new lz6(new md(this, str, (byte) 20));
    }

    private final SerialDescriptor createUnmarkedDescriptor(String str) {
        iv1 iv1Var = new iv1(str, this.values.length);
        for (T t : this.values) {
            iv1Var.k(t.name(), false);
        }
        return iv1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SerialDescriptor descriptor_delegate$lambda$0(EnumSerializer enumSerializer, String str) {
        SerialDescriptor serialDescriptor = enumSerializer.overriddenDescriptor;
        return serialDescriptor == null ? enumSerializer.createUnmarkedDescriptor(str) : serialDescriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public T deserialize(Decoder decoder) {
        decoder.getClass();
        int iG = decoder.g(getDescriptor());
        if (iG >= 0) {
            T[] tArr = this.values;
            if (iG < tArr.length) {
                return tArr[iG];
            }
        }
        throw new ua6(iG + " is not among valid " + getDescriptor().a() + " enum values, values size is " + this.values.length);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.descriptor$delegate.getValue();
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, T t) {
        encoder.getClass();
        t.getClass();
        int iA0 = qr.a0(t, this.values);
        if (iA0 != -1) {
            encoder.t(getDescriptor(), iA0);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(t);
        String strA = getDescriptor().a();
        String string = Arrays.toString(this.values);
        string.getClass();
        sb.append(" is not a valid enum ");
        sb.append(strA);
        sb.append(", must be one of ");
        sb.append(string);
        throw new ua6(sb.toString());
    }

    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().a() + '>';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnumSerializer(String str, T[] tArr, SerialDescriptor serialDescriptor) {
        this(str, tArr);
        str.getClass();
        tArr.getClass();
        serialDescriptor.getClass();
        this.overriddenDescriptor = serialDescriptor;
    }
}
