package androidx.media3.common.util;

import android.os.Bundle;
import com.google.common.base.Function;
import com.google.common.collect.CollectPreconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BundleCollectionUtil {
    public static ImmutableList fromBundleList(Function function, List list) {
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        CollectPreconditions.checkNonnegative(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i = 0;
        int i2 = 0;
        while (i < list.size()) {
            Bundle bundle = (Bundle) list.get(i);
            bundle.getClass();
            Object objApply = function.apply(bundle);
            objApply.getClass();
            int i3 = i2 + 1;
            int iExpandedCapacity = ImmutableList.Builder.expandedCapacity(objArrCopyOf.length, i3);
            if (iExpandedCapacity > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iExpandedCapacity);
            }
            objArrCopyOf[i2] = objApply;
            i++;
            i2 = i3;
        }
        return ImmutableList.asImmutableList(i2, objArrCopyOf);
    }

    public static ArrayList toBundleArrayList(Collection collection, Function function) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) function.apply(it.next()));
        }
        return arrayList;
    }
}
