package com.android.systemui.topwindoweffects.data.repository;

import android.hardware.input.InputManager;
import android.hardware.input.KeyGestureEvent;
import com.android.systemui.common.coroutine.ChannelExt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SqueezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$listener$1 implements InputManager.KeyGestureEventListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ SqueezeEffectRepositoryImpl this$0;

    public final void onKeyGestureEvent(KeyGestureEvent keyGestureEvent) {
        SqueezeEffectRepositoryImpl.access$updateIsPowerButtonDownAndSingleGestureActive(this.this$0, keyGestureEvent);
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, Boolean.valueOf(this.this$0.isPowerButtonDownAndPowerKeySingleGestureActive), "SqueezeEffectRepository", "updated showInvocationEffect");
    }
}
