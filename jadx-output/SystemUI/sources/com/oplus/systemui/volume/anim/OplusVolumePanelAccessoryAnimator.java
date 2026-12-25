package com.oplus.systemui.volume.anim;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.systemui.volume.utils.VolumePropertyAnimationUtil;
import com.oplus.systemui.volume.utils.material.VolumeBlurManager;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusVolumePanelAccessoryAnimator {
    public static final Companion Companion = new Companion();
    public int accessoryFadeGeneration;
    private final Function0 backgroundAnimationAnchorProvider;
    private final Function0 backgroundDrawableProvider;
    private ObjectAnimator bgAlphaAnimator;
    private ValueAnimator blurAnimator;
    private final Context context;
    private final Function0 isDefaultVolumeThemeProvider;
    private final Function0 isSystemPanelProvider;
    private Function1 onPanelBackgroundProgress;
    public int onceStaticWaitGeneration;
    private TextView panelTipsText;
    private ImageView panelTitleIcon;
    private TextView panelTitleText;
    private Runnable pendingOnceStaticReady;
    private View settingsButton;
    private final Function0 titleContextProvider;
    private View volumeSettingText;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusVolumePanelAccessoryAnimator(Context context, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05) {
        this.context = context;
        this.backgroundDrawableProvider = function0;
        this.backgroundAnimationAnchorProvider = function02;
        this.isDefaultVolumeThemeProvider = function03;
        this.isSystemPanelProvider = function04;
        this.titleContextProvider = function05;
    }

    public static void animateSettingsEntry$default(OplusVolumePanelAccessoryAnimator oplusVolumePanelAccessoryAnimator, View view, COUISpringInterpolator cOUISpringInterpolator, int i) {
        if ((i & 8) != 0) {
            cOUISpringInterpolator = VolumePropertyAnimationUtil.INSTANCE.getVOLUME_PANEL_EXPAND_INTERPOLATOR();
        }
        COUISpringInterpolator cOUISpringInterpolator2 = cOUISpringInterpolator;
        oplusVolumePanelAccessoryAnimator.getClass();
        if (view == null) {
            return;
        }
        float f = 1.0f;
        VolumePropertyAnimationUtil.viewPropertyAnimation(view, (320 & 2) != 0 ? 0L : 150L, 350L, cOUISpringInterpolator2, new VolumePropertyAnimationUtil.PropertyAnimationParams(0.8f, 0.0f), new VolumePropertyAnimationUtil.PropertyAnimationParams(f, f), null, (320 & 128) != 0 ? null : null, (320 & 256) != 0 ? null : null);
    }

    public final void cancelExpandAnimations() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        ViewPropertyAnimator viewPropertyAnimatorAnimate4;
        cancelPendingOnceStaticReady();
        ValueAnimator valueAnimator = this.blurAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.blurAnimator = null;
        ObjectAnimator objectAnimator = this.bgAlphaAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.bgAlphaAnimator = null;
        View view = this.settingsButton;
        if (view != null && (viewPropertyAnimatorAnimate4 = view.animate()) != null) {
            viewPropertyAnimatorAnimate4.cancel();
        }
        View view2 = this.volumeSettingText;
        if (view2 != null && (viewPropertyAnimatorAnimate3 = view2.animate()) != null) {
            viewPropertyAnimatorAnimate3.cancel();
        }
        ImageView imageView = this.panelTitleIcon;
        if (imageView != null && (viewPropertyAnimatorAnimate2 = imageView.animate()) != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        TextView textView = this.panelTitleText;
        if (textView == null || (viewPropertyAnimatorAnimate = textView.animate()) == null) {
            return;
        }
        viewPropertyAnimatorAnimate.cancel();
    }

    public final void cancelPendingOnceStaticReady() {
        View view;
        this.onceStaticWaitGeneration++;
        Runnable runnable = this.pendingOnceStaticReady;
        if (runnable != null && (view = (View) this.backgroundAnimationAnchorProvider.invoke()) != null) {
            view.removeCallbacks(runnable);
        }
        this.pendingOnceStaticReady = null;
    }

    public final void collapseForDismiss(PanelTransitionSession panelTransitionSession, Function0 function0) {
        int iCoerceIn;
        Object obj;
        Function1 function1;
        boolean zIsNormalPanelCollapseMode = panelTransitionSession.isNormalPanelCollapseMode();
        cancelExpandAnimations();
        float currentBlurAmount = !zIsNormalPanelCollapseMode ? getCurrentBlurAmount() : Math.max(getCurrentBlurAmount(), 1.0f);
        long blurFadeDurationMs = panelTransitionSession.getBlurFadeDurationMs();
        int i = 0;
        if (VolumeBlurManager.INSTANCE.isGaussianBlurDisable(this.context) || !((Boolean) this.isDefaultVolumeThemeProvider.invoke()).booleanValue()) {
            Drawable drawable = (Drawable) this.backgroundDrawableProvider.invoke();
            if (drawable != null) {
                ObjectAnimator objectAnimator = this.bgAlphaAnimator;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                if (currentBlurAmount >= 1.0f) {
                    iCoerceIn = drawable.getAlpha();
                    if (iCoerceIn < 0) {
                        iCoerceIn = 0;
                    }
                } else {
                    iCoerceIn = RangesKt___RangesKt.coerceIn((int) (currentBlurAmount * 255.0f), 0, 255);
                }
                if (iCoerceIn > 0) {
                    ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, "alpha", iCoerceIn, 0);
                    objectAnimatorOfInt.setDuration(blurFadeDurationMs);
                    objectAnimatorOfInt.setInterpolator(new COUIInEaseInterpolator());
                    objectAnimatorOfInt.start();
                    this.bgAlphaAnimator = objectAnimatorOfInt;
                }
            }
        } else {
            final boolean zIsVolumeMotionPlatformBlur = VolumeBlurManager.isVolumeMotionPlatformBlur(this.context);
            if (currentBlurAmount > 0.0f) {
                ValueAnimator valueAnimator = this.blurAnimator;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(currentBlurAmount, 0.0f);
                valueAnimatorOfFloat.setDuration(blurFadeDurationMs);
                final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                valueAnimatorOfFloat.setInterpolator(new COUIInEaseInterpolator());
                OplusVolumePanelAccessoryAnimator$startBlurHide$1$1 oplusVolumePanelAccessoryAnimator$startBlurHide$1$1 = new OplusVolumePanelAccessoryAnimator$startBlurHide$1$1();
                oplusVolumePanelAccessoryAnimator$startBlurHide$1$1.this$0 = this;
                oplusVolumePanelAccessoryAnimator$startBlurHide$1$1.$dispatchPanelBackgroundProgress = zIsVolumeMotionPlatformBlur;
                VarHandle.storeStoreFence();
                valueAnimatorOfFloat.addUpdateListener(oplusVolumePanelAccessoryAnimator$startBlurHide$1$1);
                valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.volume.anim.OplusVolumePanelAccessoryAnimator$startBlurHide$1$2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        ref$BooleanRef.element = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Function1 onPanelBackgroundProgress;
                        if (ref$BooleanRef.element || !zIsVolumeMotionPlatformBlur || (onPanelBackgroundProgress = this.getOnPanelBackgroundProgress()) == null) {
                            return;
                        }
                        onPanelBackgroundProgress.invoke(Float.valueOf(0.0f));
                    }
                });
                valueAnimatorOfFloat.start();
                this.blurAnimator = valueAnimatorOfFloat;
            } else if (zIsVolumeMotionPlatformBlur && (function1 = this.onPanelBackgroundProgress) != null) {
                function1.invoke(Float.valueOf(0.0f));
            }
        }
        long panelAccessoryFadeDurationMs = panelTransitionSession.getPanelAccessoryFadeDurationMs();
        List listDismissAccessoryViews = dismissAccessoryViews();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listDismissAccessoryViews) {
            View view = (View) obj2;
            if (view.getVisibility() == 0 && (!zIsNormalPanelCollapseMode || view.getAlpha() > 0.0f)) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = dismissAccessoryViews().iterator();
        while (it.hasNext()) {
            ((View) it.next()).animate().cancel();
        }
        int i2 = this.accessoryFadeGeneration + 1;
        this.accessoryFadeGeneration = i2;
        int size = arrayList.size();
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            if (((View) obj).isAttachedToWindow()) {
                break;
            }
        }
        View view2 = (View) obj;
        if (view2 == null) {
            view2 = (View) CollectionsKt___CollectionsKt.first((List) arrayList);
        }
        OplusVolumePanelAccessoryAnimator$startAccessoryFadeOut$2 oplusVolumePanelAccessoryAnimator$startAccessoryFadeOut$2 = new OplusVolumePanelAccessoryAnimator$startAccessoryFadeOut$2();
        oplusVolumePanelAccessoryAnimator$startAccessoryFadeOut$2.$generation = i2;
        oplusVolumePanelAccessoryAnimator$startAccessoryFadeOut$2.this$0 = this;
        oplusVolumePanelAccessoryAnimator$startAccessoryFadeOut$2.$targets = arrayList;
        oplusVolumePanelAccessoryAnimator$startAccessoryFadeOut$2.$durationMs = panelAccessoryFadeDurationMs;
        oplusVolumePanelAccessoryAnimator$startAccessoryFadeOut$2.$onUpdate = function0;
        VarHandle.storeStoreFence();
        view2.postOnAnimation(oplusVolumePanelAccessoryAnimator$startAccessoryFadeOut$2);
    }

    public final List dismissAccessoryViews() {
        return CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new View[]{this.settingsButton, this.volumeSettingText, this.panelTipsText, this.panelTitleIcon, this.panelTitleText});
    }

    public final float getCurrentBlurAmount() {
        Drawable drawable = (Drawable) this.backgroundDrawableProvider.invoke();
        if (drawable instanceof AutoBlurDrawable) {
            return ((AutoBlurDrawable) drawable).getViewBlurProxy().getBlurAmount();
        }
        if (drawable != null) {
            return drawable.getAlpha() / 255.0f;
        }
        return 0.0f;
    }

    public final Function1 getOnPanelBackgroundProgress() {
        return this.onPanelBackgroundProgress;
    }

    public final TextView getPanelTipsText() {
        return this.panelTipsText;
    }

    public final ImageView getPanelTitleIcon() {
        return this.panelTitleIcon;
    }

    public final TextView getPanelTitleText() {
        return this.panelTitleText;
    }

    public final View getSettingsButton() {
        return this.settingsButton;
    }

    public final View getVolumeSettingText() {
        return this.volumeSettingText;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void performExpandAnimations() {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.anim.OplusVolumePanelAccessoryAnimator.performExpandAnimations():void");
    }

    public final void prepareTitleForCollapsedState() {
        ImageView imageView = this.panelTitleIcon;
        if (imageView != null) {
            imageView.animate().cancel();
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.8f);
            imageView.setScaleY(0.8f);
            imageView.setTranslationY(0.0f);
            imageView.setVisibility(8);
        }
        TextView textView = this.panelTitleText;
        if (textView != null) {
            textView.animate().cancel();
            textView.setAlpha(0.0f);
            textView.setScaleX(0.8f);
            textView.setScaleY(0.8f);
            textView.setTranslationY(0.0f);
            textView.setVisibility(8);
        }
    }

    public final void setOnPanelBackgroundProgress(Function1 function1) {
        this.onPanelBackgroundProgress = function1;
    }

    public final void setPanelTipsText(TextView textView) {
        this.panelTipsText = textView;
    }

    public final void setPanelTitleIcon(ImageView imageView) {
        this.panelTitleIcon = imageView;
    }

    public final void setPanelTitleText(TextView textView) {
        this.panelTitleText = textView;
    }

    public final void setSettingsButton(View view) {
        this.settingsButton = view;
    }

    public final void setVolumeSettingText(View view) {
        this.volumeSettingText = view;
    }

    public final void startPlatformBackgroundExpandAnimation() {
        cancelPendingOnceStaticReady();
        ValueAnimator valueAnimator = this.blurAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(new COUIInEaseInterpolator());
        valueAnimatorOfFloat.setDuration(200L);
        OplusVolumePanelAccessoryAnimator$runFadeOutAnimation$1 oplusVolumePanelAccessoryAnimator$runFadeOutAnimation$1 = new OplusVolumePanelAccessoryAnimator$runFadeOutAnimation$1(1);
        oplusVolumePanelAccessoryAnimator$runFadeOutAnimation$1.$onUpdate = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(oplusVolumePanelAccessoryAnimator$runFadeOutAnimation$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.volume.anim.OplusVolumePanelAccessoryAnimator$startPlatformBackgroundExpandAnimation$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Function1 onPanelBackgroundProgress = this.this$0.getOnPanelBackgroundProgress();
                if (onPanelBackgroundProgress != null) {
                    onPanelBackgroundProgress.invoke(Float.valueOf(1.0f));
                }
            }
        });
        valueAnimatorOfFloat.start();
        this.blurAnimator = valueAnimatorOfFloat;
    }
}
