package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vk7 {
    public final String a;
    public final int b;
    public final int c;
    public final List d;
    public final List e;
    public final boolean f;
    public final boolean g;
    public final int h;

    public vk7(String str, int i, int i2, List list, List list2, boolean z, boolean z2, int i3) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = list;
        this.e = list2;
        this.f = z;
        this.g = z2;
        this.h = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vk7)) {
            return false;
        }
        vk7 vk7Var = (vk7) obj;
        return this.a.equals(vk7Var.a) && this.b == vk7Var.b && this.c == vk7Var.c && this.d.equals(vk7Var.d) && this.e.equals(vk7Var.e) && this.f == vk7Var.f && this.g == vk7Var.g && this.h == vk7Var.h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + gn4.e(gn4.e(gn4.f(gn4.f(g21.c(this.c, g21.c(this.b, this.a.hashCode() * 31, 31), 31), this.d, 31), this.e, 31), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbR = oj5.r(this.b, "UsbDacInfo(name=", this.a, ", vendorId=", ", productId=");
        sbR.append(this.c);
        sbR.append(", sampleRatesHz=");
        sbR.append(this.d);
        sbR.append(", channelCounts=");
        sbR.append(this.e);
        sbR.append(", usbPermissionGranted=");
        sbR.append(this.f);
        sbR.append(", hasUsbPeripheral=");
        sbR.append(this.g);
        sbR.append(", deviceId=");
        sbR.append(this.h);
        sbR.append(")");
        return sbR.toString();
    }
}
