package com.oplus.systemui.keyguard;

import android.os.Bundle;
import android.widget.ImageView;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.keyguard.view.OplusLaunchableImageView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardAffordanceHelper$getOrCreateIconTranslationSpring$2$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ ImageView $view;
    public /* synthetic */ KeyguardAffordanceHelper this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        ImageView imageView = this.$view;
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (imageView instanceof OplusLaunchableImageView) {
            ((OplusLaunchableImageView) imageView).setDragAbsTranslation(f);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putFloat("absTranslation", f);
        KeyguardAffordanceHelper.callAcrossClassLoader(imageView, "setDragAbsTranslation", bundle);
    }
}
