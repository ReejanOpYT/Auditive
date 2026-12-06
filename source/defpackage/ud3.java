package defpackage;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.TreeMap;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ud3 {
    public final LinkedHashMap a;

    public ud3(byte b) {
        switch (b) {
            case 1:
                this.a = new LinkedHashMap(0, 0.75f, true);
                break;
            case 2:
            default:
                this.a = new LinkedHashMap();
                break;
            case 3:
                this.a = new LinkedHashMap();
                break;
            case 4:
                this.a = new LinkedHashMap();
                break;
        }
    }

    public static String c(int i, int i2, String str) {
        return i + '-' + i2 + '-' + str;
    }

    public void a(yb4 yb4Var) {
        yb4Var.getClass();
        byte b = yb4Var.a;
        byte b2 = yb4Var.b;
        Integer numValueOf = Integer.valueOf(b);
        LinkedHashMap linkedHashMap = this.a;
        Object treeMap = linkedHashMap.get(numValueOf);
        if (treeMap == null) {
            treeMap = new TreeMap();
            linkedHashMap.put(numValueOf, treeMap);
        }
        TreeMap treeMap2 = (TreeMap) treeMap;
        if (treeMap2.containsKey(Integer.valueOf(b2))) {
            Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(b2)) + " with " + yb4Var);
        }
        treeMap2.put(Integer.valueOf(b2), yb4Var);
    }

    public JsonObject b() {
        return new JsonObject(this.a);
    }

    public JsonElement d(String str, JsonElement jsonElement) {
        jsonElement.getClass();
        return (JsonElement) this.a.put(str, jsonElement);
    }

    public ud3(j35 j35Var) {
        this.a = r04.U(j35Var.i);
    }
}
