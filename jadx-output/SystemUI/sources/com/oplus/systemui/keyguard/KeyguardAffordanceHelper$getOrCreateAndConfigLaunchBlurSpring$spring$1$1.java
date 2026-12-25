package com.oplus.systemui.keyguard;

import android.util.MathUtils;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import java.lang.invoke.VarHandle;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardAffordanceHelper$getOrCreateAndConfigLaunchBlurSpring$spring$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ KeyguardAffordanceHelper this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        this.this$0.currentLaunchBlurRatio = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        KeyguardAffordanceHelper keyguardAffordanceHelper = this.this$0;
        float f3 = keyguardAffordanceHelper.currentLaunchBlurRatio;
        if (keyguardAffordanceHelper.isSeamlessAnim) {
            return;
        }
        int i = (int) (80.0f * f3);
        float fLerp = MathUtils.lerp(1.0f, 0.98f, f3);
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        KeyguardAffordanceHelper$applyLaunchBlur$1 keyguardAffordanceHelper$applyLaunchBlur$1 = new KeyguardAffordanceHelper$applyLaunchBlur$1();
        keyguardAffordanceHelper$applyLaunchBlur$1.this$0 = keyguardAffordanceHelper;
        keyguardAffordanceHelper$applyLaunchBlur$1.$blurRadius = i;
        keyguardAffordanceHelper$applyLaunchBlur$1.$scale = fLerp;
        VarHandle.storeStoreFence();
        companion.postOnMainThread(keyguardAffordanceHelper$applyLaunchBlur$1);
    }
}
