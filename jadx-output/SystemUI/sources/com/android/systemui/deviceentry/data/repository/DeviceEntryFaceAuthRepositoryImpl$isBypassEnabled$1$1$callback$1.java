package com.android.systemui.deviceentry.data.repository;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$callback$1 implements KeyguardBypassController.OnBypassStateChangedListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.statusbar.phone.KeyguardBypassController.OnBypassStateChangedListener
    public final void onBypassStateChanged(boolean z) {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, Boolean.valueOf(z), DeviceEntryFaceAuthRepositoryImpl.TAG, "BypassStateChanged");
    }
}
