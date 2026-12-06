package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xt1 {
    public final /* synthetic */ byte a;
    public Parcel b;

    public /* synthetic */ xt1(byte b) {
        this.a = b;
    }

    public final void a(byte b) {
        switch (this.a) {
            case 0:
                this.b.writeByte(b);
                break;
            default:
                this.b.writeByte(b);
                break;
        }
    }

    public final void b(float f) {
        switch (this.a) {
            case 0:
                this.b.writeFloat(f);
                break;
            default:
                this.b.writeFloat(f);
                break;
        }
    }

    public final void c(long j) {
        switch (this.a) {
            case 0:
                long jB = o77.b(j);
                byte b = 0;
                if (!p77.a(jB, 0L)) {
                    if (p77.a(jB, 4294967296L)) {
                        b = 1;
                    } else if (p77.a(jB, 8589934592L)) {
                        b = 2;
                    }
                }
                a(b);
                if (!p77.a(o77.b(j), 0L)) {
                    b(o77.c(j));
                }
                break;
            default:
                long jB2 = o77.b(j);
                byte b2 = 0;
                if (!p77.a(jB2, 0L)) {
                    if (p77.a(jB2, 4294967296L)) {
                        b2 = 1;
                    } else if (p77.a(jB2, 8589934592L)) {
                        b2 = 2;
                    }
                }
                a(b2);
                if (!p77.a(o77.b(j), 0L)) {
                    b(o77.c(j));
                }
                break;
        }
    }
}
