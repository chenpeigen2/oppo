package com.android.systemui.camera.data.repository;

import android.hardware.SensorPrivacyManager;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CameraSensorPrivacyRepositoryKt$isEnabled$1$privacyCallback$1 implements SensorPrivacyManager.OnSensorPrivacyChangedListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    public final void onSensorPrivacyChanged(int i, boolean z) {
        if (i == 2) {
            this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(z));
        }
    }
}
