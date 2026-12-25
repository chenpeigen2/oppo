package com.android.systemui.education.data.repository;

import android.hardware.input.InputManager;
import android.hardware.input.KeyGestureEvent;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.contextualeducation.GestureType;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class UserContextualEducationRepository$keyboardShortcutTriggered$1$listener$1 implements InputManager.KeyGestureEventListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    public final void onKeyGestureEvent(KeyGestureEvent keyGestureEvent) {
        if (keyGestureEvent.getKeyGestureType() == 21) {
            ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, GestureType.ALL_APPS, UserContextualEducationRepository.TAG, "updated state");
        }
    }
}
