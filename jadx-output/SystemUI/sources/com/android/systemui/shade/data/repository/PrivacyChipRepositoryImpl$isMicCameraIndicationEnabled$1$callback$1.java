package com.android.systemui.shade.data.repository;

import com.android.systemui.privacy.PrivacyConfig;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PrivacyChipRepositoryImpl$isMicCameraIndicationEnabled$1$callback$1 implements PrivacyConfig.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.privacy.PrivacyConfig.Callback
    public final void onFlagMicCameraChanged(boolean z) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(z));
    }
}
