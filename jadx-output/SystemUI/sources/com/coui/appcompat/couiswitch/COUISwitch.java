package com.coui.appcompat.couiswitch;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.PathInterpolator;
import android.widget.Switch;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.graphics.ColorUtils;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.OnMaterialStateChangeListener;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.coui.appcompat.animation.COUISpringDragHelper;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.couiswitch.olivelink.COUISwitchParams;
import com.coui.appcompat.couiswitch.olivelink.COUISwitchParamsExtKt;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.soundloadutil.COUIAsyncSoundUtil;
import com.coui.appcompat.soundloadutil.COUIAsyncSoundUtil$$ExternalSyntheticLambda0;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.state.COUIStrokeDrawable;
import com.coui.appcompat.state.StateEffectAnimator;
import com.coui.appcompat.uiutil.COUIWorkHandler;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.oplus.graphics.OplusOutlineAdapter;
import com.support.appcompat.R$styleable;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class COUISwitch extends SwitchCompat implements OnMaterialStateChangeListener {
    public int mBarCheckedColor;
    public int mBarCheckedDisabledColor;
    public final int mBarHeight;
    public int mBarTrackCurrentColor;
    public int mBarUnCheckedColor;
    public int mBarUncheckedDisabledColor;
    public Drawable mCheckedDrawable;
    public final int mCirclePadding;
    public float mCircleScale;
    public float mCircleScaleX;
    public int mCircleTranslation;
    public final AnonymousClass2 mCircleTranslationProperty;
    public final int mDefaultTranslation;
    public boolean mEnableHapticFeedback;
    public final StateEffectAnimator mHoverAnimator;
    public float mInitialTouchX;
    public float mInitialTouchY;
    public final RectF mInnerCircleRectF;
    public boolean mIsActionDownCanDrag;
    public boolean mIsAttachAnimRunning;
    public boolean mIsAttachedToWindow;
    public boolean mIsDelegateCall;
    public boolean mIsDraggingStarted;
    public boolean mIsLoading;
    public boolean mIsLoadingStyle;
    public boolean mIsMeasured;
    public final boolean mIsThemedEnabled;
    public float mLoadingAlpha;
    public Drawable mLoadingDrawable;
    public float mLoadingRotation;
    public float mLoadingScale;
    public final AccessibilityManager mManager;
    public OnLoadingStateChangedListener mOnLoadingStateChangedListener;
    public final int mOuterCircleCheckedDisabledColor;
    public int mOuterCircleColor;
    public Bitmap mOuterCircleMaterialBitmap;
    public Paint mOuterCirclePaint;
    public final RectF mOuterCircleRectF;
    public int mOuterCircleStrokeWidth;
    public int mOuterCircleUnCheckedColor;
    public final int mOuterCircleUncheckedDisabledColor;
    public final int mOuterCircleWidth;
    public final int mPadding;
    public boolean mPendingStateChange;
    public final StateEffectAnimator mPressAnimator;
    public boolean mShouldPlaySound;
    public COUISpringDragHelper mSpringDragHelper;
    public final AnimatorSet mStartLoadingAnimator;
    public final COUIStateEffectDrawable mStateEffectBackground;
    public final AnimatorSet mStopLoadingAnimator;
    public final COUIStrokeDrawable mStrokeDrawable;
    public final String mSwitchLoadingStr;
    public final String mSwitchOffStr;
    public final String mSwitchOnStr;
    public final RectF mSwitchRect;
    public final AnimatorSet mThemedLoadingAnimator;
    public Drawable mThemedLoadingCheckedBackground;
    public final Drawable mThemedLoadingDrawable;
    public Drawable mThemedLoadingUncheckedBackground;
    public final COUISpringAnimation mToggleSpringAnim;
    public final int mTouchSlop;
    public Drawable mUncheckedDrawable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.couiswitch.COUISwitch$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 extends FloatPropertyCompat {
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final float getValue(Object obj) {
            return ((COUISwitch) obj).mCircleTranslation;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final void setValue(Object obj, float f) {
            float f2;
            COUISwitch cOUISwitch = (COUISwitch) obj;
            cOUISwitch.setCircleTranslation((int) f);
            int i = cOUISwitch.mDefaultTranslation;
            if (i > 0) {
                f2 = f / i;
                if (cOUISwitch.isRtlMode$1()) {
                    f2 = 1.0f - f2;
                }
            } else {
                f2 = 0.0f;
            }
            cOUISwitch.setCircleScaleX(f2 < 0.34725848f ? ((f2 / 0.34725848f) * 0.29999995f) + 1.0f : 1.3f - (((f2 - 0.34725848f) / 0.65274155f) * 0.29999995f));
            if (i > 0) {
                float fMax = Math.max(0.0f, Math.min(1.0f, f2));
                cOUISwitch.setInnerCircleAlpha(1.0f - fMax);
                cOUISwitch.setBarColor(ColorUtils.blendARGB(cOUISwitch.mBarUnCheckedColor, cOUISwitch.mBarCheckedColor, fMax));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.couiswitch.COUISwitch$3, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass3 implements COUISpringDragHelper.SpringChangeObserver {
        public /* synthetic */ COUISwitch this$0;

        @Override // com.coui.appcompat.animation.COUISpringDragHelper.SpringChangeObserver
        public final void onSizeChange(float f, float f2) {
            int i = (int) f;
            COUISwitch cOUISwitch = this.this$0;
            cOUISwitch.setCircleTranslation(i);
            int i2 = cOUISwitch.mDefaultTranslation;
            if (i2 > 0) {
                int iMax = Math.max(0, Math.min(i2, i));
                boolean zIsRtlMode$1 = cOUISwitch.isRtlMode$1();
                int i3 = cOUISwitch.mDefaultTranslation;
                float f3 = iMax;
                float f4 = zIsRtlMode$1 ? 1.0f - (f3 / i3) : f3 / i3;
                cOUISwitch.setInnerCircleAlpha(1.0f - f4);
                cOUISwitch.setBarColor(ColorUtils.blendARGB(cOUISwitch.mBarUnCheckedColor, cOUISwitch.mBarCheckedColor, f4));
            }
        }

        @Override // com.coui.appcompat.animation.COUISpringDragHelper.SpringChangeObserver
        public final void onStateChange(int i) {
            COUISwitch cOUISwitch = this.this$0;
            if (i == 0) {
                cOUISwitch.mIsAttachAnimRunning = false;
                if (cOUISwitch.mPendingStateChange) {
                    cOUISwitch.setChecked(cOUISwitch.mCircleTranslation >= cOUISwitch.mDefaultTranslation / 2 ? !cOUISwitch.isRtlMode$1() : cOUISwitch.isRtlMode$1(), false);
                    cOUISwitch.mPendingStateChange = false;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface OnLoadingStateChangedListener {
        void onStartLoading();

        void onStopLoading();
    }

    public COUISwitch(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        RectF rectF = new RectF();
        this.mSwitchRect = rectF;
        new Path();
        this.mIsLoading = false;
        this.mIsLoadingStyle = false;
        this.mOuterCircleRectF = new RectF();
        this.mInnerCircleRectF = new RectF();
        this.mCircleScaleX = 1.0f;
        this.mCircleScale = 1.0f;
        this.mIsMeasured = false;
        this.mIsDelegateCall = false;
        this.mPendingStateChange = false;
        this.mIsDraggingStarted = false;
        this.mIsAttachAnimRunning = false;
        this.mIsActionDownCanDrag = false;
        setSoundEffectsEnabled(false);
        setForceDarkAllowed(false);
        this.mManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISwitch, i, 0);
        this.mLoadingDrawable = typedArrayObtainStyledAttributes.getDrawable(8);
        this.mBarHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.mOuterCircleStrokeWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0);
        this.mOuterCircleWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(13, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
        this.mCirclePadding = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        typedArrayObtainStyledAttributes.getColor(5, 0);
        this.mOuterCircleColor = typedArrayObtainStyledAttributes.getColor(10, 0);
        typedArrayObtainStyledAttributes.getColor(6, 0);
        this.mOuterCircleUnCheckedColor = typedArrayObtainStyledAttributes.getColor(14, 0);
        typedArrayObtainStyledAttributes.getColor(4, 0);
        this.mOuterCircleUncheckedDisabledColor = typedArrayObtainStyledAttributes.getColor(12, 0);
        this.mOuterCircleCheckedDisabledColor = typedArrayObtainStyledAttributes.getColor(9, 0);
        this.mBarCheckedDisabledColor = typedArrayObtainStyledAttributes.getColor(2, COUIContextUtil.getAttrColor(context, R.attr.couiColorPrimary) & 1308622847);
        boolean z = getContext().getResources().getBoolean(R.bool.coui_switch_theme_enable);
        this.mIsThemedEnabled = z;
        if (z) {
            this.mThemedLoadingDrawable = typedArrayObtainStyledAttributes.getDrawable(17);
            this.mThemedLoadingCheckedBackground = typedArrayObtainStyledAttributes.getDrawable(16);
            this.mThemedLoadingUncheckedBackground = typedArrayObtainStyledAttributes.getDrawable(18);
            this.mCheckedDrawable = typedArrayObtainStyledAttributes.getDrawable(15);
            this.mUncheckedDrawable = typedArrayObtainStyledAttributes.getDrawable(19);
            setSwitchMinWidth(getResources().getDimensionPixelSize(R.dimen.theme_style_bar_width));
        }
        setUseMaterialEffect(typedArrayObtainStyledAttributes.getInt(20, -1));
        typedArrayObtainStyledAttributes.recycle();
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.mOuterCirclePaint = new Paint(1);
        this.mOuterCirclePaint.setShadowLayer(8.0f, 0.0f, 4.0f, Color.argb(25, 0, 0, 0));
        new Paint(1);
        this.mPadding = context.getResources().getDimensionPixelSize(R.dimen.coui_switch_padding);
        this.mSwitchOnStr = getResources().getString(R.string.switch_on);
        this.mSwitchOffStr = getResources().getString(R.string.switch_off);
        this.mSwitchLoadingStr = getResources().getString(R.string.switch_loading);
        this.mDefaultTranslation = Math.max((getSwitchMinWidth() - (this.mCirclePadding * 2)) - this.mOuterCircleWidth, 0);
        this.mBarCheckedColor = COUIContextUtil.getAttrColor(context, R.attr.couiColorPrimary);
        this.mBarUnCheckedColor = COUIContextUtil.getAttrColor(context, R.attr.couiColorControls);
        this.mBarTrackCurrentColor = isChecked() ? this.mBarCheckedColor : this.mBarUnCheckedColor;
        this.mBarUncheckedDisabledColor = COUIContextUtil.getAttrColor(context, R.attr.couiColorPressBackground);
        setTrackTintMode(PorterDuff.Mode.SRC);
        PathInterpolator pathInterpolator = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
        this.mStartLoadingAnimator = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "circleScale", 1.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(pathInterpolator);
        objectAnimatorOfFloat.setDuration(433L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "loadingScale", 0.5f, 1.0f);
        objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
        objectAnimatorOfFloat2.setDuration(550L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, "loadingAlpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setInterpolator(pathInterpolator);
        objectAnimatorOfFloat3.setDuration(550L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this, "loadingRotation", 0.0f, 360.0f);
        objectAnimatorOfFloat4.setRepeatCount(-1);
        objectAnimatorOfFloat4.setDuration(800L);
        objectAnimatorOfFloat4.setInterpolator(new COUILinearInterpolator());
        this.mStartLoadingAnimator.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat4);
        PathInterpolator pathInterpolator2 = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
        this.mStopLoadingAnimator = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this, "loadingAlpha", 1.0f, 0.0f);
        objectAnimatorOfFloat5.setInterpolator(pathInterpolator2);
        objectAnimatorOfFloat5.setDuration(100L);
        this.mStopLoadingAnimator.play(objectAnimatorOfFloat5);
        this.mThemedLoadingAnimator = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this, "loadingRotation", 0.0f, 360.0f);
        objectAnimatorOfFloat6.setRepeatCount(-1);
        objectAnimatorOfFloat6.setDuration(800L);
        objectAnimatorOfFloat6.setInterpolator(new COUILinearInterpolator());
        this.mThemedLoadingAnimator.play(objectAnimatorOfFloat6);
        initSpringDragHelper();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2("circleTranslation");
        this.mCircleTranslationProperty = anonymousClass2;
        this.mToggleSpringAnim = new COUISpringAnimation(anonymousClass2, this);
        COUISpringForce cOUISpringForce = new COUISpringForce();
        COUISwitchParams cOUISwitchParams = COUISwitchParamsExtKt.get(COUISwitchParams.Companion);
        cOUISpringForce.setResponse(cOUISwitchParams.getToggleSpring().getResponse());
        cOUISpringForce.setBounce(cOUISwitchParams.getToggleSpring().getBounce());
        this.mToggleSpringAnim.setMinimumVisibleChange(0.1f);
        this.mToggleSpringAnim.setSpring(cOUISpringForce);
        Drawable background = getBackground();
        COUIStrokeDrawable cOUIStrokeDrawable = new COUIStrokeDrawable(getContext());
        this.mStrokeDrawable = cOUIStrokeDrawable;
        float dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.bar_radius);
        float dimensionPixelOffset2 = getContext().getResources().getDimensionPixelOffset(R.dimen.bar_radius);
        cOUIStrokeDrawable.mStrokeRect = rectF;
        cOUIStrokeDrawable.mRadiusX = dimensionPixelOffset;
        cOUIStrokeDrawable.mRadiusY = dimensionPixelOffset2;
        Drawable[] drawableArr = new Drawable[2];
        drawableArr[0] = background == null ? new ColorDrawable(0) : background;
        drawableArr[1] = this.mStrokeDrawable;
        setDefaultFocusHighlightEnabled(false);
        COUIStateEffectDrawable cOUIStateEffectDrawable = new COUIStateEffectDrawable(drawableArr);
        this.mStateEffectBackground = cOUIStateEffectDrawable;
        super.setBackground(cOUIStateEffectDrawable);
        StateEffectAnimator stateEffectAnimator = new StateEffectAnimator(null, this, "hover", COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorHover));
        this.mHoverAnimator = stateEffectAnimator;
        stateEffectAnimator.setSpringResponse(0.3f);
        this.mHoverAnimator.setSpringBounce(0.0f);
        StateEffectAnimator stateEffectAnimator2 = new StateEffectAnimator(null, this, "press", COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorPress));
        this.mPressAnimator = stateEffectAnimator2;
        stateEffectAnimator2.setSpringResponse(0.3f);
        this.mPressAnimator.setSpringBounce(0.0f);
        if (RoundCornerUtil.getSmoothStyleType() != 1 || this.mIsThemedEnabled) {
            return;
        }
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.couiswitch.COUISwitch.1
            public final Rect mOplusOutLineRect = new Rect();
            public OplusOutlineAdapter mOplusOutline;

            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                this.mOplusOutline = new OplusOutlineAdapter(outline, 1);
                Rect rect = this.mOplusOutLineRect;
                RectF rectF2 = COUISwitch.this.mSwitchRect;
                rect.left = (int) rectF2.left;
                rect.top = (int) rectF2.top;
                rect.right = (int) rectF2.right;
                rect.bottom = (int) rectF2.bottom;
                this.mOplusOutline.setSmoothRoundRect(this.mOplusOutLineRect, (COUISwitch.this.getScaleY() * rect.height()) / 2.0f);
            }
        });
        setClipToOutline(true);
        ShadowUtils.clearShadow(this);
    }

    private int getBarColor() {
        return this.mBarTrackCurrentColor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBarColor(int i) {
        this.mBarTrackCurrentColor = i;
        invalidate();
    }

    public final boolean canDrag() {
        if (!isEnabled() || this.mIsLoadingStyle || this.mIsThemedEnabled) {
            return false;
        }
        COUISpringAnimation cOUISpringAnimation = this.mToggleSpringAnim;
        return cOUISpringAnimation == null || !cOUISpringAnimation.mRunning;
    }

    @Override // android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Switch.class.getName();
    }

    public final int getOuterCircleUncheckedColor() {
        return this.mOuterCircleUnCheckedColor;
    }

    public final boolean handleActionCancel(MotionEvent motionEvent) {
        this.mPressAnimator.animateToProgress(0.0f, true);
        if (!this.mIsActionDownCanDrag) {
            this.mIsDraggingStarted = false;
            return false;
        }
        this.mIsAttachAnimRunning = true;
        this.mPendingStateChange = true;
        handleSpringDrag(motionEvent);
        getParent().requestDisallowInterceptTouchEvent(false);
        this.mIsDraggingStarted = false;
        this.mIsActionDownCanDrag = false;
        return true;
    }

    public final boolean handleSpringDrag(MotionEvent motionEvent) {
        if (this.mSpringDragHelper == null) {
            return false;
        }
        float x = motionEvent.getX();
        float width = getWidth();
        float fMax = Math.max(0.0f, Math.min(this.mDefaultTranslation, width > 0.0f ? (x / width) * this.mDefaultTranslation : 0.0f));
        MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        motionEventObtainNoHistory.setLocation(fMax, 0.0f);
        try {
            this.mSpringDragHelper.springDrag(motionEventObtainNoHistory);
            motionEventObtainNoHistory.recycle();
            return true;
        } catch (Throwable th) {
            motionEventObtainNoHistory.recycle();
            throw th;
        }
    }

    public final void initSpringDragHelper() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new COUISpringDragHelper.Vec2(0.0f, 0.0f));
        arrayList.add(new COUISpringDragHelper.Vec2(this.mDefaultTranslation, 0.0f));
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        COUISwitchParams cOUISwitchParams = COUISwitchParamsExtKt.get(COUISwitchParams.Companion);
        COUISpringDragHelper cOUISpringDragHelper = new COUISpringDragHelper(anonymousClass3, arrayList, cOUISwitchParams.getResponseDrag(), cOUISwitchParams.getBounceDrag(), cOUISwitchParams.getResponseAttach(), cOUISwitchParams.getBounceAttach(), 0.0f, 0.0f, cOUISwitchParams.getTransformVelocity(), cOUISwitchParams.getTransformDistance());
        this.mSpringDragHelper = cOUISpringDragHelper;
        if (this.mDefaultTranslation > 0) {
            float f = this.mCircleTranslation;
            cOUISpringDragHelper.mStartX = f;
            cOUISpringDragHelper.mStartY = 0.0f;
            cOUISpringDragHelper.mCurX = f;
            cOUISpringDragHelper.mCurY = 0.0f;
        }
    }

    public final boolean isRtlMode$1() {
        return getLayoutDirection() == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        COUIMaterialStateManager.INSTANCE.addOnMaterialStateChangedListener(this);
        this.mIsAttachedToWindow = true;
        Context context = getContext();
        int[] iArr = {R.raw.coui_switch_sound_on, R.raw.coui_switch_sound_off};
        boolean z = COUIAsyncSoundUtil.COUI_DEBUG;
        if (z) {
            Log.d("COUIAsyncSoundUtil", "register, sound file num: 2");
        }
        if (COUIAsyncSoundUtil.sInstance == null) {
            if (z) {
                Log.d("COUIAsyncSoundUtil", "init util");
            }
            COUIAsyncSoundUtil cOUIAsyncSoundUtil = new COUIAsyncSoundUtil();
            cOUIAsyncSoundUtil.mSoundPool = null;
            cOUIAsyncSoundUtil.mSoundMap = new SparseIntArray();
            VarHandle.storeStoreFence();
            COUIAsyncSoundUtil.sInstance = cOUIAsyncSoundUtil;
        }
        WeakReference weakReference = new WeakReference(context);
        COUIWorkHandler cOUIWorkHandler = COUIWorkHandler.getInstance(1);
        COUIAsyncSoundUtil$$ExternalSyntheticLambda0 cOUIAsyncSoundUtil$$ExternalSyntheticLambda0 = new COUIAsyncSoundUtil$$ExternalSyntheticLambda0();
        cOUIAsyncSoundUtil$$ExternalSyntheticLambda0.f$0 = weakReference;
        cOUIAsyncSoundUtil$$ExternalSyntheticLambda0.f$1 = iArr;
        VarHandle.storeStoreFence();
        cOUIWorkHandler.start(cOUIAsyncSoundUtil$$ExternalSyntheticLambda0);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.mIsAttachedToWindow = false;
        super.onDetachedFromWindow();
        Bitmap bitmap = this.mOuterCircleMaterialBitmap;
        if (bitmap != null) {
            bitmap.recycle();
            this.mOuterCircleMaterialBitmap = null;
        }
        COUIMaterialStateManager.INSTANCE.removeOnMaterialStateChangedListener(this);
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.mIsThemedEnabled) {
            canvas.save();
            Drawable drawable = this.mIsLoading ? isChecked() ? this.mThemedLoadingCheckedBackground : this.mThemedLoadingUncheckedBackground : isChecked() ? this.mCheckedDrawable : this.mUncheckedDrawable;
            drawable.setAlpha((int) ((isEnabled() ? 1.0f : 0.5f) * 255.0f));
            int i = this.mPadding;
            int switchMinWidth = getSwitchMinWidth();
            int i2 = this.mPadding;
            drawable.setBounds(i, i, switchMinWidth + i2, this.mBarHeight + i2);
            (this.mIsLoading ? isChecked() ? this.mThemedLoadingCheckedBackground : this.mThemedLoadingUncheckedBackground : isChecked() ? this.mCheckedDrawable : this.mUncheckedDrawable).draw(canvas);
            canvas.restore();
            if (this.mIsLoading) {
                int width = (getWidth() - this.mOuterCircleWidth) / 2;
                int width2 = (getWidth() + this.mOuterCircleWidth) / 2;
                int height = (getHeight() - this.mOuterCircleWidth) / 2;
                int height2 = (getHeight() + this.mOuterCircleWidth) / 2;
                int width3 = getWidth() / 2;
                int height3 = getHeight() / 2;
                canvas.save();
                canvas.rotate(this.mLoadingRotation, width3, height3);
                this.mThemedLoadingDrawable.setBounds(width, height, width2, height2);
                this.mThemedLoadingDrawable.draw(canvas);
                canvas.restore();
                return;
            }
            return;
        }
        Drawable trackDrawable = getTrackDrawable();
        if (trackDrawable != null) {
            if (isEnabled()) {
                trackDrawable.setTint(ColorUtils.compositeColors(this.mPressAnimator.getCurrentMaskColor(), ColorUtils.compositeColors(this.mHoverAnimator.getCurrentMaskColor(), this.mBarTrackCurrentColor)));
            } else {
                trackDrawable.setTint(isChecked() ? this.mBarCheckedDisabledColor : this.mBarUncheckedDisabledColor);
            }
        }
        float f = this.mOuterCircleWidth;
        float f2 = this.mCircleScaleX * f;
        int i3 = this.mCirclePadding + this.mCircleTranslation;
        int i4 = this.mPadding;
        float f3 = i3 + i4;
        float f4 = ((this.mBarHeight - r0) / 2.0f) + i4;
        this.mOuterCircleRectF.set(f3, f4, f2 + f3, f + f4);
        RectF rectF = this.mOuterCircleRectF;
        float f5 = rectF.left;
        float f6 = this.mOuterCircleStrokeWidth;
        this.mInnerCircleRectF.set(f5 + f6, rectF.top + f6, rectF.right - f6, rectF.bottom - f6);
        super.onDraw(canvas);
        canvas.save();
        float f7 = this.mCircleScale;
        canvas.scale(f7, f7, this.mOuterCircleRectF.centerX(), this.mOuterCircleRectF.centerY());
        this.mOuterCirclePaint.setColor(isChecked() ? this.mOuterCircleColor : this.mOuterCircleUnCheckedColor);
        if (!isEnabled()) {
            this.mOuterCirclePaint.setColor(isChecked() ? this.mOuterCircleCheckedDisabledColor : this.mOuterCircleUncheckedDisabledColor);
        }
        if (isEnabled()) {
            this.mOuterCirclePaint.setAlpha(255);
        }
        float f8 = this.mOuterCircleWidth / 2.0f;
        canvas.drawRoundRect(this.mOuterCircleRectF, f8, f8, this.mOuterCirclePaint);
        isEnabled();
        canvas.restore();
        if (this.mIsLoading) {
            canvas.save();
            float f9 = this.mLoadingScale;
            canvas.scale(f9, f9, this.mOuterCircleRectF.centerX(), this.mOuterCircleRectF.centerY());
            canvas.rotate(this.mLoadingRotation, this.mOuterCircleRectF.centerX(), this.mOuterCircleRectF.centerY());
            Drawable drawable2 = this.mLoadingDrawable;
            if (drawable2 != null) {
                RectF rectF2 = this.mOuterCircleRectF;
                drawable2.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                this.mLoadingDrawable.setAlpha((int) (this.mLoadingAlpha * 255.0f));
                this.mLoadingDrawable.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public CharSequence onDump() {
        return toString();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.mIsLoadingStyle) {
            accessibilityNodeInfo.setText(isChecked() ? this.mSwitchOnStr : this.mSwitchOffStr);
        } else {
            accessibilityNodeInfo.setCheckable(false);
            accessibilityNodeInfo.setText(isChecked() ? this.mSwitchOnStr : this.mSwitchOffStr);
        }
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public final void onMaterialStateChange(int i, boolean z) {
        if (i == 4) {
            COUIMaterialStateManager.INSTANCE.getMATERIAL_SPOTLIGHT_ENABLE$coui_support_effect_release();
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int switchMinWidth = getSwitchMinWidth();
        int i3 = this.mPadding * 2;
        setMeasuredDimension(switchMinWidth + i3, i3 + this.mBarHeight);
        if (this.mIsMeasured) {
            return;
        }
        this.mIsMeasured = true;
        if (isRtlMode$1()) {
            this.mCircleTranslation = isChecked() ? 0 : this.mDefaultTranslation;
        } else {
            this.mCircleTranslation = isChecked() ? this.mDefaultTranslation : 0;
        }
        isChecked();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mSwitchRect.set(0.0f, 0.0f, i, i2);
        if (RoundCornerUtil.getSmoothStyleType() == 1) {
            invalidateOutline();
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            if (this.mIsLoading) {
                COUILog.d("COUISwitch", "onTouchEvent: loading, return false");
                return false;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (!isClickable() && !isFocusable() && !this.mIsDelegateCall) {
                COUILog.d("COUISwitch", "onTouchEvent: not clickable/focusable, return super");
                return super.onTouchEvent(motionEvent);
            }
            if (this.mIsAttachAnimRunning) {
                return super.onTouchEvent(motionEvent);
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.mPressAnimator.animateToProgress(10000.0f, true);
                if (this.mIsAttachAnimRunning) {
                    COUILog.d("COUISwitch", "handleActionDown: attachAnim running, return false");
                    return false;
                }
                if (x < 0.0f || x > getWidth() || y < 0.0f || y > getHeight() || !isEnabled()) {
                    COUILog.d("COUISwitch", "handleActionDown: out of bounds or !canClick, return false");
                    return false;
                }
                this.mInitialTouchX = x;
                this.mInitialTouchY = y;
                if (!canDrag()) {
                    isChecked();
                    this.mIsActionDownCanDrag = false;
                    return true;
                }
                this.mIsActionDownCanDrag = true;
                this.mIsDraggingStarted = false;
                isChecked();
                if (this.mSpringDragHelper == null) {
                    initSpringDragHelper();
                }
                COUISpringDragHelper cOUISpringDragHelper = this.mSpringDragHelper;
                float f = this.mCircleTranslation;
                cOUISpringDragHelper.mStartX = f;
                cOUISpringDragHelper.mStartY = 0.0f;
                cOUISpringDragHelper.mCurX = f;
                cOUISpringDragHelper.mCurY = 0.0f;
                if (handleSpringDrag(motionEvent)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else {
                if (actionMasked == 1) {
                    this.mShouldPlaySound = true;
                    this.mEnableHapticFeedback = true;
                    this.mPressAnimator.animateToProgress(0.0f, true);
                    if (this.mSpringDragHelper == null || !canDrag() || !this.mIsActionDownCanDrag) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                        this.mIsDraggingStarted = false;
                        this.mIsActionDownCanDrag = false;
                        if (this.mIsLoadingStyle && isEnabled()) {
                            startLoading();
                            return false;
                        }
                        setChecked(!isChecked(), true);
                        return true;
                    }
                    if (!this.mIsDraggingStarted) {
                        float f2 = x - this.mInitialTouchX;
                        float f3 = y - this.mInitialTouchY;
                        if (((float) Math.sqrt((f3 * f3) + (f2 * f2))) <= this.mTouchSlop) {
                            getParent().requestDisallowInterceptTouchEvent(false);
                            this.mIsDraggingStarted = false;
                            this.mIsActionDownCanDrag = false;
                            if (this.mIsLoadingStyle && isEnabled()) {
                                startLoading();
                                return false;
                            }
                            setChecked(!isChecked(), true);
                            return true;
                        }
                    }
                    this.mIsAttachAnimRunning = true;
                    this.mPendingStateChange = true;
                    handleSpringDrag(motionEvent);
                    getParent().requestDisallowInterceptTouchEvent(false);
                    this.mIsDraggingStarted = false;
                    this.mIsActionDownCanDrag = false;
                    return true;
                }
                if (actionMasked != 2) {
                    return actionMasked != 3 ? super.onTouchEvent(motionEvent) : handleActionCancel(motionEvent);
                }
                if (this.mSpringDragHelper != null) {
                    float f4 = x - this.mInitialTouchX;
                    float f5 = y - this.mInitialTouchY;
                    if (((float) Math.sqrt((f5 * f5) + (f4 * f4))) > this.mTouchSlop) {
                        if (canDrag() && this.mIsActionDownCanDrag) {
                            this.mIsDraggingStarted = true;
                            return handleSpringDrag(motionEvent);
                        }
                        COUILog.d("COUISwitch", "handleActionMove: over slop but !canDrag, return false");
                        return false;
                    }
                }
            }
        } else if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            return handleActionCancel(motionEvent);
        }
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View view, int i) {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        AnimatorSet animatorSet3;
        AnimatorSet animatorSet4;
        super.onVisibilityChanged(view, i);
        boolean z = this.mIsThemedEnabled;
        if (i == 0) {
            if (z && (animatorSet4 = this.mThemedLoadingAnimator) != null && animatorSet4.isPaused()) {
                this.mThemedLoadingAnimator.resume();
                return;
            } else {
                if (this.mIsThemedEnabled || (animatorSet3 = this.mStartLoadingAnimator) == null || !animatorSet3.isPaused()) {
                    return;
                }
                this.mStartLoadingAnimator.resume();
                return;
            }
        }
        if (z && (animatorSet2 = this.mThemedLoadingAnimator) != null && animatorSet2.isRunning()) {
            this.mThemedLoadingAnimator.pause();
        } else {
            if (this.mIsThemedEnabled || (animatorSet = this.mStartLoadingAnimator) == null || !animatorSet.isRunning()) {
                return;
            }
            this.mStartLoadingAnimator.pause();
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            cOUIStateEffectDrawable.setViewBackground(new ColorDrawable(0));
        } else {
            cOUIStateEffectDrawable.setViewBackground(drawable);
        }
    }

    public final void setBarCheckedColor(int i) {
        this.mBarCheckedColor = i;
        if (isChecked()) {
            this.mBarTrackCurrentColor = this.mBarCheckedColor;
        }
        setBarStateListDrawable();
        invalidate();
    }

    public final void setBarCheckedDisabledColor(int i) {
        this.mBarCheckedDisabledColor = i;
        setBarStateListDrawable();
        invalidate();
    }

    public final void setBarStateListDrawable() {
        Drawable drawable = getContext().getDrawable(R.drawable.switch_custom_track_on);
        Drawable drawable2 = getContext().getDrawable(R.drawable.switch_custom_track_off);
        Drawable drawable3 = getContext().getDrawable(R.drawable.switch_custom_track_on_disable);
        Drawable drawable4 = getContext().getDrawable(R.drawable.switch_custom_track_off_disable);
        StateListDrawable stateListDrawable = new StateListDrawable();
        COUIMaterialStateManager cOUIMaterialStateManager = COUIMaterialStateManager.INSTANCE;
        cOUIMaterialStateManager.getClass();
        boolean z = COUIMaterialStateManager.materialVersionCheck() && !cOUIMaterialStateManager.isLowAnimationLevel();
        if (this.mBarCheckedColor != 0) {
            GradientDrawable gradientDrawable = (GradientDrawable) drawable.mutate();
            gradientDrawable.setColor(this.mBarCheckedColor);
            if (z) {
                gradientDrawable.setCornerRadius(0.0f);
            }
            stateListDrawable.addState(new int[]{android.R.attr.state_checked, android.R.attr.state_enabled}, gradientDrawable);
        } else {
            stateListDrawable.addState(new int[]{android.R.attr.state_checked, android.R.attr.state_enabled}, drawable);
        }
        if (this.mBarUnCheckedColor != 0) {
            GradientDrawable gradientDrawable2 = (GradientDrawable) drawable2.mutate();
            gradientDrawable2.setColor(this.mBarUnCheckedColor);
            if (z) {
                gradientDrawable2.setCornerRadius(0.0f);
            }
            stateListDrawable.addState(new int[]{-16842912, android.R.attr.state_enabled}, gradientDrawable2);
        } else {
            stateListDrawable.addState(new int[]{-16842912, android.R.attr.state_enabled}, drawable2);
        }
        if (this.mBarCheckedDisabledColor != 0) {
            GradientDrawable gradientDrawable3 = (GradientDrawable) drawable3.mutate();
            gradientDrawable3.setColor(this.mBarCheckedDisabledColor);
            if (z) {
                gradientDrawable3.setCornerRadius(0.0f);
            }
            stateListDrawable.addState(new int[]{-16842910, android.R.attr.state_checked}, gradientDrawable3);
        } else {
            stateListDrawable.addState(new int[]{-16842910, android.R.attr.state_checked}, drawable3);
        }
        if (this.mBarUncheckedDisabledColor != 0) {
            GradientDrawable gradientDrawable4 = (GradientDrawable) drawable4.mutate();
            gradientDrawable4.setColor(this.mBarUncheckedDisabledColor);
            if (z) {
                gradientDrawable4.setCornerRadius(0.0f);
            }
            stateListDrawable.addState(new int[]{-16842910, -16842912}, gradientDrawable4);
        } else {
            stateListDrawable.addState(new int[]{-16842910, -16842912}, drawable4);
        }
        setTrackDrawable(stateListDrawable);
        setTrackTintMode(PorterDuff.Mode.SRC);
    }

    public final void setBarUnCheckedColor(int i) {
        this.mBarUnCheckedColor = i;
        if (!isChecked()) {
            this.mBarTrackCurrentColor = this.mBarUnCheckedColor;
        }
        setBarStateListDrawable();
        invalidate();
    }

    public final void setBarUncheckedDisabledColor(int i) {
        this.mBarUncheckedDisabledColor = i;
        setBarStateListDrawable();
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setChecked(boolean r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.couiswitch.COUISwitch.setChecked(boolean, boolean):void");
    }

    public void setCheckedDrawable(Drawable drawable) {
        this.mCheckedDrawable = drawable;
    }

    public void setCircleScale(float f) {
        this.mCircleScale = f;
        invalidate();
    }

    public void setCircleScaleX(float f) {
        this.mCircleScaleX = f;
        invalidate();
    }

    public void setCircleTranslation(int i) {
        this.mCircleTranslation = i;
        invalidate();
    }

    public void setDelegateCall(boolean z) {
        this.mIsDelegateCall = z;
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (this.mOuterCirclePaint == null) {
            this.mOuterCirclePaint = new Paint(1);
        }
        if (!z) {
            this.mOuterCirclePaint.clearShadowLayer();
        } else {
            this.mOuterCirclePaint.setShadowLayer(8.0f, 0.0f, 4.0f, Color.argb(25, 0, 0, 0));
        }
    }

    @Override // android.view.View
    public void setHovered(boolean z) {
        super.setHovered(z);
        if (isEnabled()) {
            this.mHoverAnimator.animateToProgress(z ? 10000.0f : 0.0f, true);
        }
    }

    public void setInnerCircleAlpha(float f) {
        invalidate();
    }

    public void setInnerCircleColor(int i) {
    }

    public void setLoadingAlpha(float f) {
        this.mLoadingAlpha = f;
        invalidate();
    }

    public void setLoadingDrawable(Drawable drawable) {
        this.mLoadingDrawable = drawable;
    }

    public void setLoadingRotation(float f) {
        this.mLoadingRotation = f;
        invalidate();
    }

    public void setLoadingScale(float f) {
        this.mLoadingScale = f;
        invalidate();
    }

    public void setLoadingStyle(boolean z) {
        this.mIsLoadingStyle = z;
    }

    public void setOnLoadingStateChangedListener(OnLoadingStateChangedListener onLoadingStateChangedListener) {
        this.mOnLoadingStateChangedListener = onLoadingStateChangedListener;
    }

    public void setOuterCircleColor(int i) {
        this.mOuterCircleColor = i;
    }

    public void setOuterCircleStrokeWidth(int i) {
        this.mOuterCircleStrokeWidth = i;
    }

    public final void setOuterCircleUncheckedColor(int i) {
        this.mOuterCircleUnCheckedColor = i;
        invalidate();
    }

    public void setShouldPlaySound(boolean z) {
        this.mShouldPlaySound = z;
    }

    public void setTactileFeedbackEnabled(boolean z) {
        this.mEnableHapticFeedback = z;
    }

    public void setThemedLoadingCheckedBackground(Drawable drawable) {
        this.mThemedLoadingCheckedBackground = drawable;
    }

    public void setThemedLoadingUncheckedBackground(Drawable drawable) {
        this.mThemedLoadingUncheckedBackground = drawable;
    }

    public void setUncheckedDrawable(Drawable drawable) {
        this.mUncheckedDrawable = drawable;
    }

    public void setUseMaterialEffect(int i) {
        invalidate();
    }

    public final void startLoading() {
        if (this.mIsLoading) {
            return;
        }
        AccessibilityManager accessibilityManager = this.mManager;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            announceForAccessibility(this.mSwitchLoadingStr);
        }
        this.mIsLoading = true;
        if (this.mIsThemedEnabled) {
            this.mThemedLoadingAnimator.start();
        } else {
            this.mStartLoadingAnimator.start();
        }
        OnLoadingStateChangedListener onLoadingStateChangedListener = this.mOnLoadingStateChangedListener;
        if (onLoadingStateChangedListener != null) {
            onLoadingStateChangedListener.onStartLoading();
        }
        invalidate();
    }

    public final void stopLoading$1() {
        AccessibilityManager accessibilityManager;
        if (this.mIsLoadingStyle && (accessibilityManager = this.mManager) != null && accessibilityManager.isEnabled()) {
            announceForAccessibility(isChecked() ? this.mSwitchOffStr : this.mSwitchOnStr);
        }
        AnimatorSet animatorSet = this.mStartLoadingAnimator;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.mStartLoadingAnimator.cancel();
        }
        AnimatorSet animatorSet2 = this.mThemedLoadingAnimator;
        if (animatorSet2 != null && animatorSet2.isRunning()) {
            this.mThemedLoadingAnimator.cancel();
        }
        if (this.mIsLoading) {
            if (!this.mIsThemedEnabled) {
                this.mStopLoadingAnimator.start();
            }
            setCircleScale(1.0f);
            this.mIsLoading = false;
            toggle();
            OnLoadingStateChangedListener onLoadingStateChangedListener = this.mOnLoadingStateChangedListener;
            if (onLoadingStateChangedListener != null) {
                onLoadingStateChangedListener.onStopLoading();
            }
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        setChecked(z, true);
    }

    public COUISwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiSwitchStyle);
    }

    public COUISwitch(Context context) {
        this(context, null);
    }
}
