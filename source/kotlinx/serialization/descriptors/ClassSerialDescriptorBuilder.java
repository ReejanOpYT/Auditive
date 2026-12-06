package kotlinx.serialization.descriptors;

import defpackage.oj5;
import defpackage.pt1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ClassSerialDescriptorBuilder {
    public final String a;
    public List b;
    public final ArrayList c;
    public final HashSet d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;

    public ClassSerialDescriptorBuilder(String str) {
        str.getClass();
        this.a = str;
        this.b = pt1.i;
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    public final void a(String str, SerialDescriptor serialDescriptor, boolean z) {
        str.getClass();
        serialDescriptor.getClass();
        if (!this.d.add(str)) {
            StringBuilder sbS = oj5.s("Element with name '", str, "' is already registered in ");
            sbS.append(this.a);
            throw new IllegalArgumentException(sbS.toString().toString());
        }
        this.c.add(str);
        this.e.add(serialDescriptor);
        this.f.add(pt1.i);
        this.g.add(Boolean.valueOf(z));
    }
}
