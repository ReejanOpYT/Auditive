package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class d42 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ List m;

    public /* synthetic */ d42(byte b, sf2 sf2Var, List list) {
        this.i = b;
        this.m = list;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        List list = this.m;
        switch (b) {
            case 0:
                String str = (String) list.get(((Number) obj).intValue());
                str.getClass();
                return str;
            case 1:
                list.get(((Number) obj).intValue());
                return null;
            case 2:
                list.get(((Number) obj).intValue());
                return null;
            case 3:
                list.get(((Number) obj).intValue());
                return null;
            case 4:
                list.get(((Number) obj).intValue());
                return null;
            case 5:
                list.get(((Number) obj).intValue());
                return null;
            case 6:
                list.get(((Number) obj).intValue());
                return null;
            case 7:
                list.get(((Number) obj).intValue());
                return null;
            case 8:
                String str2 = (String) list.get(((Number) obj).intValue());
                str2.getClass();
                return str2;
            case 9:
                list.get(((Number) obj).intValue());
                return null;
            case 10:
                list.get(((Number) obj).intValue());
                return null;
            case 11:
                list.get(((Number) obj).intValue());
                return null;
            case 12:
                zs2 zs2Var = (zs2) list.get(((Number) obj).intValue());
                if (zs2Var instanceof xs2) {
                    return "date";
                }
                if (zs2Var instanceof ys2) {
                    return "track";
                }
                if (zs2Var instanceof vs2) {
                    return "album";
                }
                if (zs2Var instanceof ws2) {
                    return "artist";
                }
                ed0.b();
                return null;
            case 13:
                list.get(((Number) obj).intValue());
                return null;
            case 14:
                list.get(((Number) obj).intValue());
                return null;
            case 15:
                list.get(((Number) obj).intValue());
                return null;
            case 16:
                return "new_release_track";
            case 17:
                list.get(((Number) obj).intValue());
                return null;
            case 18:
                list.get(((Number) obj).intValue());
                return null;
            case 19:
                return "playlist_track";
            case 20:
                list.get(((Number) obj).intValue());
                return null;
            case 21:
                list.get(((Number) obj).intValue());
                return null;
            case 22:
                list.get(((Number) obj).intValue());
                return null;
            case 23:
                list.get(((Number) obj).intValue());
                return null;
            case 24:
                list.get(((Number) obj).intValue());
                return null;
            case 25:
                list.get(((Number) obj).intValue());
                return null;
            case 26:
                list.get(((Number) obj).intValue());
                return null;
            case 27:
                list.get(((Number) obj).intValue());
                return null;
            case 28:
                list.get(((Number) obj).intValue());
                return null;
            default:
                list.get(((Number) obj).intValue());
                return null;
        }
    }

    public /* synthetic */ d42(List list, byte b) {
        this.i = b;
        this.m = list;
    }
}
