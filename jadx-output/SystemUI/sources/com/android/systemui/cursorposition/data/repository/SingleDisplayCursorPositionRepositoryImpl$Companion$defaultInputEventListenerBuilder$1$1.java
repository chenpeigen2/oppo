package com.android.systemui.cursorposition.data.repository;

import android.view.InputEvent;
import android.view.MotionEvent;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.cursorposition.data.model.CursorPosition;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SingleDisplayCursorPositionRepositoryImpl$Companion$defaultInputEventListenerBuilder$1$1 implements InputChannelCompat$InputEventListener {
    public /* synthetic */ SendChannel $channel;

    @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
    public final void onInputEvent(InputEvent inputEvent) {
        if (inputEvent instanceof MotionEvent) {
            MotionEvent motionEvent = (MotionEvent) inputEvent;
            if (motionEvent.getSource() == 8194 || motionEvent.getSource() == 1048584) {
                ChannelExt.INSTANCE.trySendWithFailureLogging(this.$channel, new CursorPosition(motionEvent.getX(), motionEvent.getY(), motionEvent.getDisplayId()), "CursorPositionPerDisplayRepositoryImpl", "updated state");
            }
        }
    }
}
