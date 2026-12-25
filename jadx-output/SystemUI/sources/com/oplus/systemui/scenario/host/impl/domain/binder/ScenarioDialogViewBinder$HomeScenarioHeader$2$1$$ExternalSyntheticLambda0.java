package com.oplus.systemui.scenario.host.impl.domain.binder;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ScenarioDialogViewBinder$HomeScenarioHeader$2$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SnapshotStateList f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zIsEmpty;
        int i = this.$r8$classId;
        SnapshotStateList snapshotStateList = this.f$0;
        switch (i) {
            case 0:
                zIsEmpty = snapshotStateList.isEmpty();
                break;
            default:
                zIsEmpty = snapshotStateList.isEmpty();
                break;
        }
        return Boolean.valueOf(!zIsEmpty);
    }
}
