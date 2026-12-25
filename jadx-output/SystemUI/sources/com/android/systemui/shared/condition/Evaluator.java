package com.android.systemui.shared.condition;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Evaluator {
    public static final Evaluator INSTANCE = new Evaluator();

    public static Boolean threeValuedAndOrOr(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            Boolean bool = (Boolean) it.next();
            if (bool == null) {
                z2 = true;
            } else if (bool.equals(Boolean.valueOf(z))) {
                return Boolean.valueOf(z);
            }
        }
        if (z2) {
            return null;
        }
        return Boolean.valueOf(!z);
    }

    public final Boolean evaluate(Collection<? extends Condition> collection, int i) {
        if (collection.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            Condition condition = (Condition) obj;
            if (condition.isConditionSet() && condition.isOverridingCondition) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            collection = arrayList;
        }
        Collection<? extends Condition> collection2 = collection;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection2, 10));
        for (Condition condition2 : collection2) {
            arrayList2.add(condition2.isConditionSet() ? Boolean.valueOf(condition2.isConditionMet()) : null);
        }
        return evaluate$vendor__oplus__packages__apps__systemui__shared__android_common__SystemUISharedLib(arrayList2, i);
    }

    public final Boolean evaluate$vendor__oplus__packages__apps__systemui__shared__android_common__SystemUISharedLib(Collection<Boolean> collection, int i) {
        if (collection.isEmpty()) {
            return null;
        }
        if (i == 0) {
            return threeValuedAndOrOr(collection, false);
        }
        if (i != 1) {
            return null;
        }
        return threeValuedAndOrOr(collection, true);
    }
}
