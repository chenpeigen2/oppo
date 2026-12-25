package com.coui.appcompat.seekbar.core;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.OnMaterialStateChangeListener;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.seekbar.COUIIntentSeekBar;
import com.coui.appcompat.seekbar.animation.ClickAnimationHandler;
import com.coui.appcompat.seekbar.animation.FlexibleFollowHandHandler;
import com.coui.appcompat.seekbar.animation.IAnimationHandler;
import com.coui.appcompat.seekbar.animation.PhysicsAnimationHandler;
import com.coui.appcompat.seekbar.animation.StandardAnimationHandler;
import com.coui.appcompat.seekbar.core.COUISeekBarCore;
import com.coui.appcompat.seekbar.effect.DeformationEffectParams;
import com.coui.appcompat.seekbar.effect.DeformationEffectRenderer;
import com.coui.appcompat.seekbar.effect.GlitterEffectRenderer;
import com.coui.appcompat.seekbar.effect.SpotLightEffectRenderer;
import com.coui.appcompat.seekbar.feedback.VibrationFeedbackHandler;
import com.coui.appcompat.seekbar.listener.DeformedValueBean;
import com.facebook.rebound.Spring;
import com.facebook.rebound.SpringConfig;
import com.facebook.rebound.SpringListener;
import com.facebook.rebound.SpringSystem;
import com.support.seekbar.R$styleable;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class COUISeekBarAdvanced extends COUISeekBarCore implements OnMaterialStateChangeListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "COUISeekBarAdvanced";
    private ClickAnimationHandler mClickAnimHandler;
    private COUISpringAnimation mDragTransitionAnim;
    public float mFastMoveScaleOffsetX;
    private final Lazy mFastMoveSpring$delegate;
    private final SpringConfig mFastMoveSpringConfig;
    private FlexibleFollowHandHandler mFlexibleFollowHandHandler;
    private GlitterEffectRenderer mGlitterRenderer;
    public boolean mIsDragTransitioning;
    public boolean mNeedDragTransition;
    private PhysicsAnimationHandler mPhysicsHandler;
    private SpotLightEffectRenderer mSpotLightRenderer;
    private VibrationFeedbackHandler mVibrationHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.seekbar.core.COUISeekBarAdvanced$initClickAnimation$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements ClickAnimationHandler.OnClickAnimUpdateListener, PhysicsAnimationHandler.OnFlingUpdateListener, PhysicsAnimationHandler.OnFlingEndListener {
        public /* synthetic */ COUISeekBarAdvanced this$0;
    }

    public static void $r8$lambda$y_rlmPrDCJS4Y3NRcyc23deWpxc(COUISeekBarAdvanced cOUISeekBarAdvanced) {
        if (!cOUISeekBarAdvanced.getState().isDragging) {
            cOUISeekBarAdvanced.mIsDragTransitioning = false;
        }
        cOUISeekBarAdvanced.setMInternalProgress(cOUISeekBarAdvanced.getState().getProgress());
        FlexibleFollowHandHandler flexibleFollowHandHandler = cOUISeekBarAdvanced.mFlexibleFollowHandHandler;
        if (flexibleFollowHandHandler != null) {
            flexibleFollowHandHandler.setStartValue(cOUISeekBarAdvanced.getState().getDrawProgressScale());
        }
    }

    public COUISeekBarAdvanced(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mFastMoveSpringConfig = SpringConfig.fromOrigamiTensionAndFriction(500.0d, 30.0d);
        this.mFastMoveSpring$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.seekbar.core.COUISeekBarAdvanced$mFastMoveSpring$2

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.coui.appcompat.seekbar.core.COUISeekBarAdvanced$mFastMoveSpring$2$1, reason: invalid class name */
            /* loaded from: classes4.dex */
            public final class AnonymousClass1 implements SpringListener {
                public /* synthetic */ COUISeekBarAdvanced this$0;

                @Override // com.facebook.rebound.SpringListener
                public void onSpringActivate(Spring spring) {
                }

                @Override // com.facebook.rebound.SpringListener
                public void onSpringAtRest(Spring spring) {
                }

                @Override // com.facebook.rebound.SpringListener
                public void onSpringEndStateChange(Spring spring) {
                }

                @Override // com.facebook.rebound.SpringListener
                public void onSpringUpdate(Spring spring) {
                    COUISeekBarAdvanced cOUISeekBarAdvanced = this.this$0;
                    if (cOUISeekBarAdvanced.getMFastMoveScaleOffsetX() == ((float) spring.getEndValue())) {
                        return;
                    }
                    cOUISeekBarAdvanced.setMFastMoveScaleOffsetX(cOUISeekBarAdvanced.isEnabled() ? (float) spring.getCurrentValue() : 0.0f);
                    cOUISeekBarAdvanced.invalidate();
                }
            }

            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                SpringSystem springSystemCreate = SpringSystem.create();
                Spring spring = new Spring(springSystemCreate);
                springSystemCreate.registerSpring(spring);
                spring.setSpringConfig(this.this$0.mFastMoveSpringConfig);
                COUISeekBarAdvanced cOUISeekBarAdvanced = this.this$0;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = cOUISeekBarAdvanced;
                VarHandle.storeStoreFence();
                spring.addListener(anonymousClass1);
                return spring;
            }
        });
        initAdvancedFeatures(context, attributeSet, i, i2);
    }

    private final float getDeformationFlingScale() {
        return getMState().getScale() > 1.0f ? ((getMState().getScale() - 1.0f) / 5.0f) + 1.0f : getMState().getScale() < 0.0f ? getMState().getScale() / 5.0f : getMState().getScale();
    }

    private final Spring getMFastMoveSpring() {
        return (Spring) this.mFastMoveSpring$delegate.getValue();
    }

    private final void setDeformationScale(float f) {
        if (f > 1.0f) {
            f = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f, 1.0f, 5.0f, 1.0f);
        } else if (f < 0.0f) {
            f *= 5.0f;
        }
        getMState().setScale(RangesKt___RangesKt.coerceIn(f, -1.0f, 2.0f));
        getMState().setDrawProgressScale(getMState().getScale());
    }

    private final void setFlingScale(float f) {
        if (!getMState().isSupportDeformation) {
            getMState().setScale(RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f));
            getMState().setDrawProgressScale(getMState().getScale());
            return;
        }
        DeformationEffectRenderer mDeformationRenderer = getMDeformationRenderer();
        if (mDeformationRenderer != null) {
            mDeformationRenderer.calculateFlingDeformationValue(f);
        }
        setDeformationScale(f);
        if (getMDeformationRenderer() != null) {
            getMInternalProgress();
        }
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public final void cancelFlexibleFollowHandAnim() {
        FlexibleFollowHandHandler flexibleFollowHandHandler = this.mFlexibleFollowHandHandler;
        if (flexibleFollowHandHandler != null) {
            flexibleFollowHandHandler.cancelFlexibleFollowHandAnim();
        }
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SpotLightEffectRenderer spotLightEffectRenderer;
        if (isEnabled() && (spotLightEffectRenderer = this.mSpotLightRenderer) != null) {
            spotLightEffectRenderer.onTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void executeThumbScaleAnim(MotionEvent motionEvent) {
        IAnimationHandler mAnimationHandler;
        if (!getMState().getShowThumb() || getMAnimationHandler() == null) {
            return;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float paddingHorizontal = getMState().getPaddingHorizontal();
        if (paddingHorizontal <= 0.0f) {
            float curThumbRadius = getMState().getCurThumbRadius();
            float thumbOutRadius = getMState().getThumbOutRadius();
            if (curThumbRadius < thumbOutRadius) {
                curThumbRadius = thumbOutRadius;
            }
            paddingHorizontal = curThumbRadius * 1.5f;
        }
        int seekBarCenterY = getSeekBarCenterY();
        if (x < getMState().getThumbPosition() - paddingHorizontal || x > getMState().getThumbPosition() + paddingHorizontal) {
            return;
        }
        float f = seekBarCenterY;
        if (y < f - paddingHorizontal || y > f + paddingHorizontal || (mAnimationHandler = getMAnimationHandler()) == null) {
            return;
        }
        ((StandardAnimationHandler) mAnimationHandler).startThumbScaleAnimation(true);
    }

    public final void executeTouchGlitterEffectAnim() {
        VelocityTracker velocityTracker;
        PhysicsAnimationHandler physicsAnimationHandler = this.mPhysicsHandler;
        if (physicsAnimationHandler == null || (velocityTracker = physicsAnimationHandler.getVelocityTracker()) == null) {
            return;
        }
        velocityTracker.computeCurrentVelocity(1000, 8000.0f);
        float xVelocity = velocityTracker.getXVelocity();
        if (!getMState().isStartFromMiddle) {
            if (getMState().isRtl) {
                if (getMState().getScale() < 1.0f || getMState().isBumpingEdges || xVelocity >= 0.0f) {
                    return;
                }
                startGlitterEffectAnim(xVelocity);
                return;
            }
            if (getMState().getScale() < 1.0f || getMState().isBumpingEdges || xVelocity <= 0.0f) {
                return;
            }
            startGlitterEffectAnim(xVelocity);
            return;
        }
        if (getMState().isRtl) {
            if (getMState().getScale() <= 0.0f && !getMState().isBumpingEdges && xVelocity > 0.0f) {
                startGlitterEffectAnim(xVelocity);
                return;
            } else {
                if (getMState().getScale() < 1.0f || getMState().isBumpingEdges || xVelocity >= 0.0f) {
                    return;
                }
                startGlitterEffectAnim(xVelocity);
                return;
            }
        }
        if (getMState().getScale() <= 0.0f && !getMState().isBumpingEdges && xVelocity < 0.0f) {
            startGlitterEffectAnim(xVelocity);
        } else {
            if (getMState().getScale() < 1.0f || getMState().isBumpingEdges || xVelocity <= 0.0f) {
                return;
            }
            startGlitterEffectAnim(xVelocity);
        }
    }

    public final ClickAnimationHandler getMClickAnimHandler() {
        return this.mClickAnimHandler;
    }

    public final float getMFastMoveScaleOffsetX() {
        return this.mFastMoveScaleOffsetX;
    }

    public final FlexibleFollowHandHandler getMFlexibleFollowHandHandler() {
        return this.mFlexibleFollowHandHandler;
    }

    public final GlitterEffectRenderer getMGlitterRenderer() {
        return this.mGlitterRenderer;
    }

    public final PhysicsAnimationHandler getMPhysicsHandler() {
        return this.mPhysicsHandler;
    }

    public final SpotLightEffectRenderer getMSpotLightRenderer() {
        return this.mSpotLightRenderer;
    }

    public final VibrationFeedbackHandler getMVibrationHandler() {
        return this.mVibrationHandler;
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public void handleMotionEventDown(MotionEvent motionEvent) {
        super.handleMotionEventDown(motionEvent);
        PhysicsAnimationHandler physicsAnimationHandler = this.mPhysicsHandler;
        if (physicsAnimationHandler != null && getMState().isPhysicalEnabled) {
            physicsAnimationHandler.initOrResetVelocityTracker$1();
            VelocityTracker velocityTracker = physicsAnimationHandler.getVelocityTracker();
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }
        stopPhysicsMove();
        executeThumbScaleAnim(motionEvent);
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public void handleMotionEventUp(MotionEvent motionEvent) {
        float f;
        float deformationFlingScale;
        releaseThumbScaleAnim();
        getMFastMoveSpring().setEndValue(0.0d);
        if (getMState().isDragging) {
            getMState().setDragging(false);
            setMStartDragging(false);
            PhysicsAnimationHandler physicsAnimationHandler = this.mPhysicsHandler;
            float flingVelocityInternal = (physicsAnimationHandler == null || !getMState().isPhysicalEnabled) ? 0.0f : physicsAnimationHandler.getFlingVelocityInternal(false);
            if (!getMState().isPhysicalEnabled || physicsAnimationHandler == null || Math.abs(flingVelocityInternal) < 100.0f) {
                float scale = getMState().getScale();
                if (0.0f <= scale && scale <= 1.0f) {
                    stopTrackingTouch(true, true);
                }
                PhysicsAnimationHandler physicsAnimationHandler2 = this.mPhysicsHandler;
                if (physicsAnimationHandler2 != null && getMState().isSupportDeformation && (getMState().getScale() > 1.0f || getMState().getScale() < 0.0f)) {
                    float seekBarLength = getSeekBarLength();
                    int max = getMState().getMax() - getMState().getMin();
                    f = max > 0 ? seekBarLength / max : 0.0f;
                    float deformationFlingScale2 = getDeformationFlingScale();
                    float max2 = getMState().isRtl ? (getMState().getMax() - (deformationFlingScale2 * max)) * f : deformationFlingScale2 * max * f;
                    ClickAnimationHandler clickAnimationHandler = this.mClickAnimHandler;
                    if (clickAnimationHandler != null) {
                        clickAnimationHandler.stopClikAnim();
                    }
                    physicsAnimationHandler2.startFling(max2);
                }
            } else {
                PhysicsAnimationHandler physicsAnimationHandler3 = this.mPhysicsHandler;
                if (physicsAnimationHandler3 != null) {
                    ClickAnimationHandler clickAnimationHandler2 = this.mClickAnimHandler;
                    if (clickAnimationHandler2 != null) {
                        clickAnimationHandler2.stopClikAnim();
                    }
                    FlexibleFollowHandHandler flexibleFollowHandHandler = this.mFlexibleFollowHandHandler;
                    if (flexibleFollowHandHandler != null) {
                        flexibleFollowHandHandler.cancelFlexibleFollowHandAnim();
                    }
                    float seekBarLength2 = getSeekBarLength();
                    int max3 = getMState().getMax() - getMState().getMin();
                    f = max3 > 0 ? seekBarLength2 / max3 : 0.0f;
                    if (getMState().isRtl) {
                        deformationFlingScale = getMState().isSupportDeformation ? (getMState().getMax() - (getDeformationFlingScale() * max3)) * f : (getMState().getMin() + (getMState().getMax() - getMState().getProgress())) * f;
                    } else {
                        deformationFlingScale = (getMState().isSupportDeformation ? getDeformationFlingScale() * max3 : getMState().getProgress() - getMState().getMin()) * f;
                    }
                    physicsAnimationHandler3.startFling(deformationFlingScale, flingVelocityInternal);
                }
            }
            setPressed(false);
        }
        PhysicsAnimationHandler physicsAnimationHandler4 = this.mPhysicsHandler;
        if (physicsAnimationHandler4 != null) {
            physicsAnimationHandler4.recycleVelocityTracker$1();
        }
    }

    public void initAdvancedFeatures(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISeekBar, i, i2);
        try {
            getMState().setEnableVibrator(typedArrayObtainStyledAttributes.getBoolean(8, true));
            getMState().setEnableAdaptiveVibrator(typedArrayObtainStyledAttributes.getBoolean(0, false));
            getMState().setPhysicalEnabled(typedArrayObtainStyledAttributes.getBoolean(13, true));
            getMState().setStartFromMiddle(typedArrayObtainStyledAttributes.getBoolean(28, false));
            typedArrayObtainStyledAttributes.recycle();
            setMDeformationRenderer(new DeformationEffectRenderer());
            DeformationEffectRenderer mDeformationRenderer = getMDeformationRenderer();
            if (mDeformationRenderer != null) {
                mDeformationRenderer.setState(getMState());
            }
            DeformationEffectRenderer mDeformationRenderer2 = getMDeformationRenderer();
            if (mDeformationRenderer2 != null) {
                mDeformationRenderer2.initDeformationAnim();
            }
            addEffect(getMDeformationRenderer());
            initPhysicsAnimation(context);
            initFlexibleFollowHand();
            initClickAnimation();
            initVibrationFeedback(context);
            GlitterEffectRenderer glitterEffectRenderer = new GlitterEffectRenderer();
            this.mGlitterRenderer = glitterEffectRenderer;
            addEffect(glitterEffectRenderer);
            initSpotLightEffect(context);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void initClickAnimation() {
        ClickAnimationHandler clickAnimationHandler = new ClickAnimationHandler();
        this.mClickAnimHandler = clickAnimationHandler;
        clickAnimationHandler.setState(getMState());
        ClickAnimationHandler clickAnimationHandler2 = this.mClickAnimHandler;
        if (clickAnimationHandler2 != null) {
            clickAnimationHandler2.setView(this);
        }
        ClickAnimationHandler clickAnimationHandler3 = this.mClickAnimHandler;
        if (clickAnimationHandler3 != null) {
            clickAnimationHandler3.initClickAnim();
        }
        ClickAnimationHandler clickAnimationHandler4 = this.mClickAnimHandler;
        if (clickAnimationHandler4 != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            clickAnimationHandler4.setOnClickAnimUpdateListener(anonymousClass1);
        }
    }

    public final void initFlexibleFollowHand() {
        FlexibleFollowHandHandler flexibleFollowHandHandler = new FlexibleFollowHandHandler();
        this.mFlexibleFollowHandHandler = flexibleFollowHandHandler;
        flexibleFollowHandHandler.setState(getMState());
        FlexibleFollowHandHandler flexibleFollowHandHandler2 = this.mFlexibleFollowHandHandler;
        if (flexibleFollowHandHandler2 != null) {
            flexibleFollowHandHandler2.setView(this);
        }
        FlexibleFollowHandHandler flexibleFollowHandHandler3 = this.mFlexibleFollowHandHandler;
        if (flexibleFollowHandHandler3 != null) {
            flexibleFollowHandHandler3.initFlexibleFollowHandAnim();
        }
    }

    public void initPhysicsAnimation(Context context) {
        PhysicsAnimationHandler physicsAnimationHandler = new PhysicsAnimationHandler();
        physicsAnimationHandler.mFlingFrequency = 2.8f;
        physicsAnimationHandler.mFlingDampingRatio = 1.0f;
        physicsAnimationHandler.mFlingLinearDamping = 15.0f;
        this.mPhysicsHandler = physicsAnimationHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        physicsAnimationHandler.setOnFlingUpdateListener(anonymousClass1);
        PhysicsAnimationHandler physicsAnimationHandler2 = this.mPhysicsHandler;
        if (physicsAnimationHandler2 != null) {
            AnonymousClass1 anonymousClass12 = new AnonymousClass1();
            anonymousClass12.this$0 = this;
            VarHandle.storeStoreFence();
            physicsAnimationHandler2.setOnFlingEndListener(anonymousClass12);
        }
    }

    public void initSpotLightEffect(Context context) {
        SpotLightEffectRenderer spotLightEffectRenderer = new SpotLightEffectRenderer(context);
        this.mSpotLightRenderer = spotLightEffectRenderer;
        addEffect(spotLightEffectRenderer);
    }

    public void initVibrationFeedback(Context context) {
        VibrationFeedbackHandler vibrationFeedbackHandler = new VibrationFeedbackHandler(context);
        this.mVibrationHandler = vibrationFeedbackHandler;
        vibrationFeedbackHandler.setView(this);
        VibrationFeedbackHandler vibrationFeedbackHandler2 = this.mVibrationHandler;
        if (vibrationFeedbackHandler2 != null) {
            vibrationFeedbackHandler2.setEnableVibrator(getMState().getEnableVibrator());
        }
        VibrationFeedbackHandler vibrationFeedbackHandler3 = this.mVibrationHandler;
        if (vibrationFeedbackHandler3 != null) {
            vibrationFeedbackHandler3.setEnableAdaptiveVibrator(getMState().getEnableAdaptiveVibrator());
        }
        VibrationFeedbackHandler vibrationFeedbackHandler4 = this.mVibrationHandler;
        if (vibrationFeedbackHandler4 != null) {
            int min = getMState().getMin();
            int max = getMState().getMax();
            vibrationFeedbackHandler4.mMin = min;
            vibrationFeedbackHandler4.mMax = max;
        }
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore, android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        SpotLightEffectRenderer spotLightEffectRenderer = this.mSpotLightRenderer;
        if (spotLightEffectRenderer != null) {
            spotLightEffectRenderer.onAttachedToWindow(this);
        }
        COUIMaterialStateManager.INSTANCE.addOnMaterialStateChangedListener(this);
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore, android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        COUIMaterialStateManager.INSTANCE.removeOnMaterialStateChangedListener(this);
        SpotLightEffectRenderer spotLightEffectRenderer = this.mSpotLightRenderer;
        if (spotLightEffectRenderer != null) {
            spotLightEffectRenderer.onDetachedFromWindow();
        }
        stopPhysicsMove();
        getMFastMoveSpring().setAtRest();
        COUISpringAnimation cOUISpringAnimation = this.mDragTransitionAnim;
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.cancel();
        }
        this.mIsDragTransitioning = false;
        ClickAnimationHandler clickAnimationHandler = this.mClickAnimHandler;
        if (clickAnimationHandler != null) {
            clickAnimationHandler.stopClikAnim();
        }
        FlexibleFollowHandHandler flexibleFollowHandHandler = this.mFlexibleFollowHandHandler;
        if (flexibleFollowHandHandler != null) {
            flexibleFollowHandHandler.cancelFlexibleFollowHandAnim();
        }
        GlitterEffectRenderer glitterEffectRenderer = this.mGlitterRenderer;
        if (glitterEffectRenderer != null) {
            glitterEffectRenderer.cancelAnimation();
        }
        DeformationEffectRenderer mDeformationRenderer = getMDeformationRenderer();
        if (mDeformationRenderer != null) {
            mDeformationRenderer.cancelAll();
        }
        VibrationFeedbackHandler vibrationFeedbackHandler = this.mVibrationHandler;
        if (vibrationFeedbackHandler != null) {
            vibrationFeedbackHandler.release();
        }
        super.onDetachedFromWindow();
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public CharSequence onDump() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(spotlight=");
        SpotLightEffectRenderer spotLightEffectRenderer = this.mSpotLightRenderer;
        boolean z = false;
        if (spotLightEffectRenderer != null && spotLightEffectRenderer.mEnabled) {
            z = true;
        }
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, z, ')');
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        PhysicsAnimationHandler physicsAnimationHandler = this.mPhysicsHandler;
        if (physicsAnimationHandler != null) {
            int seekBarLength = (int) getSeekBarLength();
            physicsAnimationHandler.setSeekBarWidth(seekBarLength);
            if (!getMState().isPhysicalEnabled || seekBarLength <= 0) {
                return;
            }
            physicsAnimationHandler.initPhysicsAnimator(getContext());
        }
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public final void onMaterialStateChange(int i, boolean z) {
        if (i == 4) {
            SpotLightEffectRenderer spotLightEffectRenderer = this.mSpotLightRenderer;
            if (spotLightEffectRenderer != null) {
                spotLightEffectRenderer.setEnabled(z);
            }
            onSpotLightEnabledChanged(z);
        }
    }

    public void onPhysicsFlingEnd() {
        DeformationEffectRenderer mDeformationRenderer = getMDeformationRenderer();
        if (mDeformationRenderer != null) {
            mDeformationRenderer.resetDeformationValue();
        }
        COUISeekBarCore.OnSeekBarChangeListener mOnSeekBarChangeListener = getMOnSeekBarChangeListener();
        if (mOnSeekBarChangeListener != null) {
            mOnSeekBarChangeListener.onStopTrackingTouch(this);
        }
        invalidate();
    }

    public final void onPhysicsFlingUpdate(float f, float f2) {
        COUISeekBarCore.OnSeekBarChangeListener mOnSeekBarChangeListener;
        float seekBarLength = getSeekBarLength();
        if (seekBarLength <= 0.0f) {
            return;
        }
        float scale = getMState().getScale();
        float f3 = getMState().isRtl ? (seekBarLength - f) / seekBarLength : f / seekBarLength;
        float fInteractionFloorScale = interactionFloorScale();
        boolean z = fInteractionFloorScale > 0.0f && f3 < fInteractionFloorScale;
        if (z) {
            f3 = fInteractionFloorScale;
        }
        setFlingScale(f3);
        float fAbs = Math.abs(f2);
        if (fAbs > 8000.0f) {
            fAbs = 8000.0f;
        }
        float scale2 = getMState().getScale();
        if (getMState().isStartFromMiddle) {
            if (scale2 >= 1.0f && !getMState().isBumpingEdges && scale < 1.0f) {
                startGlitterEffectAnim(fAbs);
            } else if (scale2 <= 0.0f && !getMState().isBumpingEdges && scale > 0.0f) {
                startGlitterEffectAnim(fAbs);
            }
        } else if (scale2 >= 1.0f && !getMState().isBumpingEdges && scale < 1.0f) {
            startGlitterEffectAnim(fAbs);
        }
        int progressLimit = getProgressLimit(getMState().getMin() + MathKt.roundToInt(getMState().getScale() * (getMState().getMax() - getMState().getMin())));
        int mInternalProgress = getMInternalProgress();
        int progress = getMState().getProgress();
        setMInternalProgress(progressLimit);
        getMState().setProgress(getRealProgress(progressLimit));
        syncProgressToParent(getMState().getProgress());
        if (mInternalProgress != getMInternalProgress()) {
            setMLastX(f + getStart());
            if (progress != getMState().getProgress() && (mOnSeekBarChangeListener = getMOnSeekBarChangeListener()) != null) {
                mOnSeekBarChangeListener.onProgressChanged(this, getMState().getProgress(), true);
            }
        }
        invalidate();
        if (z) {
            stopPhysicsMove();
        }
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        SpotLightEffectRenderer spotLightEffectRenderer = this.mSpotLightRenderer;
        if (spotLightEffectRenderer != null) {
            spotLightEffectRenderer.onSizeChanged(i, i2);
        }
    }

    public void onSpotLightEnabledChanged(boolean z) {
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e5  */
    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore, android.widget.AbsSeekBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.seekbar.core.COUISeekBarAdvanced.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public final void performFeedback() {
        performVibrateFeedback();
    }

    public final void performVibrateFeedback() {
        VibrationFeedbackHandler vibrationFeedbackHandler = this.mVibrationHandler;
        if (vibrationFeedbackHandler == null || !getMState().getEnableVibrator()) {
            return;
        }
        vibrationFeedbackHandler.setDragging(getMState().isDragging);
        int min = getMState().getMin();
        int max = getMState().getMax();
        vibrationFeedbackHandler.mMin = min;
        vibrationFeedbackHandler.mMax = max;
        vibrationFeedbackHandler.performFeedback(getMState().getProgress());
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public final void refreshPixPerProgress() {
        super.refreshPixPerProgress();
        ClickAnimationHandler clickAnimationHandler = this.mClickAnimHandler;
        if (clickAnimationHandler != null) {
            clickAnimationHandler.setPixPerProgress(getMPixPerProgress());
        }
    }

    public void releaseThumbScaleAnim() {
        IAnimationHandler mAnimationHandler;
        if (!getMState().getShowThumb() || getMAnimationHandler() == null) {
            return;
        }
        SeekBarState mState = getMState();
        if (mState.getCurThumbRadius() == mState.getThumbRadius() || (mAnimationHandler = getMAnimationHandler()) == null) {
            return;
        }
        ((StandardAnimationHandler) mAnimationHandler).startThumbScaleAnimation(false);
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public final void resetDeformationValue() {
        DeformationEffectRenderer mDeformationRenderer;
        if (!getMState().isSupportDeformation || (mDeformationRenderer = getMDeformationRenderer()) == null) {
            return;
        }
        mDeformationRenderer.resetDeformationValue();
    }

    public void setDeformedParams(DeformedValueBean deformedValueBean) {
        DeformationEffectRenderer mDeformationRenderer = getMDeformationRenderer();
        if (mDeformationRenderer != null) {
            mDeformationRenderer.setDeformedParams(deformedValueBean);
        }
    }

    public void setEnableAdaptiveVibrator(boolean z) {
        getMState().setEnableAdaptiveVibrator(z);
        VibrationFeedbackHandler vibrationFeedbackHandler = this.mVibrationHandler;
        if (vibrationFeedbackHandler != null) {
            vibrationFeedbackHandler.setEnableAdaptiveVibrator(z);
        }
    }

    public void setEnableVibrator(boolean z) {
        getMState().setEnableVibrator(z);
        VibrationFeedbackHandler vibrationFeedbackHandler = this.mVibrationHandler;
        if (vibrationFeedbackHandler != null) {
            vibrationFeedbackHandler.setEnableVibrator(z);
        }
    }

    public void setFlingLinearDamping(float f) {
        PhysicsAnimationHandler physicsAnimationHandler;
        if (!getMState().isPhysicalEnabled || (physicsAnimationHandler = this.mPhysicsHandler) == null || physicsAnimationHandler == null) {
            return;
        }
        physicsAnimationHandler.setFlingLinearDamping(f);
    }

    public final void setMClickAnimHandler(ClickAnimationHandler clickAnimationHandler) {
        this.mClickAnimHandler = clickAnimationHandler;
    }

    public final void setMFastMoveScaleOffsetX(float f) {
        this.mFastMoveScaleOffsetX = f;
    }

    public final void setMFlexibleFollowHandHandler(FlexibleFollowHandHandler flexibleFollowHandHandler) {
        this.mFlexibleFollowHandHandler = flexibleFollowHandHandler;
    }

    public final void setMGlitterRenderer(GlitterEffectRenderer glitterEffectRenderer) {
        this.mGlitterRenderer = glitterEffectRenderer;
    }

    public final void setMPhysicsHandler(PhysicsAnimationHandler physicsAnimationHandler) {
        this.mPhysicsHandler = physicsAnimationHandler;
    }

    public final void setMSpotLightRenderer(SpotLightEffectRenderer spotLightEffectRenderer) {
        this.mSpotLightRenderer = spotLightEffectRenderer;
    }

    public final void setMVibrationHandler(VibrationFeedbackHandler vibrationFeedbackHandler) {
        this.mVibrationHandler = vibrationFeedbackHandler;
    }

    public void setMaxHeightDeformed(float f) {
        DeformationEffectRenderer mDeformationRenderer = getMDeformationRenderer();
        DeformationEffectParams deformationParams = mDeformationRenderer != null ? mDeformationRenderer.getDeformationParams() : null;
        if (deformationParams != null) {
            deformationParams.setMaxHeightDeformedValue(f);
        }
    }

    public void setMaxMovingDistance(int i) {
        DeformationEffectRenderer mDeformationRenderer = getMDeformationRenderer();
        DeformationEffectParams deformationParams = mDeformationRenderer != null ? mDeformationRenderer.getDeformationParams() : null;
        if (deformationParams != null) {
            deformationParams.setMaxMovingDistance(i);
        }
    }

    public void setMaxWidthDeformed(float f) {
        DeformationEffectRenderer mDeformationRenderer = getMDeformationRenderer();
        DeformationEffectParams deformationParams = mDeformationRenderer != null ? mDeformationRenderer.getDeformationParams() : null;
        if (deformationParams != null) {
            deformationParams.setMaxWidthDeformedValue(f);
        }
    }

    public void setPhysicalEnabled(boolean z) {
        getMState().setPhysicalEnabled(z);
    }

    public void setStartFromMiddle(boolean z) {
        getMState().setStartFromMiddle(z);
        invalidate();
    }

    public void setSupportDeformation(boolean z) {
        getMState().setSupportDeformation(z);
    }

    public final float snapTrackPrimaryMax() {
        float seekBarLength = getSeekBarLength();
        SeekBarState state = getState();
        return seekBarLength <= 0.0f ? getWidth() : state.isRtl ? (getWidth() - getEnd()) - state.getPaddingHorizontal() : getProgressStart() + seekBarLength;
    }

    public final float snapTrackPrimaryMin() {
        float seekBarLength = getSeekBarLength();
        SeekBarState state = getState();
        if (seekBarLength <= 0.0f) {
            return 0.0f;
        }
        return state.isRtl ? ((getWidth() - getEnd()) - state.getPaddingHorizontal()) - seekBarLength : getProgressStart();
    }

    public void startClickTransitionAnim(MotionEvent motionEvent) {
        float touchPrimaryCoordinate = getTouchPrimaryCoordinate(motionEvent);
        float seekBarLength = getSeekBarLength();
        if (seekBarLength <= 0.0f) {
            return;
        }
        getProgressStart();
        float fCoerceIn = RangesKt___RangesKt.coerceIn(primaryToHorizontalAbsoluteScale(touchPrimaryCoordinate, seekBarLength), interactionFloorScale(), 1.0f);
        int max = getMState().getMax() - getMState().getMin();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        float f = max;
        int iRoundToInt = MathKt.roundToInt((fCoerceIn * f) + getMState().getMin());
        ref$IntRef.element = iRoundToInt;
        ref$IntRef.element = RangesKt___RangesKt.coerceIn(iRoundToInt, effectiveLowerBound(), getMState().getMax());
        float min = (r8 - getMState().getMin()) / f;
        float scale = getMState().getScale();
        ClickAnimationHandler clickAnimationHandler = this.mClickAnimHandler;
        if (clickAnimationHandler == null || clickAnimationHandler.getClickAnim() == null || getMPixPerProgress() <= 0.0f) {
            getMState().setScale(min);
            getMState().setDrawProgressScale(min);
            getMState().setProgress(ref$IntRef.element);
            syncProgressToParent(ref$IntRef.element);
            COUISeekBarCore.OnSeekBarChangeListener mOnSeekBarChangeListener = getMOnSeekBarChangeListener();
            if (mOnSeekBarChangeListener != null) {
                mOnSeekBarChangeListener.onProgressChanged(this, ref$IntRef.element, true);
                return;
            }
            return;
        }
        COUISeekBarAdvanced$$ExternalSyntheticLambda2 cOUISeekBarAdvanced$$ExternalSyntheticLambda2 = new COUISeekBarAdvanced$$ExternalSyntheticLambda2();
        cOUISeekBarAdvanced$$ExternalSyntheticLambda2.f$0 = this;
        cOUISeekBarAdvanced$$ExternalSyntheticLambda2.f$1 = ref$IntRef;
        VarHandle.storeStoreFence();
        clickAnimationHandler.stopClikAnim();
        clickAnimationHandler.addEndListener(cOUISeekBarAdvanced$$ExternalSyntheticLambda2);
        startTrackingTouch(true, true);
        float mPixPerProgress = getMPixPerProgress() * ((scale * f) + getMState().getMin());
        float mPixPerProgress2 = getMPixPerProgress() * ref$IntRef.element;
        COUISpringAnimation clickAnim = clickAnimationHandler.getClickAnim();
        if (clickAnim != null) {
        }
        clickAnimationHandler.startClickAnim(mPixPerProgress2);
    }

    public final void startGlitterEffectAnim(float f) {
        getMState().setBumpingEdges(true);
        GlitterEffectRenderer glitterEffectRenderer = this.mGlitterRenderer;
        if (glitterEffectRenderer != null) {
            glitterEffectRenderer.startAnimation(this, f);
        }
        invalidate();
    }

    public final void stopClikAnim() {
        ClickAnimationHandler clickAnimationHandler = this.mClickAnimHandler;
        if (clickAnimationHandler == null || !clickAnimationHandler.isRunning()) {
            return;
        }
        clickAnimationHandler.stopClikAnim();
    }

    public final void stopPhysicsMove() {
        PhysicsAnimationHandler physicsAnimationHandler = this.mPhysicsHandler;
        if (physicsAnimationHandler != null) {
            physicsAnimationHandler.stopPhysicsMove();
        }
    }

    public boolean touchInSeekBar(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return x >= 0.0f && x <= ((float) getWidth()) && y >= ((float) getPaddingTop()) && y <= ((float) (getHeight() - getPaddingBottom()));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void trackTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.seekbar.core.COUISeekBarAdvanced.trackTouchEvent(android.view.MotionEvent):void");
    }

    @Override // com.coui.appcompat.seekbar.core.COUISeekBarCore
    public void trackTouchEventByFinger(MotionEvent motionEvent) {
        super.trackTouchEventByFinger(motionEvent);
        executeTouchGlitterEffectAnim();
        FlexibleFollowHandHandler flexibleFollowHandHandler = this.mFlexibleFollowHandHandler;
        if (flexibleFollowHandHandler != null) {
            flexibleFollowHandHandler.updateFlexibleFollowHand(getMState().getScale());
        }
    }

    public boolean useDragTransitionAnimation() {
        return this instanceof COUIIntentSeekBar;
    }

    public COUISeekBarAdvanced(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public COUISeekBarAdvanced(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ COUISeekBarAdvanced(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? R.attr.couiSeekBarStyle : i, R.style.COUISeekBar);
    }

    public COUISeekBarAdvanced(Context context) {
        this(context, null, 0, 14, 0);
    }
}
