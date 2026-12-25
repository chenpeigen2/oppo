package com.oplus.systemui.qs.scenario.data.repository;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.privacy.PrivacyItemController;
import java.util.List;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQSPrivacyRepository$privacyItems$1$callback$1 implements PrivacyItemController.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.privacy.PrivacyItemController.Callback
    public final void onPrivacyItemsChanged(List list) {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, list, "OplusQSPrivacyRepository", "updated state");
    }
}
