package com.android.systemui.kairos;

import androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0;
import com.android.systemui.kairos.util.Maybe;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BuildScopeKt$$ExternalSyntheticLambda10 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BuildScopeKt$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return ((Function1) obj2).invoke(obj);
            case 1:
                return Unit.INSTANCE;
            case 2:
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Unit.INSTANCE, new Maybe(Maybe.Companion.m5873presentae06X6M((Function1) obj2))));
            case 3:
                Map map = (Map) obj2;
                Object obj3 = map.get(Unit.INSTANCE);
                if (obj3 != null) {
                    return (Maybe) obj3;
                }
                Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) map, "applyLatest: expected result, but none present in: ");
                return null;
            default:
                return obj2;
        }
    }
}
