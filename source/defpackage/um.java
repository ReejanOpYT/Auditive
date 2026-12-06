package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class um {
    public static final um i;
    public static final um m;
    public static final um n;
    public static final /* synthetic */ um[] o;

    static {
        um umVar = new um("UNCOMPRESSED", 0);
        i = umVar;
        um umVar2 = new um("ANDROID7", 1);
        m = umVar2;
        um umVar3 = new um("UNIVERSAL", 2);
        n = umVar3;
        o = new um[]{umVar, umVar2, umVar3};
    }

    public static um valueOf(String str) {
        return (um) Enum.valueOf(um.class, str);
    }

    public static um[] values() {
        return (um[]) o.clone();
    }
}
