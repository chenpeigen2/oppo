package com.oplus.systemui.qs.base.seek;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.animation.touchanimation.TouchMotionParamConfig;
import com.coui.appcompat.animation.touchanimation.param.DragDirection;
import com.coui.appcompat.seekbar.COUIVerticalSeekBar;
import com.oplus.systemui.qs.base.R$styleable;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.res.SepQSResPool;
import com.oplus.systemui.qs.base.res.StdQSResPool;
import com.oplus.systemui.qs.base.spotlight.SharedSpotLightEffect;
import com.oplus.systemui.qs.base.springtransition.IRadiusModifier;
import com.oplus.systemui.qs.base.tile.PressFeedbackHelper;
import com.oplus.systemui.qs.base.util.Gefingerpoken;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplusos.systemui.common.util.GlobalUtils;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusQsSmoothRoundUtil;
import com.oplusos.systemui.common.util.OplusRoundParams;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusQsBaseToggleSliderLayout extends FrameLayout implements IRadiusModifier {
    public static final Companion Companion = new Companion();
    private static final PathInterpolator SLIDER_PROGRESS_ANIMATION_INTERPOLATOR = new PathInterpolator(0.17f, 0.17f, 0.0f, 1.0f);
    private static final String SLIDER_PROGRESS_ANIMATION_PROPERTYNAME = "progress";
    public int animTargetProgress;
    private final AtomicBoolean disallowParentIntercept;
    private Gefingerpoken interceptListener;
    public boolean isTouchDelegate;
    public final String logTag;
    private Function2 onRadiusUpdateListener;
    private Function3 onTouchAnimationListener;
    private final OplusQsVerticalSeekBar slider;
    private PressFeedbackHelper.QsTilePressFeedback sliderPressFeedBack;
    private ObjectAnimator sliderProgressAnim;
    private OplusQsDetailToggleTouchDelegate sliderTouchDelegate;
    private View.OnTouchListener sliderTouchListener;
    private final View.OnTouchListener sliderTouchListenerProxy;
    private View toggleView;
    private OplusQsSliderTouchAnimationDelegate touchAnimationDelegate;
    private Function0 touchDelegateEnd;
    private final OplusQsToggleSliderTouchExt touchExt;
    public float transitionRadius;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public static Unit $r8$lambda$DTXx_rFsYqz_KLTukFuw9ZgWOlQ(OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout, float f, float f2, float f3) {
        Function3 function3 = oplusQsBaseToggleSliderLayout.onTouchAnimationListener;
        if (function3 != null) {
            function3.invoke(Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3));
        }
        return Unit.INSTANCE;
    }

    public OplusQsBaseToggleSliderLayout(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        this.logTag = getClass().getSimpleName();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.OplusQsBaseToggleSliderLayout, i, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = (OplusQsVerticalSeekBar) View.inflate(getContext(), R.layout.qs_toggle_slider_container_layout, this).findViewById(R.id.vertical_seekbar);
        if (oplusQsVerticalSeekBar != null) {
            oplusQsVerticalSeekBar.setMoveType(2);
            oplusQsVerticalSeekBar.setMoveDamping(1.0f);
            oplusQsVerticalSeekBar.setLayoutDirection(0);
            oplusQsVerticalSeekBar.setFlingLinearDamping(30.0f);
            if (z) {
                int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.qs_slider_max_height_deformed);
                oplusQsVerticalSeekBar.setSupportDeformation(false);
                oplusQsVerticalSeekBar.setMaxHeightDeformed(dimensionPixelSize);
                oplusQsVerticalSeekBar.setMaxMovingDistance(dimensionPixelSize);
            }
        } else {
            oplusQsVerticalSeekBar = null;
        }
        this.slider = oplusQsVerticalSeekBar;
        setCornerRadius(getRadius());
        this.toggleView = resourceId != 0 ? generateToggleViewInner(resourceId) : null;
        this.sliderPressFeedBack = new PressFeedbackHelper.QsTilePressFeedback(this);
        this.touchExt = new OplusQsToggleSliderTouchExt(this);
        this.animTargetProgress = -1;
        ObjectAnimator objectAnimator = new ObjectAnimator();
        objectAnimator.setPropertyName("progress");
        objectAnimator.setInterpolator(SLIDER_PROGRESS_ANIMATION_INTERPOLATOR);
        this.sliderProgressAnim = objectAnimator;
        this.disallowParentIntercept = new AtomicBoolean(false);
        OplusQsBaseToggleSliderLayout$sliderTouchListenerProxy$1 oplusQsBaseToggleSliderLayout$sliderTouchListenerProxy$1 = new OplusQsBaseToggleSliderLayout$sliderTouchListenerProxy$1();
        oplusQsBaseToggleSliderLayout$sliderTouchListenerProxy$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.sliderTouchListenerProxy = oplusQsBaseToggleSliderLayout$sliderTouchListenerProxy$1;
        Float backgroundRadius = getBackgroundRadius();
        this.transitionRadius = backgroundRadius != null ? backgroundRadius.floatValue() : 0.0f;
    }

    public final void addOnSeekBarChangeListener(COUIVerticalSeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            oplusQsVerticalSeekBar.addOnSeekBarChangeListener(onSeekBarChangeListener);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEventDispatchTouchEvent;
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar;
        if (!isEditable() && (oplusQsVerticalSeekBar = this.slider) != null) {
            SharedSpotLightEffect.onTouchEvent(oplusQsVerticalSeekBar, motionEvent);
        }
        OplusQsDetailToggleTouchDelegate oplusQsDetailToggleTouchDelegate = this.sliderTouchDelegate;
        if (oplusQsDetailToggleTouchDelegate != null && (motionEventDispatchTouchEvent = oplusQsDetailToggleTouchDelegate.dispatchTouchEvent(motionEvent)) != null) {
            motionEvent = motionEventDispatchTouchEvent;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void ensureTouchAnimation() {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar;
        if (this.touchAnimationDelegate == null && (oplusQsVerticalSeekBar = this.slider) != null) {
            OplusQsSliderTouchAnimationDelegate oplusQsSliderTouchAnimationDelegate = new OplusQsSliderTouchAnimationDelegate(this.logTag, oplusQsVerticalSeekBar, getParamConfig());
            oplusQsSliderTouchAnimationDelegate.handleSizeChanged(getWidth(), getHeight(), getWidth(), getHeight());
            OplusQsBaseToggleSliderLayout$$ExternalSyntheticLambda0 oplusQsBaseToggleSliderLayout$$ExternalSyntheticLambda0 = new OplusQsBaseToggleSliderLayout$$ExternalSyntheticLambda0();
            oplusQsBaseToggleSliderLayout$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            oplusQsSliderTouchAnimationDelegate.setTouchAnimationCallback(oplusQsBaseToggleSliderLayout$$ExternalSyntheticLambda0);
            this.touchAnimationDelegate = oplusQsSliderTouchAnimationDelegate;
        }
    }

    public final View generateToggleViewInner(int i) throws Resources.NotFoundException {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(getResources().getDimensionPixelSize(R.dimen.brightness_row_icon_width), getResources().getDimensionPixelSize(R.dimen.brightness_row_icon_width), 81);
        layoutParams.setMarginsRelative(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.qs_toggle_view_margin));
        View viewInflate = LayoutInflater.from(getContext()).inflate(i, (ViewGroup) null);
        viewInflate.setLayoutParams(layoutParams);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.qs_toggle_view_padding);
        viewInflate.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        viewInflate.setBackground(getContext().getDrawable(R.drawable.brightness_toggle_background));
        addView(viewInflate);
        return viewInflate;
    }

    public final Float getBackgroundCornerWeight() {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            return Float.valueOf(oplusQsVerticalSeekBar.getBackgroundCornerWeight());
        }
        return null;
    }

    public final Float getBackgroundRadius() {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            return Float.valueOf(oplusQsVerticalSeekBar.getBackgroundRadius());
        }
        return null;
    }

    public final Rect getBackgroundRect() {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            return oplusQsVerticalSeekBar.getBackgroundRect();
        }
        return null;
    }

    public final int getDistanceFromBottom(int i, int i2) {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar == null) {
            return 0;
        }
        if (i2 <= 0) {
            i2 = oplusQsVerticalSeekBar.getMax();
        }
        return (int) (((i / i2) * getSeekBarHeight()) / getResources().getDisplayMetrics().density);
    }

    public final int getMax() {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            return oplusQsVerticalSeekBar.getMax();
        }
        return 0;
    }

    public final int getMin() {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            return oplusQsVerticalSeekBar.getMin();
        }
        return 0;
    }

    public final Function2 getOnRadiusUpdateListener() {
        return this.onRadiusUpdateListener;
    }

    public final Function3 getOnTouchAnimationListener() {
        return this.onTouchAnimationListener;
    }

    public boolean getOneHandedEnable() {
        return false;
    }

    public TouchMotionParamConfig getParamConfig() {
        TouchMotionParamConfig dragDirection = new TouchMotionParamConfig().setAnimationParamsType(COUITouchMotionAnimator.AnimationParamsType.MIN).setMovementStrength(0.01f).setMaxDragDistance(4000.0f).setRubberBandMaxDistance(30.0f).setDragDirection(DragDirection.Y);
        dragDirection.getClass();
        return dragDirection;
    }

    public final int getProgress() {
        if (this.sliderProgressAnim.isRunning()) {
            return this.animTargetProgress;
        }
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            return oplusQsVerticalSeekBar.getProgress();
        }
        return 0;
    }

    public float getRadius() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.qs_tile_corner_radius_default);
    }

    public final OplusRoundParams getRoundParams(float f) {
        OplusRoundParams roundParams;
        return (isFullCornerShape() || (roundParams = OplusQsSmoothRoundUtil.getRoundParams(getContext(), f)) == null) ? OplusQsSmoothRoundUtil.getFullCornerParams(f) : roundParams;
    }

    public int getSeekBarHeight() {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            return (oplusQsVerticalSeekBar.getHeight() - oplusQsVerticalSeekBar.getPaddingTop()) - oplusQsVerticalSeekBar.getPaddingBottom();
        }
        return 0;
    }

    public final Float getSeekbarHeight() {
        if (this.slider != null) {
            return Float.valueOf(r0.getHeight());
        }
        return null;
    }

    public final OplusQsVerticalSeekBar getSlider() {
        return this.slider;
    }

    public final OplusQsDetailToggleTouchDelegate getSliderTouchDelegate() {
        return this.sliderTouchDelegate;
    }

    public final View getToggleView() {
        return this.toggleView;
    }

    public final OplusQsSliderTouchAnimationDelegate getTouchAnimationDelegate() {
        return this.touchAnimationDelegate;
    }

    public final Function0 getTouchDelegateEnd() {
        return this.touchDelegateEnd;
    }

    @Override // com.oplus.systemui.qs.base.springtransition.IRadiusModifier
    public float getTransitionRadius() {
        return this.transitionRadius;
    }

    @Override // android.view.View
    public int getWindowAttachCount() {
        return super.getWindowAttachCount();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public boolean isEditable() {
        return false;
    }

    public final boolean isFullCornerShape() {
        if (QsColorUtil.INSTANCE.getEnableSeparateNotificationAndQS() || StdQSResPool.isHighlightDefaultShape()) {
            return !BaseQSResPool.globalThemeApplied() || isEditable();
        }
        return false;
    }

    public boolean isSupportStroke() {
        return SepQSResPool.isSupportStrokeCorner();
    }

    public boolean needDisallowInterceptTouchEvent() {
        if (!GlobalUtils.hasDialogShowing()) {
            return true;
        }
        OplusQsDetailToggleTouchDelegate oplusQsDetailToggleTouchDelegate = this.sliderTouchDelegate;
        return oplusQsDetailToggleTouchDelegate != null ? oplusQsDetailToggleTouchDelegate.getRequestDisallowInterceptTouchEvent() : false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.touchExt.onAttach();
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            oplusQsVerticalSeekBar.setOnTouchListener(this.sliderTouchListenerProxy);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.touchExt.initRealSize(((FrameLayout) this).mContext);
        updateCornerRadius();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.touchExt.onDetach();
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            oplusQsVerticalSeekBar.setOnTouchListener(null);
        }
        OplusQsSliderTouchAnimationDelegate oplusQsSliderTouchAnimationDelegate = this.touchAnimationDelegate;
        if (oplusQsSliderTouchAnimationDelegate != null) {
            oplusQsSliderTouchAnimationDelegate.destroy();
        }
        this.touchAnimationDelegate = null;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Gefingerpoken gefingerpoken = this.interceptListener;
        return gefingerpoken != null ? gefingerpoken.onInterceptTouchEvent(motionEvent) : super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        OplusQsSliderTouchAnimationDelegate oplusQsSliderTouchAnimationDelegate = this.touchAnimationDelegate;
        if (oplusQsSliderTouchAnimationDelegate != null) {
            oplusQsSliderTouchAnimationDelegate.handleSizeChanged(i, i2, i3, i4);
        }
    }

    public final void removeOnSeekBarChangeListener(COUIVerticalSeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            oplusQsVerticalSeekBar.removeOnSeekBarChangeListener(onSeekBarChangeListener);
        }
    }

    public void setCornerRadius(float f) {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            boolean zIsSupportStroke = isSupportStroke();
            OplusQsVerticalSeekBar oplusQsVerticalSeekBar2 = this.slider;
            if (oplusQsVerticalSeekBar2 != null) {
                oplusQsVerticalSeekBar2.setSupportStroke(zIsSupportStroke);
            }
            OplusQsVerticalSeekBar oplusQsVerticalSeekBar3 = this.slider;
            if (oplusQsVerticalSeekBar3 != null) {
                oplusQsVerticalSeekBar3.setMirrorBlurScaleValue(BaseQSResPool.getMirrorBlurScaleValue());
            }
            OplusRoundParams roundParams = getRoundParams(f);
            boolean zIsGlobalThemeApplied = QsColorUtil.isGlobalThemeApplied(oplusQsVerticalSeekBar.getContext());
            String str = this.logTag;
            StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("updateRadius isEditable:", isEditable(), " radius= ", f, ", roundParams= ");
            sbM.append(roundParams);
            sbM.append(", isDefaultVolumeTheme = ");
            sbM.append(!zIsGlobalThemeApplied);
            LogUtil.i$default(LogUtil.TAG_QS, str, sbM.toString(), null, 8);
            if (!zIsGlobalThemeApplied || isEditable()) {
                oplusQsVerticalSeekBar.setBackgroundRadius(roundParams.getRadius());
                oplusQsVerticalSeekBar.setBackgroundRoundCornerWeight(roundParams.getWeight());
                oplusQsVerticalSeekBar.setPaddingVertical(roundParams.getRadius());
                Function2 function2 = this.onRadiusUpdateListener;
                if (function2 != null) {
                    function2.invoke(Float.valueOf(f), roundParams);
                }
            } else {
                oplusQsVerticalSeekBar.setBackgroundRadius(f);
                oplusQsVerticalSeekBar.setBackgroundRoundCornerWeight(0.0f);
                oplusQsVerticalSeekBar.setPaddingVertical(f);
                Function2 function22 = this.onRadiusUpdateListener;
                if (function22 != null) {
                    function22.invoke(Float.valueOf(f), null);
                }
            }
            oplusQsVerticalSeekBar.updateBaseMixColorDrawableRadius(oplusQsVerticalSeekBar.mCurProgressRadius);
            OplusQsVerticalSeekBar oplusQsVerticalSeekBar4 = this.slider;
            if (oplusQsVerticalSeekBar4 != null) {
                oplusQsVerticalSeekBar4.setMoveDamping();
            }
        }
    }

    public final void setCustomProgressAnimDuration(float f) {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            oplusQsVerticalSeekBar.setCustomProgressAnimDuration(f);
        }
    }

    public final void setDeformedListener(COUIVerticalSeekBar.OnDeformedListener onDeformedListener) {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            oplusQsVerticalSeekBar.setDeformedListener(onDeformedListener);
        }
    }

    public void setDeformedTranslation(float f) {
        View view = this.toggleView;
        if (view != null) {
            view.setTranslationY(f);
        }
    }

    public final void setDisallowInterceptTouchEvent(boolean z) {
        this.disallowParentIntercept.set(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setSliderEnabled(false);
        setToggleViewEnabled(1.0f, false);
    }

    public void setIsEditable(boolean z) {
    }

    @Override // android.view.View
    public void setLayerType(int i, Paint paint) {
    }

    public final void setLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.touchExt.setOnLongClickListener(onLongClickListener);
    }

    public final void setMax(int i) {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            oplusQsVerticalSeekBar.setMax(i);
        }
    }

    public final void setMin(int i) {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            oplusQsVerticalSeekBar.setMin(i);
        }
    }

    public final void setOnInterceptListener(Gefingerpoken gefingerpoken) {
        this.interceptListener = gefingerpoken;
    }

    public void setOnLayoutClickListener(View.OnClickListener onClickListener) {
        this.touchExt.setLayoutClickListener(onClickListener);
    }

    public final void setOnRadiusUpdateListener(Function2 function2) {
        this.onRadiusUpdateListener = function2;
    }

    public final void setOnToggleClickListener(View.OnClickListener onClickListener) {
        this.touchExt.setToggleClickListener(onClickListener);
    }

    public final void setOnTouchAnimationListener(Function3 function3) {
        this.onTouchAnimationListener = function3;
    }

    public final void setProgress(int i, int i2, boolean z) {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (i2 == 0) {
            if (oplusQsVerticalSeekBar != null) {
                oplusQsVerticalSeekBar.setProgress(i, z);
                return;
            }
            return;
        }
        if (!z) {
            if (oplusQsVerticalSeekBar != null) {
                oplusQsVerticalSeekBar.setProgress(i);
                return;
            }
            return;
        }
        if (oplusQsVerticalSeekBar != null) {
            boolean zIsRunning = this.sliderProgressAnim.isRunning();
            if (zIsRunning && i == this.animTargetProgress) {
                LogUtil.i$default(LogUtil.TAG_QS, this.logTag, "updateProgressWithAnim:slider animator is running ,newProgress equal to target.", null, 8);
                return;
            }
            int progress = oplusQsVerticalSeekBar.getProgress();
            if (!zIsRunning && i == progress) {
                LogUtil.i$default(LogUtil.TAG_QS, this.logTag, "updateProgressWithAnim:slider animator not running ,newProgress equal to target.", null, 8);
                return;
            }
            this.animTargetProgress = i;
            this.sliderProgressAnim.cancel();
            this.sliderProgressAnim.setTarget(oplusQsVerticalSeekBar);
            this.sliderProgressAnim.setIntValues(progress, i);
            this.sliderProgressAnim.setDuration(300L);
            this.sliderProgressAnim.start();
        }
    }

    public final void setSliderContentDescription(String str) {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            oplusQsVerticalSeekBar.setContentDescription(str);
        }
    }

    public void setSliderEnabled(boolean z) {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            oplusQsVerticalSeekBar.setAlpha(z ? 1.0f : 0.5f);
        }
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar2 = this.slider;
        if (oplusQsVerticalSeekBar2 != null) {
            oplusQsVerticalSeekBar2.setEnabled(z);
        }
    }

    public final void setSliderTouchDelegate(OplusQsDetailToggleTouchDelegate oplusQsDetailToggleTouchDelegate) {
        this.sliderTouchDelegate = oplusQsDetailToggleTouchDelegate;
    }

    public final void setSliderTouchListener(View.OnTouchListener onTouchListener) {
        this.sliderTouchListener = onTouchListener;
    }

    public final void setToggleView(View view) {
        this.toggleView = view;
    }

    public final void setToggleViewEnabled(float f, boolean z) {
        View view = this.toggleView;
        if (view != null) {
            if (!z) {
                f = 0.5f;
            }
            view.setAlpha(f);
        }
        View view2 = this.toggleView;
        if (view2 != null) {
            view2.setEnabled(z);
        }
    }

    public final void setTouchAnimationDelegate(OplusQsSliderTouchAnimationDelegate oplusQsSliderTouchAnimationDelegate) {
        this.touchAnimationDelegate = oplusQsSliderTouchAnimationDelegate;
    }

    public final void setTouchDelegate(boolean z) {
        this.isTouchDelegate = z;
    }

    public final void setTouchDelegateEnd(Function0 function0) {
        this.touchDelegateEnd = function0;
    }

    @Override // com.oplus.systemui.qs.base.springtransition.IRadiusModifier
    public void setTransitionRadius(float f) {
        this.transitionRadius = f;
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            oplusQsVerticalSeekBar.setBackgroundRadius(f);
            oplusQsVerticalSeekBar.setPaddingVertical(f);
            oplusQsVerticalSeekBar.updateBaseMixColorDrawableRadius(f);
        }
    }

    public final void showSeekBarBackgroundStroke(boolean z) {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            oplusQsVerticalSeekBar.showBackgroundStroke = z;
        }
    }

    public final void stopPhysicsMove() {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            oplusQsVerticalSeekBar.stopPhysicsMove();
        }
    }

    public void updateColor(boolean z, boolean z2, QSSpecialModeUpdateMonitor.ColorType colorType) {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar = this.slider;
        if (oplusQsVerticalSeekBar != null) {
            oplusQsVerticalSeekBar.updateColor(z, z2);
        }
    }

    public void updateCornerRadius() {
    }

    public OplusQsBaseToggleSliderLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public OplusQsBaseToggleSliderLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ OplusQsBaseToggleSliderLayout(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public OplusQsBaseToggleSliderLayout(Context context) {
        this(context, null, 0, 14, 0);
    }
}
