package io.grpc;

import io.grpc.Context;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PersistentHashArrayMappedTrie$Leaf implements PersistentHashArrayMappedTrie$Node {
    public final /* synthetic */ int $r8$classId;
    public final Object key;
    public final Object value;

    public /* synthetic */ PersistentHashArrayMappedTrie$Leaf(int i, Object obj, Object obj2) {
        this.$r8$classId = i;
        this.key = obj;
        this.value = obj2;
    }

    @Override // io.grpc.PersistentHashArrayMappedTrie$Node
    public final Object get(Context.Key key, int i, int i2) {
        int i3 = this.$r8$classId;
        Object obj = this.value;
        Object obj2 = this.key;
        switch (i3) {
            case 0:
                if (obj2 == key) {
                    return obj;
                }
                return null;
            default:
                int i4 = 0;
                while (true) {
                    Object[] objArr = (Object[]) obj2;
                    if (i4 >= objArr.length) {
                        return null;
                    }
                    if (objArr[i4] == key) {
                        return ((Object[]) obj)[i4];
                    }
                    i4++;
                }
        }
    }

    @Override // io.grpc.PersistentHashArrayMappedTrie$Node
    public final PersistentHashArrayMappedTrie$Node put(int i, Object obj, int i2, Object obj2) {
        PersistentHashArrayMappedTrie$Leaf persistentHashArrayMappedTrie$Leaf;
        int i3 = this.$r8$classId;
        Object obj3 = this.key;
        Object obj4 = this.value;
        int i4 = 0;
        int i5 = 1;
        switch (i3) {
            case 0:
                int iHashCode = obj3.hashCode();
                return iHashCode != i ? PersistentHashArrayMappedTrie$CompressedIndex.combine(new PersistentHashArrayMappedTrie$Leaf(i4, obj, obj2), i, this, iHashCode, i2) : obj3 == obj ? new PersistentHashArrayMappedTrie$Leaf(i4, obj, obj2) : new PersistentHashArrayMappedTrie$Leaf(i5, new Object[]{obj3, obj}, new Object[]{obj4, obj2});
            default:
                Object[] objArr = (Object[]) obj4;
                Object[] objArr2 = (Object[]) obj3;
                int iHashCode2 = objArr2[0].hashCode();
                if (iHashCode2 != i) {
                    return PersistentHashArrayMappedTrie$CompressedIndex.combine(new PersistentHashArrayMappedTrie$Leaf(i4, obj, obj2), i, this, iHashCode2, i2);
                }
                while (true) {
                    if (i4 >= objArr2.length) {
                        i4 = -1;
                    } else if (objArr2[i4] != obj) {
                        i4++;
                    }
                }
                if (i4 != -1) {
                    Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArr, objArr2.length);
                    objArrCopyOf[i4] = obj;
                    objArrCopyOf2[i4] = obj2;
                    persistentHashArrayMappedTrie$Leaf = new PersistentHashArrayMappedTrie$Leaf(i5, objArrCopyOf, objArrCopyOf2);
                } else {
                    Object[] objArrCopyOf3 = Arrays.copyOf(objArr2, objArr2.length + 1);
                    Object[] objArrCopyOf4 = Arrays.copyOf(objArr, objArr2.length + 1);
                    objArrCopyOf3[objArr2.length] = obj;
                    objArrCopyOf4[objArr2.length] = obj2;
                    persistentHashArrayMappedTrie$Leaf = new PersistentHashArrayMappedTrie$Leaf(i5, objArrCopyOf3, objArrCopyOf4);
                }
                return persistentHashArrayMappedTrie$Leaf;
        }
    }

    @Override // io.grpc.PersistentHashArrayMappedTrie$Node
    public final int size() {
        switch (this.$r8$classId) {
            case 0:
                return 1;
            default:
                return ((Object[]) this.value).length;
        }
    }

    public final String toString() {
        int i = this.$r8$classId;
        Object obj = this.key;
        Object obj2 = this.value;
        switch (i) {
            case 0:
                return String.format("Leaf(key=%s value=%s)", obj, obj2);
            default:
                Object[] objArr = (Object[]) obj2;
                StringBuilder sb = new StringBuilder("CollisionLeaf(");
                for (int i2 = 0; i2 < objArr.length; i2++) {
                    sb.append("(key=");
                    sb.append(((Object[]) obj)[i2]);
                    sb.append(" value=");
                    sb.append(objArr[i2]);
                    sb.append(") ");
                }
                sb.append(")");
                return sb.toString();
        }
    }
}
