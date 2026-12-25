package com.oplus.systemui.volume.anim;

import android.view.View;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusVolumePanelAccessoryAnimator$waitForOnceStaticThenStart$runnable$1 implements Runnable {
    public /* synthetic */ View $anchor;
    public /* synthetic */ AutoBlurDrawable $expectedDrawable;
    public /* synthetic */ int $generation;
    public /* synthetic */ OplusVolumePanelAccessoryAnimator this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.$generation == this.this$0.onceStaticWaitGeneration && this.$anchor.isAttachedToWindow()) {
            Object objInvoke = this.this$0.backgroundDrawableProvider.invoke();
            AutoBlurDrawable autoBlurDrawable = this.$expectedDrawable;
            if (objInvoke != autoBlurDrawable) {
                return;
            }
            this.this$0.getClass();
            PlatformBlurDrawable cachePlatformStaticBlurDrawable = autoBlurDrawable.getViewBlurProxy().getCachePlatformStaticBlurDrawable();
            if (cachePlatformStaticBlurDrawable == null || !cachePlatformStaticBlurDrawable.hasReceivedBlurContent) {
                this.$anchor.postOnAnimation(this);
            } else {
                this.this$0.pendingOnceStaticReady = null;
                this.this$0.startPlatformBackgroundExpandAnimation();
            }
        }
    }
}
