package com.oplus.systemui.plugins.qs.customize.view.tile;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieOnCompositionLoadedListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSThreeStageLottieView$updateLottieAnimation$1 implements LottieOnCompositionLoadedListener {
    public /* synthetic */ String $assetName;
    public /* synthetic */ OplusQSThreeStageLottieView $this_updateLottieAnimation;
    public /* synthetic */ OplusQSThreeStageLottieView this$0;

    @Override // com.airbnb.lottie.LottieOnCompositionLoadedListener
    public final void onCompositionLoaded(LottieComposition lottieComposition) {
        OplusQSThreeStageLottieView oplusQSThreeStageLottieView = this.this$0;
        oplusQSThreeStageLottieView.curLottieFileName = this.$assetName;
        if (oplusQSThreeStageLottieView.animating) {
            this.$this_updateLottieAnimation.setVisibility(0);
        }
    }
}
