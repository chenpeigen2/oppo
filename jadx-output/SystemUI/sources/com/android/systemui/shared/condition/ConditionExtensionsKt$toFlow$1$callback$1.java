package com.android.systemui.shared.condition;

import com.android.systemui.shared.condition.Condition;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ConditionExtensionsKt$toFlow$1$callback$1 implements Condition.Callback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // com.android.systemui.shared.condition.Condition.Callback
    public final void onConditionChanged(Condition condition) {
        boolean zIsConditionSet = condition.isConditionSet();
        ProducerScope producerScope = this.$$this$callbackFlow;
        if (zIsConditionSet) {
            producerScope.mo11133trySendJP2dKIU(Boolean.valueOf(condition.isConditionMet()));
        } else {
            producerScope.mo11133trySendJP2dKIU(null);
        }
    }
}
