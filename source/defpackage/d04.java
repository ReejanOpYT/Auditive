package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class d04 implements Map.Entry, se3 {
    public final /* synthetic */ byte i;
    public final Object m;
    public final Object n;

    public d04(String str, List list) {
        this.i = (byte) 2;
        str.getClass();
        list.getClass();
        this.m = str;
        this.n = list;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        byte b = this.i;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
                return entry != null && ua3.m(entry.getKey(), obj2) && ua3.m(entry.getValue(), getValue());
            case 1:
            default:
                return super.equals(obj);
            case 2:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry2 = (Map.Entry) obj;
                return ua3.m(entry2.getKey(), (String) obj2) && ua3.m(entry2.getValue(), (List) this.n);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.i) {
            case 0:
                return this.m;
            case 1:
                return this.m;
            default:
                return (String) this.m;
        }
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        switch (this.i) {
            case 0:
                return this.n;
            case 1:
                return this.n;
            default:
                return (List) this.n;
        }
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                int iHashCode = obj != null ? obj.hashCode() : 0;
                Object value = getValue();
                return iHashCode ^ (value != null ? value.hashCode() : 0);
            case 1:
            default:
                return super.hashCode();
            case 2:
                return ((List) this.n).hashCode() ^ ((String) obj).hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public String toString() {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                return obj + "=" + getValue();
            case 1:
            default:
                return super.toString();
            case 2:
                return ((String) obj) + '=' + ((List) this.n);
        }
    }

    public /* synthetic */ d04(Object obj, Object obj2, byte b) {
        this.i = b;
        this.m = obj;
        this.n = obj2;
    }
}
