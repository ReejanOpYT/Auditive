package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class du7 {
    public static final vt7 n;
    public static final xt7 o;
    public static final zt7 p;
    public static final /* synthetic */ du7[] q;
    public final fu7 i;
    public final byte m;

    /* JADX INFO: Fake field, exist only in values array */
    du7 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    du7 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    du7 EF2;

    static {
        du7 du7Var = new du7("DOUBLE", 0, fu7.DOUBLE, 1);
        du7 du7Var2 = new du7("FLOAT", 1, fu7.FLOAT, 5);
        fu7 fu7Var = fu7.LONG;
        du7 du7Var3 = new du7("INT64", 2, fu7Var, 0);
        du7 du7Var4 = new du7("UINT64", 3, fu7Var, 0);
        fu7 fu7Var2 = fu7.INT;
        du7 du7Var5 = new du7("INT32", 4, fu7Var2, 0);
        du7 du7Var6 = new du7("FIXED64", 5, fu7Var, 1);
        du7 du7Var7 = new du7("FIXED32", 6, fu7Var2, 5);
        du7 du7Var8 = new du7("BOOL", 7, fu7.BOOLEAN, 0);
        vt7 vt7Var = new vt7("STRING", 8, fu7.STRING, 2);
        n = vt7Var;
        fu7 fu7Var3 = fu7.MESSAGE;
        xt7 xt7Var = new xt7("GROUP", 9, fu7Var3, 3);
        o = xt7Var;
        zt7 zt7Var = new zt7("MESSAGE", 10, fu7Var3, 2);
        p = zt7Var;
        q = new du7[]{du7Var, du7Var2, du7Var3, du7Var4, du7Var5, du7Var6, du7Var7, du7Var8, vt7Var, xt7Var, zt7Var, new bu7("BYTES", 11, fu7.BYTE_STRING, 2), new du7("UINT32", 12, fu7Var2, 0), new du7("ENUM", 13, fu7.ENUM, 0), new du7("SFIXED32", 14, fu7Var2, 5), new du7("SFIXED64", 15, fu7Var, 1), new du7("SINT32", 16, fu7Var2, 0), new du7("SINT64", 17, fu7Var, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public du7(String str, int i, fu7 fu7Var, int i2) {
        super(str, i);
        this.i = fu7Var;
        this.m = i2;
    }

    public static du7 valueOf(String str) {
        return (du7) Enum.valueOf(du7.class, str);
    }

    public static du7[] values() {
        return (du7[]) q.clone();
    }
}
