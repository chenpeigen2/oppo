package com.android.systemui.topwindoweffects.data.repository;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.shared.system.TaskStackChangeListener;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SqueezeEffectRepositoryImpl$lockTaskMode$1$listener$1 implements TaskStackChangeListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.shared.system.TaskStackChangeListener
    public final void onLockTaskModeChanged(int i) {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, Integer.valueOf(i), "failed to update lockTaskMode", "updated state");
    }
}
