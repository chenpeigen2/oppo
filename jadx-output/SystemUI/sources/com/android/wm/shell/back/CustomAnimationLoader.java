package com.android.wm.shell.back;

import android.view.animation.Animation;
import android.window.BackNavigationInfo;
import com.android.internal.policy.TransitionAnimation;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.back.CustomCrossActivityBackAnimation;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CustomAnimationLoader {
    private final TransitionAnimation transitionAnimation;

    public CustomAnimationLoader(TransitionAnimation transitionAnimation) {
        this.transitionAnimation = transitionAnimation;
    }

    private final Animation loadDefaultOpenAnimation() {
        return this.transitionAnimation.loadDefaultAnimationAttr(6, false);
    }

    public final CustomCrossActivityBackAnimation.AnimationLoadResult loadAll(BackNavigationInfo.CustomAnimationInfo customAnimationInfo) {
        Animation animationLoadAnimation;
        if (customAnimationInfo.getPackageName().length() == 0 || (animationLoadAnimation = loadAnimation(customAnimationInfo, false)) == null) {
            return null;
        }
        Animation animationLoadAnimation2 = loadAnimation(customAnimationInfo, true);
        CustomCrossActivityBackAnimation.AnimationLoadResult animationLoadResult = new CustomCrossActivityBackAnimation.AnimationLoadResult();
        animationLoadResult.setCloseAnimation(animationLoadAnimation);
        animationLoadResult.setEnterAnimation(animationLoadAnimation2);
        animationLoadResult.setBackgroundColor(customAnimationInfo.getCustomBackground());
        return animationLoadResult;
    }

    public final Animation loadAnimation(BackNavigationInfo.CustomAnimationInfo customAnimationInfo, boolean z) {
        Animation animationLoadAnimationAttr;
        if ((z && customAnimationInfo.getCustomEnterAnim() != 0) || (!z && customAnimationInfo.getCustomExitAnim() != 0)) {
            animationLoadAnimationAttr = this.transitionAnimation.loadAppTransitionAnimation(customAnimationInfo.getPackageName(), z ? customAnimationInfo.getCustomEnterAnim() : customAnimationInfo.getCustomExitAnim());
        } else if (customAnimationInfo.getWindowAnimations() != 0) {
            animationLoadAnimationAttr = this.transitionAnimation.loadAnimationAttr(customAnimationInfo.getPackageName(), customAnimationInfo.getWindowAnimations(), z ? 6 : 7, false);
        } else {
            animationLoadAnimationAttr = null;
        }
        if (animationLoadAnimationAttr == null && z) {
            animationLoadAnimationAttr = loadDefaultOpenAnimation();
        }
        if (animationLoadAnimationAttr != null) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, "custom animation loaded %s", new Object[]{animationLoadAnimationAttr});
            return animationLoadAnimationAttr;
        }
        ProtoLog.e(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, "No custom animation loaded", new Object[0]);
        return animationLoadAnimationAttr;
    }
}
