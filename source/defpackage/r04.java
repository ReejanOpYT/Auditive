package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Pair;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r04 extends nc1 {
    public static Object I(Object obj, Map map) {
        map.getClass();
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static int J(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        return i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
    }

    public static Map K(Pair pair) {
        pair.getClass();
        Map mapSingletonMap = Collections.singletonMap(pair.i, pair.m);
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static Map L(Pair... pairArr) {
        if (pairArr.length <= 0) {
            return qt1.i;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(J(pairArr.length));
        R(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static Map M(Object obj, Map map) {
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.remove(obj);
        return O(linkedHashMap);
    }

    public static LinkedHashMap N(Pair... pairArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(J(pairArr.length));
        R(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static final Map O(LinkedHashMap linkedHashMap) {
        int size = linkedHashMap.size();
        if (size == 0) {
            return qt1.i;
        }
        if (size != 1) {
            return linkedHashMap;
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static LinkedHashMap P(Map map, Map map2) {
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static Map Q(Map map, Pair pair) {
        map.getClass();
        if (map.isEmpty()) {
            return K(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(pair.i, pair.m);
        return linkedHashMap;
    }

    public static final void R(HashMap map, Pair[] pairArr) {
        for (Pair pair : pairArr) {
            map.put(pair.i, pair.m);
        }
    }

    public static Map S(List list) {
        list.getClass();
        int size = list.size();
        if (size == 0) {
            return qt1.i;
        }
        if (size == 1) {
            return K((Pair) list.get(0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(J(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            linkedHashMap.put(pair.i, pair.m);
        }
        return linkedHashMap;
    }

    public static Map T(Map map) {
        map.getClass();
        int size = map.size();
        if (size == 0) {
            return qt1.i;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static LinkedHashMap U(Map map) {
        map.getClass();
        return new LinkedHashMap(map);
    }
}
