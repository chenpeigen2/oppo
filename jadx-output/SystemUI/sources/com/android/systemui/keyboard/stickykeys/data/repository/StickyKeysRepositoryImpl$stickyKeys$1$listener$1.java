package com.android.systemui.keyboard.stickykeys.data.repository;

import android.hardware.input.InputManager;
import android.hardware.input.StickyModifierState;
import com.android.systemui.common.coroutine.ChannelExt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StickyKeysRepositoryImpl$stickyKeys$1$listener$1 implements InputManager.StickyModifierStateListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    public final void onStickyModifierStateChanged(StickyModifierState stickyModifierState) {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, stickyModifierState, StickyKeysRepositoryImpl.TAG, "updated state");
    }
}
