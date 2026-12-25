package com.android.systemui.education.domain.interactor;

import com.android.systemui.LauncherProxyService;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.contextualeducation.GestureType;
import com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyboardTouchpadEduInteractor$statsUpdateRequests$1$listener$1 implements LauncherProxyService.LauncherProxyListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
    public /* bridge */ /* synthetic */ void setAssistantOverridesRequested(int[] iArr) {
        super.setAssistantOverridesRequested(iArr);
    }

    @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
    public final void updateContextualEduStats(boolean z, GestureType gestureType) {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, new KeyboardTouchpadEduInteractor.StatsUpdateRequest(z, gestureType), KeyboardTouchpadEduInteractor.TAG, "updated state");
    }
}
