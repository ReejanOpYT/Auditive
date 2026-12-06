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
public class cu7 {
    public static final yt7 i;
    public static final /* synthetic */ cu7[] m;

    /* JADX INFO: Fake field, exist only in values array */
    cu7 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    cu7 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    cu7 EF2;

    static {
        cu7 cu7Var = new cu7("DOUBLE", 0, eu7.DOUBLE, 1);
        cu7 cu7Var2 = new cu7("FLOAT", 1, eu7.FLOAT, 5);
        eu7 eu7Var = eu7.LONG;
        cu7 cu7Var3 = new cu7("INT64", 2, eu7Var, 0);
        cu7 cu7Var4 = new cu7("UINT64", 3, eu7Var, 0);
        eu7 eu7Var2 = eu7.INT;
        cu7 cu7Var5 = new cu7("INT32", 4, eu7Var2, 0);
        cu7 cu7Var6 = new cu7("FIXED64", 5, eu7Var, 1);
        cu7 cu7Var7 = new cu7("FIXED32", 6, eu7Var2, 5);
        cu7 cu7Var8 = new cu7("BOOL", 7, eu7.BOOLEAN, 0);
        ut7 ut7Var = new ut7("STRING", 8, eu7.STRING, 2);
        eu7 eu7Var3 = eu7.MESSAGE;
        wt7 wt7Var = new wt7("GROUP", 9, eu7Var3, 3);
        yt7 yt7Var = new yt7("MESSAGE", 10, eu7Var3, 2);
        i = yt7Var;
        m = new cu7[]{cu7Var, cu7Var2, cu7Var3, cu7Var4, cu7Var5, cu7Var6, cu7Var7, cu7Var8, ut7Var, wt7Var, yt7Var, new au7("BYTES", 11, eu7.BYTE_STRING, 2), new cu7("UINT32", 12, eu7Var2, 0), new cu7("ENUM", 13, eu7.ENUM, 0), new cu7("SFIXED32", 14, eu7Var2, 5), new cu7("SFIXED64", 15, eu7Var, 1), new cu7("SINT32", 16, eu7Var2, 0), new cu7("SINT64", 17, eu7Var, 0)};
    }

    public cu7(String str, int i2, eu7 eu7Var, int i3) {
        super(str, i2);
    }

    public static cu7 valueOf(String str) {
        return (cu7) Enum.valueOf(cu7.class, str);
    }

    public static cu7[] values() {
        return (cu7[]) m.clone();
    }
}
