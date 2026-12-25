package com.android.systemui.util.condition;

import com.android.systemui.shared.condition.Monitor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ConditionalCoreStartable$$ExternalSyntheticLambda0 implements Monitor.Callback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ConditionalCoreStartable f$0;

    @Override // com.android.systemui.shared.condition.Monitor.Callback
    public final void onConditionsChanged(boolean z) {
        int i = this.$r8$classId;
        ConditionalCoreStartable conditionalCoreStartable = this.f$0;
        switch (i) {
            case 0:
                if (z) {
                    conditionalCoreStartable.mMonitor.removeSubscription(conditionalCoreStartable.mBootCompletedToken);
                    conditionalCoreStartable.mBootCompletedToken = null;
                    break;
                }
                break;
            default:
                if (z) {
                    conditionalCoreStartable.mMonitor.removeSubscription(conditionalCoreStartable.mStartToken);
                    conditionalCoreStartable.mStartToken = null;
                    conditionalCoreStartable.onStart();
                    break;
                }
                break;
        }
    }
}
