package com.oplus.systemui.keyguard.data.quickaffordance;

import android.util.Log;
import com.android.systemui.common.coroutine.ChannelExt;
import com.oplus.systemui.scene.OplusSceneModeObserver;
import com.oplusos.systemui.common.util.LogUtil;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusStartButtonAffordanceConfig$brickModeFlow$1$callback$1 implements OplusSceneModeObserver.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ OplusStartButtonAffordanceConfig this$0;

    @Override // com.oplus.systemui.scene.OplusSceneModeObserver.Callback
    public final void onBrickModeChanged() {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, Boolean.valueOf(this.this$0.isInBrickMode()), OplusStartButtonAffordanceConfig.TAG, "onBrickModeChanged");
    }

    @Override // com.oplus.systemui.scene.OplusSceneModeObserver.Callback
    public final void onDeepBrickModeChanged() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusStartButtonAffordanceConfig-->onDeepBrickModeChanged");
        }
    }

    @Override // com.oplus.systemui.scene.OplusSceneModeObserver.Callback
    public final void onLightBrickModeChanged() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusStartButtonAffordanceConfig-->onLightBrickModeChanged");
        }
    }
}
