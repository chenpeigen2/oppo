package com.android.wm.shell.activityembedding;

import android.R;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.graphics.Rect;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.window.TransitionInfo;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.android.internal.policy.TransitionAnimation;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.startingsurface.OplusShellStartingWindowUtils;
import com.android.wm.shell.transition.TransitionAnimationHelper;
import com.android.wm.shell.transition.TransitionAnimationUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
class ActivityEmbeddingAnimationSpec {
    private static final int CHANGE_ANIMATION_DURATION = 517;
    private static final int CHANGE_ANIMATION_FADE_DURATION = 80;
    private static final int CHANGE_ANIMATION_FADE_OFFSET = 30;
    private static final String TAG = "ActivityEmbeddingAnimSpec";
    private final Context mContext;
    private final Interpolator mFastOutExtraSlowInInterpolator;
    private final LinearInterpolator mLinearInterpolator = new LinearInterpolator();
    private final TransitionAnimation mTransitionAnimation;
    private float mTransitionAnimationScaleSetting;

    public ActivityEmbeddingAnimationSpec(@NonNull Context context) {
        this.mContext = context;
        this.mTransitionAnimation = new TransitionAnimation(context, false, TAG);
        this.mFastOutExtraSlowInInterpolator = AnimationUtils.loadInterpolator(context, R.interpolator.fast_out_extra_slow_in);
    }

    @NonNull
    public static Animation createNoopAnimation(@NonNull TransitionInfo.Change change) {
        float f = TransitionUtil.isClosingType(change.getMode()) ? 0.0f : 1.0f;
        return new AlphaAnimation(f, f);
    }

    @NonNull
    public static Animation createShowSnapshotForClosingAnimation() {
        return new AlphaAnimation(1.0f, 1.0f);
    }

    private boolean shouldShowBackdrop(@NonNull TransitionInfo transitionInfo, @NonNull TransitionInfo.Change change) {
        Animation animationLoadAttributeAnimation = TransitionAnimationHelper.loadAttributeAnimation(TransitionAnimationHelper.getTransitionTypeFromInfo(transitionInfo), transitionInfo, change, 0, this.mTransitionAnimation, false);
        return animationLoadAttributeAnimation != null && animationLoadAttributeAnimation.getShowBackdrop();
    }

