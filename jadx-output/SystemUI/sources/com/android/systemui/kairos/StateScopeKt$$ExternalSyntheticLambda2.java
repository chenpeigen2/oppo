package com.android.systemui.kairos;

import androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0;
import com.android.systemui.kairos.util.Maybe;
import com.android.systemui.kairos.util.MaybeKt;
import com.android.systemui.kairos.util.WithPrev;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateScopeKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ StateScopeKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Unit.INSTANCE, new Maybe(MaybeKt.maybeOf((Function1) obj2))));
            case 1:
                return new Maybe(MaybeKt.maybeOf(obj2));
            case 2:
                WithPrev withPrev = (WithPrev) obj2;
                Object objM5871unboximpl = ((Maybe) withPrev.previousValue).m5871unboximpl();
                Object objM5871unboximpl2 = ((Maybe) withPrev.newValue).m5871unboximpl();
                Maybe.MissingValue missingValue = Maybe.MissingValue.INSTANCE;
                Object objM5872getAbsentf9iE5qs = (objM5871unboximpl == missingValue || objM5871unboximpl2 == missingValue) ? Maybe.Companion.m5872getAbsentf9iE5qs() : Maybe.Companion.m5873presentae06X6M(new WithPrev(objM5871unboximpl, objM5871unboximpl2));
                return new Maybe(objM5872getAbsentf9iE5qs);
            case 3:
                return StateKt.getChanges((State) ((Map.Entry) obj2).getValue());
            case 4:
                return new Maybe(MaybeKt.maybeOf(obj2));
            case 5:
                TransactionScope transactionScope = (TransactionScope) obj;
                Map map = (Map) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    entry.getKey();
                    Object objM5871unboximpl3 = ((Maybe) entry.getValue()).m5871unboximpl();
                    linkedHashMap.put(key, new Maybe(objM5871unboximpl3 == Maybe.MissingValue.INSTANCE ? Maybe.Companion.m5872getAbsentf9iE5qs() : Maybe.Companion.m5873presentae06X6M(transactionScope.sample((Transactional) objM5871unboximpl3))));
                }
                return linkedHashMap;
            default:
                Map map2 = (Map) obj2;
                Object obj3 = map2.get(Unit.INSTANCE);
                if (obj3 != null) {
                    return (Maybe) obj3;
                }
                Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) map2, "applyLatest: expected result, but none present in: ");
                return null;
        }
    }
}
