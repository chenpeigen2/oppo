package com.android.systemui.log.table;

import com.android.systemui.kairos.State;
import com.android.systemui.kairos.TransactionEffectScope;
import com.android.systemui.kairos.internal.BuildScopeImpl$observeSync$1$scope$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DiffableExtensionsKairosKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ State f$0;
    public /* synthetic */ TableLogBuffer f$1;
    public /* synthetic */ String f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        this.f$1.logDiffs(this.f$2, (Diffable) ((BuildScopeImpl$observeSync$1$scope$1) ((TransactionEffectScope) obj)).$$delegate_0.sample(this.f$0), (Diffable) obj2);
        return Unit.INSTANCE;
    }
}
