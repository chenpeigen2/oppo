package com.oplus.systemui.qs.media;

import android.util.Log;
import com.oplus.anim.EffectiveOnCompositionLoadedListener;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQsPlayPauseButton$compositionLoadedListener$1 implements EffectiveOnCompositionLoadedListener {
    public /* synthetic */ OplusQsPlayPauseButton this$0;

    @Override // com.oplus.anim.EffectiveOnCompositionLoadedListener
    public final void onCompositionLoaded() {
        OplusQsPlayPauseButton oplusQsPlayPauseButton = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("onCompositionLoaded: ", oplusQsPlayPauseButton.curLottieRes, oplusQsPlayPauseButton.curPlayData.getLottieResPlay(), " ", "OplusQsPlayPauseButton-->"));
        }
        if (oplusQsPlayPauseButton.curLottieRes == oplusQsPlayPauseButton.curPlayData.getLottieResPlay()) {
            oplusQsPlayPauseButton.playLottieAnimationInternal();
        }
    }
}