    @NonNull
    public Animation[] createChangeBoundsChangeAnimations(@NonNull TransitionInfo.Change change, @NonNull Rect rect) {
        TransitionInfo.Change change2;
        Animation animationCreateNoopAnimation = createNoopAnimation(change);
        Animation animationLoadCustomAnimation = loadCustomAnimation(change.getAnimationOptions(), 6);
        if (animationLoadCustomAnimation != null) {
            change2 = change;
            if (OplusActivityEmbeddingAnimationRunner.getInstance().needCustomAnimWhenCompactModeIfNeed(change2, animationLoadCustomAnimation)) {
                return new Animation[]{animationCreateNoopAnimation, animationLoadCustomAnimation};
            }
        } else {
            change2 = change;
        }
        Rect startAbsBounds = change2.getStartAbsBounds();
        Rect endAbsBounds = change2.getEndAbsBounds();
        float fWidth = startAbsBounds.width() / endAbsBounds.width();
        float fHeight = startAbsBounds.height() / endAbsBounds.height();
        float f = 1.0f / fWidth;
        float f2 = 1.0f / fHeight;
        AnimationSet animationSet = new AnimationSet(false);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setInterpolator(this.mLinearInterpolator);
        alphaAnimation.setDuration(80L);
        alphaAnimation.setStartOffset(30L);
        animationSet.addAnimation(alphaAnimation);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f, f2, f2);
        scaleAnimation.setInterpolator(this.mFastOutExtraSlowInInterpolator);
        scaleAnimation.setDuration(517L);
        animationSet.addAnimation(scaleAnimation);
        animationSet.initialize(startAbsBounds.width(), startAbsBounds.height(), endAbsBounds.width(), endAbsBounds.height());
        animationSet.scaleCurrentDuration(this.mTransitionAnimationScaleSetting);
        AnimationSet animationSet2 = new AnimationSet(true);
        animationSet2.setInterpolator(this.mFastOutExtraSlowInInterpolator);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(fWidth, 1.0f, fHeight, 1.0f);
        scaleAnimation2.setDuration(517L);
        animationSet2.addAnimation(scaleAnimation2);
        TranslateAnimation translateAnimation = new TranslateAnimation(startAbsBounds.left - endAbsBounds.left, 0.0f, startAbsBounds.top - endAbsBounds.top, 0.0f);
        translateAnimation.setDuration(517L);
        animationSet2.addAnimation(translateAnimation);
        animationSet2.initialize(startAbsBounds.width(), startAbsBounds.height(), rect.width(), rect.height());
        animationSet2.scaleCurrentDuration(this.mTransitionAnimationScaleSetting);
        return new Animation[]{animationSet, animationSet2};
    }

    @NonNull
    public Animation createChangeBoundsCloseAnimation(@NonNull TransitionInfo.Change change, @NonNull Rect rect) {
        int iHeight;
        Animation animationLoadCustomAnimation = loadCustomAnimation(change.getAnimationOptions(), 6);
        if (animationLoadCustomAnimation != null && OplusActivityEmbeddingAnimationRunner.getInstance().needCustomAnimWhenCompactModeIfNeed(change, animationLoadCustomAnimation)) {
            return animationLoadCustomAnimation;
        }
        Rect startAbsBounds = change.getStartAbsBounds();
        int i = rect.top;
        int i2 = startAbsBounds.top;
        int iWidth = 0;
        if (i == i2 && rect.bottom == startAbsBounds.bottom) {
            iWidth = rect.left == startAbsBounds.left ? -startAbsBounds.width() : startAbsBounds.width();
            iHeight = 0;
        } else {
            iHeight = startAbsBounds.height();
            if (i == i2) {
                iHeight = -iHeight;
            }
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, iWidth, 0.0f, iHeight);
        translateAnimation.setInterpolator(this.mFastOutExtraSlowInInterpolator);
        translateAnimation.setDuration(517L);
        translateAnimation.initialize(startAbsBounds.width(), startAbsBounds.height(), startAbsBounds.width(), startAbsBounds.height());
        translateAnimation.scaleCurrentDuration(this.mTransitionAnimationScaleSetting);
        return translateAnimation;
    }

    @NonNull
    public Animation createChangeBoundsOpenAnimation(@NonNull TransitionInfo.Change change, @NonNull Rect rect) {
        int iHeight;
        Animation animationLoadCustomAnimation = loadCustomAnimation(change.getAnimationOptions(), 6);
        if (animationLoadCustomAnimation != null && OplusActivityEmbeddingAnimationRunner.getInstance().needCustomAnimWhenCompactModeIfNeed(change, animationLoadCustomAnimation)) {
            return animationLoadCustomAnimation;
        }
        Rect endAbsBounds = change.getEndAbsBounds();
        int i = rect.top;
        int i2 = endAbsBounds.top;
        int iWidth = 0;
        if (i == i2 && rect.bottom == endAbsBounds.bottom) {
            iWidth = rect.left == endAbsBounds.left ? -endAbsBounds.width() : endAbsBounds.width();
            iHeight = 0;
        } else {
            iHeight = endAbsBounds.height();
            if (i == i2) {
                iHeight = -iHeight;
            }
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(iWidth, 0.0f, iHeight, 0.0f);
        translateAnimation.setInterpolator(this.mFastOutExtraSlowInInterpolator);
        translateAnimation.setDuration(517L);
        translateAnimation.initialize(endAbsBounds.width(), endAbsBounds.height(), endAbsBounds.width(), endAbsBounds.height());
        translateAnimation.scaleCurrentDuration(this.mTransitionAnimationScaleSetting);
        return translateAnimation;
    }

    @NonNull
    public Animation loadCloseAnimation(@NonNull TransitionInfo transitionInfo, @NonNull TransitionInfo.Change change, @NonNull Rect rect) {
        boolean zIsOpeningType = TransitionUtil.isOpeningType(change.getMode());
        Animation animationLoadCustomAnimation = loadCustomAnimation(change.getAnimationOptions(), change.getMode());
        if (animationLoadCustomAnimation == null) {
            if (shouldShowBackdrop(transitionInfo, change)) {
                animationLoadCustomAnimation = this.mTransitionAnimation.loadDefaultAnimationRes(zIsOpeningType ? R.anim.task_open_enter : R.anim.task_open_enter_cross_profile_apps);
            } else if (OplusActivityEmbeddingAnimationRunner.getInstance().canUseCustomCloseTaskFragmentAnimation(change, transitionInfo)) {
                animationLoadCustomAnimation = OplusActivityEmbeddingAnimationRunner.getInstance().hookTaskFragmentCloseAnimation(change, this.mTransitionAnimation, zIsOpeningType);
            } else {
                animationLoadCustomAnimation = this.mTransitionAnimation.loadDefaultAnimationRes(zIsOpeningType ? R.anim.activity_close_enter : R.anim.activity_close_exit);
            }
        }
        animationLoadCustomAnimation.initialize(rect.width(), rect.height(), rect.width(), rect.height());
        animationLoadCustomAnimation.scaleCurrentDuration(this.mTransitionAnimationScaleSetting);
        return animationLoadCustomAnimation;
    }

    @Nullable
    public Animation loadCustomAnimation(@Nullable TransitionInfo.AnimationOptions animationOptions, int i) {
        int changeResId;
        if (animationOptions == null || animationOptions.getType() != 1) {
            return null;
        }
        if (TransitionUtil.isOpeningType(i)) {
            changeResId = animationOptions.getEnterResId();
        } else if (TransitionUtil.isClosingType(i)) {
            changeResId = animationOptions.getExitResId();
        } else if (i == 6) {
            changeResId = animationOptions.getChangeResId();
        } else {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "Unknown transit type:", TAG);
            changeResId = -1;
        }
        if (changeResId == -1) {
            return null;
        }
        Animation animationLoadDefaultAnimationRes = (animationOptions.getPackageName() == null || !animationOptions.getPackageName().equals("com.sina.weibo")) ? this.mTransitionAnimation.loadDefaultAnimationRes(changeResId) : this.mTransitionAnimation.loadAnimationRes(animationOptions.getPackageName(), changeResId);
        return animationLoadDefaultAnimationRes != null ? animationLoadDefaultAnimationRes : new AlphaAnimation(1.0f, 1.0f);
    }

    @NonNull
    public Animation loadOpenAnimation(@NonNull TransitionInfo transitionInfo, @NonNull TransitionInfo.Change change, @NonNull Rect rect) {
        Rect rect2;
        if (OplusActivityEmbeddingAnimationRunner.getInstance().canUseCustomOpenTaskFragmentAnimation(change)) {
            return OplusActivityEmbeddingAnimationRunner.getInstance().loadSettingsTaskFragmentOpenAnimation(change, rect, this.mTransitionAnimation, this.mTransitionAnimationScaleSetting);
        }
        boolean zIsOpeningType = TransitionUtil.isOpeningType(change.getMode());
        Animation animationLoadCustomAnimation = loadCustomAnimation(change.getAnimationOptions(), change.getMode());
        boolean zNeedCustomAnimWhenCompactModeIfNeed = (TransitionAnimationUtil.isTabletDevice() && OplusShellStartingWindowUtils.LIGHT_OS_ANIM_LEVEL) ? !OplusActivityEmbeddingAnimationRunner.getInstance().needAnimCustomPageWhenCompactModeIfNeed(transitionInfo, animationLoadCustomAnimation) : OplusActivityEmbeddingAnimationRunner.getInstance().needCustomAnimWhenCompactModeIfNeed(change, animationLoadCustomAnimation);
        if (animationLoadCustomAnimation != null && zNeedCustomAnimWhenCompactModeIfNeed) {
            rect2 = rect;
        } else if (shouldShowBackdrop(transitionInfo, change)) {
            animationLoadCustomAnimation = this.mTransitionAnimation.loadDefaultAnimationRes(zIsOpeningType ? R.anim.task_open_exit : R.anim.toast_enter);
            rect2 = rect;
        } else {
            rect2 = rect;
            Animation animationHookTaskFragmentOpenAnimation = OplusActivityEmbeddingAnimationRunner.getInstance().hookTaskFragmentOpenAnimation(transitionInfo, this.mTransitionAnimationScaleSetting, change, rect2, this.mTransitionAnimation);
            if (animationHookTaskFragmentOpenAnimation != null) {
                return animationHookTaskFragmentOpenAnimation;
            }
            animationLoadCustomAnimation = this.mTransitionAnimation.loadDefaultAnimationRes(zIsOpeningType ? R.anim.activity_open_enter : R.anim.activity_open_exit);
        }
        animationLoadCustomAnimation.initialize(rect2.width(), rect2.height(), rect2.width(), rect2.height());
        animationLoadCustomAnimation.scaleCurrentDuration(this.mTransitionAnimationScaleSetting);
        return animationLoadCustomAnimation;
    }

    public void setAnimScaleSetting(float f) {
        this.mTransitionAnimationScaleSetting = f;
    }
}
