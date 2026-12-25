package com.android.systemui.kairos;

import com.android.systemui.kairos.util.Maybe;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateScopeKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function2 f$0;

    public /* synthetic */ StateScopeKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object objM5873presentae06X6M;
        int i = this.$r8$classId;
        Function2 function2 = this.f$0;
        switch (i) {
            case 0:
                StateScopeKt$$ExternalSyntheticLambda37 stateScopeKt$$ExternalSyntheticLambda37 = new StateScopeKt$$ExternalSyntheticLambda37(0);
                stateScopeKt$$ExternalSyntheticLambda37.f$0 = function2;
                stateScopeKt$$ExternalSyntheticLambda37.f$1 = obj2;
                VarHandle.storeStoreFence();
                return TransactionalKt.transactionally(stateScopeKt$$ExternalSyntheticLambda37);
            case 1:
                StateScopeKt$$ExternalSyntheticLambda37 stateScopeKt$$ExternalSyntheticLambda372 = new StateScopeKt$$ExternalSyntheticLambda37(5);
                stateScopeKt$$ExternalSyntheticLambda372.f$0 = function2;
                stateScopeKt$$ExternalSyntheticLambda372.f$1 = obj2;
                VarHandle.storeStoreFence();
                return stateScopeKt$$ExternalSyntheticLambda372;
            case 2:
                StateScopeKt$$ExternalSyntheticLambda37 stateScopeKt$$ExternalSyntheticLambda373 = new StateScopeKt$$ExternalSyntheticLambda37(4);
                stateScopeKt$$ExternalSyntheticLambda373.f$0 = function2;
                stateScopeKt$$ExternalSyntheticLambda373.f$1 = obj2;
                VarHandle.storeStoreFence();
                return TransactionalKt.transactionally(stateScopeKt$$ExternalSyntheticLambda373);
            case 3:
                StateScopeKt$$ExternalSyntheticLambda37 stateScopeKt$$ExternalSyntheticLambda374 = new StateScopeKt$$ExternalSyntheticLambda37(1);
                stateScopeKt$$ExternalSyntheticLambda374.f$0 = function2;
                stateScopeKt$$ExternalSyntheticLambda374.f$1 = obj2;
                VarHandle.storeStoreFence();
                return stateScopeKt$$ExternalSyntheticLambda374;
            case 4:
                Map map = (Map) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    entry.getKey();
                    Object objM5871unboximpl = ((Maybe) entry.getValue()).m5871unboximpl();
                    if (objM5871unboximpl == Maybe.MissingValue.INSTANCE) {
                        objM5873presentae06X6M = Maybe.Companion.m5872getAbsentf9iE5qs();
                    } else {
                        Maybe.Companion companion = Maybe.Companion;
                        StateScopeKt$$ExternalSyntheticLambda37 stateScopeKt$$ExternalSyntheticLambda375 = new StateScopeKt$$ExternalSyntheticLambda37(3);
                        stateScopeKt$$ExternalSyntheticLambda375.f$0 = function2;
                        stateScopeKt$$ExternalSyntheticLambda375.f$1 = objM5871unboximpl;
                        VarHandle.storeStoreFence();
                        objM5873presentae06X6M = companion.m5873presentae06X6M(stateScopeKt$$ExternalSyntheticLambda375);
                    }
                    linkedHashMap.put(key, new Maybe(objM5873presentae06X6M));
                }
                return linkedHashMap;
            case 5:
                StateScopeKt$$ExternalSyntheticLambda7 stateScopeKt$$ExternalSyntheticLambda7 = new StateScopeKt$$ExternalSyntheticLambda7(3);
                stateScopeKt$$ExternalSyntheticLambda7.f$0 = function2;
                stateScopeKt$$ExternalSyntheticLambda7.f$1 = (Map.Entry) obj2;
                VarHandle.storeStoreFence();
                return TransactionalKt.transactionally(stateScopeKt$$ExternalSyntheticLambda7);
            default:
                return (State) function2.invoke((KairosScope) obj, (Map.Entry) obj2);
        }
    }
}
