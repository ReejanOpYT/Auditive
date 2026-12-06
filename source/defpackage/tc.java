package defpackage;

import com.auditive.app.data.lyrics.LyricsTranslation$CachedTranslation;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tc extends LinkedHashMap {
    public final /* synthetic */ byte i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tc(int i, float f, boolean z, byte b) {
        super(i, f, z);
        this.i = b;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ boolean containsKey(Object obj) {
        switch (this.i) {
            case 0:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
            case 1:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
            case 2:
            default:
                return super.containsKey(obj);
            case 3:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
            case 4:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
            case 5:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
            case 6:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ boolean containsValue(Object obj) {
        switch (this.i) {
            case 0:
                if (obj instanceof List) {
                    return super.containsValue((List) obj);
                }
                return false;
            case 1:
                if (obj instanceof if0) {
                    return super.containsValue((if0) obj);
                }
                return false;
            case 2:
            default:
                return super.containsValue(obj);
            case 3:
                if (obj instanceof String) {
                    return super.containsValue((String) obj);
                }
                return false;
            case 4:
                if (obj instanceof String) {
                    return super.containsValue((String) obj);
                }
                return false;
            case 5:
                if (obj instanceof LyricsTranslation$CachedTranslation) {
                    return super.containsValue((LyricsTranslation$CachedTranslation) obj);
                }
                return false;
            case 6:
                if (obj instanceof List) {
                    return super.containsValue((List) obj);
                }
                return false;
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ Object get(Object obj) {
        switch (this.i) {
            case 0:
                if (obj instanceof String) {
                    return (List) super.get((String) obj);
                }
                return null;
            case 1:
                if (obj instanceof String) {
                    return (if0) super.get((String) obj);
                }
                return null;
            case 2:
            default:
                return super.get(obj);
            case 3:
                if (obj instanceof String) {
                    return (String) super.get((String) obj);
                }
                return null;
            case 4:
                if (obj instanceof String) {
                    return (String) super.get((String) obj);
                }
                return null;
            case 5:
                if (obj instanceof String) {
                    return (LyricsTranslation$CachedTranslation) super.get((String) obj);
                }
                return null;
            case 6:
                if (obj instanceof String) {
                    return (List) super.get((String) obj);
                }
                return null;
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        switch (this.i) {
            case 0:
                return !(obj instanceof String) ? obj2 : (List) super.getOrDefault((String) obj, (List) obj2);
            case 1:
                return !(obj instanceof String) ? obj2 : (if0) super.getOrDefault((String) obj, (if0) obj2);
            case 2:
            default:
                return super.getOrDefault(obj, obj2);
            case 3:
                return !(obj instanceof String) ? obj2 : (String) super.getOrDefault((String) obj, (String) obj2);
            case 4:
                return !(obj instanceof String) ? obj2 : (String) super.getOrDefault((String) obj, (String) obj2);
            case 5:
                return !(obj instanceof String) ? obj2 : (LyricsTranslation$CachedTranslation) super.getOrDefault((String) obj, (LyricsTranslation$CachedTranslation) obj2);
            case 6:
                return !(obj instanceof String) ? obj2 : (List) super.getOrDefault((String) obj, (List) obj2);
        }
    }

    @Override // java.util.HashMap, java.util.Map
    public /* bridge */ boolean remove(Object obj, Object obj2) {
        switch (this.i) {
            case 0:
                if ((obj instanceof String) && (obj2 instanceof List)) {
                    return super.remove((String) obj, (List) obj2);
                }
                return false;
            case 1:
                if ((obj instanceof String) && (obj2 instanceof if0)) {
                    return super.remove((String) obj, (if0) obj2);
                }
                return false;
            case 2:
            default:
                return super.remove(obj, obj2);
            case 3:
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    return super.remove((String) obj, (String) obj2);
                }
                return false;
            case 4:
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    return super.remove((String) obj, (String) obj2);
                }
                return false;
            case 5:
                if ((obj instanceof String) && (obj2 instanceof LyricsTranslation$CachedTranslation)) {
                    return super.remove((String) obj, (LyricsTranslation$CachedTranslation) obj2);
                }
                return false;
            case 6:
                if ((obj instanceof String) && (obj2 instanceof List)) {
                    return super.remove((String) obj, (List) obj2);
                }
                return false;
        }
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        switch (this.i) {
            case 0:
                return super.size() > 6;
            case 1:
                entry.getClass();
                return super.size() > 64;
            case 2:
                return size() > 4;
            case 3:
                return super.size() > 300;
            case 4:
                entry.getClass();
                return super.size() > 128;
            case 5:
                entry.getClass();
                return super.size() > 12;
            default:
                return super.size() > 80;
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ Object remove(Object obj) {
        switch (this.i) {
            case 0:
                if (obj instanceof String) {
                    return (List) super.remove((String) obj);
                }
                return null;
            case 1:
                if (obj instanceof String) {
                    return (if0) super.remove((String) obj);
                }
                return null;
            case 2:
            default:
                return super.remove(obj);
            case 3:
                if (obj instanceof String) {
                    return (String) super.remove((String) obj);
                }
                return null;
            case 4:
                if (obj instanceof String) {
                    return (String) super.remove((String) obj);
                }
                return null;
            case 5:
                if (obj instanceof String) {
                    return (LyricsTranslation$CachedTranslation) super.remove((String) obj);
                }
                return null;
            case 6:
                if (obj instanceof String) {
                    return (List) super.remove((String) obj);
                }
                return null;
        }
    }
}
