package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.GeneratedSerializer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class bh5 implements SerialDescriptor, qd0 {
    public final String a;
    public final GeneratedSerializer b;
    public final int c;
    public int d;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;

    public bh5(String str, GeneratedSerializer generatedSerializer, int i) {
        str.getClass();
        this.a = str;
        this.b = generatedSerializer;
        this.c = i;
        this.d = -1;
        String[] strArr = new String[i];
        final byte b = 0;
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i3 = this.c;
        this.f = new List[i3];
        this.g = new boolean[i3];
        this.h = qt1.i;
        qf2 qf2Var = new qf2(this) { // from class: ah5
            public final /* synthetic */ bh5 m;

            {
                this.m = this;
            }

            @Override // defpackage.qf2
            public final Object b() {
                KSerializer[] kSerializerArrChildSerializers;
                ArrayList arrayList;
                KSerializer[] kSerializerArrTypeParametersSerializers;
                byte b2 = b;
                bh5 bh5Var = this.m;
                switch (b2) {
                    case 0:
                        GeneratedSerializer generatedSerializer2 = bh5Var.b;
                        return (generatedSerializer2 == null || (kSerializerArrChildSerializers = generatedSerializer2.childSerializers()) == null) ? u14.S : kSerializerArrChildSerializers;
                    case 1:
                        GeneratedSerializer generatedSerializer3 = bh5Var.b;
                        if (generatedSerializer3 == null || (kSerializerArrTypeParametersSerializers = generatedSerializer3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(kSerializerArrTypeParametersSerializers.length);
                            for (KSerializer kSerializer : kSerializerArrTypeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return ta3.v(arrayList);
                    default:
                        return Integer.valueOf(nb1.x(bh5Var, (SerialDescriptor[]) bh5Var.j.getValue()));
                }
            }
        };
        xl3 xl3Var = xl3.m;
        this.i = ec1.g0(xl3Var, qf2Var);
        final byte b2 = 1;
        this.j = ec1.g0(xl3Var, new qf2(this) { // from class: ah5
            public final /* synthetic */ bh5 m;

            {
                this.m = this;
            }

            @Override // defpackage.qf2
            public final Object b() {
                KSerializer[] kSerializerArrChildSerializers;
                ArrayList arrayList;
                KSerializer[] kSerializerArrTypeParametersSerializers;
                byte b3 = b2;
                bh5 bh5Var = this.m;
                switch (b3) {
                    case 0:
                        GeneratedSerializer generatedSerializer2 = bh5Var.b;
                        return (generatedSerializer2 == null || (kSerializerArrChildSerializers = generatedSerializer2.childSerializers()) == null) ? u14.S : kSerializerArrChildSerializers;
                    case 1:
                        GeneratedSerializer generatedSerializer3 = bh5Var.b;
                        if (generatedSerializer3 == null || (kSerializerArrTypeParametersSerializers = generatedSerializer3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(kSerializerArrTypeParametersSerializers.length);
                            for (KSerializer kSerializer : kSerializerArrTypeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return ta3.v(arrayList);
                    default:
                        return Integer.valueOf(nb1.x(bh5Var, (SerialDescriptor[]) bh5Var.j.getValue()));
                }
            }
        });
        final byte b3 = 2;
        this.k = ec1.g0(xl3Var, new qf2(this) { // from class: ah5
            public final /* synthetic */ bh5 m;

            {
                this.m = this;
            }

            @Override // defpackage.qf2
            public final Object b() {
                KSerializer[] kSerializerArrChildSerializers;
                ArrayList arrayList;
                KSerializer[] kSerializerArrTypeParametersSerializers;
                byte b4 = b3;
                bh5 bh5Var = this.m;
                switch (b4) {
                    case 0:
                        GeneratedSerializer generatedSerializer2 = bh5Var.b;
                        return (generatedSerializer2 == null || (kSerializerArrChildSerializers = generatedSerializer2.childSerializers()) == null) ? u14.S : kSerializerArrChildSerializers;
                    case 1:
                        GeneratedSerializer generatedSerializer3 = bh5Var.b;
                        if (generatedSerializer3 == null || (kSerializerArrTypeParametersSerializers = generatedSerializer3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(kSerializerArrTypeParametersSerializers.length);
                            for (KSerializer kSerializer : kSerializerArrTypeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return ta3.v(arrayList);
                    default:
                        return Integer.valueOf(nb1.x(bh5Var, (SerialDescriptor[]) bh5Var.j.getValue()));
                }
            }
        });
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String a() {
        return this.a;
    }

    @Override // defpackage.qd0
    public final Set b() {
        return this.h.keySet();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public pd1 e() {
        return gw6.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bh5) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (ua3.m(this.a, serialDescriptor.a()) && Arrays.equals((SerialDescriptor[]) this.j.getValue(), (SerialDescriptor[]) ((bh5) obj).j.getValue())) {
                int iF = serialDescriptor.f();
                int i = this.c;
                if (i == iF) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (ua3.m(i(i2).a(), serialDescriptor.i(i2).a()) && ua3.m(i(i2).e(), serialDescriptor.i(i2).e())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int f() {
        return this.c;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String g(int i) {
        return this.e[i];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List getAnnotations() {
        return pt1.i;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? pt1.i : list;
    }

    public int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public SerialDescriptor i(int i) {
        return ((KSerializer[]) this.i.getValue())[i].getDescriptor();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean j(int i) {
        return this.g[i];
    }

    public final void k(String str, boolean z) {
        str.getClass();
        int i = this.d + 1;
        this.d = i;
        String[] strArr = this.e;
        strArr[i] = str;
        this.g[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                map.put(strArr[i2], Integer.valueOf(i2));
            }
            this.h = map;
        }
    }

    public String toString() {
        return nb1.Q(this);
    }
}
