package com.android.systemui.keyboard.data.repository;

import android.hardware.input.InputManager;
import android.hardware.input.KeyboardBacklightState;
import com.android.systemui.common.coroutine.ChannelExt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyboardRepositoryImpl$backlightStateListener$1$listener$1 implements InputManager.KeyboardBacklightListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ KeyboardRepositoryImpl this$0;

    public final void onKeyboardBacklightChanged(int i, KeyboardBacklightState keyboardBacklightState, boolean z) {
        if (z) {
            KeyboardRepositoryImpl keyboardRepositoryImpl = this.this$0;
            ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
            keyboardRepositoryImpl.getClass();
            ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, keyboardBacklightState, KeyboardRepositoryImpl.TAG, "updated state");
        }
    }
}
