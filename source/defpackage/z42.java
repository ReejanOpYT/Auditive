package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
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
public final class z42 {
    public static final z42 m;
    public static final z42 n;
    public static final z42[] o;
    public static final /* synthetic */ z42[] p;
    public final byte i;

    /* JADX INFO: Fake field, exist only in values array */
    z42 EF0;

    static {
        bc3 bc3Var = bc3.DOUBLE;
        z42 z42Var = new z42("DOUBLE", 0, 0, 1, bc3Var);
        bc3 bc3Var2 = bc3.FLOAT;
        z42 z42Var2 = new z42("FLOAT", 1, 1, 1, bc3Var2);
        bc3 bc3Var3 = bc3.LONG;
        z42 z42Var3 = new z42("INT64", 2, 2, 1, bc3Var3);
        z42 z42Var4 = new z42("UINT64", 3, 3, 1, bc3Var3);
        bc3 bc3Var4 = bc3.INT;
        z42 z42Var5 = new z42("INT32", 4, 4, 1, bc3Var4);
        z42 z42Var6 = new z42("FIXED64", 5, 5, 1, bc3Var3);
        z42 z42Var7 = new z42("FIXED32", 6, 6, 1, bc3Var4);
        bc3 bc3Var5 = bc3.BOOLEAN;
        z42 z42Var8 = new z42("BOOL", 7, 7, 1, bc3Var5);
        bc3 bc3Var6 = bc3.STRING;
        z42 z42Var9 = new z42("STRING", 8, 8, 1, bc3Var6);
        bc3 bc3Var7 = bc3.MESSAGE;
        z42 z42Var10 = new z42("MESSAGE", 9, 9, 1, bc3Var7);
        bc3 bc3Var8 = bc3.BYTE_STRING;
        z42 z42Var11 = new z42("BYTES", 10, 10, 1, bc3Var8);
        z42 z42Var12 = new z42("UINT32", 11, 11, 1, bc3Var4);
        bc3 bc3Var9 = bc3.ENUM;
        z42 z42Var13 = new z42("ENUM", 12, 12, 1, bc3Var9);
        z42 z42Var14 = new z42("SFIXED32", 13, 13, 1, bc3Var4);
        z42 z42Var15 = new z42("SFIXED64", 14, 14, 1, bc3Var3);
        z42 z42Var16 = new z42("SINT32", 15, 15, 1, bc3Var4);
        z42 z42Var17 = new z42("SINT64", 16, 16, 1, bc3Var3);
        z42 z42Var18 = new z42("GROUP", 17, 17, 1, bc3Var7);
        z42 z42Var19 = new z42("DOUBLE_LIST", 18, 18, 2, bc3Var);
        z42 z42Var20 = new z42("FLOAT_LIST", 19, 19, 2, bc3Var2);
        z42 z42Var21 = new z42("INT64_LIST", 20, 20, 2, bc3Var3);
        z42 z42Var22 = new z42("UINT64_LIST", 21, 21, 2, bc3Var3);
        z42 z42Var23 = new z42("INT32_LIST", 22, 22, 2, bc3Var4);
        z42 z42Var24 = new z42("FIXED64_LIST", 23, 23, 2, bc3Var3);
        z42 z42Var25 = new z42("FIXED32_LIST", 24, 24, 2, bc3Var4);
        z42 z42Var26 = new z42("BOOL_LIST", 25, 25, 2, bc3Var5);
        z42 z42Var27 = new z42("STRING_LIST", 26, 26, 2, bc3Var6);
        z42 z42Var28 = new z42("MESSAGE_LIST", 27, 27, 2, bc3Var7);
        z42 z42Var29 = new z42("BYTES_LIST", 28, 28, 2, bc3Var8);
        z42 z42Var30 = new z42("UINT32_LIST", 29, 29, 2, bc3Var4);
        z42 z42Var31 = new z42("ENUM_LIST", 30, 30, 2, bc3Var9);
        z42 z42Var32 = new z42("SFIXED32_LIST", 31, 31, 2, bc3Var4);
        z42 z42Var33 = new z42("SFIXED64_LIST", 32, 32, 2, bc3Var3);
        z42 z42Var34 = new z42("SINT32_LIST", 33, 33, 2, bc3Var4);
        z42 z42Var35 = new z42("SINT64_LIST", 34, 34, 2, bc3Var3);
        z42 z42Var36 = new z42("DOUBLE_LIST_PACKED", 35, 35, 3, bc3Var);
        m = z42Var36;
        z42 z42Var37 = new z42("FLOAT_LIST_PACKED", 36, 36, 3, bc3Var2);
        z42 z42Var38 = new z42("INT64_LIST_PACKED", 37, 37, 3, bc3Var3);
        z42 z42Var39 = new z42("UINT64_LIST_PACKED", 38, 38, 3, bc3Var3);
        z42 z42Var40 = new z42("INT32_LIST_PACKED", 39, 39, 3, bc3Var4);
        z42 z42Var41 = new z42("FIXED64_LIST_PACKED", 40, 40, 3, bc3Var3);
        z42 z42Var42 = new z42("FIXED32_LIST_PACKED", 41, 41, 3, bc3Var4);
        z42 z42Var43 = new z42("BOOL_LIST_PACKED", 42, 42, 3, bc3Var5);
        z42 z42Var44 = new z42("UINT32_LIST_PACKED", 43, 43, 3, bc3Var4);
        z42 z42Var45 = new z42("ENUM_LIST_PACKED", 44, 44, 3, bc3Var9);
        z42 z42Var46 = new z42("SFIXED32_LIST_PACKED", 45, 45, 3, bc3Var4);
        z42 z42Var47 = new z42("SFIXED64_LIST_PACKED", 46, 46, 3, bc3Var3);
        z42 z42Var48 = new z42("SINT32_LIST_PACKED", 47, 47, 3, bc3Var4);
        z42 z42Var49 = new z42("SINT64_LIST_PACKED", 48, 48, 3, bc3Var3);
        n = z42Var49;
        p = new z42[]{z42Var, z42Var2, z42Var3, z42Var4, z42Var5, z42Var6, z42Var7, z42Var8, z42Var9, z42Var10, z42Var11, z42Var12, z42Var13, z42Var14, z42Var15, z42Var16, z42Var17, z42Var18, z42Var19, z42Var20, z42Var21, z42Var22, z42Var23, z42Var24, z42Var25, z42Var26, z42Var27, z42Var28, z42Var29, z42Var30, z42Var31, z42Var32, z42Var33, z42Var34, z42Var35, z42Var36, z42Var37, z42Var38, z42Var39, z42Var40, z42Var41, z42Var42, z42Var43, z42Var44, z42Var45, z42Var46, z42Var47, z42Var48, z42Var49, new z42("GROUP_LIST", 49, 49, 2, bc3Var7), new z42("MAP", 50, 50, 4, bc3.VOID)};
        z42[] z42VarArrValues = values();
        o = new z42[z42VarArrValues.length];
        for (z42 z42Var50 : z42VarArrValues) {
            o[z42Var50.i] = z42Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public z42(String str, int i, int i2, int i3, bc3 bc3Var) {
        super(str, i);
        this.i = i2;
        int iC = oj5.C(i3);
        if (iC == 1 || iC == 3) {
            Class cls = bc3Var.i;
        }
        if (i3 == 1) {
            bc3Var.ordinal();
        }
    }

    public static z42 valueOf(String str) {
        return (z42) Enum.valueOf(z42.class, str);
    }

    public static z42[] values() {
        return (z42[]) p.clone();
    }
}
