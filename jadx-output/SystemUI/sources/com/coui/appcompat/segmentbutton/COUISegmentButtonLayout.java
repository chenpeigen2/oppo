package com.coui.appcompat.segmentbutton;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.COUIEffectVersionUtil;
import com.coui.appcompat.COUIMaterialBlurEffect;
import com.coui.appcompat.COUIMaterialEffect;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.COUIMaterialStrokeEffect;
import com.coui.appcompat.OnMaterialStateChangeListener;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.animation.touchanimation.COUIViewTouchAnimator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.shadowedge.COUIShadowEdgeDrawable;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.state.COUIStrokeDrawable;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.appcompat.viewpager.COUIScrollEventAdapter;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSelectAppActivity$initViewpager$2;
import com.oplus.view.OplusViewBackgroundRenderEffect;
import com.oplus.view.material.OplusMaterialCornerParams;
import com.support.segmentbutton.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUISegmentButtonLayout extends LinearLayout implements OnMaterialStateChangeListener {
    public static final boolean COUI_DEBUG;
    public final int mBackgroundColor;
    public final Path mBackgroundPath;
    public COUIShadowEdgeDrawable mBackgroundShadowEdgeDrawable;
    public boolean mBlurEffectEnabled;
    public final ArrayList mButtons;
    public boolean mCausticShadowEffectEnabled;
    public int mCausticShadowLevel;
    public final ArrayList mChildWidths;
    public final Paint mContainerPaint;
    public final OplusMaterialCornerParams mCornerParams;
    public int mCustomButtonPaddingHorizontal;
    public float mCustomHeightPx;
    public int mCustomPaddingType;
    public float mCustomTextSizePx;
    public boolean mDragAnimationEnabled;
    public boolean mDrawMaterialEffect;
    public boolean mEnableRubberEffect;
    public boolean mEnableTextScale;
    public float mIndicatorCenterLastX;
    public float mIndicatorCenterX;
    public float mIndicatorCenterY;
    public final int mIndicatorColor;
    public final SmoothRoundCornerHelper mIndicatorCornerHelper;
    public float mIndicatorHeight;
    public final Paint mIndicatorPaint;
    public final RectF mIndicatorRectF;
    public float mIndicatorScale;
    public COUIPressFeedbackHelper mIndicatorScaleHelper;
    public final int mIndicatorShadowOffset;
    public float mIndicatorWidth;
    public final int mInitialPaddingBottom;
    public final int mInitialPaddingLeft;
    public final int mInitialPaddingRight;
    public final int mInitialPaddingTop;
    public boolean mInnerShadowStrokeEnabled;
    public boolean mIsDragging;
    public final boolean mIsNeedVibration;
    public final boolean mIsNightMode;
    public boolean mIsResponsiveWidthEnabled;
    public boolean mIsSizeChanged;
    public int mLastMaterialUpdateHeight;
    public int mLastMaterialUpdateWidth;
    public int mLastSelectedPosition;
    public float mLastShadowEdgeHeight;
    public float mLastShadowEdgeRadius;
    public float mLastShadowEdgeWidth;
    public int mLastSpotLightHeight;
    public int mLastSpotLightWidth;
    public int mLastTouchPosition;
    public float mLastX;
    public boolean mMaterialEffectEnabled;
    public int mMaterialRubberMaxDistance;
    public final int mMinHeightPx;
    public OnSelectedSegmentChangeListener mOnSelectedSegmentChangeListener;
    public int mOuterShadowLevel;
    public int mOverDistance;
    public final float mOverStiffness;
    public final ArrayList mPressScaleHelper;
    public final ResponsiveUIModel mResponsiveUIModel;
    public final int mSegmentExtraWidth;
    public final int mSegmentExtraWidthSmall;
    public final int mSegmentMinWidth;
    public final int mSegmentPaddingHorizontal;
    public final int mSegmentPaddingRegular;
    public final int mSegmentPaddingSmall;
    public String[] mSegmentStrings;
    public int mSelectedPosition;
    public int mSelectedTextColor;
    public final int mShadowColor;
    public final RectF mShadowEdgeClipRect;
    public final COUIShadowEdgeDrawable mShadowEdgeDrawable;
    public final SmoothRoundCornerHelper mShadowEdgeHelper;
    public final int[] mShadowGradientColors;
    public final int mShadowGradientEndColor;
    public final Paint mShadowGradientPaint;
    public final float[] mShadowGradientStops;
    public final RectF mShadowRectF;
    public final SmoothRoundCornerHelper mSmoothRoundCornerHelper;
    public final COUISpotLightEffectDrawable mSpotLightDrawable;
    public boolean mSpotLightEnabled;
    public boolean mSpotlightEffectEnabled;
    public COUISpringAnimation mSpringAnimationHeight;
    public COUISpringAnimation mSpringAnimationPos;
    public COUISpringAnimation mSpringAnimationRubber;
    public COUISpringAnimation mSpringAnimationWidth;
    public boolean mStrokeEffectEnabled;
    public final int mStyleAttr;
    public final int mSwitchDistance;
    public final ArrayList mTextColorChangeHelper;
    public TextPaint mTextPaint;
    public final TextView mTextView;
    public final Rect mTmpRect;
    public final RectF mTmpRectF;
    public final COUIViewTouchAnimator mTouchAnimator;
    public int mTouchPosition;
    public final int mTouchSlop;
    public int mUnselectedTextColor;
    public boolean mViewBlurEffectEnabled;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.segmentbutton.COUISegmentButtonLayout$2, reason: invalid class name */
    public final class AnonymousClass2 implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Integer.compare(((IndexLengthPair) obj).mLength, ((IndexLengthPair) obj2).mLength);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.segmentbutton.COUISegmentButtonLayout$3, reason: invalid class name */
    public final class AnonymousClass3 implements COUIDynamicAnimation.OnAnimationEndListener {
        public /* synthetic */ COUISegmentButtonLayout this$0;

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            this.this$0.mEnableRubberEffect = true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.segmentbutton.COUISegmentButtonLayout$4, reason: invalid class name */
    public final class AnonymousClass4 implements COUIPressFeedbackHelper.COUIPressFeedbackHelperCallback {
        public /* synthetic */ COUISegmentButtonLayout this$0;

        @Override // com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper.COUIPressFeedbackHelperCallback
        public int getTargetHeight() {
            return (int) this.this$0.mIndicatorHeight;
        }

        @Override // com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper.COUIPressFeedbackHelperCallback
        public int getTargetWidth() {
            return (int) this.this$0.mIndicatorWidth;
        }

        @Override // com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper.COUIPressFeedbackHelperCallback
        public final void onScaleUpdate(float f) {
            COUISegmentButtonLayout cOUISegmentButtonLayout = this.this$0;
            cOUISegmentButtonLayout.mIndicatorScale = f;
            cOUISegmentButtonLayout.updateIndicatorRect();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IndexLengthPair {
        public int mIndex;
        public int mLength;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnSegmentSelectedListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnSelectedSegmentChangeListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SegmentButtonDrawDelegate {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SegmentButtonTextColorChangeHelper {
        public ArgbEvaluator mColorEvaluator;
        public float mCurrentFraction;
        public TextView mSegment;
        public ValueAnimator mTextColorSelectAnimator;
        public ValueAnimator mTextColorUnSelectAnimator;
        public /* synthetic */ COUISegmentButtonLayout this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.segmentbutton.COUISegmentButtonLayout$SegmentButtonTextColorChangeHelper$1, reason: invalid class name */
        public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ SegmentButtonTextColorChangeHelper this$1;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (this.$r8$classId) {
                    case 0:
                        this.this$1.mCurrentFraction = valueAnimator.getAnimatedFraction();
                        SegmentButtonTextColorChangeHelper segmentButtonTextColorChangeHelper = this.this$1;
                        this.this$1.mSegment.setTextColor(((Integer) segmentButtonTextColorChangeHelper.mColorEvaluator.evaluate(segmentButtonTextColorChangeHelper.mCurrentFraction, Integer.valueOf(segmentButtonTextColorChangeHelper.this$0.mUnselectedTextColor), Integer.valueOf(this.this$1.this$0.mSelectedTextColor))).intValue());
                        break;
                    default:
                        this.this$1.mCurrentFraction = 1.0f - valueAnimator.getAnimatedFraction();
                        SegmentButtonTextColorChangeHelper segmentButtonTextColorChangeHelper2 = this.this$1;
                        this.this$1.mSegment.setTextColor(((Integer) segmentButtonTextColorChangeHelper2.mColorEvaluator.evaluate(segmentButtonTextColorChangeHelper2.mCurrentFraction, Integer.valueOf(segmentButtonTextColorChangeHelper2.this$0.mUnselectedTextColor), Integer.valueOf(this.this$1.this$0.mSelectedTextColor))).intValue());
                        break;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SmoothRoundCornerHelper {
        public final Path mPath;
        public final OplusPathAdapter mPathAdapter;
        public final int mSmoothType;

        public SmoothRoundCornerHelper(Path path) {
            this.mPathAdapter = null;
            this.mPath = path;
            int smoothStyleType = RoundCornerUtil.getSmoothStyleType();
            this.mSmoothType = smoothStyleType;
            if (smoothStyleType == 1) {
                this.mPathAdapter = new OplusPathAdapter(path, smoothStyleType);
            }
        }

        public Path getPath() {
            return this.mPath;
        }

        public OplusPathAdapter getPathAdapter() {
            return this.mPathAdapter;
        }

        public int getSmoothType() {
            return this.mSmoothType;
        }
    }

    /* renamed from: $r8$lambda$mBimvBj-3kSB-oqE_TFFrl7Pt4M, reason: not valid java name */
    public static void m8931$r8$lambda$mBimvBj3kSBoqE_TFFrl7Pt4M(COUISegmentButtonLayout cOUISegmentButtonLayout, float f) {
        cOUISegmentButtonLayout.mIndicatorCenterX = f;
        cOUISegmentButtonLayout.updateIndicatorRect();
        if (cOUISegmentButtonLayout.mOnSelectedSegmentChangeListener != null) {
            cOUISegmentButtonLayout.getPositionChangeProgress();
            OnSelectedSegmentChangeListener onSelectedSegmentChangeListener = cOUISegmentButtonLayout.mOnSelectedSegmentChangeListener;
            int i = cOUISegmentButtonLayout.mSelectedPosition;
            COUIViewPager2 cOUIViewPager2 = ((FpQLSelectAppActivity$initViewpager$2) onSelectedSegmentChangeListener).$viewPager;
            if (cOUIViewPager2 != null) {
                COUIScrollEventAdapter cOUIScrollEventAdapter = cOUIViewPager2.mFakeDragger.mCOUIScrollEventAdapter;
                cOUIViewPager2.setCurrentItemInternal(i);
            }
        }
    }

    static {
        COUI_DEBUG = COUILog.LOG_DEBUG || Log.isLoggable("COUISegmentButtonLayout", 3);
    }

    public COUISegmentButtonLayout(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        Paint paint = new Paint(1);
        this.mContainerPaint = paint;
        Paint paint2 = new Paint(1);
        this.mIndicatorPaint = paint2;
        this.mShadowGradientPaint = new Paint(1);
        int[] iArr = new int[2];
        this.mShadowGradientColors = iArr;
        this.mShadowGradientStops = new float[]{0.0f, 1.0f};
        this.mTmpRect = new Rect();
        this.mTmpRectF = new RectF();
        this.mIndicatorRectF = new RectF();
        this.mShadowRectF = new RectF();
        Path path = new Path();
        this.mBackgroundPath = path;
        Path path2 = new Path();
        this.mResponsiveUIModel = new ResponsiveUIModel(getContext(), 0, 0);
        this.mPressScaleHelper = new ArrayList();
        this.mTextColorChangeHelper = new ArrayList();
        this.mButtons = new ArrayList();
        this.mChildWidths = new ArrayList();
        TextView textView = new TextView(getContext());
        this.mTextView = textView;
        this.mShadowEdgeClipRect = new RectF();
        this.mCustomButtonPaddingHorizontal = -1;
        this.mTextPaint = null;
        this.mCustomHeightPx = 0.0f;
        this.mCustomPaddingType = -1;
        this.mInitialPaddingLeft = 0;
        this.mInitialPaddingTop = 0;
        this.mInitialPaddingRight = 0;
        this.mInitialPaddingBottom = 0;
        this.mOnSelectedSegmentChangeListener = null;
        this.mSmoothRoundCornerHelper = null;
        this.mIndicatorCornerHelper = null;
        this.mShadowEdgeHelper = null;
        this.mIndicatorScale = 1.0f;
        this.mIsDragging = false;
        this.mEnableRubberEffect = false;
        this.mIsNeedVibration = true;
        this.mIsSizeChanged = false;
        this.mIsResponsiveWidthEnabled = true;
        this.mDrawMaterialEffect = false;
        this.mTouchPosition = -1;
        this.mLastTouchPosition = -1;
        this.mSelectedPosition = 0;
        this.mLastSelectedPosition = -1;
        this.mStyleAttr = 0;
        this.mTouchSlop = 0;
        this.mTouchAnimator = null;
        this.mDragAnimationEnabled = true;
        this.mMaterialEffectEnabled = false;
        this.mOuterShadowLevel = -1;
        this.mCausticShadowLevel = -1;
        this.mSpotLightDrawable = null;
        this.mSpotLightEnabled = false;
        this.mInnerShadowStrokeEnabled = false;
        this.mViewBlurEffectEnabled = false;
        this.mStrokeEffectEnabled = false;
        this.mBlurEffectEnabled = false;
        this.mSpotlightEffectEnabled = false;
        this.mCausticShadowEffectEnabled = false;
        this.mShadowEdgeDrawable = null;
        this.mBackgroundShadowEdgeDrawable = null;
        this.mLastSpotLightWidth = -1;
        this.mLastSpotLightHeight = -1;
        this.mLastMaterialUpdateWidth = -1;
        this.mLastMaterialUpdateHeight = -1;
        this.mLastShadowEdgeRadius = -1.0f;
        this.mLastShadowEdgeWidth = -1.0f;
        this.mLastShadowEdgeHeight = -1.0f;
        setForceDarkAllowed(false);
        if (attributeSet != null) {
            this.mStyleAttr = attributeSet.getStyleAttribute();
        }
        if (this.mStyleAttr == 0) {
            this.mStyleAttr = i;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISegmentButtonLayout, i, i2);
        this.mUnselectedTextColor = typedArrayObtainStyledAttributes.getColor(0, COUIContextUtil.getAttrColor(context, R.attr.couiColorLabelPrimary));
        this.mSelectedTextColor = typedArrayObtainStyledAttributes.getColor(4, COUIContextUtil.getAttrColor(context, R.attr.couiColorLabelPrimary));
        this.mCustomTextSizePx = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        this.mEnableTextScale = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.mIsResponsiveWidthEnabled = typedArrayObtainStyledAttributes.getBoolean(1, true);
        typedArrayObtainStyledAttributes.recycle();
        this.mIndicatorColor = context.getColor(R.color.coui_color_segment_button_indicator);
        this.mBackgroundColor = COUIContextUtil.getAttrColor(R.attr.couiColorSegmentButtonBackground, context.getColor(R.color.coui_color_segment_button_background), context);
        this.mShadowColor = context.getColor(R.color.coui_segment_button_shadow_color);
        this.mShadowGradientEndColor = context.getColor(R.color.coui_segment_button_shadow_end_color);
        this.mIsNightMode = COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context);
        this.mSegmentMinWidth = getResources().getDimensionPixelOffset(R.dimen.coui_segment_min_width);
        this.mOverStiffness = 0.12f;
        this.mOverDistance = getResources().getDimensionPixelOffset(R.dimen.coui_segment_over_distance);
        this.mSwitchDistance = getResources().getDimensionPixelOffset(R.dimen.coui_segment_switch_distance);
        this.mSegmentPaddingHorizontal = getResources().getDimensionPixelOffset(R.dimen.coui_segment_btn_padding_horizontal);
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.coui_segment_padding);
        this.mSegmentPaddingRegular = dimensionPixelOffset;
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R.dimen.coui_segment_padding_tiny);
        this.mSegmentPaddingSmall = dimensionPixelOffset2;
        this.mSegmentExtraWidth = getResources().getDimensionPixelOffset(R.dimen.coui_segment_regular_extra_width);
        this.mSegmentExtraWidthSmall = getResources().getDimensionPixelOffset(R.dimen.coui_segment_small_extra_width);
        this.mIndicatorShadowOffset = getResources().getDimensionPixelOffset(R.dimen.coui_segment_shadow_offset);
        getResources().getDimensionPixelOffset(R.dimen.coui_segment_shadow_radius);
        this.mMinHeightPx = getResources().getDimensionPixelOffset(R.dimen.coui_segment_min_height);
        COUIMaterialEffect cOUIMaterialEffect = COUIMaterialEffect.INSTANCE;
        if (COUIEffectVersionUtil.isMaterialVersion()) {
            this.mCornerParams = new OplusMaterialCornerParams(0.0f, 1.0f);
        }
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setAntiAlias(true);
        paint2.setStyle(style);
        paint2.setAntiAlias(true);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setGradientType(1);
        iArr[0] = this.mShadowColor;
        iArr[1] = this.mShadowGradientEndColor;
        textView.setTextAppearance(R.style.couiTextButtonM);
        refreshTextPaint();
        setWillNotDraw(false);
        setGravity(16);
        setOrientation(0);
        setBackgroundColor(0);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        this.mInitialPaddingLeft = getPaddingLeft();
        this.mInitialPaddingTop = getPaddingTop();
        this.mInitialPaddingRight = getPaddingRight();
        this.mInitialPaddingBottom = getPaddingBottom();
        this.mMaterialRubberMaxDistance = isSmallPadding() ? dimensionPixelOffset2 : dimensionPixelOffset;
        this.mSmoothRoundCornerHelper = new SmoothRoundCornerHelper(path);
        this.mIndicatorCornerHelper = new SmoothRoundCornerHelper(path2);
        this.mShadowEdgeHelper = new SmoothRoundCornerHelper(new Path());
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        COUIMaterialStateManager.INSTANCE.getClass();
        if (COUIMaterialStateManager.materialVersionCheck()) {
            COUIViewTouchAnimator cOUIViewTouchAnimator = new COUIViewTouchAnimator(getContext(), this);
            this.mTouchAnimator = cOUIViewTouchAnimator;
            cOUIViewTouchAnimator.setDeformationEnable(true).setRubberEnable(true).setPressScaleEnable(true);
        } else {
            COUILog.w("COUISegmentButtonLayout", "mTouchAnimator version < 37");
        }
        if (isMaterialEffectSupported()) {
            COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = new COUISpotLightEffectDrawable();
            this.mSpotLightDrawable = cOUISpotLightEffectDrawable;
            cOUISpotLightEffectDrawable.setCallback(this);
            this.mSpotLightDrawable.setSpotLightType(getContext(), COUISpotLightEffect.SpotLightType.TYPE_CAPSULE_2);
            this.mSpotLightDrawable.setPaintBlendMode(BlendMode.OVERLAY);
        }
        if (isMaterialEffectSupported()) {
            COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = new COUIShadowEdgeDrawable();
            this.mShadowEdgeDrawable = cOUIShadowEdgeDrawable;
            cOUIShadowEdgeDrawable.setCallback(this);
            this.mShadowEdgeDrawable.setCornerType(2);
            this.mShadowEdgeDrawable.setWeight(2.0f);
            this.mShadowEdgeDrawable.setEdgeStyle(IShadowEdgeEffect.EdgeStyle.EDGE_STYLE_0);
            this.mShadowEdgeDrawable.setShadowEnable(false);
            this.mShadowEdgeDrawable.setEdgeEnable(true);
            this.mShadowEdgeDrawable.setLineWidth(10.0f);
            this.mShadowEdgeDrawable.setLineAlpha(1.0f);
            this.mShadowEdgeDrawable.setLineAngle(0.0f);
            this.mShadowEdgeDrawable.setIsDarkMode(this.mIsNightMode);
            COUILog.d("COUISegmentButtonLayout", "Indicator shadow edge drawable initialized");
        }
    }

    public static float calculateDynamicWidthParam(float f, float f2, float f3, float f4, float f5) {
        if (f <= 0.0f || f2 <= 0.0f) {
            return f3;
        }
        return Math.max(0.0f, Math.min(1.0f, f3 - ((f3 - f4) * ((float) Math.pow(Math.abs(f - f2) / Math.max(f, f2), f5)))));
    }

    public static float getDrawableRadius$1(RectF rectF) {
        return (rectF.bottom - rectF.top) / 2.0f;
    }

    private float getEffectiveMaxExtraWidthForShortToLong() {
        return isSmallPadding() ? this.mSegmentExtraWidthSmall : this.mSegmentExtraWidth;
    }

    private float getPositionChangeProgress() {
        int size = this.mButtons.size();
        if (size <= 1) {
            return 0.0f;
        }
        float f = this.mIndicatorCenterX;
        float right = (((TextView) this.mButtons.get(0)).getRight() + ((TextView) this.mButtons.get(0)).getLeft()) / 2.0f;
        int i = 1;
        float f2 = right;
        while (i < size) {
            float right2 = (((TextView) this.mButtons.get(i)).getRight() + ((TextView) this.mButtons.get(i)).getLeft()) / 2.0f;
            float fMin = Math.min(f2, right2);
            float fMax = Math.max(f2, right2);
            if (f >= fMin && f <= fMax) {
                return (i - 1) + Math.max(0.0f, Math.min(1.0f, right2 != f2 ? (f - f2) / (right2 - f2) : 0.0f));
            }
            i++;
            f2 = right2;
        }
        if (Math.abs(f - right) <= Math.abs(f - f2)) {
            return 0.0f;
        }
        return size - 1;
    }

    private int getResponsiveWidth() {
        int screenWidthMetrics = UIUtil.getScreenWidthMetrics(getContext());
        int screenHeightMetrics = UIUtil.getScreenHeightMetrics(getContext());
        this.mResponsiveUIModel.rebuild(screenWidthMetrics, screenHeightMetrics).chooseMargin(MarginType.MARGIN_SMALL);
        if (COUIResponsiveUtils.isLargeScreen(getContext(), screenWidthMetrics, screenHeightMetrics)) {
            return this.mResponsiveUIModel.calculateGridWidth(8);
        }
        boolean zIsMediumScreen = COUIResponsiveUtils.isMediumScreen(getContext(), screenWidthMetrics, screenHeightMetrics);
        ResponsiveUIModel responsiveUIModel = this.mResponsiveUIModel;
        return zIsMediumScreen ? responsiveUIModel.calculateGridWidth(6) : responsiveUIModel.calculateGridWidth(4);
    }

    public static void updatePath(SmoothRoundCornerHelper smoothRoundCornerHelper, RectF rectF) {
        float drawableRadius$1 = getDrawableRadius$1(rectF);
        int smoothType = smoothRoundCornerHelper.getSmoothType();
        if (smoothType == 0) {
            smoothRoundCornerHelper.mPath.reset();
            COUIShapePath.getRoundRectPath(smoothRoundCornerHelper.mPath, rectF, drawableRadius$1, true, true, true, true);
        } else if (smoothType != 1) {
            Path path = smoothRoundCornerHelper.getPath();
            path.reset();
            path.addRoundRect(rectF, drawableRadius$1, drawableRadius$1, Path.Direction.CCW);
        } else {
            OplusPathAdapter pathAdapter = smoothRoundCornerHelper.getPathAdapter();
            smoothRoundCornerHelper.getPath().reset();
            pathAdapter.addSmoothRoundRect(rectF.left, rectF.top, rectF.right, rectF.bottom, drawableRadius$1, drawableRadius$1, Path.Direction.CCW);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof TextView)) {
            COUILog.e("COUISegmentButtonLayout", "Child views must be of type TextView.");
            return;
        }
        final TextView textView = (TextView) view;
        final int size = this.mButtons.size();
        String string = textView.getText().toString();
        textView.setGravity(17);
        textView.setTextAlignment(4);
        int i2 = 0;
        textView.setIncludeFontPadding(false);
        int i3 = 1;
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i4 = this.mCustomButtonPaddingHorizontal;
        if (i4 < 0) {
            i4 = this.mSegmentPaddingHorizontal;
        }
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        textView.setPaddingRelative(i4, 0, i4, 0);
        textView.setClickable(true);
        textView.setFocusable(true);
        textView.setMinWidth(this.mSegmentMinWidth);
        if (size == this.mSelectedPosition) {
            textView.setSelected(true);
        }
        ViewCompat.setAccessibilityDelegate(textView, new AccessibilityDelegateCompat() { // from class: com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setClassName("android.widget.Button");
                accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 1, size, 1, false, textView.isSelected()));
                if (!textView.isSelected()) {
                    accessibilityNodeInfoCompat.setStateDescription(COUISegmentButtonLayout.this.getContext().getResources().getString(R.string.coui_accessibility_unselected));
                } else {
                    accessibilityNodeInfoCompat.setClickable(false);
                    accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view2, int i5, Bundle bundle) {
                if (i5 != AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                    return super.performAccessibilityAction(view2, i5, bundle);
                }
                TextView textView2 = textView;
                COUISegmentButtonLayout cOUISegmentButtonLayout = COUISegmentButtonLayout.this;
                cOUISegmentButtonLayout.selectSegmentAt(cOUISegmentButtonLayout.mButtons.indexOf(textView2));
                return true;
            }
        });
        Drawable background = textView.getBackground();
        COUIStrokeDrawable cOUIStrokeDrawable = new COUIStrokeDrawable(getContext());
        cOUIStrokeDrawable.setStrokeType(1);
        textView.setDefaultFocusHighlightEnabled(false);
        cOUIStrokeDrawable.setCallback(textView);
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = new COUIMaskEffectDrawable(getContext(), 0);
        Drawable[] drawableArr = new Drawable[3];
        if (background == null) {
            background = new ColorDrawable(0);
        }
        drawableArr[0] = background;
        drawableArr[1] = cOUIMaskEffectDrawable;
        drawableArr[2] = cOUIStrokeDrawable;
        textView.setBackground(new COUIStateEffectDrawable(drawableArr));
        this.mPressScaleHelper.add(new COUIPressFeedbackHelper(textView, 0));
        ArrayList arrayList = this.mTextColorChangeHelper;
        SegmentButtonTextColorChangeHelper segmentButtonTextColorChangeHelper = new SegmentButtonTextColorChangeHelper();
        segmentButtonTextColorChangeHelper.this$0 = this;
        segmentButtonTextColorChangeHelper.mColorEvaluator = new ArgbEvaluator();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        segmentButtonTextColorChangeHelper.mTextColorSelectAnimator = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        segmentButtonTextColorChangeHelper.mTextColorUnSelectAnimator = valueAnimatorOfFloat2;
        segmentButtonTextColorChangeHelper.mCurrentFraction = 0.0f;
        segmentButtonTextColorChangeHelper.mSegment = textView;
        SegmentButtonTextColorChangeHelper.AnonymousClass1 anonymousClass1 = new SegmentButtonTextColorChangeHelper.AnonymousClass1(i2);
        anonymousClass1.this$1 = segmentButtonTextColorChangeHelper;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new COUIMoveEaseInterpolator());
        SegmentButtonTextColorChangeHelper.AnonymousClass1 anonymousClass12 = new SegmentButtonTextColorChangeHelper.AnonymousClass1(i3);
        anonymousClass12.this$1 = segmentButtonTextColorChangeHelper;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(anonymousClass12);
        valueAnimatorOfFloat2.setDuration(300L);
        valueAnimatorOfFloat2.setInterpolator(new COUIMoveEaseInterpolator());
        VarHandle.storeStoreFence();
        arrayList.add(segmentButtonTextColorChangeHelper);
        textView.setText(string);
        if (size >= 0 && size <= this.mButtons.size()) {
            textView.setTextAppearance(R.style.couiTextButtonM);
            if (this.mCustomTextSizePx > 0.0f) {
                textView.getPaint().setTextSize(this.mCustomTextSizePx);
            }
            if (this.mEnableTextScale) {
                COUIChangeTextUtil.adaptFontSize(textView, 4);
            }
            if (size == this.mSelectedPosition) {
                textView.setTextColor(this.mSelectedTextColor);
            } else {
                textView.setTextColor(this.mUnselectedTextColor);
            }
        }
        this.mButtons.add(textView);
        super.addView(textView, -1, new ViewGroup.LayoutParams(-2, -1));
        this.mIsSizeChanged = true;
    }

    public final void applyInnerShadowStrokeParams() {
        if (isMaterialEffectSupported()) {
            if (this.mDrawMaterialEffect) {
                COUIMaterialEffect.setViewStrokeEffect(this, COUIMaterialStrokeEffect.StrokeEffectType.TYPE_NO_EFFECT);
            } else if (this.mInnerShadowStrokeEnabled && this.mStrokeEffectEnabled) {
                COUIMaterialEffect.setViewStrokeEffect(this, COUIMaterialStrokeEffect.StrokeEffectType.TYPE_FRAMEWORK_CAPSULE_6);
            } else {
                COUIMaterialEffect.setViewStrokeEffect(this, COUIMaterialStrokeEffect.StrokeEffectType.TYPE_NO_EFFECT);
            }
        }
    }

    public final void applyMaterialEffect() {
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            COUILog.d("COUISegmentButtonLayout", "[MaterialEffect] Apply skipped: invalid dimensions " + width + SurfaceAnimValueHolder.PROPERTY_X + height);
            return;
        }
        this.mLastMaterialUpdateWidth = width;
        this.mLastMaterialUpdateHeight = height;
        float f = height / 2.0f;
        OplusMaterialCornerParams oplusMaterialCornerParams = this.mCornerParams;
        if (oplusMaterialCornerParams != null) {
            oplusMaterialCornerParams.setRadius(f);
            this.mCornerParams.setWeight(1.0f);
            COUIMaterialEffect.setCornerParams(this, this.mCornerParams);
        }
        applyInnerShadowStrokeParams();
        applyShadow();
        applyViewBlurEffect();
        COUILog.d("COUISegmentButtonLayout", "[MaterialEffect] Applied: size=" + width + SurfaceAnimValueHolder.PROPERTY_X + height + ", blur=" + this.mViewBlurEffectEnabled + ", stroke=" + this.mInnerShadowStrokeEnabled);
    }

    public final void applyShadow() {
        int i;
        if (!this.mCausticShadowEffectEnabled || (i = this.mCausticShadowLevel) == -1) {
            int i2 = this.mOuterShadowLevel;
            if (i2 == -1) {
                ShadowUtils.clearShadow(this);
            } else {
                ShadowUtils.setElevationToView(this, i2, 0, 0);
            }
            COUIMaterialEffect.clearCausticShadow(this);
            return;
        }
        ShadowUtils.setElevationToView(this, i, 0, 0);
        COUIMaterialEffect.setOutlineCausticShadowColor(this, getResources().getColor(R.color.coui_caustic_color_1));
        int i3 = this.mCausticShadowLevel;
        int i4 = i3 == 6 ? R.dimen.coui_caustic_layout_l_level3 : R.dimen.coui_caustic_layout_l_level5;
        int i5 = i3 == 6 ? R.dimen.coui_caustic_layout_t_level3 : R.dimen.coui_caustic_layout_t_level5;
        int i6 = i3 == 6 ? R.dimen.coui_caustic_layout_r_level3 : R.dimen.coui_caustic_layout_r_level5;
        int i7 = i3 == 6 ? R.dimen.coui_caustic_layout_b_level3 : R.dimen.coui_caustic_layout_b_level5;
        int i8 = i3 == 6 ? R.dimen.coui_caustic_layout_sdf_level3 : R.dimen.coui_caustic_layout_sdf_level5;
        COUIMaterialEffect.setOutlineCausticShadowLayout(this, getResources().getDimensionPixelOffset(i4), getResources().getDimensionPixelOffset(i5), getResources().getDimensionPixelOffset(i6), getResources().getDimensionPixelOffset(i7));
        COUIMaterialEffect.setOutlineCausticShadowParams(this, getResources().getDimensionPixelOffset(i8));
    }

    public final void applyViewBlurEffect() {
        if (isMaterialEffectSupported()) {
            if (this.mDrawMaterialEffect) {
                COUIMaterialEffect.setViewBlurEffect(this, COUIMaterialBlurEffect.BlurEffectType.TYPE_NO_EFFECT);
                UIUtil.setViewShadowClippingEnabled(this, false);
            } else if (this.mViewBlurEffectEnabled && this.mBlurEffectEnabled) {
                COUIMaterialEffect.setViewBlurEffect(this, COUIMaterialBlurEffect.BlurEffectType.TYPE_CONTENT_SEGMENT_BUTTON);
                UIUtil.setViewShadowClippingEnabled(this, true);
            } else {
                COUIMaterialEffect.setViewBlurEffect(this, COUIMaterialBlurEffect.BlurEffectType.TYPE_NO_EFFECT);
                UIUtil.setViewShadowClippingEnabled(this, false);
            }
        }
    }

    public final void calculateChildrenWidths(float f) {
        int size = this.mButtons.size();
        if (size == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            int segmentTextWidth = getSegmentTextWidth((TextView) this.mButtons.get(i2));
            IndexLengthPair indexLengthPair = new IndexLengthPair();
            indexLengthPair.mIndex = i2;
            indexLengthPair.mLength = segmentTextWidth;
            arrayList.add(indexLengthPair);
        }
        Collections.sort(arrayList, new AnonymousClass2());
        float f2 = f / size;
        float[] fArr = new float[size];
        int i3 = 0;
        float f3 = f2;
        int i4 = -1;
        while (true) {
            if (i3 >= size) {
                break;
            }
            float f4 = ((IndexLengthPair) arrayList.get(i3)).mLength;
            if (f4 < f3) {
                fArr[((IndexLengthPair) arrayList.get(i3)).mIndex] = f4;
                f -= f4;
                i3++;
            } else if (i4 == i3) {
                while (i3 < size) {
                    fArr[((IndexLengthPair) arrayList.get(i3)).mIndex] = f3;
                    i3++;
                }
                f = 0.0f;
            } else {
                f3 = f / (size - i3);
                i4 = i3;
            }
        }
        if (i4 == -1) {
            this.mChildWidths.clear();
            while (i < size) {
                this.mChildWidths.add(Integer.valueOf(Math.round(f2)));
                i++;
            }
            return;
        }
        if (f > 0.0f) {
            int i5 = 0;
            while (true) {
                int i6 = size - 1;
                if (i5 >= i6) {
                    break;
                }
                int i7 = ((IndexLengthPair) arrayList.get(i5)).mIndex;
                fArr[i7] = (f / i6) + fArr[i7];
                i5++;
            }
        }
        this.mChildWidths.clear();
        while (i < size) {
            this.mChildWidths.add(Integer.valueOf(Math.round(fArr[i])));
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isEnabled()) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if ((keyCode == 23 || keyCode == 66) && keyEvent.getAction() == 1 && (getFocusedChild() instanceof TextView)) {
            int iIndexOf = this.mButtons.indexOf((TextView) getFocusedChild());
            if (iIndexOf != this.mSelectedPosition) {
                selectSegmentAt(iIndexOf);
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x018e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void drawIndicator(Canvas canvas, Boolean bool, Paint paint) {
        if (!bool.booleanValue()) {
            canvas.save();
            SmoothRoundCornerHelper smoothRoundCornerHelper = this.mIndicatorCornerHelper;
            RectF rectF = this.mIndicatorRectF;
            float drawableRadius$1 = getDrawableRadius$1(rectF);
            int smoothType = smoothRoundCornerHelper.getSmoothType();
            if (smoothType == 0 || smoothType == 1) {
                canvas.clipPath(smoothRoundCornerHelper.getPath());
                canvas.drawRect(rectF, paint);
            } else {
                canvas.drawRoundRect(rectF, drawableRadius$1, drawableRadius$1, paint);
            }
            canvas.restore();
            return;
        }
        if (this.mIndicatorRectF.width() <= 0.0f || this.mIndicatorRectF.height() <= 0.0f) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        float drawableRadius$12 = getDrawableRadius$1(this.mIndicatorRectF);
        updatePath(this.mIndicatorCornerHelper, this.mIndicatorRectF);
        canvas.clipOutPath(this.mIndicatorCornerHelper.getPath());
        RectF rectF2 = this.mShadowRectF;
        RectF rectF3 = this.mIndicatorRectF;
        rectF2.left = rectF3.left;
        rectF2.right = rectF3.right;
        rectF2.top = rectF3.top + this.mIndicatorShadowOffset;
        rectF2.bottom = this.mTmpRectF.bottom;
        if (this.mIsNightMode) {
            this.mShadowGradientPaint.setStyle(Paint.Style.FILL);
            this.mShadowGradientPaint.setShader(null);
            this.mShadowGradientPaint.setColor(this.mShadowColor);
        } else {
            RadialGradient radialGradient = new RadialGradient(rectF3.centerX(), this.mIndicatorRectF.centerY(), this.mShadowRectF.width() / 2.0f, this.mShadowGradientColors, this.mShadowGradientStops, Shader.TileMode.CLAMP);
            this.mShadowGradientPaint.setStyle(Paint.Style.FILL);
            this.mShadowGradientPaint.setShader(radialGradient);
        }
        canvas.drawRoundRect(this.mShadowRectF, drawableRadius$12, drawableRadius$12, this.mShadowGradientPaint);
        canvas.restoreToCount(iSave);
    }

    public final void ensureSpringAnimation() {
        if (this.mSpringAnimationPos == null) {
            COUISpringForce cOUISpringForceM = ChildHelper$$ExternalSyntheticOutline0.m(0.1f, 0.4f);
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder(this.mIndicatorCenterX));
            this.mSpringAnimationPos = cOUISpringAnimation;
            cOUISpringAnimation.setSpring(cOUISpringForceM);
            this.mSpringAnimationPos.setStartVelocity(0.0f);
            COUISpringAnimation cOUISpringAnimation2 = this.mSpringAnimationPos;
            COUISegmentButtonLayout$$ExternalSyntheticLambda0 cOUISegmentButtonLayout$$ExternalSyntheticLambda0 = new COUISegmentButtonLayout$$ExternalSyntheticLambda0(0);
            cOUISegmentButtonLayout$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation2.addUpdateListener(cOUISegmentButtonLayout$$ExternalSyntheticLambda0);
            COUISpringAnimation cOUISpringAnimation3 = this.mSpringAnimationPos;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.this$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation3.addEndListener(anonymousClass3);
        }
        if (this.mSpringAnimationWidth == null) {
            COUISpringForce cOUISpringForceM2 = ChildHelper$$ExternalSyntheticOutline0.m(0.5f, 0.6f);
            COUISpringAnimation cOUISpringAnimation4 = new COUISpringAnimation(new FloatValueHolder(this.mIndicatorWidth));
            this.mSpringAnimationWidth = cOUISpringAnimation4;
            cOUISpringAnimation4.setSpring(cOUISpringForceM2);
            COUISpringAnimation cOUISpringAnimation5 = this.mSpringAnimationWidth;
            COUISegmentButtonLayout$$ExternalSyntheticLambda0 cOUISegmentButtonLayout$$ExternalSyntheticLambda02 = new COUISegmentButtonLayout$$ExternalSyntheticLambda0(1);
            cOUISegmentButtonLayout$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation5.addUpdateListener(cOUISegmentButtonLayout$$ExternalSyntheticLambda02);
        }
        if (this.mSpringAnimationHeight == null) {
            COUISpringForce cOUISpringForceM3 = ChildHelper$$ExternalSyntheticOutline0.m(0.5f, 0.6f);
            COUISpringAnimation cOUISpringAnimation6 = new COUISpringAnimation(new FloatValueHolder(this.mIndicatorHeight));
            this.mSpringAnimationHeight = cOUISpringAnimation6;
            cOUISpringAnimation6.setStartVelocity(-500.0f);
            this.mSpringAnimationHeight.setSpring(cOUISpringForceM3);
            COUISpringAnimation cOUISpringAnimation7 = this.mSpringAnimationHeight;
            COUISegmentButtonLayout$$ExternalSyntheticLambda0 cOUISegmentButtonLayout$$ExternalSyntheticLambda03 = new COUISegmentButtonLayout$$ExternalSyntheticLambda0(2);
            cOUISegmentButtonLayout$$ExternalSyntheticLambda03.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation7.addUpdateListener(cOUISegmentButtonLayout$$ExternalSyntheticLambda03);
        }
        if (this.mSpringAnimationRubber == null) {
            COUISpringForce cOUISpringForceM4 = ChildHelper$$ExternalSyntheticOutline0.m(0.0f, 0.6f);
            COUISpringAnimation cOUISpringAnimation8 = new COUISpringAnimation(new FloatValueHolder(this.mIndicatorCenterX));
            this.mSpringAnimationRubber = cOUISpringAnimation8;
            cOUISpringAnimation8.setSpring(cOUISpringForceM4);
            COUISpringAnimation cOUISpringAnimation9 = this.mSpringAnimationRubber;
            COUISegmentButtonLayout$$ExternalSyntheticLambda0 cOUISegmentButtonLayout$$ExternalSyntheticLambda04 = new COUISegmentButtonLayout$$ExternalSyntheticLambda0(3);
            cOUISegmentButtonLayout$$ExternalSyntheticLambda04.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation9.addUpdateListener(cOUISegmentButtonLayout$$ExternalSyntheticLambda04);
        }
        if (this.mIndicatorScaleHelper == null) {
            COUIPressFeedbackHelper cOUIPressFeedbackHelper = new COUIPressFeedbackHelper(getContext());
            this.mIndicatorScaleHelper = cOUIPressFeedbackHelper;
            AnonymousClass4 anonymousClass4 = new AnonymousClass4();
            anonymousClass4.this$0 = this;
            VarHandle.storeStoreFence();
            cOUIPressFeedbackHelper.setCallback(anonymousClass4);
        }
    }

    public final void executeScaleAnimatorAt(int i, boolean z) {
        if (i < 0 || i >= this.mPressScaleHelper.size()) {
            return;
        }
        ((COUIPressFeedbackHelper) this.mPressScaleHelper.get(i)).executeFeedbackAnimator(z);
    }

    public final void executeTextColorChangeAnimatorAt(int i, boolean z) {
        if (i < 0 || i >= this.mTextColorChangeHelper.size()) {
            return;
        }
        SegmentButtonTextColorChangeHelper segmentButtonTextColorChangeHelper = (SegmentButtonTextColorChangeHelper) this.mTextColorChangeHelper.get(i);
        if (z) {
            segmentButtonTextColorChangeHelper.mTextColorUnSelectAnimator.cancel();
            segmentButtonTextColorChangeHelper.mTextColorSelectAnimator.setCurrentFraction(segmentButtonTextColorChangeHelper.mCurrentFraction);
            segmentButtonTextColorChangeHelper.mTextColorSelectAnimator.start();
        } else {
            segmentButtonTextColorChangeHelper.mTextColorSelectAnimator.cancel();
            segmentButtonTextColorChangeHelper.mTextColorUnSelectAnimator.setCurrentFraction(1.0f - segmentButtonTextColorChangeHelper.mCurrentFraction);
            segmentButtonTextColorChangeHelper.mTextColorUnSelectAnimator.start();
        }
    }

    public int getSegmentCount() {
        return this.mButtons.size();
    }

    public final int getSegmentTextWidth(TextView textView) {
        TextPaint paint = this.mTextPaint;
        if (paint == null) {
            paint = textView.getPaint();
        }
        int iMeasureText = (int) paint.measureText(textView.getText().toString());
        int i = this.mCustomButtonPaddingHorizontal;
        if (i < 0) {
            i = this.mSegmentPaddingHorizontal;
        }
        return Math.max((i * 2) + iMeasureText, this.mSegmentMinWidth);
    }

    public int getSelectedSegmentPosition() {
        return this.mSelectedPosition;
    }

    public final boolean isMaterialEffectSupported() {
        COUIMaterialStateManager cOUIMaterialStateManager = COUIMaterialStateManager.INSTANCE;
        if (cOUIMaterialStateManager.isLowAnimationLevel()) {
            COUILog.d("COUISegmentButtonLayout", "[MaterialEffect] Material effect not supported: low-end device (B+ or B)");
            return false;
        }
        if (!COUIMaterialStateManager.materialVersionCheck()) {
            COUILog.d("COUISegmentButtonLayout", "[MaterialEffect] Material effect not supported: version < 37");
            return false;
        }
        if (cOUIMaterialStateManager.checkThemeEnable(getContext())) {
            return true;
        }
        COUILog.d("COUISegmentButtonLayout", "[MaterialEffect] Material effect not supported: global theme enabled");
        return false;
    }

    public final boolean isSmallPadding() {
        int paddingStart = getPaddingStart();
        return Math.abs(paddingStart - this.mSegmentPaddingSmall) < Math.abs(paddingStart - this.mSegmentPaddingRegular);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.mSpotLightDrawable;
        if (cOUISpotLightEffectDrawable != null) {
            cOUISpotLightEffectDrawable.setCallback(this);
        }
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.mShadowEdgeDrawable;
        if (cOUIShadowEdgeDrawable != null) {
            cOUIShadowEdgeDrawable.setCallback(this);
        }
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable2 = this.mBackgroundShadowEdgeDrawable;
        if (cOUIShadowEdgeDrawable2 != null) {
            cOUIShadowEdgeDrawable2.setCallback(this);
        }
        COUIMaterialStateManager.INSTANCE.addOnMaterialStateChangedListener(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.mSpotLightDrawable;
        if (cOUISpotLightEffectDrawable != null) {
            cOUISpotLightEffectDrawable.setCallback(null);
            this.mSpotLightDrawable.cancel();
        }
        COUIViewTouchAnimator cOUIViewTouchAnimator = this.mTouchAnimator;
        if (cOUIViewTouchAnimator != null) {
            cOUIViewTouchAnimator.reset(false);
        }
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.mShadowEdgeDrawable;
        if (cOUIShadowEdgeDrawable != null) {
            cOUIShadowEdgeDrawable.setCallback(null);
        }
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable2 = this.mBackgroundShadowEdgeDrawable;
        if (cOUIShadowEdgeDrawable2 != null) {
            cOUIShadowEdgeDrawable2.setCallback(null);
        }
        COUIMaterialStateManager.INSTANCE.removeOnMaterialStateChangedListener(this);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (!this.mMaterialEffectEnabled || !this.mBlurEffectEnabled || this.mDrawMaterialEffect) {
            this.mContainerPaint.setColor(this.mBackgroundColor);
            Paint paint = this.mContainerPaint;
            SmoothRoundCornerHelper smoothRoundCornerHelper = this.mSmoothRoundCornerHelper;
            RectF rectF = this.mTmpRectF;
            float drawableRadius$1 = getDrawableRadius$1(rectF);
            int smoothType = smoothRoundCornerHelper.getSmoothType();
            if (smoothType == 0 || smoothType == 1) {
                canvas.clipPath(smoothRoundCornerHelper.getPath());
                canvas.drawRect(rectF, paint);
            } else {
                canvas.drawRoundRect(rectF, drawableRadius$1, drawableRadius$1, paint);
            }
        }
        if (this.mDrawMaterialEffect && this.mBackgroundShadowEdgeDrawable != null && this.mMaterialEffectEnabled && this.mInnerShadowStrokeEnabled && this.mStrokeEffectEnabled) {
            float drawableRadius$12 = getDrawableRadius$1(this.mTmpRectF);
            this.mBackgroundShadowEdgeDrawable.setBounds(this.mTmpRect);
            this.mBackgroundShadowEdgeDrawable.setCornerRadius(drawableRadius$12);
            this.mBackgroundShadowEdgeDrawable.draw(canvas);
        }
        drawIndicator(canvas, Boolean.TRUE, this.mIndicatorPaint);
        this.mIndicatorPaint.setColor(this.mIndicatorColor);
        drawIndicator(canvas, Boolean.FALSE, this.mIndicatorPaint);
        if (this.mShadowEdgeDrawable != null && this.mMaterialEffectEnabled && this.mInnerShadowStrokeEnabled && this.mStrokeEffectEnabled && this.mIndicatorRectF.width() > 0.0f && this.mIndicatorRectF.height() > 0.0f) {
            int iSave2 = canvas.save();
            RectF rectF2 = this.mIndicatorRectF;
            canvas.translate(rectF2.left, rectF2.top);
            float fWidth = this.mIndicatorRectF.width();
            float fHeight = this.mIndicatorRectF.height();
            float drawableRadius$13 = getDrawableRadius$1(this.mIndicatorRectF);
            if (fWidth != this.mLastShadowEdgeWidth || fHeight != this.mLastShadowEdgeHeight || drawableRadius$13 != this.mLastShadowEdgeRadius) {
                this.mShadowEdgeClipRect.set(0.0f, 0.0f, fWidth, fHeight);
                updatePath(this.mShadowEdgeHelper, this.mShadowEdgeClipRect);
                this.mLastShadowEdgeWidth = fWidth;
                this.mLastShadowEdgeHeight = fHeight;
                this.mLastShadowEdgeRadius = drawableRadius$13;
            }
            canvas.clipPath(this.mShadowEdgeHelper.getPath());
            this.mShadowEdgeDrawable.setBounds(0, 0, (int) fWidth, (int) fHeight);
            this.mShadowEdgeDrawable.setCornerRadius(drawableRadius$13);
            this.mShadowEdgeDrawable.setIsDarkMode(this.mIsNightMode);
            this.mShadowEdgeDrawable.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        canvas.restoreToCount(iSave);
        super.onDraw(canvas);
        if (this.mSpotLightDrawable != null && this.mSpotLightEnabled && this.mSpotlightEffectEnabled) {
            int iSave3 = canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            canvas.clipPath(this.mBackgroundPath);
            this.mSpotLightDrawable.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public CharSequence onDump() {
        StringBuilder sb = new StringBuilder("COUISegmentButtonLayout[materialEffectEnabled=");
        sb.append(this.mMaterialEffectEnabled);
        sb.append(", innerShadowStrokeEnabled=");
        sb.append(this.mInnerShadowStrokeEnabled);
        sb.append(", viewBlurEffectEnabled=");
        sb.append(this.mViewBlurEffectEnabled);
        sb.append(", spotLightEnabled=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m("]", sb, this.mSpotLightEnabled);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(1, getSegmentCount(), 0, false));
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mTmpRect.right = getWidth();
        this.mTmpRect.bottom = getHeight();
        this.mTmpRectF.set(this.mTmpRect);
        updatePath(this.mSmoothRoundCornerHelper, this.mTmpRectF);
        if (this.mIsSizeChanged) {
            if (!this.mButtons.isEmpty()) {
                COUISpringAnimation cOUISpringAnimation = this.mSpringAnimationPos;
                if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
                    cOUISpringAnimation.cancel();
                }
                COUISpringAnimation cOUISpringAnimation2 = this.mSpringAnimationRubber;
                if (cOUISpringAnimation2 != null && cOUISpringAnimation2.mRunning) {
                    cOUISpringAnimation2.cancel();
                }
                COUISpringAnimation cOUISpringAnimation3 = this.mSpringAnimationWidth;
                if (cOUISpringAnimation3 != null && cOUISpringAnimation3.mRunning) {
                    cOUISpringAnimation3.cancel();
                }
                COUISpringAnimation cOUISpringAnimation4 = this.mSpringAnimationHeight;
                if (cOUISpringAnimation4 != null && cOUISpringAnimation4.mRunning) {
                    cOUISpringAnimation4.cancel();
                }
                this.mIndicatorRectF.right = ((TextView) this.mButtons.get(this.mSelectedPosition)).getRight();
                this.mIndicatorRectF.left = ((TextView) this.mButtons.get(this.mSelectedPosition)).getLeft();
                this.mIndicatorRectF.top = getPaddingTop();
                this.mIndicatorRectF.bottom = getHeight() - getPaddingBottom();
                updatePath(this.mIndicatorCornerHelper, this.mIndicatorRectF);
                this.mIndicatorHeight = this.mIndicatorRectF.height();
                this.mIndicatorCenterY = this.mIndicatorRectF.centerY();
                this.mIndicatorCenterX = this.mIndicatorRectF.centerX();
                this.mIndicatorWidth = this.mIndicatorRectF.width();
                this.mIndicatorRectF.height();
            }
            this.mIsSizeChanged = false;
        }
        if (z && this.mSpotLightDrawable != null) {
            int width = getWidth();
            int height = getHeight();
            if (width != this.mLastSpotLightWidth || height != this.mLastSpotLightHeight) {
                this.mLastSpotLightWidth = width;
                this.mLastSpotLightHeight = height;
                this.mSpotLightDrawable.setResolution(width, height);
            }
        }
        if (this.mMaterialEffectEnabled && z && isMaterialEffectSupported()) {
            int width2 = getWidth();
            int height2 = getHeight();
            if (width2 <= 0 || height2 <= 0) {
                return;
            }
            if (width2 == this.mLastMaterialUpdateWidth && height2 == this.mLastMaterialUpdateHeight) {
                COUILog.d("COUISegmentButtonLayout", "[MaterialEffect] Params update skipped: size unchanged " + width2 + SurfaceAnimValueHolder.PROPERTY_X + height2);
                return;
            }
            float f = height2 / 2.0f;
            OplusMaterialCornerParams oplusMaterialCornerParams = this.mCornerParams;
            if (oplusMaterialCornerParams != null) {
                oplusMaterialCornerParams.setRadius(f);
                this.mCornerParams.setWeight(1.0f);
                if (!this.mDrawMaterialEffect) {
                    COUIMaterialEffect.setCornerParams(this, this.mCornerParams);
                }
            }
            this.mLastMaterialUpdateWidth = width2;
            this.mLastMaterialUpdateHeight = height2;
            applyInnerShadowStrokeParams();
            applyShadow();
            applyViewBlurEffect();
            COUILog.d("COUISegmentButtonLayout", "[MaterialEffect] Params updated for new size: " + width2 + SurfaceAnimValueHolder.PROPERTY_X + height2);
        }
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public final void onMaterialStateChange(int i, boolean z) {
        if (i == 1) {
            COUILog.d("COUISegmentButtonLayout", "[MaterialEffect] Stroke effect state changed: " + z);
            this.mStrokeEffectEnabled = z;
            if (this.mMaterialEffectEnabled && isMaterialEffectSupported()) {
                applyInnerShadowStrokeParams();
            }
            invalidate();
            return;
        }
        if (i == 2) {
            COUILog.d("COUISegmentButtonLayout", "[MaterialEffect] Blur effect state changed: " + z);
            this.mBlurEffectEnabled = z;
            if (this.mMaterialEffectEnabled && isMaterialEffectSupported()) {
                applyViewBlurEffect();
            }
            invalidate();
            return;
        }
        if (i == 4) {
            COUILog.d("COUISegmentButtonLayout", "[MaterialEffect] Spotlight effect state changed: " + z);
            this.mSpotlightEffectEnabled = z;
            return;
        }
        if (i == 8) {
            COUILog.d("COUISegmentButtonLayout", "[MaterialEffect] Caustic shadow effect state changed: " + z);
            this.mCausticShadowEffectEnabled = z;
            applyShadow();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        this.mChildWidths.clear();
        int i3 = 0;
        if (size > 0) {
            int i4 = 0;
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                View childAt = getChildAt(i5);
                if (childAt instanceof TextView) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    int segmentTextWidth = getSegmentTextWidth((TextView) childAt);
                    layoutParams.width = segmentTextWidth;
                    this.mChildWidths.add(Integer.valueOf(segmentTextWidth));
                    i4 += layoutParams.width;
                }
            }
            int paddingEnd = getPaddingEnd() + getPaddingStart() + i4;
            if (mode == 1073741824) {
                if (this.mIsResponsiveWidthEnabled) {
                    size = Math.min(getResponsiveWidth(), size);
                }
                calculateChildrenWidths((size - getPaddingStart()) - getPaddingEnd());
                while (i3 < getChildCount()) {
                    getChildAt(i3).getLayoutParams().width = ((Integer) this.mChildWidths.get(i3)).intValue();
                    i3++;
                }
            } else if (paddingEnd > size) {
                calculateChildrenWidths((size - getPaddingStart()) - getPaddingEnd());
                while (i3 < getChildCount()) {
                    getChildAt(i3).getLayoutParams().width = ((Integer) this.mChildWidths.get(i3)).intValue();
                    i3++;
                }
            } else {
                size = paddingEnd;
            }
        } else {
            for (int i6 = 0; i6 < getChildCount(); i6++) {
                getChildAt(i6).getLayoutParams().width = 0;
            }
        }
        super.onMeasure(i, i2);
        int size2 = View.MeasureSpec.getSize(i2);
        float f = this.mCustomHeightPx;
        if (f > 0.0f) {
            size2 = Math.max((int) f, this.mMinHeightPx);
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mIsSizeChanged = true;
        COUIViewTouchAnimator cOUIViewTouchAnimator = this.mTouchAnimator;
        if (cOUIViewTouchAnimator != null) {
            cOUIViewTouchAnimator.onSizeChange(i, i2);
        }
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.mSpotLightDrawable;
        if (cOUISpotLightEffectDrawable != null) {
            cOUISpotLightEffectDrawable.setBounds(0, 0, i, i2);
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        if (!(view instanceof TextView)) {
            COUILog.e("COUISegmentButtonLayout", "Child views must be of type TextView.");
            return;
        }
        this.mSelectedPosition = 0;
        this.mLastSelectedPosition = -1;
        int iIndexOf = this.mButtons.indexOf((TextView) view);
        if (iIndexOf == -1) {
            COUILog.e("COUISegmentButtonLayout", "Child view is not a direct child of this ViewGroup: " + view + "\nParent: " + this + "\nMake sure the view was properly added with addView()");
            return;
        }
        this.mButtons.remove(iIndexOf);
        this.mPressScaleHelper.remove(iIndexOf);
        this.mTextColorChangeHelper.remove(iIndexOf);
        COUISpringAnimation cOUISpringAnimation = this.mSpringAnimationPos;
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.skipToEnd();
        }
        COUISpringAnimation cOUISpringAnimation2 = this.mSpringAnimationWidth;
        if (cOUISpringAnimation2 != null && cOUISpringAnimation2.mRunning) {
            cOUISpringAnimation2.skipToEnd();
        }
        COUISpringAnimation cOUISpringAnimation3 = this.mSpringAnimationHeight;
        if (cOUISpringAnimation3 != null && cOUISpringAnimation3.mRunning) {
            cOUISpringAnimation3.skipToEnd();
        }
        COUISpringAnimation cOUISpringAnimation4 = this.mSpringAnimationRubber;
        if (cOUISpringAnimation4 != null && cOUISpringAnimation4.mRunning) {
            cOUISpringAnimation4.skipToEnd();
        }
        this.mSpringAnimationPos = null;
        this.mSpringAnimationWidth = null;
        this.mSpringAnimationHeight = null;
        this.mSpringAnimationRubber = null;
        this.mIndicatorScaleHelper = null;
    }

    public final void refreshTextPaint() {
        if (this.mCustomTextSizePx > 0.0f) {
            this.mTextView.getPaint().setTextSize(this.mCustomTextSizePx);
        }
        if (this.mEnableTextScale) {
            COUIChangeTextUtil.adaptFontSize(this.mTextView, 4);
        }
        this.mTextPaint = this.mTextView.getPaint();
    }

    public final void resetTouchEffect() {
        ensureSpringAnimation();
        int i = this.mLastTouchPosition;
        if (i < 0) {
            i = this.mSelectedPosition;
        }
        executeScaleAnimatorAt(i, false);
        if (this.mIsDragging) {
            this.mIndicatorScaleHelper.executeFeedbackAnimator(false);
            if (this.mSpringAnimationPos.mRunning) {
                return;
            }
            int i2 = this.mSelectedPosition;
            if (((i2 < 0 || i2 >= getSegmentCount()) ? null : (TextView) this.mButtons.get(i2)) != null) {
                this.mSpringAnimationRubber.setStartValue(this.mIndicatorCenterX);
                this.mSpringAnimationRubber.animateToFinalPosition((r1.getRight() + r1.getLeft()) / 2.0f);
            } else {
                COUILog.w("COUISegmentButtonLayout", i2 + " out of range of segment button layout");
            }
        }
    }

    public final void selectSegmentAt(int i) {
        int i2;
        if (i < 0 || i >= this.mButtons.size() || i == (i2 = this.mSelectedPosition)) {
            return;
        }
        this.mLastSelectedPosition = i2;
        this.mSelectedPosition = i;
        setSelectedAt(i, true);
        setSelectedAt(this.mLastSelectedPosition, false);
        if (this.mSelectedTextColor != this.mUnselectedTextColor) {
            executeTextColorChangeAnimatorAt(this.mSelectedPosition, true);
            executeTextColorChangeAnimatorAt(this.mLastSelectedPosition, false);
        }
        int i3 = this.mSelectedPosition;
        COUISpringAnimation cOUISpringAnimation = this.mSpringAnimationRubber;
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.cancel();
        }
        TextView textView = (i3 < 0 || i3 >= getSegmentCount()) ? null : (TextView) this.mButtons.get(i3);
        if (textView == null) {
            COUILog.w("COUISegmentButtonLayout", i3 + "out of range of segment button layout");
            return;
        }
        float left = textView.getLeft();
        float right = textView.getRight();
        textView.getTop();
        textView.getBottom();
        float f = (left + right) / 2.0f;
        float f2 = right - left;
        this.mIndicatorCenterLastX = f;
        ensureSpringAnimation();
        boolean z = f2 > this.mIndicatorWidth;
        COUISpringForce spring = this.mSpringAnimationPos.getSpring();
        float fMax = 0.0f;
        if (spring != null) {
            if (z) {
                float f3 = this.mIndicatorWidth;
                spring.setBounce((!isSmallPadding() || f3 <= 0.0f || f2 <= 0.0f) ? 0.1f : calculateDynamicWidthParam(f3, f2, 0.1f, 0.03f, 1.0f));
            } else {
                spring.setBounce(0.1f);
            }
        }
        float width = getWidth();
        if (this.mButtons.size() > 0 && width > 0.0f) {
            TextView textView2 = (TextView) this.mButtons.get(0);
            TextView textView3 = (TextView) OpaqueKey$$ExternalSyntheticOutline0.m(this.mButtons, 1);
            if (textView2 != null && textView3 != null && textView2.getRight() > textView2.getLeft() && textView3.getRight() > textView3.getLeft()) {
                float right2 = (textView2.getRight() + textView2.getLeft()) / 2.0f;
                float right3 = (textView3.getRight() + textView3.getLeft()) / 2.0f;
                float fMin = Math.min(right2, right3);
                float fMax2 = Math.max(right2, right3);
                fMax = Math.max(0.0f, fMin);
                width = Math.min(getWidth(), fMax2);
            }
        }
        float fMax3 = Math.max(fMax, Math.min(width, f));
        this.mSpringAnimationPos.setMinValue(fMax);
        this.mSpringAnimationPos.setMaxValue(width);
        this.mSpringAnimationPos.setStartValue(Math.max(fMax, Math.min(width, this.mIndicatorCenterX)));
        this.mSpringAnimationPos.animateToFinalPosition(fMax3);
        float fCalculateDynamicWidthParam = 0.5f;
        if (z) {
            this.mSpringAnimationWidth.setMaxValue(getEffectiveMaxExtraWidthForShortToLong() + f2);
        } else {
            fCalculateDynamicWidthParam = calculateDynamicWidthParam(this.mIndicatorWidth, f2, 0.5f, 0.1f, 2.0f);
            this.mSpringAnimationWidth.setMaxValue(2.1474836E9f);
        }
        float fCalculateDynamicWidthParam2 = calculateDynamicWidthParam(this.mIndicatorWidth, f2, 0.6f, 0.4f, 2.0f);
        COUISpringForce spring2 = this.mSpringAnimationWidth.getSpring();
        if (spring2 != null) {
            spring2.setResponse(fCalculateDynamicWidthParam2);
            spring2.setBounce(fCalculateDynamicWidthParam);
            if (COUI_DEBUG) {
                COUILog.d("COUISegmentButtonLayout", "dynamicBounce: " + fCalculateDynamicWidthParam + ", dynamicResponse: " + fCalculateDynamicWidthParam2);
            }
        }
        this.mSpringAnimationWidth.setStartValue(this.mIndicatorWidth);
        this.mSpringAnimationWidth.setStartVelocity(1000.0f);
        this.mSpringAnimationWidth.animateToFinalPosition(f2);
        float height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        float f4 = 0.9f * height;
        float fMax4 = Math.max(f4, height);
        this.mSpringAnimationHeight.setMinValue(f4);
        this.mSpringAnimationHeight.setStartValue(Math.max(f4, this.mIndicatorHeight));
        this.mSpringAnimationHeight.setStartVelocity(-500.0f);
        this.mSpringAnimationHeight.animateToFinalPosition(fMax4);
    }

    public void setCausticShadowLevel(int i) {
        if (i == 6 || i == 7) {
            this.mCausticShadowLevel = i;
        } else {
            this.mCausticShadowLevel = -1;
        }
        applyShadow();
    }

    public void setDragAnimationEnabled(boolean z) {
        this.mDragAnimationEnabled = z;
        COUILog.d("COUISegmentButtonLayout", "[AnimationEffect] Drag animation enabled: " + z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (isEnabled() != z && !z) {
            resetTouchEffect();
            this.mIsDragging = false;
        }
        super.setEnabled(z);
    }

    @Deprecated
    public void setIndicatorResponse(float f) {
    }

    public void setInnerShadowStrokeEnabled(boolean z) {
        this.mInnerShadowStrokeEnabled = z;
        if (this.mMaterialEffectEnabled) {
            applyInnerShadowStrokeParams();
            invalidate();
        }
    }

    public void setIsDrawMaterialEffect(boolean z) {
        if (isMaterialEffectSupported()) {
            this.mDrawMaterialEffect = z;
            if (z) {
                if (this.mBackgroundShadowEdgeDrawable == null && isMaterialEffectSupported()) {
                    COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = new COUIShadowEdgeDrawable();
                    this.mBackgroundShadowEdgeDrawable = cOUIShadowEdgeDrawable;
                    cOUIShadowEdgeDrawable.setCallback(this);
                    this.mBackgroundShadowEdgeDrawable.setCornerType(2);
                    this.mBackgroundShadowEdgeDrawable.setWeight(2.0f);
                    this.mBackgroundShadowEdgeDrawable.setEdgeStyle(IShadowEdgeEffect.EdgeStyle.EDGE_STYLE_0);
                    if (this.mBackgroundShadowEdgeDrawable != null) {
                        COUIMaterialEffect cOUIMaterialEffect = COUIMaterialEffect.INSTANCE;
                        if (COUIEffectVersionUtil.isMaterialVersion()) {
                            COUIMaterialStrokeEffect.Companion.StrokeEffectParams strokeParamsByType = COUIMaterialEffect.getStrokeParamsByType(getContext(), COUIMaterialStrokeEffect.StrokeEffectType.TYPE_FRAMEWORK_CAPSULE_6);
                            this.mBackgroundShadowEdgeDrawable.setLineWidth(strokeParamsByType.getEdgeWidth(getContext()));
                            this.mBackgroundShadowEdgeDrawable.setLineAlpha(strokeParamsByType.getEdgeAlpha());
                            this.mBackgroundShadowEdgeDrawable.setLineAngle(strokeParamsByType.getEdgeAngle());
                            this.mBackgroundShadowEdgeDrawable.setFadeAlpha(strokeParamsByType.getShadowFadeIn(), strokeParamsByType.getShadowFadeOut());
                            this.mBackgroundShadowEdgeDrawable.setFadeWidthScale(strokeParamsByType.getShadowFadeScale());
                            this.mBackgroundShadowEdgeDrawable.setIsDarkMode(this.mIsNightMode);
                        }
                    }
                }
                if (isMaterialEffectSupported()) {
                    OplusViewBackgroundRenderEffect.setBackgroundRenderEffect((RenderEffect) null, this);
                    COUILog.d("COUISegmentButtonLayout", "[MaterialEffect] View blur effect cleared");
                }
                if (isMaterialEffectSupported()) {
                    COUIMaterialEffect.setCornerParams(this, null);
                    COUIMaterialEffect.setViewStrokeEffect(this, COUIMaterialStrokeEffect.StrokeEffectType.TYPE_NO_EFFECT);
                    COUILog.d("COUISegmentButtonLayout", "[MaterialEffect] View stroke effect cleared");
                }
            } else {
                applyMaterialEffect();
            }
            invalidate();
        }
    }

    public void setMaterialEffectEnabled(boolean z) {
        if (!isMaterialEffectSupported()) {
            COUILog.w("COUISegmentButtonLayout", "[MaterialEffect] Material effect enabled but not supported, disabling all effects");
            return;
        }
        this.mMaterialEffectEnabled = z;
        this.mSpotLightEnabled = z;
        this.mInnerShadowStrokeEnabled = z;
        this.mViewBlurEffectEnabled = z;
        if (z) {
            applyMaterialEffect();
            return;
        }
        if (isMaterialEffectSupported()) {
            COUIMaterialEffect.setCornerParams(this, null);
            COUIMaterialEffect.setViewStrokeEffect(this, COUIMaterialStrokeEffect.StrokeEffectType.TYPE_NO_EFFECT);
            COUILog.d("COUISegmentButtonLayout", "[MaterialEffect] View stroke effect cleared");
        }
        if (isMaterialEffectSupported()) {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect((RenderEffect) null, this);
            COUILog.d("COUISegmentButtonLayout", "[MaterialEffect] View blur effect cleared");
        }
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.mSpotLightDrawable;
        if (cOUISpotLightEffectDrawable != null) {
            cOUISpotLightEffectDrawable.extinguish();
        }
        ShadowUtils.clearShadow(this);
        this.mLastMaterialUpdateWidth = -1;
        this.mLastMaterialUpdateHeight = -1;
        invalidate();
        COUILog.d("COUISegmentButtonLayout", "[MaterialEffect] Material effect removed, all sub-effects cleared");
    }

    public void setOnSegmentSelectedListener(OnSegmentSelectedListener onSegmentSelectedListener) {
    }

    public void setOnSelectedSegmentChangeListener(OnSelectedSegmentChangeListener onSelectedSegmentChangeListener) {
        this.mOnSelectedSegmentChangeListener = onSelectedSegmentChangeListener;
    }

    public void setOuterShadowLevel(int i) {
        this.mOuterShadowLevel = i;
        applyShadow();
    }

    public void setResponsiveWidthEnabled(boolean z) {
        this.mIsResponsiveWidthEnabled = z;
        requestLayout();
    }

    public void setSegmentButtonDrawDelegate(SegmentButtonDrawDelegate segmentButtonDrawDelegate) {
    }

    public void setSegmentButtons(String[] strArr) {
        if (Arrays.equals(this.mSegmentStrings, strArr)) {
            return;
        }
        this.mSegmentStrings = strArr;
        removeAllViews();
        for (int i = 0; i < this.mSegmentStrings.length; i++) {
            TextView textView = new TextView(getContext());
            textView.setText(strArr[i]);
            addView(textView, new ViewGroup.LayoutParams(-2, -1));
        }
    }

    public void setSegmentHeight(float f) {
        float fApplyDimension = TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
        if (this.mCustomHeightPx != fApplyDimension) {
            this.mCustomHeightPx = fApplyDimension;
            requestLayout();
        }
    }

    public void setSegmentPadding(int i) {
        if (i != 0 && i != 1) {
            COUILog.w("COUISegmentButtonLayout", "Invalid padding type: " + i + ". Use PADDING_SMALL or PADDING_LARGE.");
            return;
        }
        if (this.mCustomPaddingType != i) {
            this.mCustomPaddingType = i;
            if (i == 0) {
                int i2 = this.mSegmentPaddingSmall;
                setPadding(i2, i2, i2, i2);
                this.mCustomButtonPaddingHorizontal = this.mSegmentPaddingSmall;
                updateAllButtonsPadding();
            } else if (i == 1) {
                int i3 = this.mSegmentPaddingRegular;
                setPadding(i3, i3, i3, i3);
                this.mCustomButtonPaddingHorizontal = this.mSegmentPaddingRegular;
                updateAllButtonsPadding();
            } else {
                setPadding(this.mInitialPaddingLeft, this.mInitialPaddingTop, this.mInitialPaddingRight, this.mInitialPaddingBottom);
                this.mCustomButtonPaddingHorizontal = -1;
                updateAllButtonsPadding();
            }
            this.mMaterialRubberMaxDistance = isSmallPadding() ? this.mSegmentPaddingSmall : this.mSegmentPaddingRegular;
            requestLayout();
        }
    }

    public void setSegmentSelectedTextColor(int i) {
        if (this.mButtons.isEmpty()) {
            COUILog.e("COUISegmentButtonLayout", "Cannot set text color: COUISegmentButtonLayout has no children.");
        } else {
            this.mSelectedTextColor = i;
            ((TextView) this.mButtons.get(this.mSelectedPosition)).setTextColor(this.mSelectedTextColor);
        }
    }

    public void setSegmentTextSize(float f) {
        if (f == this.mTextPaint.getTextSize()) {
            return;
        }
        this.mCustomTextSizePx = TypedValue.applyDimension(2, f, getResources().getDisplayMetrics());
        for (int i = 0; i < this.mButtons.size(); i++) {
            ((TextView) this.mButtons.get(i)).setTextSize(2, f);
            if (this.mEnableTextScale) {
                COUIChangeTextUtil.adaptFontSize((TextView) this.mButtons.get(i), 4);
            }
        }
        refreshTextPaint();
        this.mIsSizeChanged = true;
    }

    public void setSegmentUnselectedTextColor(int i) {
        this.mUnselectedTextColor = i;
        for (int i2 = 0; i2 < this.mButtons.size(); i2++) {
            if (i2 != this.mSelectedPosition) {
                ((TextView) this.mButtons.get(i2)).setTextColor(this.mUnselectedTextColor);
            }
        }
    }

    public final void setSelectedAt(int i, boolean z) {
        if (i < 0 || i >= this.mButtons.size()) {
            return;
        }
        TextView textView = (TextView) this.mButtons.get(i);
        textView.setSelected(z);
        textView.setTextColor(z ? this.mSelectedTextColor : this.mUnselectedTextColor);
    }

    public void setSpotLightEnabled(boolean z) {
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable;
        this.mSpotLightEnabled = z;
        if (!z && (cOUISpotLightEffectDrawable = this.mSpotLightDrawable) != null) {
            cOUISpotLightEffectDrawable.extinguish();
            invalidate();
        }
        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("[MaterialEffect] SpotLight user switch: ", ", drawable initialized: ", z);
        sbM.append(this.mSpotLightDrawable != null);
        sbM.append(", blur hw enabled: ");
        sbM.append(this.mBlurEffectEnabled);
        COUILog.d("COUISegmentButtonLayout", sbM.toString());
    }

    public void setTextScaleEnabled(boolean z) {
        this.mEnableTextScale = z;
        requestLayout();
    }

    public void setViewBlurEffectEnabled(boolean z) {
        this.mViewBlurEffectEnabled = z;
        if (this.mMaterialEffectEnabled) {
            applyViewBlurEffect();
            invalidate();
        }
    }

    public final void updateAllButtonsPadding() {
        int i = this.mCustomButtonPaddingHorizontal;
        if (i < 0) {
            i = this.mSegmentPaddingHorizontal;
        }
        ArrayList arrayList = this.mButtons;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            ((TextView) obj).setPaddingRelative(i, 0, i, 0);
        }
        this.mIsSizeChanged = true;
    }

    public final void updateIndicatorRect() {
        RectF rectF = this.mIndicatorRectF;
        float f = this.mIndicatorCenterX;
        float f2 = this.mIndicatorScale;
        float f3 = (this.mIndicatorWidth * f2) / 2.0f;
        rectF.left = f - f3;
        rectF.right = f3 + f;
        float f4 = this.mIndicatorCenterY;
        float f5 = (f2 * this.mIndicatorHeight) / 2.0f;
        rectF.top = f4 - f5;
        rectF.bottom = f5 + f4;
        float width = getWidth();
        if (width > 0.0f) {
            float f6 = this.mMaterialRubberMaxDistance;
            float f7 = 0.0f + f6;
            float f8 = width - f6;
            RectF rectF2 = this.mIndicatorRectF;
            if (rectF2.left < f7) {
                rectF2.left = f7;
            }
            if (rectF2.right > f8) {
                rectF2.right = f8;
            }
        }
        updatePath(this.mIndicatorCornerHelper, this.mIndicatorRectF);
        this.mOverDistance = (int) (((1.0f - this.mIndicatorScale) * this.mIndicatorWidth) / 2.0f);
        int i = this.mSelectedPosition;
        if (i == 0 || i == this.mButtons.size() - 1) {
            this.mOverDistance = getPaddingStart() + this.mOverDistance;
        } else {
            this.mOverDistance += this.mSwitchDistance;
        }
        int i2 = this.mSelectedPosition;
        if (i2 == 0 || i2 == this.mButtons.size() - 1) {
            this.mOverDistance = Math.min(this.mOverDistance, Math.max(0, getPaddingStart() - this.mMaterialRubberMaxDistance) + ((int) (((1.0f - this.mIndicatorScale) * this.mIndicatorWidth) / 2.0f)));
        }
        invalidate();
    }

    public COUISegmentButtonLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiSegmentButtonStyle);
    }

    public COUISegmentButtonLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.style.SegmentButton);
    }

    public COUISegmentButtonLayout(Context context) {
        this(context, null);
    }
}
