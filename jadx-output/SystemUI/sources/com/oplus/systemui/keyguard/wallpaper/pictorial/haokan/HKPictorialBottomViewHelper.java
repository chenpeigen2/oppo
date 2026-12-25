package com.oplus.systemui.keyguard.wallpaper.pictorial.haokan;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.oplus.keyguard.settings.proxy.KeyguardSettingRecoveryProxy;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialFunctionContainer;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialGuideEntity;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.RmPictorialBottomViewHelper;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class HKPictorialBottomViewHelper extends RmPictorialBottomViewHelper {
    public WeakReference mContainerWeak;
    public PictorialGuideEntity mGuideInfo;
    public AnimatorSet mTipAnimatorSet;
    public WeakReference mTipViewWeak;

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBottomViewHelper
    public final PictorialMessageView createPictorialMessageView(Context context) {
        updatePictorialBottomView(context);
        return createBottomView(R.layout.kgd_pictorial_hk_message_view, R.layout.kgd_pictorial_tagline_message_view, context);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBottomViewHelper
    public final void destory() {
        WeakReference weakReference = this.mContainerWeak;
        PictorialFunctionContainer pictorialFunctionContainer = weakReference != null ? (PictorialFunctionContainer) weakReference.get() : null;
        WeakReference weakReference2 = this.mTipViewWeak;
        View view = weakReference2 != null ? (View) weakReference2.get() : null;
        if (pictorialFunctionContainer == null || view == null) {
            return;
        }
        pictorialFunctionContainer.removeView(view);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBottomViewHelper
    public final void onPictorialGuideInfoChanged(Context context, PictorialGuideEntity pictorialGuideEntity, PictorialFunctionContainer pictorialFunctionContainer) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        WeakReference weakReference = this.mContainerWeak;
        if (weakReference == null || weakReference.get() != pictorialFunctionContainer) {
            this.mContainerWeak = new WeakReference(pictorialFunctionContainer);
        }
        if (pictorialGuideEntity == null) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialMessageViewHelper(HK)", "onPictorialGuideInfoChanged;guideInfo is null;error form haokan2.0");
                return;
            }
            return;
        }
        WeakReference weakReference2 = this.mTipViewWeak;
        View viewInflate = weakReference2 != null ? (View) weakReference2.get() : null;
        this.mGuideInfo = pictorialGuideEntity;
        if (viewInflate == null) {
            viewInflate = LayoutInflater.from(context).inflate(R.layout.kg_hk_guide_layout, (ViewGroup) null);
            this.mTipViewWeak = new WeakReference(viewInflate);
            updatePictorialGuideLps(context, pictorialFunctionContainer);
            pictorialFunctionContainer.addView(viewInflate);
        }
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("PictorialMessageViewHelper(HK)", "onPictorialGuideInfoChanged;guideInfo update " + this.mGuideInfo.getContent());
        }
        if (this.mGuideInfo.shouldShow()) {
            ((TextView) viewInflate.findViewById(R.id.guide_text)).setText(this.mGuideInfo.getContent());
        }
    }

    public final void updatePictorialGuideLps(Context context, PictorialFunctionContainer pictorialFunctionContainer) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        WeakReference weakReference = this.mTipViewWeak;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view == null) {
            return;
        }
        Resources resources = KeyguardUtils.Companion.updateDisplayConfiguration(context).getResources();
        int dimension = (int) resources.getDimension(R.dimen.kgd_pictorial_hk_width);
        int dimension2 = (int) resources.getDimension(R.dimen.kgd_pictorial_hk_height);
        int dimension3 = (int) resources.getDimension(R.dimen.kgd_pictorial_hk_margin_right);
        boolean zIsFingeprintShow = isFingeprintShow();
        int dimension4 = (int) resources.getDimension(R.dimen.kgd_pictorial_message_view_height_for_screen_print);
        int dimension5 = (int) resources.getDimension(R.dimen.kgd_pictorial_hk_guide_marginBotton);
        if (zIsFingeprintShow) {
            int i = this.mIconLocation;
            int i2 = this.mIconSize >> 1;
            if (dimension4 >= i - i2) {
                dimension5 = dimension4 + i + i2;
            }
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimension, dimension2);
        layoutParams.gravity = 85;
        layoutParams.bottomMargin = dimension5;
        layoutParams.rightMargin = dimension3;
        view.setLayoutParams(layoutParams);
        pictorialFunctionContainer.getClass();
        PictorialFunctionContainer.setMessageViewWidth(view, dimension, dimension2);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBottomViewHelper
    public final void updatePictorialGuideView(Context context) throws IllegalAccessException, NoSuchMethodException, Resources.NotFoundException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        SharedPreferences sharedPreferences;
        WeakReference weakReference;
        Context context2 = context;
        if (this.mGuideInfo.shouldShow()) {
            SharedPreferences sharedPreferences2 = context2.getSharedPreferences(KeyguardSettingRecoveryProxy.HK_TIP, 0);
            long j = sharedPreferences2.getLong(KeyguardSettingRecoveryProxy.HK_TIP_PRE_TIME, 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = sharedPreferences2.getInt(KeyguardSettingRecoveryProxy.HK_TIP_SHOW_TIMES, 0);
            if (jCurrentTimeMillis - j < 432000000 || i >= 3) {
                if (LogUtil.getNormalDebug()) {
                    StringBuilder sb = new StringBuilder("5 day not come ");
                    sb.append(System.currentTimeMillis() - j < 432000000);
                    sb.append(";time above 3 times ");
                    sb.append(i);
                    KgdLogUtil.d("PictorialMessageViewHelper(HK)", sb.toString());
                    return;
                }
                return;
            }
            WeakReference weakReference2 = this.mTipViewWeak;
            final View view = weakReference2 != null ? (View) weakReference2.get() : null;
            if (view == null && (weakReference = this.mContainerWeak) != null && weakReference.get() != null) {
                PictorialFunctionContainer pictorialFunctionContainer = (PictorialFunctionContainer) this.mContainerWeak.get();
                View viewInflate = LayoutInflater.from(context2).inflate(R.layout.kg_hk_guide_layout, (ViewGroup) null);
                this.mTipViewWeak = new WeakReference(viewInflate);
                updatePictorialGuideLps(context2, pictorialFunctionContainer);
                pictorialFunctionContainer.addView(viewInflate);
                ((TextView) viewInflate.findViewById(R.id.guide_text)).setText(this.mGuideInfo.getContent());
                view = viewInflate;
            }
            if (view == null) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("PictorialMessageViewHelper(HK)", "tipsView is null cant start animator!!!!");
                    return;
                }
                return;
            }
            if (this.mTipAnimatorSet == null) {
                Resources resources = context2.getResources();
                int[] intArray = resources.getIntArray(R.array.animator_pos);
                int[] intArray2 = resources.getIntArray(R.array.animator_time);
                Keyframe[] keyframeArr = new Keyframe[intArray.length];
                float f = 0.0f;
                for (int i2 : intArray2) {
                    f += i2;
                }
                sharedPreferences = sharedPreferences2;
                int i3 = 0;
                float f2 = 0.0f;
                while (i3 < intArray.length) {
                    int iDp2px = PictorialUtils.dp2px(context2, intArray[i3]);
                    if (i3 != 0 && f != 0.0f) {
                        f2 += intArray2[i3 - 1] / f;
                    }
                    keyframeArr[i3] = Keyframe.ofFloat(f2, iDp2px);
                    i3++;
                    context2 = context;
                }
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofKeyframe(MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, keyframeArr));
                objectAnimatorOfPropertyValuesHolder.setDuration((long) f);
                objectAnimatorOfPropertyValuesHolder.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.keyguard.wallpaper.pictorial.haokan.HKPictorialBottomViewHelper.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        super.onAnimationStart(animator);
                        view.setVisibility(0);
                        view.setAlpha(1.0f);
                    }
                });
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(2000L);
                objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.keyguard.wallpaper.pictorial.haokan.HKPictorialBottomViewHelper.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        view.setVisibility(8);
                        HKPictorialBottomViewHelper.this.mTipAnimatorSet = null;
                    }
                });
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(objectAnimatorOfPropertyValuesHolder).before(objectAnimatorOfFloat);
                this.mTipAnimatorSet = animatorSet;
            } else {
                sharedPreferences = sharedPreferences2;
            }
            if (this.mTipAnimatorSet.isRunning()) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            int i4 = i + 1;
            editorEdit.putInt(KeyguardSettingRecoveryProxy.HK_TIP_SHOW_TIMES, i4);
            editorEdit.putLong(KeyguardSettingRecoveryProxy.HK_TIP_PRE_TIME, jCurrentTimeMillis);
            editorEdit.apply();
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialMessageViewHelper(HK)", "start AnimatorSet;showTimes = " + i4);
            }
            this.mTipAnimatorSet.start();
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBottomViewHelper
    public final void updatePictorialGuideView(Context context, PictorialFunctionContainer pictorialFunctionContainer) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        updatePictorialGuideLps(context, pictorialFunctionContainer);
    }
}
