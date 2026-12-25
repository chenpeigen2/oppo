package com.android.systemui.kairos;

import androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BuildScopeKt$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BuildScopeKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                Job.Key key = Job.Key;
                ((CompletableDeferred) obj2).cancel(null);
                return Unit.INSTANCE;
            case 1:
                Map map = (Map) ((DeferredValue) obj2).getValue();
                Unit unit = Unit.INSTANCE;
                if (map.containsKey(unit)) {
                    return map.getOrDefault(unit, BuildScopeKt$applyLatestSpec$outInit$1$2.INSTANCE);
                }
                Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) map, "applyLatest: expected initial result, but none present in: ");
                return null;
            case 2:
                return obj2;
            default:
                BuildScope buildScope = (BuildScope) obj;
                return buildScope.applySpec((Function1) buildScope.sample((State) obj2));
        }
    }
}
