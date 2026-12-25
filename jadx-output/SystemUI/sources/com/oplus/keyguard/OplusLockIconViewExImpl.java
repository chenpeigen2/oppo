package com.oplus.keyguard;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.keyguard.OplusLockIconView;
import com.android.keyguard.OplusLockIconViewEx;
import com.android.systemui.R;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.keyguard.color.OplusKeyguardColorUtil;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.biometrics.face.anim.FaceAnimationSet;
import com.oplus.systemui.keyguard.tips.view.LockIconTipsView;
import com.oplus.systemui.navigationbar.observer.SystemFoldModeObserver;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusLockIconViewExImpl extends OplusLockIconViewEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusLockIconViewExImpl";
    public int colorFromWallpaper;
    public boolean isBouncerShowing;
    private EffectiveAnimationView lockIcon;
    private LinearLayout lockIconContainer;
    private LockIconTipsView lockIconTipsView;
    private TextView spaceView;
    public int statusBarState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.OplusLockIconViewExImpl$updateLockIconBackgroundShadow$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ boolean $isLight;
        public /* synthetic */ Ref$FloatRef $percentage;
        public /* synthetic */ OplusLockIconViewExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            KgdLogUtil.i(OplusLockIconViewExImpl.TAG, "updateLockIconBackgroundShadow: isLight=" + this.$isLight + ", percentage=" + this.$percentage.element);
            float f = this.$percentage.element;
            OplusLockIconViewExImpl oplusLockIconViewExImpl = this.this$0;
            if (f >= 10.0f) {
                EffectiveAnimationView effectiveAnimationView = oplusLockIconViewExImpl.lockIcon;
                if (effectiveAnimationView != null) {
                    effectiveAnimationView.setBackgroundResource(R.drawable.bg_shadow_lock_icon);
                    return;
                }
                return;
            }
            EffectiveAnimationView effectiveAnimationView2 = oplusLockIconViewExImpl.lockIcon;
            if (effectiveAnimationView2 != null) {
                effectiveAnimationView2.setBackgroundResource(0);
            }
        }
    }

    private final Rect getLockIconRect() {
        Rect rect = new Rect();
        EffectiveAnimationView effectiveAnimationView = this.lockIcon;
        if (effectiveAnimationView != null) {
            effectiveAnimationView.getGlobalVisibleRect(rect);
        }
        return rect;
    }

    @Override // com.android.keyguard.OplusLockIconViewEx
    public void addOplusIconView(Context context, AttributeSet attributeSet, FrameLayout frameLayout) {
        LinearLayout linearLayout = new LinearLayout(context, attributeSet);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutDirection(3);
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-2, -2, 1));
        this.lockIconContainer = linearLayout;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.setMarginStart(context.getResources().getDimensionPixelSize(R.dimen.keyguard_tips_view_margin));
        layoutParams2.setMarginEnd(context.getResources().getDimensionPixelSize(R.dimen.keyguard_tips_view_margin));
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isTablet() || (FeatureOption.isLargeScreenFolding() && SystemFoldModeObserver.Companion.getInstance().isFoldOpen())) {
            layoutParams2.width = context.getResources().getDimensionPixelSize(R.dimen.keyguard_tips_view_max_length);
        }
        linearLayout.setLayoutParams(layoutParams2);
        LinearLayout linearLayout2 = this.lockIconContainer;
        linearLayout2.getClass();
        EffectiveAnimationView effectiveAnimationView = new EffectiveAnimationView(context, attributeSet);
        effectiveAnimationView.setId(R.id.lock_icon);
        effectiveAnimationView.setScaleType(ImageView.ScaleType.CENTER);
        effectiveAnimationView.setContentDescription(context.getResources().getString(R.string.accessibility_lock_icon));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(context.getResources().getDimensionPixelSize(R.dimen.keyguard_lock_width), context.getResources().getDimensionPixelSize(R.dimen.keyguard_lock_height));
        layoutParams3.gravity = 1;
        linearLayout2.addView(effectiveAnimationView, layoutParams3);
        this.lockIcon = effectiveAnimationView;
        LinearLayout linearLayout3 = this.lockIconContainer;
        linearLayout3.getClass();
        LockIconTipsView lockIconTipsView = new LockIconTipsView(context, attributeSet, 4, 0);
        lockIconTipsView.setId(R.id.lockicon_tips_view);
        lockIconTipsView.setEllipsize(null);
        lockIconTipsView.setTextSize(0, context.getResources().getDimension(R.dimen.keyguard_tips_textsize));
        lockIconTipsView.setMaxLines(2);
        lockIconTipsView.setGravity(8388627);
        linearLayout3.addView(lockIconTipsView, lockIconTipsView.updateLayoutParams(context, new LinearLayout.LayoutParams(-2, -2)));
        this.lockIconTipsView = lockIconTipsView;
        LinearLayout linearLayout4 = this.lockIconContainer;
        linearLayout4.getClass();
        TextView textView = new TextView(context, attributeSet);
        textView.setId(R.id.lockicon_tips_space_view);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.height = context.getResources().getDimensionPixelOffset(R.dimen.keyguard_lock_height);
        layoutParams4.gravity = 17;
        linearLayout4.addView(textView, layoutParams4);
        this.spaceView = textView;
    }

    @Override // com.android.keyguard.OplusLockIconViewEx
    public int getLockIconColorWithoutBackground(Context context) {
        if (this.isBouncerShowing) {
            return -1;
        }
        return this.statusBarState == 2 ? KeyguardUtils.Companion.getLockIconColorInShadeLock(context, this.colorFromWallpaper) : this.colorFromWallpaper;
    }

    @Override // com.android.keyguard.OplusLockIconViewEx
    public final void onColorChanged(int i) {
        this.colorFromWallpaper = i;
        OplusLockIconView view = getView();
        if (view != null) {
            view.updateColorAndBackgroundVisibility();
        }
    }

    @Override // com.android.keyguard.OplusLockIconViewEx
    public void onDensityOrFontScaleChanged(Context context) throws Resources.NotFoundException {
        KeyguardUtils.Companion companion = KeyguardUtils.Companion;
        Context contextUpdateDisplayConfiguration$default = KeyguardUtils.Companion.updateDisplayConfiguration$default(companion, context, true, 4);
        if (contextUpdateDisplayConfiguration$default == null) {
            return;
        }
        int dimensionPixelSize = contextUpdateDisplayConfiguration$default.getResources().getDimensionPixelSize(R.dimen.keyguard_lock_height);
        EffectiveAnimationView effectiveAnimationView = this.lockIcon;
        if (effectiveAnimationView != null) {
            ViewGroup.LayoutParams layoutParams = effectiveAnimationView.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.height = dimensionPixelSize;
                layoutParams2.width = contextUpdateDisplayConfiguration$default.getResources().getDimensionPixelSize(R.dimen.keyguard_lock_width);
                effectiveAnimationView.setLayoutParams(layoutParams2);
            }
        }
        Context contextUpdateDisplayConfiguration$default2 = KeyguardUtils.Companion.updateDisplayConfiguration$default(companion, context, false, 6);
        if (contextUpdateDisplayConfiguration$default2 == null) {
            return;
        }
        LockIconTipsView lockIconTipsView = this.lockIconTipsView;
        if (lockIconTipsView != null) {
            ViewGroup.LayoutParams layoutParams3 = lockIconTipsView.getLayoutParams();
            LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                layoutParams4.height = dimensionPixelSize;
                layoutParams4.setMarginStart(contextUpdateDisplayConfiguration$default2.getResources().getDimensionPixelSize(R.dimen.keyguard_tips_margin_left));
                lockIconTipsView.setLayoutParams(layoutParams4);
                lockIconTipsView.setTextSize(0, contextUpdateDisplayConfiguration$default2.getResources().getDimension(R.dimen.keyguard_tips_textsize));
            }
        }
        TextView textView = this.spaceView;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams5 = textView.getLayoutParams();
            LinearLayout.LayoutParams layoutParams6 = layoutParams5 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams5 : null;
            if (layoutParams6 == null) {
                return;
            }
            layoutParams6.height = dimensionPixelSize;
            textView.setLayoutParams(layoutParams6);
        }
    }

    @Override // com.android.keyguard.OplusLockIconViewEx
    public final void onKeyguardBouncerStateChanged(boolean z) {
        this.isBouncerShowing = z;
        OplusLockIconView view = getView();
        if (view != null) {
            view.updateColorAndBackgroundVisibility();
        }
    }

    @Override // com.android.keyguard.OplusLockIconViewEx
    public final void onLayoutDirectionChanged(boolean z) {
        LinearLayout linearLayout = this.lockIconContainer;
        if (linearLayout != null) {
            linearLayout.setLayoutDirection(z ? 1 : 0);
        }
    }

    @Override // com.android.keyguard.OplusLockIconViewEx
    public final void onStatusBarStateChanged(int i) {
        OplusLockIconView view;
        boolean z = i == 1 && this.statusBarState == 2;
        this.statusBarState = i;
        if ((z || i == 2) && (view = getView()) != null) {
            view.updateColorAndBackgroundVisibility();
        }
    }

    @Override // com.android.keyguard.OplusLockIconViewEx
    public final void updateLockIconBackgroundAlpha(int i) {
        EffectiveAnimationView effectiveAnimationView = this.lockIcon;
        Drawable background = effectiveAnimationView != null ? effectiveAnimationView.getBackground() : null;
        if (background != null) {
            background.mutate();
        }
        if (background != null) {
            background.setAlpha(i);
        }
    }

    @Override // com.android.keyguard.OplusLockIconViewEx
    public void updateLockIconBackgroundShadow(boolean z, Bitmap bitmap) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        if (!z) {
            Rect lockIconRect = getLockIconRect();
            Rect rect = bitmap != null ? new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()) : null;
            OplusLockIconViewExImpl$$ExternalSyntheticLambda0 oplusLockIconViewExImpl$$ExternalSyntheticLambda0 = new OplusLockIconViewExImpl$$ExternalSyntheticLambda0();
            OplusLockIconViewExImpl$sam$java_util_function_BiFunction$0 oplusLockIconViewExImpl$sam$java_util_function_BiFunction$0 = new OplusLockIconViewExImpl$sam$java_util_function_BiFunction$0();
            oplusLockIconViewExImpl$sam$java_util_function_BiFunction$0.function = oplusLockIconViewExImpl$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            ArrayList arrayListCalculateAreaPercentageBySBCondition = OplusKeyguardColorUtil.calculateAreaPercentageBySBCondition(bitmap, rect, new Rect[]{lockIconRect}, oplusLockIconViewExImpl$sam$java_util_function_BiFunction$0);
            if (arrayListCalculateAreaPercentageBySBCondition != null) {
                ref$FloatRef.element = ((Number) arrayListCalculateAreaPercentageBySBCondition.get(0)).floatValue();
            }
            if (bitmap != null) {
                bitmap.recycle();
            }
            KgdLogUtil.i(TAG, "wallpaper=" + bitmap + ", wallpaperRect=" + rect + ", iconRect=" + lockIconRect);
        }
        Handler mainHandler = SystemUIThreadUtil.getMainHandler();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$isLight = z;
        anonymousClass2.$percentage = ref$FloatRef;
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        mainHandler.post(anonymousClass2);
    }

    @Override // com.android.keyguard.OplusLockIconViewEx
    public final void updateLockIconColor(int i) {
        EffectiveAnimationView effectiveAnimationView = this.lockIcon;
        if (effectiveAnimationView != null) {
            effectiveAnimationView.setImageTintList(ColorStateList.valueOf(i));
            effectiveAnimationView.getContext();
            Boolean bool = FaceAnimationSet.IS_DEBUG_TEST;
        }
        LockIconTipsView lockIconTipsView = this.lockIconTipsView;
        if (lockIconTipsView != null) {
            lockIconTipsView.setTextColor(i);
        }
    }
}
