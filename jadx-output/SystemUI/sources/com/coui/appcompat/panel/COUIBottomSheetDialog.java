package com.coui.appcompat.panel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.OplusBaseLayoutParams;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.OnMaterialStateChangeListener;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.panel.COUIBottomSheetBehavior;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.shadowedge.COUIShadowEdgeDrawable;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.coui.appcompat.uiutil.AnimLevel;
import com.coui.appcompat.uiutil.COUIBackgroundBlurBuilder;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.appcompat.version.COUIVersionUtil;
import com.facebook.rebound.Spring;
import com.facebook.rebound.SpringConfig;
import com.facebook.rebound.SpringListener;
import com.facebook.rebound.SpringSystem;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.oplus.dynamicframerate.AnimationVelocityCalculator;
import com.oplus.dynamicframerate.DynamicFrameRateManager;
import com.oplus.util.OplusTypeCastingHelper;
import com.oplus.wrapper.view.ViewTreeObserver;
import com.support.panel.R$styleable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class COUIBottomSheetDialog extends BottomSheetDialog implements DynamicAnimation.OnAnimationUpdateListener, DynamicAnimation.OnAnimationEndListener, OnMaterialStateChangeListener {
    private static final float ALPHA_OPAQUE = 1.0f;
    private static final float ALPHA_TRANSPARENT = 0.0f;
    private static final int ANIMATION_TYPE_DIALOG_ALPHA = 8;
    public static final int ANIMATION_TYPE_ID = 10101;
    private static final int ANIMATION_TYPE_OUTSIDE_ALPHA = 2;
    private static final int ANIMATION_TYPE_SCALE = 4;
    private static final int ANIMATION_TYPE_TRANSLATION = 1;
    private static final String BRANCH_FOLLOW_HAND_ABOVE_ANCHOR = "ABOVE_ANCHOR";
    private static final String BRANCH_FOLLOW_HAND_BELOW_ANCHOR = "BELOW_ANCHOR";
    private static final String BRANCH_FOLLOW_HAND_SIDE_ANCHOR = "SIDE_ANCHOR";
    private static final String BRANCH_FOLLOW_HAND_SIDE_CLAMP_OVERFLOW = "SIDE_CLAMP_OVERFLOW";
    private static final String BRANCH_FOLLOW_HAND_UNKNOWN = "unknown";
    private static final boolean DEBUG;
    private static final float DEFAULT_ALPHA_HIDE_SPRING_RESPONSE = 0.18f;
    private static final float DEFAULT_ALPHA_HIDING_ANIMATOR_DURATION = 183.0f;
    private static final float DEFAULT_ALPHA_SHOW_SPRING_RESPONSE = 0.25f;
    private static final float DEFAULT_CENTER_HIDE_SPRING_RESPONSE = 0.25f;
    private static final float DEFAULT_CENTER_SHOW_SPRING_RESPONSE = 0.25f;
    private static final float DEFAULT_MINIMUM_VISIBLE_CHANGE_DISMISS = 10.0f;
    private static final float DEFAULT_MINIMUM_VISIBLE_CHANGE_SHOW = 1.0f;
    private static final int DEFAULT_MOVE_PX = 1;
    private static final float DEFAULT_SPRING_DAMPING_RATIO = 0.7f;
    private static final int DEFAULT_SPRING_FACTOR = 10000;
    private static final float DEFAULT_SPRING_STIFFNESS = 200.0f;
    private static final float DEFAULT_TRANSLATE_HIDING_ANIMATOR_DURATION = 333.0f;
    static final float DEFAULT_TRANSLATION_HIDE_SPRING_RESPONSE_LARGE = 0.37f;
    static final float DEFAULT_TRANSLATION_HIDE_SPRING_RESPONSE_SMALL = 0.18f;
    private static final float DEFAULT_TRANSLATION_SHOW_SPRING_RESPONSE_LARGE = 0.45f;
    private static final float DEFAULT_TRANSLATION_SHOW_SPRING_RESPONSE_SMALL = 0.25f;
    private static final float DEFAULT_TRANSLATION_SPRING_BOUNCE = 0.0f;
    private static final float DIALOG_SHOW_SCALE_DELTA = 0.2f;
    private static final float DIALOG_SHOW_SCALE_START = 0.8f;
    private static final Interpolator DISMISS_ALPHA_ANIM_INTERPOLATOR;
    private static final float ELEVATION_VALUE = 24.0f;
    private static final int FINAL_POSITION = 100;
    private static final float FIRST_TIER_ALPHA = 0.6f;
    private static final int FLAG_NAVIGATION_AUTO_COLOR_REVERSAL_DISABLE = 32768;
    private static final float FLOAT_ONE = 1.0f;
    private static final float FLOAT_POINT_FIVE = 0.5f;
    private static final int FOLLOW_HAND_PLACEMENT_ABOVE = 2;
    private static final int FOLLOW_HAND_PLACEMENT_BELOW = 1;
    public static final int FOLLOW_HAND_PLACEMENT_FLAG_ALL = 15;
    public static final int FOLLOW_HAND_PLACEMENT_FLAG_BOTTOM = 1;
    public static final int FOLLOW_HAND_PLACEMENT_FLAG_LEFT = 4;
    private static final int FOLLOW_HAND_PLACEMENT_FLAG_MASK = 15;
    public static final int FOLLOW_HAND_PLACEMENT_FLAG_RIGHT = 8;
    public static final int FOLLOW_HAND_PLACEMENT_FLAG_TOP = 2;
    public static final int FOLLOW_HAND_PLACEMENT_FLAG_VERTICAL_ONLY = 3;
    private static final int FOLLOW_HAND_PLACEMENT_LEFT = 3;
    private static final int FOLLOW_HAND_PLACEMENT_RIGHT = 4;
    private static final int FOLLOW_HAND_PLACEMENT_UNSET = 0;
    private static final int FOLLOW_HAND_SIDE_VERT_MIN_Y = 1;
    private static final int FOLLOW_HAND_SIDE_VERT_NORMAL = 0;
    private static final int HUNDRED = 100;
    private static final int INT_TWO = 2;
    private static final float MAX_ALPHA = 255.0f;
    private static final long NAV_COLOR_ANIM_DURATION = 200;
    private static final float NO_ELEVATION_VALUE = 0.0f;
    private static final Interpolator OUTSIDE_ALPHA_ANIM_INTERPOLATOR;
    private static final float PHYSICS_UNSET = Float.MIN_VALUE;
    private static final float PULL_UP_FRICTION = 0.8f;
    private static final int PULL_UP_REBOUND_BOUNCINESS = 6;
    private static final int PULL_UP_REBOUND_SPEED = 42;
    private static final int SDK_SUB_VERSION_FOR_COMPUTE = 10;
    private static final int SDK_SUB_VERSION_FOR_FRAME_RATE = 10;
    private static final int SDK_VERSION_FOR_COMPUTE = 34;
    private static final int SHADOW_EDGE_CORNER_TYPE = 2;
    private static final float SHADOW_EDGE_FADE_ALPHA_IN_DARK = 0.1f;
    private static final float SHADOW_EDGE_FADE_ALPHA_IN_LIGHT = 0.4f;
    private static final float SHADOW_EDGE_FADE_ALPHA_OUT_DARK = 0.0f;
    private static final float SHADOW_EDGE_FADE_ALPHA_OUT_LIGHT = 0.0f;
    private static final float SHADOW_EDGE_FADE_WIDTH_SCALE = 1.0f;
    private static final float SHADOW_EDGE_LINE_ALPHA_DARK = 0.15f;
    private static final float SHADOW_EDGE_LINE_ALPHA_LIGHT = 0.8f;
    private static final float SHADOW_EDGE_LINE_ANGLE = 0.0f;
    private static final float SHOW_HEIGHT_ANIM_DURATION_IN_TINY_SCREEN = 167.0f;
    private static final Interpolator SHOW_HEIGHT_ANIM_INTERPOLATOR;
    private static final float SPRING_ANIM_CONTENT_CHANGE_BOUNCE = 0.0f;
    private static final float SPRING_ANIM_CONTENT_CHANGE_MINIMUM_VISIBLE_CHANGE = 95.0f;
    private static final float SPRING_ANIM_CONTENT_CHANGE_RESPONSE = 0.4f;
    private static final String STATE_FOCUS_CHANGES = "state_focus_changes";
    private static final String STATE_LAST_STATIC_CHANGES = "last_static_state";
    private static final String TAG = "COUIBottomSheetDialog";
    private static final double THREE_POINT_EIGHT = 3.8d;
    private static final double TWENTY = 20.0d;
    private static final int UNSET_SIZE = -1;
    private static final double ZERO = 0.0d;
    protected boolean isLargeScreenLimitMaxSize;
    private int mADFRFeatureType;
    private WeakReference<Activity> mActivityWeakReference;
    private ViewGroup mAdjustLayout;
    private boolean mAdjustResizeEnable;
    private COUIPanelAdjustResizeHelper mAdjustResizeHelper;
    private COUISpringAnimation mAlphaSpringAnimation;
    private COUIDynamicAnimation.OnAnimationEndListener mAlphaSpringEndListener;
    private COUIDynamicAnimation.OnAnimationUpdateListener mAlphaSpringUpdateListener;
    private boolean mAlwayBlur;
    private View mAnchorView;
    private int mAnimationFlag;
    private OnAnimationListener mAnimationListener;
    private float mAppearDampingRatio;
    private SpringAnimation mAppearSpringAnim;
    private SpringForce mAppearSpringForce;
    private float mAppearStiffness;
    private boolean mAppearanceLightNavigationBars;
    private WindowInsets mApplyWindowInsets;
    private COUIBackgroundBlurBuilder mBackgroundBlurBuilder;
    private float[] mBlendColorDark;
    private float[] mBlendColorLight;
    private int mBlurRadius;
    private COUIBackgroundBlurBuilder.OnBlurryStateChangeListener mBlurryStateChangeListener;
    private View mBottomSheetDialogAlphaView;
    private BottomSheetDialogAnimatorListener mBottomSheetDialogAnimatorListener;
    private boolean mCanPerformHapticFeedback;
    private boolean mCanPullUp;
    private boolean mCancelable;
    private boolean mCanceledOnTouchOutside;
    private int mColorMask;
    private ComponentCallbacks mComponentCallbacks;
    private Configuration mConfiguration;
    private IgnoreWindowInsetsFrameLayout mContainerFrameLayout;
    private View mContentView;
    private View mCoordinatorLayout;
    protected int mCoordinatorLayoutMinInsetsTop;
    private int mCoordinatorLayoutPaddingExtra;
    private int mCornerRadius;
    private boolean mCouiPanelEdgeToEdgeEnable;
    private float mCurrentOutSideAlphaStateHidden;
    private float mCurrentOutSideAlphaStateShow;
    private float mCurrentOutsideAlpha;
    private float mCurrentParentViewTranslationY;
    private int mCurrentSpringTotalOffset;
    private int mDefaultPaddingBottom;
    private COUIPanelPercentFrameLayout mDesignBottomSheetFrameLayout;
    private DialogOffsetListener mDialogOffsetListener;
    private Spring mDisableFastCloseFeedbackSpring;
    private boolean mDisableSubExpand;
    protected COUIPanelContentLayout mDraggableConstraintLayout;
    private float mEndValueOfTranslateAnimation;
    private View mFeedBackView;

    @Deprecated
    private int mFinalNavColorAfterDismiss;
    private boolean mFirstShowCollapsed;
    private Boolean mFocusChange;
    private final Rect mFollowHandAnchorRectInScreen;
    private final int[] mFollowHandCoordinatorOnScreen;
    private String mFollowHandCurrentBranch;
    private COUIBottomSheetBehavior<?> mFollowHandDetachedBottomSheetBehavior;
    private boolean mFollowHandFallbackVerticalEdgeWhenInsufficientSpace;
    private final int[] mFollowHandInvalidatePositionOut;
    private int mFollowHandPlacementAllowedFlags;
    private int mFollowHandRecordedPlacement;
    private int mFollowHandRecordedSideVerticalMode;
    private int mFollowHandScreenEdgeMarginPx;
    private boolean mFollowHandUseAnchorActualDisplayRect;
    private final int[] mFollowHandViewLocationOnScreenTemp;
    private boolean mFrameRate;
    private boolean mGlobalDrag;
    private GradientDrawable mGradientDrawable;
    private boolean mHandleViewHasPressAnim;
    private int mHideDragViewHeight;
    private InputMethodManager mInputMethodManager;
    private boolean mIsAnimationInFirst;
    private boolean mIsAppearSpringAnimStared;
    private boolean mIsDraggable;
    private boolean mIsEntering;

    @Deprecated
    private boolean mIsExecuteNavColorAnimAfterDismiss;
    private boolean mIsExecutingDismissAnim;
    private boolean mIsFullScreenInTinyScreen;
    private boolean mIsGestureNavigation;
    private boolean mIsHandlePanel;
    private boolean mIsInTinyScreen;
    private boolean mIsInWindowFloatingMode;
    private boolean mIsInterruptingAnim;
    private boolean mIsNeedOutsideViewAnim;
    private boolean mIsNeedShowKeyboard;
    private boolean mIsRevertAnimationFromSettlingAnimation;
    private boolean mIsShowInDialogFragment;
    private boolean mIsShowInMaxHeight;
    private boolean mIsVSdk;
    private int mLastStaticState;
    private boolean mManualAppearanceLightNavigationBars;
    private float[] mMixColorDark;
    private float[] mMixColorLight;
    private int mNavColor;
    private View mNavigationCustomView;
    private ViewTreeObserver.OnComputeInternalInsetsListener mOSDKComputeListener;
    private ViewTreeObserver mOSDKViewTreeObserver;
    private View.OnAttachStateChangeListener mOnAttatchStateChangeListener;
    private OnBackInvokedCallback mOnBackInvokedCallback;
    private OnBackInvokedLocalListener mOnBackInvokedLocalListener;
    private ViewTreeObserver.OnPreDrawListener mOnPreDrawListener;
    private int mOriginWidth;
    private View.OnTouchListener mOutSideViewTouchListener;
    private View mOutsideView;
    private float mOutsideViewBackgroundAlpha;
    private Drawable mPanelBackground;
    private int mPanelBackgroundTintColor;
    private COUIPanelBarView mPanelBarView;
    private Drawable mPanelDragViewDrawable;
    private int mPanelDragViewDrawableTintColor;
    private int mPanelHeight;
    private int mPanelPaddingBottom;
    private COUIPanelPullUpListener mPanelPullUpListener;
    private float mPanelRatio;
    private Spring mPanelSpringBackAnim;
    private AnimatorSet mPanelViewTranslationAnimationSet;
    private int mPanelWidth;
    private int mParentViewPaddingBottom;
    private int mPeekHeight;
    private float mPhysicsDampingRatio;
    private float mPhysicsFrequency;
    private int mPreferWidth;
    private WindowInsets mProgressWindowInsets;
    private int mPullUpMaxOffset;
    private COUIBottomSheetBehavior.PullUpToDismissPanelListener mPullUpToDismissPanelListener;
    private View mPulledUpView;
    private boolean mRegisterConfigurationChangeCallBack;
    private COUIShadowEdgeDrawable mShadowEdgeDrawable;
    private boolean mShouldRegisterWindowInsetsListener;
    private boolean mSkipCollapsed;
    private boolean mSkipStatusBarTransparentAndFont;
    private int mSnapStartBottom;
    private COUISpringForce mSpringForceAlpha;
    private COUISpringForce mSpringForceTranslationAndScale;
    private float mStartValueOfTranslateAnimation;
    private int mStatusBarHeight;
    private boolean mStokeEnable;
    private boolean mSupportExitBlockingAnimation;
    private final Rect mTemtRect;
    private float mTranslateHidingDuration;
    private COUIDynamicAnimation.OnAnimationEndListener mTranslationAndScaleEndListener;
    private COUISpringAnimation mTranslationAndScaleSpringAnimation;
    private COUIDynamicAnimation.OnAnimationUpdateListener mTranslationAndScaleUpdateListener;
    private boolean mUseNormalSmoothCorner;
    private boolean mWindowInsetsAnimEnable;
    private int mWindowInsetsLeft;
    private View.OnApplyWindowInsetsListener mWindowInsetsListener;
    private int mWindowInsetsTop;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    public @interface AnimationType {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface BottomSheetDialogAnimatorListener {
        void onBottomSheetDialogCollapsed();

        void onBottomSheetDialogExpanded();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface DialogOffsetListener {
        void onDialogOffsetChanged(float f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface OnAnimationListener {
        default void onDismissAnimationEnd() {
        }

        default void onDismissAnimationStart() {
        }

        default void onShowAnimationEnd() {
        }

        default void onShowAnimationStart() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface OnBackInvokedLocalListener {
        void onBackInvokedLocal();
    }

    static {
        COUIInEaseInterpolator cOUIInEaseInterpolator = new COUIInEaseInterpolator();
        SHOW_HEIGHT_ANIM_INTERPOLATOR = cOUIInEaseInterpolator;
        OUTSIDE_ALPHA_ANIM_INTERPOLATOR = new COUIEaseInterpolator();
        DISMISS_ALPHA_ANIM_INTERPOLATOR = cOUIInEaseInterpolator;
        DEBUG = COUILog.LOG_DEBUG || Log.isLoggable(TAG, 3);
    }

    public COUIBottomSheetDialog(Context context, int i) throws Resources.NotFoundException {
        super(context, resolveDialogTheme(context, i));
        this.mTemtRect = new Rect();
        this.mHandleViewHasPressAnim = true;
        this.mIsShowInDialogFragment = false;
        this.mCancelable = true;
        this.mCanceledOnTouchOutside = true;
        this.mCanPullUp = true;
        this.mCurrentSpringTotalOffset = 0;
        this.mCoordinatorLayoutMinInsetsTop = 0;
        this.mCoordinatorLayoutPaddingExtra = 0;
        this.mPeekHeight = 0;
        this.mSkipCollapsed = true;
        this.mFirstShowCollapsed = false;
        this.mCurrentParentViewTranslationY = 0.0f;
        this.mCurrentOutsideAlpha = 0.0f;
        this.mIsInterruptingAnim = false;
        this.mWindowInsetsListener = null;
        this.mPanelPullUpListener = null;
        this.mNavColor = Integer.MAX_VALUE;
        this.mWindowInsetsAnimEnable = false;
        this.mIsInWindowFloatingMode = false;
        this.mCanPerformHapticFeedback = false;
        this.mRegisterConfigurationChangeCallBack = true;
        this.mIsNeedShowKeyboard = false;
        this.mIsNeedOutsideViewAnim = true;
        this.mFocusChange = null;
        this.mIsDraggable = true;
        this.mTranslateHidingDuration = DEFAULT_TRANSLATE_HIDING_ANIMATOR_DURATION;
        this.mPanelBarView = null;
        this.mBottomSheetDialogAnimatorListener = null;
        this.mDisableSubExpand = false;
        this.mGlobalDrag = true;
        this.mPhysicsFrequency = PHYSICS_UNSET;
        this.mPhysicsDampingRatio = PHYSICS_UNSET;
        this.mAnchorView = null;
        this.mStatusBarHeight = 0;
        this.mSnapStartBottom = -1;
        this.mAppearStiffness = PHYSICS_UNSET;
        this.mAppearDampingRatio = PHYSICS_UNSET;
        this.mIsAppearSpringAnimStared = false;
        this.mShouldRegisterWindowInsetsListener = true;
        this.mSkipStatusBarTransparentAndFont = false;
        this.mFollowHandCoordinatorOnScreen = new int[2];
        this.mFollowHandRecordedPlacement = 0;
        this.mFollowHandRecordedSideVerticalMode = 0;
        this.mFollowHandAnchorRectInScreen = new Rect();
        this.mFollowHandViewLocationOnScreenTemp = new int[2];
        this.mFollowHandInvalidatePositionOut = new int[4];
        this.mFollowHandPlacementAllowedFlags = 15;
        this.mPreferWidth = -1;
        this.mOriginWidth = -1;
        this.isLargeScreenLimitMaxSize = false;
        this.mIsHandlePanel = false;
        this.mIsGestureNavigation = true;
        this.mHideDragViewHeight = 0;
        this.mFrameRate = true;
        this.mAnimationFlag = 0;
        this.mCurrentOutSideAlphaStateHidden = 0.0f;
        this.mCurrentOutSideAlphaStateShow = 0.0f;
        this.mPullUpToDismissPanelListener = new COUIBottomSheetBehavior.PullUpToDismissPanelListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.1
            @Override // com.coui.appcompat.panel.COUIBottomSheetBehavior.PullUpToDismissPanelListener
            public void onPullUpDismiss() {
                COUIBottomSheetDialog.this.dismissWithAlphaAnim();
            }
        };
        this.mIsAnimationInFirst = false;
        this.mOnAttatchStateChangeListener = null;
        this.mLastStaticState = 3;
        this.mPanelRatio = 1.0f;
        this.mStokeEnable = false;
        this.mAlwayBlur = false;
        this.mFollowHandCurrentBranch = BRANCH_FOLLOW_HAND_UNKNOWN;
        this.mManualAppearanceLightNavigationBars = false;
        this.mAppearanceLightNavigationBars = false;
        this.mComponentCallbacks = new ComponentCallbacks() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.2
            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration configuration) {
                if (COUIBottomSheetDialog.this.mRegisterConfigurationChangeCallBack) {
                    COUIBottomSheetDialog.this.updateLayoutWhileConfigChange(configuration);
                }
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
            }
        };
        this.mOnPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.30
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() throws Resources.NotFoundException {
                COUIBottomSheetDialog.this.removeOnPreDrawListener();
                COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout;
                COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                if (cOUIPanelPercentFrameLayout == null) {
                    cOUIBottomSheetDialog.doParentViewTranslationShowingAnim(0, cOUIBottomSheetDialog.getPanelShowAnimListener());
                    return true;
                }
                int contentViewHeightWithMargins = cOUIBottomSheetDialog.getContentViewHeightWithMargins();
                if (COUIBottomSheetDialog.this.mFirstShowCollapsed) {
                    contentViewHeightWithMargins = COUIBottomSheetDialog.this.mPeekHeight;
                }
                COUIPanelContentLayout cOUIPanelContentLayout = COUIBottomSheetDialog.this.mDraggableConstraintLayout;
                if ((cOUIPanelContentLayout == null || cOUIPanelContentLayout.findFocus() == null) && !COUIBottomSheetDialog.this.isFollowHand() && !COUIBottomSheetDialog.this.isFadeInCenter()) {
                    COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.setTranslationY(contentViewHeightWithMargins);
                }
                if (COUIBottomSheetDialog.this.mOutsideView != null) {
                    COUIBottomSheetDialog.this.mOutsideView.setAlpha(0.0f);
                }
                float ratio = COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getRatio();
                COUIBottomSheetDialog cOUIBottomSheetDialog2 = COUIBottomSheetDialog.this;
                if (ratio == 2.0f) {
                    cOUIBottomSheetDialog2.doParentViewTranslationShowingAnim(cOUIBottomSheetDialog2.mCoordinatorLayout.getHeight() / 2, COUIBottomSheetDialog.this.getPanelShowAnimListener());
                } else {
                    cOUIBottomSheetDialog2.doParentViewTranslationShowingAnim(0, cOUIBottomSheetDialog2.getPanelShowAnimListener());
                }
                COUIBottomSheetDialog cOUIBottomSheetDialog3 = COUIBottomSheetDialog.this;
                cOUIBottomSheetDialog3.mPanelRatio = cOUIBottomSheetDialog3.mDesignBottomSheetFrameLayout.getRatio();
                return true;
            }
        };
        COUIBackgroundBlurBuilder cOUIBackgroundBlurBuilder = new COUIBackgroundBlurBuilder(getContext());
        this.mBackgroundBlurBuilder = cOUIBackgroundBlurBuilder;
        cOUIBackgroundBlurBuilder.setOnBlurryStateChangeListener(new COUIBackgroundBlurBuilder.OnBlurryStateChangeListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.3
            @Override // com.coui.appcompat.uiutil.COUIBackgroundBlurBuilder.OnBlurryStateChangeListener
            public void onBlurryStateChanged(boolean z) {
                COUIBottomSheetDialog.this.updateBottomSheetDialogAlphaView();
                if (COUIBottomSheetDialog.this.mBlurryStateChangeListener != null) {
                    COUIBottomSheetDialog.this.mBlurryStateChangeListener.onBlurryStateChanged(z);
                }
                COUIBottomSheetDialog.this.setStrokeEffectEnable();
            }
        });
        initThemeResources(i);
        initValueResources();
        saveActivityContextToGetMultiWindowInfo(context);
        initBlurParams();
        applyBlurParams();
        if (COUIVersionUtil.getOSVersionCode() > 37) {
            this.mCornerRadius = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_round_corner_xxxxl_radius_large_16_1);
        } else {
            this.mCornerRadius = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_round_corner_xxxxl);
        }
    }

    private void addAnimationFlag(int i) {
        this.mAnimationFlag = i | this.mAnimationFlag;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOSDKViewTreeObserver() {
        if (this.mOSDKViewTreeObserver != null || this.mOutsideView == null) {
            return;
        }
        com.oplus.wrapper.view.ViewTreeObserver viewTreeObserver = new com.oplus.wrapper.view.ViewTreeObserver(this.mOutsideView.getViewTreeObserver());
        this.mOSDKViewTreeObserver = viewTreeObserver;
        viewTreeObserver.addOnComputeInternalInsetsListener(this.mOSDKComputeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void adjustResize(WindowInsets windowInsets, boolean z) {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout;
        if (!z || (cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout) == null) {
            return;
        }
        adjustResizeInternal(windowInsets, cOUIPanelPercentFrameLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void adjustResizeInternal(final WindowInsets windowInsets, final ViewGroup viewGroup) {
        if (viewGroup == null || !viewGroup.isLayoutRequested()) {
            getAdjustResizeHelper().adjustResize(getContext(), viewGroup, windowInsets, this.mCoordinatorLayout, getFocusChange());
        } else {
            viewGroup.post(new Runnable() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.11
                @Override // java.lang.Runnable
                public void run() {
                    COUIBottomSheetDialog.this.adjustResizeInternal(windowInsets, viewGroup);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animationEnd() throws Resources.NotFoundException {
        if (this.mDesignBottomSheetFrameLayout != null) {
            if (!isFollowHand() && !isFadeInCenter()) {
                this.mDesignBottomSheetFrameLayout.setTranslationY(this.mCurrentParentViewTranslationY);
            }
            if (getBehavior() != null && getBehavior().getState() == 3 && this.mCanPerformHapticFeedback) {
                this.mDesignBottomSheetFrameLayout.performHapticFeedback(14);
            }
        }
        OnAnimationListener onAnimationListener = this.mAnimationListener;
        if (onAnimationListener != null) {
            onAnimationListener.onShowAnimationEnd();
        }
        if (isFollowHand()) {
            haveEnoughSpace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animationStart() {
        if (getBehavior() != null && getBehavior().getState() == 5) {
            ((COUIBottomSheetBehavior) getBehavior()).setPanelState(this.mLastStaticState);
        }
        OnAnimationListener onAnimationListener = this.mAnimationListener;
        if (onAnimationListener != null) {
            onAnimationListener.onShowAnimationStart();
        }
    }

    private void applyAppearanceLightNavigationBars() {
        Window window;
        if (this.mManualAppearanceLightNavigationBars && (window = getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            OplusBaseLayoutParams oplusBaseLayoutParams = (OplusBaseLayoutParams) OplusTypeCastingHelper.typeCasting(OplusBaseLayoutParams.class, attributes);
            if (oplusBaseLayoutParams != null) {
                oplusBaseLayoutParams.oplusFlags |= 32768;
                window.setAttributes(attributes);
            }
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(134217728);
            window.setNavigationBarContrastEnforced(false);
            new WindowInsetsControllerCompat(window, window.getDecorView()).setAppearanceLightNavigationBars(this.mAppearanceLightNavigationBars);
        }
    }

    private void applyBlurParams() {
        COUIBackgroundBlurBuilder cOUIBackgroundBlurBuilder = this.mBackgroundBlurBuilder;
        if (cOUIBackgroundBlurBuilder == null) {
            return;
        }
        cOUIBackgroundBlurBuilder.setMixColorLight(this.mMixColorLight);
        this.mBackgroundBlurBuilder.setMixColorDark(this.mMixColorDark);
        this.mBackgroundBlurBuilder.setBlendColorLight(this.mBlendColorLight);
        this.mBackgroundBlurBuilder.setBlendColorDark(this.mBlendColorDark);
        this.mBackgroundBlurBuilder.setBlurRadius(this.mBlurRadius);
        this.mBackgroundBlurBuilder.setMode(COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(getContext()) ? 2 : 3);
    }

    private void applyFollowHandBottomCenterFromMeasuredLayout() throws Resources.NotFoundException {
        Context context;
        int iMax;
        if (this.mCoordinatorLayout == null || this.mDesignBottomSheetFrameLayout == null || (context = getContext()) == null) {
            return;
        }
        int measuredWidth = this.mCoordinatorLayout.getMeasuredWidth();
        int measuredHeight = this.mCoordinatorLayout.getMeasuredHeight();
        int measuredWidth2 = this.mDesignBottomSheetFrameLayout.getMeasuredWidth();
        int measuredHeight2 = this.mDesignBottomSheetFrameLayout.getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0 || measuredWidth2 <= 0 || measuredHeight2 <= 0) {
            return;
        }
        int iComputeFollowHandInsufficientSpaceBottomInsetPx = computeFollowHandInsufficientSpaceBottomInsetPx(context);
        syncFollowHandCoordinatorScreenTopOffset();
        View view = this.mAnchorView;
        if (view == null || !view.isAttachedToWindow()) {
            iMax = Math.max(this.mFollowHandScreenEdgeMarginPx, (measuredWidth - measuredWidth2) / 2);
        } else {
            syncFollowHandAnchorRectInScreen(this.mAnchorView);
            Rect rect = this.mFollowHandAnchorRectInScreen;
            iMax = MathUtils.clamp((((rect.left + rect.right) / 2) - this.mFollowHandCoordinatorOnScreen[0]) - (measuredWidth2 / 2), this.mFollowHandScreenEdgeMarginPx, Math.max(0, (measuredWidth - measuredWidth2) - this.mFollowHandScreenEdgeMarginPx));
        }
        applyFollowHandBottomCenterVisualPosition(iMax, this.mFollowHandRecordedPlacement == 2 ? getContext().getResources().getDimensionPixelOffset(R.dimen.coui_bottom_sheet_follow_hand_fallback_three_key_nav_gap) + this.mWindowInsetsTop : Math.max(0, (measuredHeight - iComputeFollowHandInsufficientSpaceBottomInsetPx) - measuredHeight2));
    }

    private void applyFollowHandBottomCenterVisualPosition(int i, int i2) {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout;
        if (this.mCoordinatorLayout == null || (cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout) == null) {
            return;
        }
        cOUIPanelPercentFrameLayout.setX(i);
        this.mDesignBottomSheetFrameLayout.setTranslationY(i2 - r1.getTop());
    }

    private void applyFollowHandHaveEnoughSpaceSuccess(int i) throws Resources.NotFoundException {
        this.mDesignBottomSheetFrameLayout.setTop(0);
        this.mDesignBottomSheetFrameLayout.setBottom(i);
        setElevation();
        View view = this.mOutsideView;
        if (view != null) {
            view.setAlpha(0.0f);
        }
        setCanPullUp(false);
        getBehavior().setDraggable(false);
    }

    private int applyFollowHandSideHorizontalPosition(int i, Rect rect, Rect rect2, int i2, int i3, int i4, int i5) {
        int i6 = rect2.left + i4;
        int i7 = rect2.right - i4;
        int i8 = rect.left;
        int i9 = (i8 - i6) - i3;
        int i10 = rect.right;
        return (!((i5 & 4) != 0) || i2 > i9) ? (!((i5 & 8) != 0) || i2 > (i7 - i10) - i3) ? i : Math.min(i7 - i2, i10 + i3) : Math.max(i6, (i8 - i2) - i3);
    }

    private void applyFollowHandTransparentNavigationBar() {
        if (getWindow() == null) {
            return;
        }
        setNavigationBarColor(0);
        getWindow().setNavigationBarContrastEnforced(false);
        if (this.mIsGestureNavigation) {
            return;
        }
        getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() | 512);
    }

    private void applyShadowEdgeParams() {
        if (this.mShadowEdgeDrawable == null) {
            return;
        }
        boolean zIsCOUIDarkThemeOrNightMode = COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(getContext());
        this.mShadowEdgeDrawable.setWeight(getContext().getResources().getFloat(R.dimen.weight_16_1_large));
        this.mShadowEdgeDrawable.setCornerType(2);
        this.mShadowEdgeDrawable.setIsDarkMode(zIsCOUIDarkThemeOrNightMode);
        this.mShadowEdgeDrawable.setLineAngle(0.0f);
        this.mShadowEdgeDrawable.setFadeWidthScale(1.0f);
        this.mShadowEdgeDrawable.setShadowStyle(IShadowEdgeEffect.ShadowStyle.SHADOW_STYLE_2);
        this.mShadowEdgeDrawable.setEdgeStyle(IShadowEdgeEffect.EdgeStyle.EDGE_STYLE_2);
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.mShadowEdgeDrawable;
        if (zIsCOUIDarkThemeOrNightMode) {
            cOUIShadowEdgeDrawable.setPaintBlendMode(BlendMode.SRC_OVER);
            this.mShadowEdgeDrawable.setLineWidth(getContext().getResources().getDimensionPixelSize(R.dimen.coui_panel_shadow_edge_width_dark));
            this.mShadowEdgeDrawable.setLineAlpha(SHADOW_EDGE_LINE_ALPHA_DARK);
            this.mShadowEdgeDrawable.setFadeAlpha(0.1f, 0.0f);
            return;
        }
        cOUIShadowEdgeDrawable.setPaintBlendMode(BlendMode.SRC_OVER);
        this.mShadowEdgeDrawable.setLineWidth(getContext().getResources().getDimensionPixelSize(R.dimen.coui_panel_shadow_edge_width_light));
        this.mShadowEdgeDrawable.setLineAlpha(0.8f);
        this.mShadowEdgeDrawable.setFadeAlpha(0.4f, 0.0f);
    }

    private static float[] argbToRgbaFloats(int i) {
        return new float[]{Color.red(i) / 255.0f, Color.green(i) / 255.0f, Color.blue(i) / 255.0f, Color.alpha(i) / 255.0f};
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x011a A[PHI: r6 r8
  0x011a: PHI (r6v6 int) = (r6v5 int), (r6v7 int) binds: [B:48:0x015d, B:37:0x0118] A[DONT_GENERATE, DONT_INLINE]
  0x011a: PHI (r8v30 int) = (r8v28 int), (r8v40 int) binds: [B:48:0x015d, B:37:0x0118] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void calculateFinalLocationForRecordedPlacement(android.view.View r18, int[] r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.panel.COUIBottomSheetDialog.calculateFinalLocationForRecordedPlacement(android.view.View, int[]):void");
    }

    private void calculateFinalLocationOnScreen(View view, int[] iArr) throws Resources.NotFoundException {
        View childAt;
        int iApplyFollowHandSideHorizontalPosition;
        Rect rect;
        int i;
        int i2;
        String str;
        Rect rect2;
        int i3;
        syncFollowHandCoordinatorScreenTopOffset();
        syncFollowHandAnchorRectInScreen(view);
        Rect rect3 = this.mFollowHandAnchorRectInScreen;
        View rootView = view.getRootView();
        if (!(rootView instanceof ViewGroup) || (childAt = ((ViewGroup) rootView).getChildAt(0)) == null) {
            childAt = rootView;
        }
        Rect locationRectInScreen = childAt != null ? getLocationRectInScreen(childAt) : new Rect(0, 0, getContext().getResources().getDisplayMetrics().widthPixels, getContext().getResources().getDisplayMetrics().heightPixels);
        Rect locationRectInScreen2 = getLocationRectInScreen(this.mDesignBottomSheetFrameLayout);
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        WindowInsetsCompat rootWindowInsets = ViewCompat.Api23Impl.getRootWindowInsets(rootView);
        if (rootWindowInsets != null) {
            this.mWindowInsetsTop = rootWindowInsets.getSystemWindowInsetTop();
            this.mWindowInsetsLeft = rootWindowInsets.getSystemWindowInsetLeft();
        }
        int measuredWidth = this.mDesignBottomSheetFrameLayout.getMeasuredWidth();
        int measuredHeight = this.mDesignBottomSheetFrameLayout.getMeasuredHeight();
        int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_bottom_sheet_dialog_follow_hand_margin_bottom);
        int dimensionPixelOffset2 = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_bottom_sheet_dialog_follow_hand_margin_left);
        int i4 = locationRectInScreen.right - measuredWidth;
        Rect rect4 = this.mFollowHandAnchorRectInScreen;
        int iNormalizePoints = normalizePoints(((rect4.left + rect4.right) / 2) - (measuredWidth / 2), i4);
        int i5 = this.mFollowHandScreenEdgeMarginPx;
        if (iNormalizePoints <= i5) {
            iApplyFollowHandSideHorizontalPosition = i5;
        } else {
            int i6 = iNormalizePoints + measuredWidth + i5;
            int i7 = locationRectInScreen.right;
            if (i6 >= i7) {
                iNormalizePoints = (i7 - i5) - measuredWidth;
            }
            iApplyFollowHandSideHorizontalPosition = iNormalizePoints;
        }
        int navigationBarHeight = COUINavigationBarUtil.getNavigationBarHeight(getContext());
        int iMax = Math.max(this.mStatusBarHeight, this.mWindowInsetsTop);
        int iMax2 = Math.max(0, (iMax + dimensionPixelOffset) - this.mFollowHandCoordinatorOnScreen[1]);
        int i8 = locationRectInScreen.bottom;
        int i9 = (((i8 - measuredHeight) - this.mFollowHandCoordinatorOnScreen[1]) - navigationBarHeight) - dimensionPixelOffset;
        int iResolveFollowHandVerticalY = resolveFollowHandVerticalY(i8, measuredHeight, navigationBarHeight, iMax, dimensionPixelOffset, iMax2, i9);
        if ((this.mFollowHandPlacementAllowedFlags & 12) == 0 || !(BRANCH_FOLLOW_HAND_SIDE_ANCHOR.equals(this.mFollowHandCurrentBranch) || BRANCH_FOLLOW_HAND_SIDE_CLAMP_OVERFLOW.equals(this.mFollowHandCurrentBranch))) {
            rect = locationRectInScreen;
            i = measuredWidth;
            i2 = dimensionPixelOffset2;
            str = BRANCH_FOLLOW_HAND_SIDE_CLAMP_OVERFLOW;
            rect2 = rect3;
            i3 = i9;
        } else {
            int i10 = this.mFollowHandScreenEdgeMarginPx;
            int i11 = this.mFollowHandPlacementAllowedFlags;
            rect = locationRectInScreen;
            str = BRANCH_FOLLOW_HAND_SIDE_CLAMP_OVERFLOW;
            rect2 = rect3;
            i3 = i9;
            iApplyFollowHandSideHorizontalPosition = applyFollowHandSideHorizontalPosition(iApplyFollowHandSideHorizontalPosition, rect2, rect, measuredWidth, dimensionPixelOffset2, i10, i11);
            i = measuredWidth;
            i2 = dimensionPixelOffset2;
        }
        int iClassifyFollowHandPlacement = classifyFollowHandPlacement(i, rect2, rect, i2, this.mFollowHandScreenEdgeMarginPx, this.mFollowHandPlacementAllowedFlags);
        boolean zEquals = str.equals(this.mFollowHandCurrentBranch);
        int i12 = iApplyFollowHandSideHorizontalPosition - this.mFollowHandCoordinatorOnScreen[0];
        if (DEBUG) {
            StringBuilder sb = new StringBuilder("calculateFinalLocationInScreen: \n anchorViewLocationRect = ");
            sb.append(rect2);
            sb.append(", \n anchorContentViewLocationRect = ");
            sb.append(rect);
            sb.append(", \n dialogViewLocalRect = ");
            sb.append(locationRectInScreen2);
            sb.append("\n -> final : x = ");
            sb.append(i12);
            sb.append(", y = ");
            RectList$$ExternalSyntheticOutline0.m(iResolveFollowHandVerticalY, iClassifyFollowHandPlacement, ", placement=", ", sideVertMode=", sb);
            sb.append(zEquals ? 1 : 0);
            sb.append("\n -> insetTop: ");
            sb.append(this.mWindowInsetsTop);
            sb.append(" maxY: ");
            sb.append(i3);
            Log.d(TAG, sb.toString());
        }
        iArr[0] = i12;
        iArr[1] = iResolveFollowHandVerticalY;
        iArr[2] = iClassifyFollowHandPlacement;
        iArr[3] = zEquals ? 1 : 0;
    }

    private void cancelAnim(Animator animator) {
        if (animator == null || !animator.isRunning()) {
            return;
        }
        animator.end();
    }

    private void centerFollowHandPanelOnScreen() {
        View view = this.mCoordinatorLayout;
        if (view == null || this.mDesignBottomSheetFrameLayout == null) {
            return;
        }
        int measuredHeight = view.getMeasuredHeight();
        int measuredHeight2 = this.mDesignBottomSheetFrameLayout.getMeasuredHeight();
        if (measuredHeight <= 0 || measuredHeight2 <= 0) {
            return;
        }
        this.mDesignBottomSheetFrameLayout.setY(Math.max(0, (measuredHeight - measuredHeight2) / 2));
        this.mDesignBottomSheetFrameLayout.setTranslationX(0.0f);
    }

    private void checkInitState() {
        if (this.mContainerFrameLayout == null) {
            Path$$ExternalSyntheticBUOutline0.m("container can not be null");
            return;
        }
        if (this.mCoordinatorLayout == null) {
            Path$$ExternalSyntheticBUOutline0.m("coordinator can not be null");
        } else if (this.mOutsideView == null) {
            Path$$ExternalSyntheticBUOutline0.m("panel_outside can not be null");
        } else {
            if (this.mDesignBottomSheetFrameLayout != null) {
                return;
            }
            Path$$ExternalSyntheticBUOutline0.m("design_bottom_sheet can not be null");
        }
    }

    private int classifyFollowHandPlacement(int i, Rect rect, Rect rect2, int i2, int i3, int i4) {
        if (BRANCH_FOLLOW_HAND_BELOW_ANCHOR.equals(this.mFollowHandCurrentBranch)) {
            return 1;
        }
        if (BRANCH_FOLLOW_HAND_ABOVE_ANCHOR.equals(this.mFollowHandCurrentBranch)) {
            return 2;
        }
        boolean z = (i4 & 4) != 0;
        boolean z2 = (i4 & 8) != 0;
        if (!z && !z2) {
            return 1;
        }
        int i5 = rect2.left + i3;
        int i6 = rect2.right - i3;
        int i7 = (rect.left - i5) - i2;
        int i8 = (i6 - rect.right) - i2;
        if (z && i <= i7) {
            return 3;
        }
        if (!z2 || i > i8) {
            return z ? 3 : 1;
        }
        return 4;
    }

    private void clearAppearanceLightNavigationBars() {
        Window window;
        if (this.mManualAppearanceLightNavigationBars && (window = getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            OplusBaseLayoutParams oplusBaseLayoutParams = (OplusBaseLayoutParams) OplusTypeCastingHelper.typeCasting(OplusBaseLayoutParams.class, attributes);
            if (oplusBaseLayoutParams != null) {
                oplusBaseLayoutParams.oplusFlags &= -32769;
                window.setAttributes(attributes);
            }
        }
    }

    private void clearFollowHandRecordedPlacement() {
        this.mFollowHandRecordedPlacement = 0;
        this.mFollowHandRecordedSideVerticalMode = 0;
    }

    private int computeFollowHandInsufficientSpaceBottomInsetPx(Context context) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.coui_bottom_sheet_follow_hand_fallback_screen_bottom);
        int dimensionPixelOffset2 = resources.getDimensionPixelOffset(R.dimen.coui_bottom_sheet_follow_hand_fallback_three_key_nav_gap);
        int followHandFallbackNavigationBottomInsetPx = getFollowHandFallbackNavigationBottomInsetPx();
        return followHandFallbackNavigationBottomInsetPx <= dimensionPixelOffset ? dimensionPixelOffset - followHandFallbackNavigationBottomInsetPx : dimensionPixelOffset2;
    }

    public static COUISpringAnimation createContentChangeSpringAnimation() {
        FloatValueHolder floatValueHolder = new FloatValueHolder(0.0f);
        COUISpringAnimation spring = new COUISpringAnimation(floatValueHolder).setSpring(ChildHelper$$ExternalSyntheticOutline0.m(0.0f, 0.4f));
        spring.setMinimumVisibleChange(SPRING_ANIM_CONTENT_CHANGE_MINIMUM_VISIBLE_CHANGE);
        return spring;
    }

    private ValueAnimator createNavigationColorAnimation(int i) {
        if (COUINavigationBarUtil.isNavigationBarShow(getContext()) && getWindow() != null) {
            final Window window = getWindow();
            int navigationBarColor = window.getNavigationBarColor();
            if (Color.alpha(i) == 0) {
                i = Color.argb(1, Color.red(i), Color.green(i), Color.blue(i));
            }
            if (navigationBarColor != i) {
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(navigationBarColor), Integer.valueOf(i));
                valueAnimatorOfObject.setDuration(200L);
                valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.28
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        window.setNavigationBarColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                    }
                });
                return valueAnimatorOfObject;
            }
        }
        return null;
    }

    private ValueAnimator createOutsideAlphaAnimation(final boolean z, float f, PathInterpolator pathInterpolator) {
        final float f2 = this.mCurrentOutsideAlpha;
        final float f3 = z ? 1.0f : 0.0f;
        if (f2 == f3) {
            COUILog.w(TAG, "StartAlphaValue == endAlphaValue, No need to perform transparency animation anymore");
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f3);
        valueAnimatorOfFloat.setDuration((long) f);
        valueAnimatorOfFloat.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.26
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f4 = f2;
                float f5 = f3;
                COUIBottomSheetDialog.this.outsideAlphaChange(f4 != f5 ? (fFloatValue - f4) / (f5 - f4) : 0.0f, z);
            }
        });
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.27
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout != null && COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getAlpha() == 0.0f) {
                    COUIBottomSheetDialog.this.setAlphaViewAlpha(1.0f);
                }
                COUIBottomSheetDialog.this.mIsNeedShowKeyboard = false;
            }
        });
        return valueAnimatorOfFloat;
    }

    private void createPanelConstraintLayout() {
        COUIPanelContentLayout cOUIPanelContentLayout = (COUIPanelContentLayout) getLayoutInflater().inflate(this.mIsInTinyScreen ? R.layout.coui_panel_view_layout_tiny : R.layout.coui_panel_view_layout, (ViewGroup) null);
        Drawable drawable = this.mPanelDragViewDrawable;
        if (drawable != null) {
            drawable.setTint(this.mPanelDragViewDrawableTintColor);
            cOUIPanelContentLayout.setDragViewDrawable(this.mPanelDragViewDrawable);
        }
        if (this.mHandleViewHasPressAnim) {
            cOUIPanelContentLayout.setDragViewPressAnim(true);
        }
        WindowInsets windowInsets = this.mApplyWindowInsets;
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        cOUIPanelContentLayout.setNavigationMargin(null, windowInsets, cOUIPanelPercentFrameLayout != null && cOUIPanelPercentFrameLayout.getRatio() == 1.0f, this.mCouiPanelEdgeToEdgeEnable);
        this.mDraggableConstraintLayout = cOUIPanelContentLayout;
        if (this.mIsHandlePanel) {
            return;
        }
        hideDragView();
    }

    private ValueAnimator createPanelTranslateAnimation(float f, float f2, float f3, PathInterpolator pathInterpolator) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration((long) f3);
        valueAnimatorOfFloat.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.21
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUIBottomSheetDialog.this.translateUpdate(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        setFrameRate(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissWithAlphaAnim() {
        this.mIsEntering = false;
        this.mIsRevertAnimationFromSettlingAnimation = false;
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.14
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                COUIBottomSheetDialog.this.mCurrentOutSideAlphaStateHidden = 0.0f;
                super.onAnimationCancel(animator);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (COUIBottomSheetDialog.this.mBottomSheetDialogAnimatorListener != null) {
                    COUIBottomSheetDialog.this.mBottomSheetDialogAnimatorListener.onBottomSheetDialogCollapsed();
                }
                COUIBottomSheetDialog.this.mCurrentOutSideAlphaStateHidden = 0.0f;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUIBottomSheetDialog.this.mIsExecutingDismissAnim = true;
                if (COUIBottomSheetDialog.this.mAnimationListener != null) {
                    COUIBottomSheetDialog.this.mAnimationListener.onDismissAnimationStart();
                }
                super.onAnimationStart(animator);
            }
        };
        stopCurrentRunningViewTranslationAnim();
        this.mCurrentOutSideAlphaStateHidden = this.mCurrentOutsideAlpha;
        resetAnimationFlag();
        addAnimationFlag(2);
        doAlphaSpringAnimaion(animatorListenerAdapter);
    }

    private void dismissWithInterruptibleAnim() {
        doParentViewTranslationHidingAnim(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.13
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                COUIBottomSheetDialog.this.mIsExecutingDismissAnim = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (COUIBottomSheetDialog.this.mBottomSheetDialogAnimatorListener != null) {
                    COUIBottomSheetDialog.this.mBottomSheetDialogAnimatorListener.onBottomSheetDialogCollapsed();
                }
                COUIBottomSheetDialog.this.mIsExecutingDismissAnim = false;
                COUIBottomSheetDialog.this.superDismiss();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                COUIBottomSheetDialog.this.mIsExecutingDismissAnim = true;
                if (COUIBottomSheetDialog.this.mAnimationListener != null) {
                    COUIBottomSheetDialog.this.mAnimationListener.onDismissAnimationStart();
                }
            }
        });
    }

    private void doAlphaSpringAnimaion(final Animator.AnimatorListener animatorListener) {
        View view;
        if (this.mAlphaSpringAnimation == null) {
            this.mAlphaSpringAnimation = new COUISpringAnimation(new FloatValueHolder());
            COUISpringForce cOUISpringForce = new COUISpringForce();
            this.mSpringForceAlpha = cOUISpringForce;
            cOUISpringForce.setBounce(0.0f);
            this.mAlphaSpringAnimation.setSpring(this.mSpringForceAlpha);
        }
        COUISpringAnimation cOUISpringAnimation = this.mAlphaSpringAnimation;
        if (cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.cancel();
        }
        if (hasAnimationFlag(2)) {
            if (isFadeInCenter()) {
                boolean z = this.mIsEntering;
                COUISpringForce cOUISpringForce2 = this.mSpringForceAlpha;
                if (z) {
                    cOUISpringForce2.setResponse(0.25f);
                } else {
                    cOUISpringForce2.setResponse(0.18f);
                }
            } else {
                this.mSpringForceAlpha.setResponse(getTranslationResponse());
            }
        }
        if (animatorListener != null) {
            this.mAlphaSpringAnimation.removeEndListener(this.mAlphaSpringEndListener);
            COUIDynamicAnimation.OnAnimationEndListener onAnimationEndListener = new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.17
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
                public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f, float f2) {
                    Animator.AnimatorListener animatorListener2 = animatorListener;
                    if (z2) {
                        animatorListener2.onAnimationCancel(null);
                    } else {
                        animatorListener2.onAnimationEnd(null);
                    }
                    COUIBottomSheetDialog.this.mAlphaSpringAnimation.removeEndListener(COUIBottomSheetDialog.this.mAlphaSpringEndListener);
                    COUIBottomSheetDialog.this.mAlphaSpringAnimation.removeUpdateListener(COUIBottomSheetDialog.this.mAlphaSpringUpdateListener);
                }
            };
            this.mAlphaSpringEndListener = onAnimationEndListener;
            this.mAlphaSpringAnimation.addEndListener(onAnimationEndListener);
            animatorListener.onAnimationStart(null);
        }
        this.mAlphaSpringAnimation.removeUpdateListener(this.mAlphaSpringUpdateListener);
        this.mAlphaSpringUpdateListener = new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.18
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
            public void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                float fMax = COUIBottomSheetDialog.this.mEndValueOfTranslateAnimation != COUIBottomSheetDialog.this.mStartValueOfTranslateAnimation ? (f - COUIBottomSheetDialog.this.mStartValueOfTranslateAnimation) / (COUIBottomSheetDialog.this.mEndValueOfTranslateAnimation - COUIBottomSheetDialog.this.mStartValueOfTranslateAnimation) : 0.0f;
                if (COUIBottomSheetDialog.this.hasAnimationFlag(2)) {
                    COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                    cOUIBottomSheetDialog.outsideAlphaChange(fMax, cOUIBottomSheetDialog.mIsEntering);
                }
                if (!COUIBottomSheetDialog.this.hasAnimationFlag(8) || COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout == null) {
                    return;
                }
                COUIBottomSheetDialog cOUIBottomSheetDialog2 = COUIBottomSheetDialog.this;
                if (!cOUIBottomSheetDialog2.mIsEntering) {
                    fMax = Math.max(0.0f, 1.0f - fMax);
                }
                cOUIBottomSheetDialog2.setAlphaViewAlpha(fMax);
            }
        };
        if (!this.mIsEntering && isFollowHand()) {
            ShadowUtils.clearShadow(this.mDesignBottomSheetFrameLayout);
        }
        this.mAlphaSpringAnimation.removeEndListener(this.mAlphaSpringEndListener);
        COUIDynamicAnimation.OnAnimationEndListener onAnimationEndListener2 = new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.19
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f, float f2) {
                if (z2 && COUIBottomSheetDialog.this.hasAnimationFlag(8) && COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout != null) {
                    COUIBottomSheetDialog.this.setAlphaViewAlpha(COUIBottomSheetDialog.this.mIsEntering ? 1.0f : 0.0f);
                }
                COUIBottomSheetDialog.this.mAlphaSpringAnimation.removeEndListener(this);
            }
        };
        this.mAlphaSpringEndListener = onAnimationEndListener2;
        this.mAlphaSpringAnimation.addEndListener(onAnimationEndListener2);
        if (!this.mIsRevertAnimationFromSettlingAnimation || (view = this.mOutsideView) == null) {
            this.mCurrentOutSideAlphaStateShow = 0.0f;
        } else {
            this.mCurrentOutSideAlphaStateShow = view.getAlpha();
        }
        this.mAlphaSpringAnimation.addUpdateListener(this.mAlphaSpringUpdateListener);
        this.mAlphaSpringAnimation.setStartValue(this.mStartValueOfTranslateAnimation);
        this.mAlphaSpringAnimation.animateToFinalPosition(this.mEndValueOfTranslateAnimation);
    }

    private void doBlur() throws ClassNotFoundException {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout == null) {
            Log.e(TAG, "doBlur mDesignBottomSheetFrameLayout == null");
            return;
        }
        if (!cOUIPanelPercentFrameLayout.isAttachedToWindow()) {
            this.mDesignBottomSheetFrameLayout.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.7
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) throws ClassNotFoundException {
                    COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                    cOUIBottomSheetDialog.setShadowEdgeDrawableCallback(cOUIBottomSheetDialog.mDesignBottomSheetFrameLayout);
                    COUIBottomSheetDialog.this.doBlurInternal();
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                    Log.d(COUIBottomSheetDialog.TAG, "mDesignBottomSheetFrameLayout onViewDetachedFromWindow");
                    COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.removeOnAttachStateChangeListener(this);
                    COUIBottomSheetDialog.this.setShadowEdgeDrawableCallback(null);
                }
            });
            return;
        }
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.mShadowEdgeDrawable;
        if (cOUIShadowEdgeDrawable != null) {
            cOUIShadowEdgeDrawable.setCallback(this.mDesignBottomSheetFrameLayout);
        }
        doBlurInternal();
    }

    private void doFeedbackAnimation(View view) {
        if (view == null) {
            return;
        }
        if (this.mDisableFastCloseFeedbackSpring == null || this.mFeedBackView != view) {
            this.mFeedBackView = view;
            SpringSystem springSystemCreate = SpringSystem.create();
            Spring spring = new Spring(springSystemCreate);
            springSystemCreate.registerSpring(spring);
            this.mDisableFastCloseFeedbackSpring = spring;
            spring.setSpringConfig(SpringConfig.fromBouncinessAndSpeed(THREE_POINT_EIGHT, TWENTY));
            this.mDisableFastCloseFeedbackSpring.addListener(new SpringListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.29
                @Override // com.facebook.rebound.SpringListener
                public void onSpringActivate(Spring spring2) {
                }

                @Override // com.facebook.rebound.SpringListener
                public void onSpringAtRest(Spring spring2) {
                }

                @Override // com.facebook.rebound.SpringListener
                public void onSpringEndStateChange(Spring spring2) {
                }

                @Override // com.facebook.rebound.SpringListener
                public void onSpringUpdate(Spring spring2) {
                    if (COUIBottomSheetDialog.this.mDisableFastCloseFeedbackSpring == null || COUIBottomSheetDialog.this.mFeedBackView == null) {
                        return;
                    }
                    int currentValue = (int) spring2.getCurrentValue();
                    if (currentValue >= 100) {
                        COUIBottomSheetDialog.this.mDisableFastCloseFeedbackSpring.setEndValue(0.0d);
                    }
                    COUIBottomSheetDialog.this.mFeedBackView.setTranslationY(currentValue);
                }
            });
        }
        this.mDisableFastCloseFeedbackSpring.setEndValue(100.0d);
    }

    private void doParentViewTranslationHidingAnim(Animator.AnimatorListener animatorListener) {
        if (reversalAnimation(animatorListener, false)) {
            this.mIsExecutingDismissAnim = true;
            return;
        }
        this.mIsEntering = false;
        stopCurrentRunningViewTranslationAnim();
        resetAnimationFlag();
        if (getDialogMaxHeight() == 0) {
            Log.d(TAG, "doParentViewTranslationHidingAnim return directly for dialogMaxHeight is 0, but call superDismiss");
            superDismiss();
            return;
        }
        this.mPanelViewTranslationAnimationSet = new AnimatorSet();
        if (this.mIsInTinyScreen) {
            this.mStartValueOfTranslateAnimation = (int) this.mCurrentParentViewTranslationY;
            float translationDistance = getTranslationDistance();
            this.mEndValueOfTranslateAnimation = translationDistance;
            startReleaseAnimInTinyScreen(this.mStartValueOfTranslateAnimation, translationDistance, this.mTranslateHidingDuration, animatorListener);
            return;
        }
        if (isFollowHand()) {
            setDefaultSpringStartEndValue();
            if (this.mDesignBottomSheetFrameLayout.getAlpha() != 1.0f) {
                setAlphaViewAlpha(1.0f);
            }
            if (haveEnoughSpace()) {
                addAnimationFlag(8);
                addAnimationFlag(4);
            } else {
                addAnimationFlag(8);
                addAnimationFlag(2);
                addAnimationFlag(4);
            }
        } else if (isFadeInCenter()) {
            addAnimationFlag(4);
            addAnimationFlag(2);
            addAnimationFlag(8);
            setDefaultSpringStartEndValue();
        } else {
            addAnimationFlag(1);
            addAnimationFlag(2);
            this.mStartValueOfTranslateAnimation = (int) this.mCurrentParentViewTranslationY;
            this.mEndValueOfTranslateAnimation = getTranslationDistance();
        }
        this.mIsAnimationInFirst = false;
        doTranslationAndScaleSpringAnimaion(animatorListener);
        doAlphaSpringAnimaion(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doParentViewTranslationShowingAnim(int i, Animator.AnimatorListener animatorListener) throws Resources.NotFoundException {
        this.mCurrentOutSideAlphaStateShow = 0.0f;
        if (reversalAnimation(animatorListener, true)) {
            this.mIsExecutingDismissAnim = false;
            return;
        }
        if (((COUIBottomSheetBehavior) getBehavior()).isPanelHeightChangeAnimRunning()) {
            this.mIsRevertAnimationFromSettlingAnimation = true;
            ((COUIBottomSheetBehavior) getBehavior()).stopSettlingAnimationIfRunning();
            this.mIsExecutingDismissAnim = false;
        }
        stopCurrentRunningViewTranslationAnim();
        resetAnimationFlag();
        if (getDialogMaxHeight() == 0) {
            Log.d(TAG, "doParentViewTranslationShowingAnim return directly for dialogMaxHeight is 0");
            return;
        }
        this.mIsEntering = true;
        this.mPanelViewTranslationAnimationSet = new AnimatorSet();
        if (this.mIsInTinyScreen) {
            startShowingAnimInTinyScreen(i, animatorListener);
            return;
        }
        if (isFollowHand()) {
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
            if (cOUIPanelPercentFrameLayout != null) {
                if (cOUIPanelPercentFrameLayout.getAlpha() != 0.0f) {
                    setAlphaViewAlpha(0.0f);
                    this.mDesignBottomSheetFrameLayout.setScaleX(0.8f);
                    this.mDesignBottomSheetFrameLayout.setScaleY(0.8f);
                }
                this.mDesignBottomSheetFrameLayout.setHasAnchor(true);
            }
            setDefaultSpringStartEndValue();
            scheduleFollowHandShowingAnimAfterLayoutStable(animatorListener);
            return;
        }
        boolean zIsFadeInCenter = isFadeInCenter();
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout2 = this.mDesignBottomSheetFrameLayout;
        if (zIsFadeInCenter) {
            if (cOUIPanelPercentFrameLayout2 != null) {
                setAlphaViewAlpha(0.0f);
                this.mDesignBottomSheetFrameLayout.setScaleX(0.8f);
                this.mDesignBottomSheetFrameLayout.setScaleY(0.8f);
            }
            addAnimationFlag(4);
            addAnimationFlag(2);
            addAnimationFlag(8);
            setDefaultSpringStartEndValue();
        } else {
            if (cOUIPanelPercentFrameLayout2 != null) {
                setAlphaViewAlpha(1.0f);
                this.mDesignBottomSheetFrameLayout.setScaleX(1.0f);
                this.mDesignBottomSheetFrameLayout.setScaleY(1.0f);
            }
            addAnimationFlag(1);
            addAnimationFlag(2);
            this.mStartValueOfTranslateAnimation = getTranslationDistance();
            this.mEndValueOfTranslateAnimation = 0.0f;
            if (this.mIsRevertAnimationFromSettlingAnimation) {
                this.mStartValueOfTranslateAnimation = this.mDesignBottomSheetFrameLayout.getTop();
            }
        }
        this.mIsAnimationInFirst = true;
        doTranslationAndScaleSpringAnimaion(animatorListener);
        doAlphaSpringAnimaion(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSpringBackReboundAnim(final int i) {
        SpringSystem springSystemCreate = SpringSystem.create();
        Spring spring = new Spring(springSystemCreate);
        springSystemCreate.registerSpring(spring);
        this.mPanelSpringBackAnim = spring;
        spring.setSpringConfig(SpringConfig.fromBouncinessAndSpeed(6.0d, 42.0d));
        this.mCurrentSpringTotalOffset = 0;
        this.mPanelSpringBackAnim.addListener(new SpringListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.33
            @Override // com.facebook.rebound.SpringListener
            public void onSpringActivate(Spring spring2) {
            }

            @Override // com.facebook.rebound.SpringListener
            public void onSpringAtRest(Spring spring2) {
                if ((COUIBottomSheetDialog.this.getBehavior() instanceof COUIBottomSheetBehavior) && COUIBottomSheetDialog.this.mPulledUpView != null) {
                    COUIBottomSheetDialog.this.mParentViewPaddingBottom = 0;
                    COUIBottomSheetDialog.this.setPulledUpViewPaddingBottom(0);
                    ((COUIBottomSheetBehavior) COUIBottomSheetDialog.this.getBehavior()).setStateInternal(3);
                }
                COUIBottomSheetDialog.this.setCanPullUp(true);
            }

            @Override // com.facebook.rebound.SpringListener
            public void onSpringEndStateChange(Spring spring2) {
            }

            @Override // com.facebook.rebound.SpringListener
            public void onSpringUpdate(Spring spring2) {
                if (COUIBottomSheetDialog.this.mPanelSpringBackAnim == null || COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout == null) {
                    return;
                }
                if (spring2.mWasAtRest && spring2.getVelocity() == 0.0d) {
                    COUIBottomSheetDialog.this.mPanelSpringBackAnim.setAtRest();
                    return;
                }
                int currentValue = (int) spring2.getCurrentValue();
                COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.offsetTopAndBottom(currentValue - COUIBottomSheetDialog.this.mCurrentSpringTotalOffset);
                COUIBottomSheetDialog.this.mCurrentSpringTotalOffset = currentValue;
                COUIBottomSheetDialog.this.setPulledUpViewPaddingBottom(i - currentValue);
            }
        });
        this.mPanelSpringBackAnim.setEndValue(i);
    }

    private void doTranslationAndScaleSpringAnimaion(final Animator.AnimatorListener animatorListener) {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout;
        initTranslationAndScaleSpringAnimation();
        COUISpringAnimation cOUISpringAnimation = this.mTranslationAndScaleSpringAnimation;
        if (cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.cancel();
        }
        if (hasAnimationFlag(1)) {
            this.mSpringForceTranslationAndScale.setResponse(getTranslationResponse());
        } else if (hasAnimationFlag(4)) {
            boolean z = this.mIsEntering;
            COUISpringForce cOUISpringForce = this.mSpringForceTranslationAndScale;
            if (z) {
                cOUISpringForce.setResponse(0.25f);
            } else {
                cOUISpringForce.setResponse(0.25f);
            }
        }
        this.mTranslationAndScaleSpringAnimation.removeEndListener(this.mTranslationAndScaleEndListener);
        COUIDynamicAnimation.OnAnimationEndListener onAnimationEndListener = new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.15
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f, float f2) {
                Animator.AnimatorListener animatorListener2 = animatorListener;
                if (z2) {
                    animatorListener2.onAnimationCancel(null);
                } else {
                    animatorListener2.onAnimationEnd(null);
                }
                COUIBottomSheetDialog.this.mTranslationAndScaleSpringAnimation.removeEndListener(COUIBottomSheetDialog.this.mTranslationAndScaleEndListener);
                COUIBottomSheetDialog.this.mTranslationAndScaleSpringAnimation.removeUpdateListener(COUIBottomSheetDialog.this.mTranslationAndScaleUpdateListener);
                if (COUIBottomSheetDialog.this.mAlphaSpringAnimation == null || !COUIBottomSheetDialog.this.mAlphaSpringAnimation.mRunning) {
                    return;
                }
                COUIBottomSheetDialog.this.mAlphaSpringAnimation.cancelComplete();
            }
        };
        this.mTranslationAndScaleEndListener = onAnimationEndListener;
        this.mTranslationAndScaleSpringAnimation.addEndListener(onAnimationEndListener);
        animatorListener.onAnimationStart(null);
        this.mTranslationAndScaleSpringAnimation.removeUpdateListener(this.mTranslationAndScaleUpdateListener);
        this.mTranslationAndScaleUpdateListener = new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.16
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
            public void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                float f3 = COUIBottomSheetDialog.this.mEndValueOfTranslateAnimation != COUIBottomSheetDialog.this.mStartValueOfTranslateAnimation ? (f - COUIBottomSheetDialog.this.mStartValueOfTranslateAnimation) / (COUIBottomSheetDialog.this.mEndValueOfTranslateAnimation - COUIBottomSheetDialog.this.mStartValueOfTranslateAnimation) : 0.0f;
                if (COUIBottomSheetDialog.this.hasAnimationFlag(1)) {
                    COUIBottomSheetDialog.this.translateUpdate(f);
                }
                if (!COUIBottomSheetDialog.this.hasAnimationFlag(4) || COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout == null) {
                    return;
                }
                float fM = COUIBottomSheetDialog.this.mIsEntering ? (f3 * 0.2f) + 0.8f : DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, f3, 0.2f, 0.8f);
                COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.setScaleX(fM);
                COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.setScaleY(fM);
            }
        };
        if (!this.mSupportExitBlockingAnimation && (cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout) != null && cOUIPanelPercentFrameLayout.getRatio() != 2.0f) {
            boolean z2 = this.mIsEntering;
            COUISpringAnimation cOUISpringAnimation2 = this.mTranslationAndScaleSpringAnimation;
            if (z2) {
                cOUISpringAnimation2.setMinimumVisibleChange(1.0f);
            } else {
                cOUISpringAnimation2.setMinimumVisibleChange(DEFAULT_MINIMUM_VISIBLE_CHANGE_DISMISS);
            }
        }
        this.mTranslationAndScaleSpringAnimation.addUpdateListener(this.mTranslationAndScaleUpdateListener);
        setFrameRate(this.mTranslationAndScaleSpringAnimation);
        this.mTranslationAndScaleSpringAnimation.setStartValue(this.mStartValueOfTranslateAnimation);
        boolean z3 = this.mIsEntering;
        float f = this.mEndValueOfTranslateAnimation;
        if (!z3) {
            f += 1.0f;
        }
        this.mTranslationAndScaleSpringAnimation.animateToFinalPosition(f);
    }

    private void enforceChangeScreenWidth() {
        if (this.mPreferWidth == -1) {
            return;
        }
        try {
            Resources resources = getContext().getResources();
            Configuration configuration = resources.getConfiguration();
            this.mOriginWidth = configuration.screenWidthDp;
            configuration.screenWidthDp = this.mPreferWidth;
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            Log.d(TAG, "enforceChangeScreenWidth : OriginWidth=" + this.mOriginWidth + " ,PreferWidth:" + this.mPreferWidth);
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
            if (cOUIPanelPercentFrameLayout != null) {
                cOUIPanelPercentFrameLayout.setPreferWidth(this.mPreferWidth);
            }
        } catch (Exception unused) {
            Log.d(TAG, "enforceChangeScreenWidth : failed to updateConfiguration");
        }
    }

    private void ensureDraggableContentLayout() {
        if (this.mDraggableConstraintLayout == null) {
            createPanelConstraintLayout();
        }
    }

    private void fillAnchorActualDisplayRectInScreen(View view, Rect rect) {
        float width = view.getWidth() > 0 ? view.getWidth() : view.getMeasuredWidth();
        float height = view.getHeight() > 0 ? view.getHeight() : view.getMeasuredHeight();
        if (width <= 0.0f || height <= 0.0f) {
            rect.setEmpty();
            return;
        }
        float scaleX = 1.0f;
        View view2 = view;
        float scaleY = 1.0f;
        while (view2 != null) {
            scaleX *= view2.getScaleX();
            scaleY *= view2.getScaleY();
            Object parent = view2.getParent();
            view2 = parent instanceof View ? (View) parent : null;
        }
        view.getLocationOnScreen(this.mFollowHandViewLocationOnScreenTemp);
        int[] iArr = this.mFollowHandViewLocationOnScreenTemp;
        int i = iArr[0];
        int i2 = iArr[1];
        rect.set(i, i2, Math.round(width * scaleX) + i, Math.round(height * scaleY) + i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getContentViewHeightWithMargins() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout == null) {
            return 0;
        }
        return COUIViewMarginUtil.getMargin(this.mDesignBottomSheetFrameLayout, 3) + cOUIPanelPercentFrameLayout.getMeasuredHeight();
    }

    private boolean getFocusChange() {
        Boolean bool = this.mFocusChange;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    private int getFollowHandFallbackNavigationBottomInsetPx() {
        View decorView;
        WindowInsets rootWindowInsets = this.mApplyWindowInsets;
        if (rootWindowInsets == null && getWindow() != null && (decorView = getWindow().getDecorView()) != null) {
            rootWindowInsets = decorView.getRootWindowInsets();
        }
        if (rootWindowInsets == null) {
            return 0;
        }
        return rootWindowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom;
    }

    private Rect getLocationRectInScreen(View view) {
        view.getLocationOnScreen(this.mFollowHandViewLocationOnScreenTemp);
        int[] iArr = this.mFollowHandViewLocationOnScreenTemp;
        int i = iArr[0];
        return new Rect(i, iArr[1], view.getMeasuredWidth() + i, view.getMeasuredHeight() + this.mFollowHandViewLocationOnScreenTemp[1]);
    }

    private int getNavColor() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout;
        int i = this.mNavColor;
        return i != Integer.MAX_VALUE ? i : (this.mIsHandlePanel || ((cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout) != null && cOUIPanelPercentFrameLayout.getRatio() == 1.0f)) ? this.mPanelBackgroundTintColor : this.mColorMask;
    }

    private Drawable getNavigationDrawable(int i) {
        if (this.mGradientDrawable == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            this.mGradientDrawable = gradientDrawable;
            gradientDrawable.setShape(0);
            this.mGradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        }
        this.mGradientDrawable.setColors(new int[]{i, getSpecifiedTransparencyColor(i, 0.6f), 0}, new float[]{0.0f, 0.6f, 1.0f});
        GradientDrawable gradientDrawable2 = this.mGradientDrawable;
        return new LayerDrawable(new Drawable[]{gradientDrawable2, gradientDrawable2});
    }

    private COUIPanelPullUpListener getPanelPullUpListener() {
        return new COUIPanelPullUpListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.32
            private int mLastPosition = -1;

            @Override // com.coui.appcompat.panel.COUIPanelPullUpListener
            public void onCancel() {
                COUIBottomSheetDialog.this.setPulledUpViewPaddingBottom(0);
            }

            @Override // com.coui.appcompat.panel.COUIPanelPullUpListener
            public int onDragging(int i, int i2) {
                if (COUIBottomSheetDialog.this.mPanelSpringBackAnim != null && COUIBottomSheetDialog.this.mPanelSpringBackAnim.getVelocity() != 0.0d) {
                    COUIBottomSheetDialog.this.mPanelSpringBackAnim.setAtRest();
                    return COUIBottomSheetDialog.this.mParentViewPaddingBottom;
                }
                int iClamp = MathUtils.clamp((int) (COUIBottomSheetDialog.this.mParentViewPaddingBottom - (i * 0.19999999f)), 0, Math.min(COUIBottomSheetDialog.this.mPullUpMaxOffset, Math.max(0, COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getTop())));
                if (COUIBottomSheetDialog.this.mParentViewPaddingBottom != iClamp) {
                    COUIBottomSheetDialog.this.mParentViewPaddingBottom = iClamp;
                    COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                    cOUIBottomSheetDialog.setPulledUpViewPaddingBottom(cOUIBottomSheetDialog.mParentViewPaddingBottom);
                }
                return COUIBottomSheetDialog.this.mParentViewPaddingBottom;
            }

            @Override // com.coui.appcompat.panel.COUIPanelPullUpListener
            public void onDraggingPanel() {
                boolean unused = COUIBottomSheetDialog.this.mIsInTinyScreen;
            }

            @Override // com.coui.appcompat.panel.COUIPanelPullUpListener
            public void onOffsetChanged(float f) {
                if (COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout == null) {
                    return;
                }
                if (this.mLastPosition == -1) {
                    this.mLastPosition = COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getHeight();
                }
                if (COUIBottomSheetDialog.this.mDialogOffsetListener != null) {
                    COUIBottomSheetDialog.this.mDialogOffsetListener.onDialogOffsetChanged(COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getTop());
                }
                if (COUIBottomSheetDialog.this.mIsNeedOutsideViewAnim && !COUIBottomSheetDialog.this.mIsExecutingDismissAnim) {
                    float fMax = Math.max(0.0f, COUIBottomSheetDialog.this.getOutsideViewAlpha(f));
                    if (COUIBottomSheetDialog.this.mOutsideView != null) {
                        COUIBottomSheetDialog.this.mOutsideView.setAlpha(fMax);
                    }
                    COUIBottomSheetDialog.this.mCurrentOutsideAlpha = fMax;
                    if (!COUIPanelMultiWindowUtils.isSmallScreen(COUIBottomSheetDialog.this.getContext(), null) && COUINavigationBarUtil.isNavigationBarShow(COUIBottomSheetDialog.this.getContext()) && ((!COUIBottomSheetDialog.this.mIsHandlePanel || COUIBottomSheetDialog.this.shouldHandlePanelUpdateNavBarColor()) && COUIBottomSheetDialog.this.getWindow() != null && ((int) (COUIBottomSheetDialog.this.mOutsideViewBackgroundAlpha * f)) != 0 && !COUINavigationBarUtil.isGestureNavigation(COUIBottomSheetDialog.this.getContext()))) {
                        COUIBottomSheetDialog.this.setNavigationBarColorAlpha(fMax);
                    }
                }
                if (COUIBottomSheetDialog.this.mPanelBarView == null || f == 1.0f || !COUIBottomSheetDialog.this.mIsInTinyScreen) {
                    return;
                }
                COUIBottomSheetDialog.this.mPanelBarView.setPanelOffset(this.mLastPosition - ((int) (COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getHeight() * f)));
                this.mLastPosition = (int) (COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getHeight() * f);
            }

            @Override // com.coui.appcompat.panel.COUIPanelPullUpListener
            public void onReleased(int i) {
                COUIBottomSheetDialog.this.setCanPullUp(false);
                int top = COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getTop() - (i - COUIBottomSheetDialog.this.mParentViewPaddingBottom);
                COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                cOUIBottomSheetDialog.doSpringBackReboundAnim(cOUIBottomSheetDialog.mParentViewPaddingBottom - top);
            }

            @Override // com.coui.appcompat.panel.COUIPanelPullUpListener
            public void onReleasedDrag() {
                boolean unused = COUIBottomSheetDialog.this.mIsInTinyScreen;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animator.AnimatorListener getPanelShowAnimListener() {
        return new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.31
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) throws Resources.NotFoundException {
                COUIBottomSheetDialog.this.animationEnd();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUIBottomSheetDialog.this.animationStart();
            }
        };
    }

    private float getRevertAnimationFinalPositionToHide() {
        return this.mIsAnimationInFirst ? this.mStartValueOfTranslateAnimation : this.mEndValueOfTranslateAnimation;
    }

    private float getRevertAnimationFinalPositionToShow() {
        return this.mIsAnimationInFirst ? this.mEndValueOfTranslateAnimation : this.mStartValueOfTranslateAnimation;
    }

    private int getSpecifiedTransparencyColor(int i, float f) {
        return Color.argb((int) ((Color.alpha(i) / 255.0f) * f * 255.0f), Color.red(i), Color.green(i), Color.blue(i));
    }

    private int getTranslationDistance() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout == null) {
            Log.e(TAG, "getTranslationDistance mDesignBottomSheetFrameLayout == null");
            return UIUtil.getScreenHeightMetrics(getContext());
        }
        int height = cOUIPanelPercentFrameLayout.getHeight() - this.mPanelPaddingBottom;
        InputMethodManager inputMethodManager = this.mInputMethodManager;
        boolean z = inputMethodManager != null && inputMethodManager.isAcceptingText();
        if (!this.mIsEntering && z) {
            this.mDesignBottomSheetFrameLayout.getGlobalVisibleRect(this.mTemtRect);
            height = Math.max(height, UIUtil.getScreenHeightMetrics(getContext()) - this.mTemtRect.top);
        }
        COUIBottomSheetBehavior cOUIBottomSheetBehavior = (COUIBottomSheetBehavior) getBehavior();
        if (cOUIBottomSheetBehavior.getState() != 3) {
            if (cOUIBottomSheetBehavior.getState() == 6) {
                return this.mCoordinatorLayout.getMeasuredHeight() - cOUIBottomSheetBehavior.halfExpandedOffset;
            }
            if (cOUIBottomSheetBehavior.getState() == 4) {
                return this.mPeekHeight;
            }
        }
        return height;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private float getTranslationResponse() {
        /*
            r5 = this;
            com.coui.appcompat.panel.COUIPanelPercentFrameLayout r0 = r5.mDesignBottomSheetFrameLayout
            r1 = 1048576000(0x3e800000, float:0.25)
            if (r0 != 0) goto Le
            java.lang.String r5 = "COUIBottomSheetDialog"
            java.lang.String r0 = "getTranslationResponse mDesignBottomSheetFrameLayout == null"
            android.util.Log.e(r5, r0)
            return r1
        Le:
            boolean r2 = r5.mIsEntering
            if (r2 == 0) goto L16
            r2 = 1055286886(0x3ee66666, float:0.45)
            goto L1c
        L16:
            r1 = 1043878380(0x3e3851ec, float:0.18)
            r2 = 1052602532(0x3ebd70a4, float:0.37)
        L1c:
            int r0 = r0.getHeight()
            int r3 = r5.mPanelPaddingBottom
            int r0 = r0 - r3
            float r0 = (float) r0
            com.google.android.material.bottomsheet.BottomSheetBehavior r3 = r5.getBehavior()
            int r3 = r3.getState()
            r4 = 4
            if (r3 != r4) goto L33
            int r0 = r5.mPeekHeight
        L31:
            float r0 = (float) r0
            goto L6b
        L33:
            com.google.android.material.bottomsheet.BottomSheetBehavior r3 = r5.getBehavior()
            int r3 = r3.getState()
            r4 = 6
            if (r3 != r4) goto L4f
            android.view.View r0 = r5.mCoordinatorLayout
            int r0 = r0.getHeight()
            float r0 = (float) r0
            com.google.android.material.bottomsheet.BottomSheetBehavior r3 = r5.getBehavior()
            float r3 = r3.getHalfExpandedRatio()
            float r0 = r0 * r3
            goto L6b
        L4f:
            com.google.android.material.bottomsheet.BottomSheetBehavior r3 = r5.getBehavior()
            int r3 = r3.getState()
            r4 = 3
            if (r3 != r4) goto L5b
            goto L6b
        L5b:
            android.content.Context r0 = r5.getContext()
            int r0 = com.coui.appcompat.uiutil.UIUtil.getScreenHeightMetrics(r0)
            com.coui.appcompat.panel.COUIPanelPercentFrameLayout r3 = r5.mDesignBottomSheetFrameLayout
            int r3 = r3.getTop()
            int r0 = r0 - r3
            goto L31
        L6b:
            android.view.View r3 = r5.mCoordinatorLayout
            int r3 = r3.getHeight()
            int r4 = r5.mPeekHeight
            int r3 = r3 - r4
            float r3 = (float) r3
            r4 = 0
            float r3 = java.lang.Math.max(r3, r4)
            int r5 = r5.mPeekHeight
            float r5 = (float) r5
            float r0 = r0 - r5
            float r5 = java.lang.Math.max(r0, r4)
            int r0 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r0 == 0) goto L88
            float r5 = r5 / r3
            goto L8a
        L88:
            r5 = 1065353216(0x3f800000, float:1.0)
        L8a:
            float r5 = java.lang.Math.max(r4, r5)
            float r5 = androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0.m(r2, r1, r5, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.panel.COUIBottomSheetDialog.getTranslationResponse():float");
    }

    private Drawable getTypedArrayDrawable(TypedArray typedArray, int i, int i2) {
        Drawable drawable = typedArray != null ? typedArray.getDrawable(i) : null;
        return drawable == null ? getContext().getResources().getDrawable(i2, getContext().getTheme()) : drawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleBehaviorStateChange(View view, int i) {
        if (i == 3 || i == 6 || i == 4) {
            this.mLastStaticState = i;
        }
        if (i == 2) {
            if (needHideKeyboardWhenSettling()) {
                hideKeyboard();
            }
        } else if (i == 3) {
            this.mAdjustResizeEnable = true;
            this.mWindowInsetsAnimEnable = false;
        } else if (i == 5 && !this.mIsRevertAnimationFromSettlingAnimation) {
            dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasAnimationFlag(int i) {
        return (this.mAnimationFlag & i) > 0;
    }

    private boolean hasEditText(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof EditText) || (childAt instanceof COUIInputView)) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && hasEditText((ViewGroup) childAt)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v2 */
    private boolean haveEnoughSpace() throws Resources.NotFoundException {
        View childAt;
        boolean z;
        ?? r17;
        if (this.mDesignBottomSheetFrameLayout == null || this.mAnchorView == null) {
            return false;
        }
        syncFollowHandCoordinatorScreenTopOffset();
        syncFollowHandAnchorRectInScreen(this.mAnchorView);
        Rect rect = this.mFollowHandAnchorRectInScreen;
        int measuredWidth = this.mDesignBottomSheetFrameLayout.getMeasuredWidth();
        int measuredHeight = this.mDesignBottomSheetFrameLayout.getMeasuredHeight();
        View rootView = this.mAnchorView.getRootView();
        if (!(rootView instanceof ViewGroup) || (childAt = ((ViewGroup) rootView).getChildAt(0)) == null) {
            childAt = rootView;
        }
        Rect locationRectInScreen = getLocationRectInScreen(childAt);
        int navigationBarHeight = COUINavigationBarUtil.getNavigationBarHeight(getContext());
        int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_bottom_sheet_dialog_follow_hand_margin_bottom);
        int dimensionPixelOffset2 = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_bottom_sheet_dialog_follow_hand_margin_right);
        int i = locationRectInScreen.left;
        int i2 = this.mFollowHandScreenEdgeMarginPx;
        int i3 = i + i2;
        int i4 = locationRectInScreen.right - i2;
        int iMax = this.mStatusBarHeight;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        WindowInsetsCompat rootWindowInsets = ViewCompat.Api23Impl.getRootWindowInsets(rootView);
        if (rootWindowInsets != null) {
            iMax = Math.max(iMax, rootWindowInsets.getSystemWindowInsetTop());
        }
        if (isFollowHand() && this.mFollowHandRecordedPlacement != 0) {
            if (!isRecordedFollowHandPlacementSpaceSufficient(measuredWidth, measuredHeight, locationRectInScreen, navigationBarHeight, dimensionPixelOffset, dimensionPixelOffset2, iMax)) {
                return false;
            }
            applyFollowHandHaveEnoughSpaceSuccess(measuredHeight);
            return true;
        }
        int i5 = iMax;
        if (DEBUG) {
            StringBuilder sb = new StringBuilder("[follow_hand] haveEnoughSpace:\n anchorViewLocationRect=");
            sb.append(this.mFollowHandAnchorRectInScreen);
            sb.append("\n anchorContentViewLocationRect=");
            sb.append(locationRectInScreen);
            sb.append("\n dialogViewWidth=");
            z = false;
            RectList$$ExternalSyntheticOutline0.m(measuredWidth, measuredHeight, ", dialogViewHeight=", "\n anchorHorizontalMargin=", sb);
            RectList$$ExternalSyntheticOutline0.m(dimensionPixelOffset2, dimensionPixelOffset, ", bottomMargin=", ", navigationHeight=", sb);
            sb.append(navigationBarHeight);
            sb.append("\n mFollowHandCoordinatorOnScreen[1]=");
            r17 = 1;
            RectList$$ExternalSyntheticOutline0.m(this.mFollowHandCoordinatorOnScreen[1], i5, ", statusBarTopInset=", ", mFollowHandScreenEdgeMarginPx=", sb);
            sb.append(this.mFollowHandScreenEdgeMarginPx);
            sb.append("\n leftFit=");
            sb.append((rect.left - measuredWidth) - dimensionPixelOffset2 >= i3);
            sb.append(", rightFit=");
            sb.append((rect.right + measuredWidth) + dimensionPixelOffset2 <= i4);
            sb.append(", topFit=");
            sb.append((rect.top - measuredHeight) - dimensionPixelOffset >= (locationRectInScreen.top + i5) + dimensionPixelOffset);
            sb.append(", bottomFit=");
            ChildHelper$$ExternalSyntheticOutline0.m(TAG, sb, ((rect.bottom + measuredHeight) + navigationBarHeight) + dimensionPixelOffset < locationRectInScreen.bottom);
        } else {
            z = false;
            r17 = 1;
        }
        int iMax2 = Math.max(this.mFollowHandCoordinatorOnScreen[r17], this.mStatusBarHeight + dimensionPixelOffset);
        int i6 = locationRectInScreen.bottom;
        int i7 = ((i6 - iMax2) - navigationBarHeight) - dimensionPixelOffset;
        if (measuredHeight > i7) {
            COUILog.d(TAG, "anchor view not enough vertical space: dialogHeight=" + measuredHeight + " > available=" + i7);
            this.mDesignBottomSheetFrameLayout.setElevation(0.0f);
            View view = this.mOutsideView;
            if (view != null) {
                view.setAlpha(1.0f);
            }
            return z;
        }
        boolean z2 = (rect.left - measuredWidth) - dimensionPixelOffset2 >= i3 ? r17 : z;
        boolean z3 = (rect.right + measuredWidth) + dimensionPixelOffset2 <= i4 ? r17 : z;
        boolean z4 = (rect.top - measuredHeight) - dimensionPixelOffset >= (locationRectInScreen.top + i5) + dimensionPixelOffset ? r17 : z;
        boolean z5 = (dimensionPixelOffset * 2) + ((rect.bottom + measuredHeight) + navigationBarHeight) < i6 ? r17 : z;
        int i8 = this.mFollowHandPlacementAllowedFlags;
        if (((i8 & 4) != 0 && z2) || (((i8 & 8) != 0 && z3) || (((i8 & 2) != 0 && z4) || ((i8 & 1) != 0 && z5)))) {
            applyFollowHandHaveEnoughSpaceSuccess(measuredHeight);
            return r17;
        }
        if (this.mColorMask == 0) {
            setElevation();
            return z;
        }
        this.mDesignBottomSheetFrameLayout.setElevation(0.0f);
        View view2 = this.mOutsideView;
        if (view2 == null) {
            return z;
        }
        view2.setAlpha(1.0f);
        return z;
    }

    private void hideKeyboard() {
        InputMethodManager inputMethodManager = this.mInputMethodManager;
        if (inputMethodManager == null || !inputMethodManager.isActive()) {
            return;
        }
        if (getWindow() != null) {
            this.mAdjustResizeEnable = false;
        }
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            this.mInputMethodManager.hideSoftInputFromWindow(cOUIPanelPercentFrameLayout.getWindowToken(), 0);
        }
    }

    private void initBehavior() {
        int i;
        if (!(getBehavior() instanceof COUIBottomSheetBehavior)) {
            Path$$ExternalSyntheticBUOutline0.m("Must use COUIBottomSheetBehavior, check value of bottom_sheet_behavior in strings.xml");
            return;
        }
        COUIBottomSheetBehavior cOUIBottomSheetBehavior = (COUIBottomSheetBehavior) getBehavior();
        cOUIBottomSheetBehavior.applyPhysics(this.mPhysicsFrequency, this.mPhysicsDampingRatio);
        cOUIBottomSheetBehavior.setGlobalDrag(this.mGlobalDrag);
        cOUIBottomSheetBehavior.setIsInTinyScreen(this.mIsInTinyScreen);
        cOUIBottomSheetBehavior.setPanelPeekHeight(this.mPeekHeight);
        cOUIBottomSheetBehavior.setPanelSkipCollapsed(this.mSkipCollapsed);
        cOUIBottomSheetBehavior.setIsHandlePanel(this.mIsHandlePanel);
        cOUIBottomSheetBehavior.setLayoutAtMaxHeight(this.mIsShowInMaxHeight);
        cOUIBottomSheetBehavior.setPanelPaddingBottom(this.mPanelPaddingBottom);
        if (this.mIsHandlePanel) {
            boolean zIsNormalLandScreen = COUIPanelMultiWindowUtils.isNormalLandScreen(getContext(), this.mConfiguration);
            i = zIsNormalLandScreen ? 4 : 6;
            cOUIBottomSheetBehavior.setFitToContents(zIsNormalLandScreen);
            cOUIBottomSheetBehavior.setGestureInsetBottomIgnored(true);
            setIsNeedOutsideViewAnim(false);
        } else {
            i = 3;
        }
        int i2 = this.mFirstShowCollapsed ? 4 : i;
        cOUIBottomSheetBehavior.setPanelState(i2);
        this.mLastStaticState = i2;
        cOUIBottomSheetBehavior.addBottomSheetCallback(new COUIBottomSheetBehavior.COUIBottomSheetCallback() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.4
            @Override // com.coui.appcompat.panel.COUIBottomSheetBehavior.COUIBottomSheetCallback
            public void onSlide(View view, float f) {
            }

            @Override // com.coui.appcompat.panel.COUIBottomSheetBehavior.COUIBottomSheetCallback
            public void onStateChanged(View view, int i3) {
                if (COUIBottomSheetDialog.DEBUG) {
                    ExifInterface$$ExternalSyntheticOutline1.m(i3, "onStateChanged: newState=", COUIBottomSheetDialog.TAG);
                }
                COUIBottomSheetDialog.this.handleBehaviorStateChange(view, i3);
            }
        });
        if (DEBUG) {
            Log.d(TAG, "initBehavior: peekHeight=" + this.mPeekHeight + " mSkipCollapsed=" + this.mSkipCollapsed + " mIsHandlePanel=" + this.mIsHandlePanel + " mFirstShowCollapsed=" + this.mFirstShowCollapsed + " state=" + i2);
        }
    }

    private void initBlurParams() throws Resources.NotFoundException {
        Context context = getContext();
        if (context == null) {
            return;
        }
        int color = getContext().getColor(R.color.coui_bottomdialog_list_mix_blur_light);
        int color2 = context.getColor(R.color.coui_bottomdialog_list_mix_blur_dark);
        int color3 = context.getColor(R.color.coui_bottomdialog_list_blend_blur_light);
        int color4 = context.getColor(R.color.coui_bottomdialog_list_blend_blur_dark);
        int integer = context.getResources().getInteger(R.integer.coui_bottomdialog_blur_radius);
        this.mMixColorLight = argbToRgbaFloats(color);
        this.mMixColorDark = argbToRgbaFloats(color2);
        this.mBlendColorLight = argbToRgbaFloats(color3);
        this.mBlendColorDark = argbToRgbaFloats(color4);
        this.mBlurRadius = integer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initCoordinateInsets(WindowInsets windowInsets) {
        View view = this.mCoordinatorLayout;
        if (view == null || windowInsets == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (isFollowHand()) {
            if (layoutParams.topMargin != 0) {
                layoutParams.topMargin = 0;
                this.mCoordinatorLayout.setLayoutParams(layoutParams);
            }
            this.mCoordinatorLayout.post(new Runnable() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.12
                @Override // java.lang.Runnable
                public void run() {
                    COUIBottomSheetDialog.this.syncFollowHandCoordinatorScreenTopOffset();
                }
            });
        } else {
            boolean z = getContext().getResources().getConfiguration().smallestScreenWidthDp < 600;
            this.mCoordinatorLayoutMinInsetsTop = (int) getContext().getResources().getDimension(R.dimen.coui_bottom_sheet_margin_top_default);
            if (z && windowInsets.getSystemWindowInsetTop() > 0) {
                this.mCoordinatorLayoutMinInsetsTop = windowInsets.getSystemWindowInsetTop();
            }
            if (this.mIsInTinyScreen) {
                if (this.mIsFullScreenInTinyScreen) {
                    this.mCoordinatorLayoutMinInsetsTop = (int) getContext().getResources().getDimension(R.dimen.coui_panel_min_padding_top_tiny_screen);
                } else {
                    this.mCoordinatorLayoutMinInsetsTop = (int) getContext().getResources().getDimension(R.dimen.coui_panel_normal_padding_top_tiny_screen);
                }
            }
            int i = layoutParams.topMargin;
            int i2 = this.mCoordinatorLayoutMinInsetsTop;
            if (i != i2) {
                layoutParams.topMargin = i2;
                this.mCoordinatorLayout.setLayoutParams(layoutParams);
            }
        }
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null) {
            Configuration configuration = this.mConfiguration;
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
            cOUIPanelContentLayout.setNavigationMargin(configuration, windowInsets, cOUIPanelPercentFrameLayout != null && cOUIPanelPercentFrameLayout.getRatio() == 1.0f, this.mCouiPanelEdgeToEdgeEnable);
        }
    }

    private void initDraggableConstraintLayoutSize() {
        setPanelWidth();
        setPanelHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initMaxHeight(WindowInsets windowInsets) {
        boolean z = this.mPanelHeight >= COUIPanelMultiWindowUtils.getPanelMaxHeight(getContext(), null, windowInsets, this.mIsHandlePanel, this.mCouiPanelEdgeToEdgeEnable);
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            cOUIPanelPercentFrameLayout.getLayoutParams().height = (this.mIsShowInMaxHeight || z) ? -1 : -2;
        }
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null) {
            if (this.mIsShowInMaxHeight || z) {
                cOUIPanelContentLayout.getLayoutParams().height = -1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initOrRefreshNavigationView() {
        boolean zUnNeedNavigationCustomView = unNeedNavigationCustomView();
        View view = this.mNavigationCustomView;
        if (zUnNeedNavigationCustomView) {
            if (view == null || !(this.mContainerFrameLayout.getParent() instanceof FrameLayout)) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) this.mContainerFrameLayout.getParent();
            if (frameLayout.indexOfChild(this.mNavigationCustomView) != -1) {
                frameLayout.removeView(this.mNavigationCustomView);
            }
            this.mNavigationCustomView = null;
            return;
        }
        if (view == null) {
            View view2 = new View(getContext());
            this.mNavigationCustomView = view2;
            if (this.mCouiPanelEdgeToEdgeEnable) {
                view2.setAlpha(0.0f);
            }
        }
        if (isFollowHandAnchorMode()) {
            applyFollowHandTransparentNavigationBar();
        } else {
            setNavigationBarColor(getNavColor());
        }
        if (this.mContainerFrameLayout.getParent() instanceof FrameLayout) {
            FrameLayout frameLayout2 = (FrameLayout) this.mContainerFrameLayout.getParent();
            int iIndexOfChild = frameLayout2.indexOfChild(this.mNavigationCustomView);
            WindowInsets windowInsets = this.mApplyWindowInsets;
            if (iIndexOfChild != -1) {
                setNavigationCustomViewHeight(windowInsets);
            } else {
                frameLayout2.addView(this.mNavigationCustomView, new FrameLayout.LayoutParams(-1, windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom, 80));
            }
        }
    }

    private void initPeekHeight() {
        if (this.mIsGestureNavigation) {
            this.mPeekHeight = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_panel_default_peek_height_in_gesture);
        } else if (this.mCouiPanelEdgeToEdgeEnable) {
            this.mPeekHeight = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_panel_default_peek_height_panel_extend_to_navi);
        } else {
            this.mPeekHeight = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_panel_default_peek_height);
        }
    }

    private void initPhysics() {
        if (this.mAppearStiffness == PHYSICS_UNSET) {
            this.mAppearStiffness = 200.0f;
        }
        if (this.mAppearDampingRatio == PHYSICS_UNSET) {
            this.mAppearDampingRatio = DEFAULT_SPRING_DAMPING_RATIO;
        }
        this.mAppearSpringForce = new SpringForce(0.0f).setStiffness(this.mAppearStiffness).setDampingRatio(this.mAppearDampingRatio);
        SpringAnimation spring = new SpringAnimation(new FloatValueHolder()).setSpring(this.mAppearSpringForce);
        this.mAppearSpringAnim = spring;
        spring.addUpdateListener(this);
        this.mAppearSpringAnim.addEndListener(this);
    }

    private void initShadowEdgeDrawable() {
        this.mShadowEdgeDrawable = new COUIShadowEdgeDrawable();
        refreshShadowEdgeDrawableCorner();
        applyShadowEdgeParams();
        COUIMaterialStateManager.INSTANCE.getClass();
        this.mShadowEdgeDrawable.setDrawableEnabled(COUIMaterialStateManager.materialVersionCheck() ? COUIMaterialStateManager.MATERIAL_STROKE_ENABLE : true);
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            cOUIPanelPercentFrameLayout.setShadowEdgeDrawable(this.mShadowEdgeDrawable);
            this.mDesignBottomSheetFrameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.6
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    if (COUIBottomSheetDialog.this.mShadowEdgeDrawable != null) {
                        COUIBottomSheetDialog.this.mShadowEdgeDrawable.setBounds(0, 0, i3 - i, i4 - i2);
                    }
                }
            });
        }
    }

    private void initThemeResources(int i) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.COUIBottomSheetDialog, R.attr.couiBottomSheetDialogStyle, i);
        this.mPanelDragViewDrawable = getTypedArrayDrawable(typedArrayObtainStyledAttributes, 8, R.drawable.coui_panel_drag_view);
        int color = typedArrayObtainStyledAttributes.getColor(9, COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorControls));
        this.mPanelDragViewDrawableTintColor = color;
        this.mPanelDragViewDrawable.setTint(color);
        this.mPanelBackground = getTypedArrayDrawable(typedArrayObtainStyledAttributes, 6, R.drawable.coui_default_panel_bg_without_shadow);
        this.mPanelBackgroundTintColor = typedArrayObtainStyledAttributes.getColor(7, COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorSurface));
        this.mHandleViewHasPressAnim = typedArrayObtainStyledAttributes.getBoolean(0, true);
        this.mIsShowInMaxHeight = typedArrayObtainStyledAttributes.getBoolean(5, true);
        this.mIsHandlePanel = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.mDefaultPaddingBottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, getContext().getResources().getDimensionPixelSize(R.dimen.coui_panel_padding_bottom));
        this.mCouiPanelEdgeToEdgeEnable = typedArrayObtainStyledAttributes.getBoolean(2, false);
        this.mSupportExitBlockingAnimation = typedArrayObtainStyledAttributes.getBoolean(4, false);
        getAdjustResizeHelper().setCouiPanelEdgeToEdgeEnable(this.mCouiPanelEdgeToEdgeEnable);
        if (this.mIsHandlePanel && this.mSkipCollapsed) {
            this.mSkipCollapsed = false;
        }
        typedArrayObtainStyledAttributes.recycle();
        Drawable drawable = this.mPanelBackground;
        if (drawable != null) {
            drawable.setTint(this.mPanelBackgroundTintColor);
        }
    }

    private void initTranslationAndScaleSpringAnimation() {
        if (this.mTranslationAndScaleSpringAnimation == null) {
            this.mTranslationAndScaleSpringAnimation = new COUISpringAnimation(new FloatValueHolder());
            COUISpringForce cOUISpringForce = new COUISpringForce();
            this.mSpringForceTranslationAndScale = cOUISpringForce;
            cOUISpringForce.setBounce(0.0f);
            this.mTranslationAndScaleSpringAnimation.setSpring(this.mSpringForceTranslationAndScale);
        }
    }

    private void initValueResources() throws Resources.NotFoundException {
        this.mPullUpMaxOffset = (int) getContext().getResources().getDimension(R.dimen.coui_panel_pull_up_max_offset);
        this.mCoordinatorLayoutMinInsetsTop = (int) getContext().getResources().getDimension(R.dimen.coui_panel_min_padding_top);
        this.mCoordinatorLayoutPaddingExtra = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_panel_normal_padding_top);
        refreshFollowHandScreenEdgeMarginPx();
        refreshColorMask();
        this.mIsGestureNavigation = COUINavigationBarUtil.isGestureNavigation(getContext()) || UIUtil.isInFreeFormModeWindowMode(getContext());
        initPeekHeight();
    }

    private void initView() {
        IgnoreWindowInsetsFrameLayout ignoreWindowInsetsFrameLayout = (IgnoreWindowInsetsFrameLayout) findViewById(R.id.container);
        this.mContainerFrameLayout = ignoreWindowInsetsFrameLayout;
        if (ignoreWindowInsetsFrameLayout != null) {
            ignoreWindowInsetsFrameLayout.setCouiPanelEdgeToEdgeEnable(this.mCouiPanelEdgeToEdgeEnable);
        }
        this.mOutsideView = findViewById(R.id.panel_outside);
        operateBlockingAnimation();
        this.mCoordinatorLayout = findViewById(R.id.coordinator);
        this.mDesignBottomSheetFrameLayout = (COUIPanelPercentFrameLayout) findViewById(R.id.design_bottom_sheet);
        syncFollowHandCoordinatorBottomSheetBehavior();
        this.mDesignBottomSheetFrameLayout.setIsInTinyScreen(this.mIsInTinyScreen);
        this.mDesignBottomSheetFrameLayout.setUseNormalSmoothCorner(this.mUseNormalSmoothCorner);
        this.mDesignBottomSheetFrameLayout.setIsHandlePanel(this.mIsHandlePanel);
        this.mPanelBarView = (COUIPanelBarView) findViewById(R.id.panel_drag_bar);
        ViewGroup.LayoutParams layoutParams = this.mDesignBottomSheetFrameLayout.getLayoutParams();
        boolean z = this.mIsShowInMaxHeight;
        layoutParams.height = z ? -1 : -2;
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null) {
            cOUIPanelContentLayout.setLayoutAtMaxHeight(z);
        }
        this.mPulledUpView = this.mDesignBottomSheetFrameLayout;
        checkInitState();
        this.mOutsideView.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (COUIBottomSheetDialog.this.mCancelable && COUIBottomSheetDialog.this.isShowing() && COUIBottomSheetDialog.this.mCanceledOnTouchOutside) {
                    COUIBottomSheetDialog.this.cancel();
                }
            }
        });
        if (!this.mBackgroundBlurBuilder.mUseBackgroundBlur) {
            this.mDesignBottomSheetFrameLayout.setBackground(this.mPanelBackground);
        }
        updatePaddingBottom();
    }

    private void initWindow() {
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
            window.setLayout(-1, -1);
            window.setGravity(80);
        }
    }

    private void initWindowInsetsListener() {
        if (this.mShouldRegisterWindowInsetsListener && getWindow() != null && this.mWindowInsetsListener == null) {
            View decorView = getWindow().getDecorView();
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = new View.OnApplyWindowInsetsListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.10
                @Override // android.view.View.OnApplyWindowInsetsListener
                public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) throws Resources.NotFoundException {
                    if (view == null || view.getLayoutParams() == null) {
                        return windowInsets;
                    }
                    if (windowInsets.equals(COUIBottomSheetDialog.this.mApplyWindowInsets)) {
                        COUILog.d(COUIBottomSheetDialog.TAG, "Window inset is not change, return!");
                        return windowInsets;
                    }
                    COUIBottomSheetDialog.this.initCoordinateInsets(windowInsets);
                    COUIBottomSheetDialog.this.initMaxHeight(windowInsets);
                    if (COUIBottomSheetDialog.this.mInputMethodManager == null) {
                        COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                        cOUIBottomSheetDialog.mInputMethodManager = (InputMethodManager) cOUIBottomSheetDialog.getContext().getSystemService("input_method");
                    }
                    COUIBottomSheetDialog cOUIBottomSheetDialog2 = COUIBottomSheetDialog.this;
                    cOUIBottomSheetDialog2.adjustResize(windowInsets, cOUIBottomSheetDialog2.mAdjustResizeEnable);
                    COUIBottomSheetDialog.this.largeScreenLimitMaxSize();
                    if (!COUIBottomSheetDialog.this.mIsExecutingDismissAnim && COUIBottomSheetDialog.this.shouldUpdatePanelMarginBottom(windowInsets)) {
                        COUIBottomSheetDialog cOUIBottomSheetDialog3 = COUIBottomSheetDialog.this;
                        cOUIBottomSheetDialog3.updatePanelMarginBottom(cOUIBottomSheetDialog3.mConfiguration, windowInsets);
                    }
                    COUIBottomSheetDialog.this.mApplyWindowInsets = windowInsets;
                    view.onApplyWindowInsets(COUIBottomSheetDialog.this.mApplyWindowInsets);
                    if (!COUIBottomSheetDialog.this.isFollowHand()) {
                        COUIBottomSheetDialog.this.initOrRefreshNavigationView();
                    }
                    return COUIBottomSheetDialog.this.mApplyWindowInsets;
                }
            };
            this.mWindowInsetsListener = onApplyWindowInsetsListener;
            decorView.setOnApplyWindowInsetsListener(onApplyWindowInsetsListener);
        }
    }

    private void invalidateFollowHandPosition() throws Resources.NotFoundException {
        View view;
        if (this.mDesignBottomSheetFrameLayout == null || (view = this.mAnchorView) == null) {
            return;
        }
        int i = this.mFollowHandRecordedPlacement;
        int[] iArr = this.mFollowHandInvalidatePositionOut;
        if (i != 0) {
            calculateFinalLocationForRecordedPlacement(view, iArr);
            this.mDesignBottomSheetFrameLayout.setX(this.mFollowHandInvalidatePositionOut[0]);
            this.mDesignBottomSheetFrameLayout.setY(this.mFollowHandInvalidatePositionOut[1]);
        } else {
            calculateFinalLocationOnScreen(view, iArr);
            this.mDesignBottomSheetFrameLayout.setX(this.mFollowHandInvalidatePositionOut[0]);
            this.mDesignBottomSheetFrameLayout.setY(this.mFollowHandInvalidatePositionOut[1]);
            int[] iArr2 = this.mFollowHandInvalidatePositionOut;
            tryRecordFollowHandFirstShowPlacement(iArr2[2], iArr2[3]);
        }
        this.mCurrentParentViewTranslationY = this.mDesignBottomSheetFrameLayout.getY();
    }

    private boolean isBluring() {
        return this.mBackgroundBlurBuilder.mIsBlurryState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFadeInCenter() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout == null || cOUIPanelPercentFrameLayout.getRatio() != 2.0f) {
            return false;
        }
        if (getBehavior() != null) {
            return (getBehavior() == null || getBehavior().getState() == 4) ? false : true;
        }
        return true;
    }

    private boolean isFadeInCenterAllState() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        return cOUIPanelPercentFrameLayout != null && cOUIPanelPercentFrameLayout.getRatio() == 2.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFollowHand() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout;
        return this.mAnchorView != null && (cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout) != null && cOUIPanelPercentFrameLayout.getRatio() == 2.0f && this.mAnchorView.isAttachedToWindow();
    }

    private boolean isFollowHandAnchorMode() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout;
        return isFollowHand() && (cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout) != null && cOUIPanelPercentFrameLayout.getHasAnchor();
    }

    private boolean isInMultiWindowMode() {
        WeakReference<Activity> weakReference = this.mActivityWeakReference;
        return (weakReference == null || weakReference.get() == null || !COUIPanelMultiWindowUtils.isInMultiWindowMode(this.mActivityWeakReference.get())) ? false : true;
    }

    private boolean isRecordedFollowHandPlacementSpaceSufficient(int i, int i2, Rect rect, int i3, int i4, int i5, int i6) {
        int iMax = Math.max(this.mFollowHandCoordinatorOnScreen[1], this.mStatusBarHeight + i4);
        int i7 = rect.bottom;
        if (i2 > ((i7 - iMax) - i3) - i4) {
            return false;
        }
        int i8 = rect.left;
        int i9 = this.mFollowHandScreenEdgeMarginPx;
        int i10 = i8 + i9;
        int i11 = rect.right - i9;
        int i12 = this.mFollowHandPlacementAllowedFlags;
        int i13 = this.mFollowHandRecordedPlacement;
        return i13 != 1 ? i13 != 2 ? i13 != 3 ? i13 == 4 && (i12 & 8) != 0 && (this.mFollowHandAnchorRectInScreen.right + i) + i5 <= i11 : (i12 & 4) != 0 && (this.mFollowHandAnchorRectInScreen.left - i) - i5 >= i10 : (i12 & 2) != 0 && (this.mFollowHandAnchorRectInScreen.top - i2) - i4 >= (rect.top + i6) + i4 : (i12 & 1) != 0 && ((this.mFollowHandAnchorRectInScreen.bottom + i2) + i3) + i4 < i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setFrameRate$0(AnimationVelocityCalculator animationVelocityCalculator, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        float fCalculator = animationVelocityCalculator.calculator(this.mDesignBottomSheetFrameLayout.getHeight(), valueAnimator);
        COUILog.d(TAG, "DynamicFrameRateManager.getSuggestFrameRate: v " + fCalculator + " frame " + DynamicFrameRateManager.getSuggestFrameRate(fCalculator, 2));
        DynamicFrameRateManager.setFrameRate(this.mDesignBottomSheetFrameLayout, 10101, (int) fCalculator, (Bundle) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setFrameRate$1(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        COUILog.d(TAG, "COUISpringAnimation DynamicFrameRateManager.getSuggestFrameRate: v " + Math.abs(f2) + " frame " + DynamicFrameRateManager.getSuggestFrameRate(f2, 2));
        DynamicFrameRateManager.setFrameRate(this.mDesignBottomSheetFrameLayout, 10101, Math.abs((int) f2), (Bundle) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void largeScreenLimitMaxSize() {
        if (this.mDesignBottomSheetFrameLayout == null) {
            return;
        }
        int i = getContext().getResources().getConfiguration().screenWidthDp;
        int i2 = getContext().getResources().getConfiguration().screenHeightDp;
        if (!this.isLargeScreenLimitMaxSize || !COUIResponsiveUtils.isLargePadWindow(getContext(), i, i2) || COUIPanelMultiWindowUtils.isInMultiWindowMode(COUIPanelMultiWindowUtils.contextToActivity(getContext()))) {
            this.mDesignBottomSheetFrameLayout.restoreDefaultMaxSize();
            this.mDesignBottomSheetFrameLayout.setMaxHeight(getContext().getResources().getDimensionPixelOffset(R.dimen.coui_panel_max_height));
            return;
        }
        int iMin = Math.min(UIUtil.getScreenSize(getContext()).y, UIUtil.getScreenSize(getContext()).x);
        int iMax = Math.max(UIUtil.getScreenSize(getContext()).y, UIUtil.getScreenSize(getContext()).x);
        this.mDesignBottomSheetFrameLayout.setMaxSize((int) COUIResponsiveUtils.calculateWidth(iMax, iMin, this.mDesignBottomSheetFrameLayout.getGridNumber(), this.mDesignBottomSheetFrameLayout.getPaddingType(), this.mDesignBottomSheetFrameLayout.getPaddingSize(), getContext()), iMin - (this.mCoordinatorLayoutMinInsetsTop * 2));
    }

    private boolean needHideKeyboardWhenSettling() {
        return ((COUIBottomSheetBehavior) getBehavior()).isCanHideKeyboard();
    }

    private int normalizePoints(int i, int i2) {
        return Math.max(0, Math.min(i, i2));
    }

    private void operateBlockingAnimation() {
        View view = this.mOutsideView;
        if (view == null) {
            return;
        }
        if (!this.mSupportExitBlockingAnimation) {
            if (view != null) {
                view.removeOnAttachStateChangeListener(this.mOnAttatchStateChangeListener);
                return;
            }
            return;
        }
        if (this.mOSDKComputeListener == null) {
            this.mOSDKComputeListener = new ViewTreeObserver.OnComputeInternalInsetsListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.8
                public void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
                    internalInsetsInfo.setTouchableInsets(ViewTreeObserver.InternalInsetsInfo.TOUCHABLE_INSETS_REGION);
                    if (COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout == null) {
                        Log.e(COUIBottomSheetDialog.TAG, "onComputeInternalInsets mDesignBottomSheetFrameLayout == null");
                        internalInsetsInfo.getTouchableRegion().set(0, 0, 0, 0);
                    } else if (!COUIBottomSheetDialog.this.mIsExecutingDismissAnim) {
                        internalInsetsInfo.getTouchableRegion().set(0, 0, COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getRootView().getWidth(), COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getRootView().getHeight());
                    } else {
                        COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getGlobalVisibleRect(COUIBottomSheetDialog.this.mTemtRect);
                        internalInsetsInfo.getTouchableRegion().set(COUIBottomSheetDialog.this.mTemtRect);
                    }
                }
            };
        }
        if (this.mOnAttatchStateChangeListener == null) {
            this.mOnAttatchStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.9
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view2) {
                    COUIBottomSheetDialog.this.addOSDKViewTreeObserver();
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                    COUIBottomSheetDialog.this.removeOSDKViewTreeObserver();
                }
            };
        }
        View view2 = this.mOutsideView;
        if (view2 != null) {
            view2.addOnAttachStateChangeListener(this.mOnAttatchStateChangeListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void outsideAlphaChange(float f, boolean z) {
        View view;
        View viewFindFocus;
        InputMethodManager inputMethodManager;
        float f2 = this.mCurrentOutSideAlphaStateHidden;
        if (f2 <= 0.0f) {
            f2 = 1.0f;
        }
        float f3 = this.mCurrentOutSideAlphaStateShow;
        if (f3 <= 0.0f) {
            f3 = 0.0f;
        }
        float outsideViewAlpha = getOutsideViewAlpha(f);
        this.mCurrentOutsideAlpha = outsideViewAlpha;
        float fM = z ? DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, f3, outsideViewAlpha, f3) : f2 * Math.max(0.0f, 1.0f - outsideViewAlpha);
        View view2 = this.mOutsideView;
        if (view2 != null) {
            view2.setAlpha(fM);
        }
        boolean z2 = isFollowHand() || isFadeInCenterAllState() || shouldHandlePanelUpdateNavBarColor();
        if (this.mOutsideView == null || !COUIPanelMultiWindowUtils.isVirtualNavigation(getContext()) || !z2 || this.mIsInTinyScreen) {
            if (this.mCouiPanelEdgeToEdgeEnable && (view = this.mNavigationCustomView) != null) {
                if (!this.mIsEntering) {
                    f = Math.max(0.0f, 1.0f - f);
                }
                view.setAlpha(f);
            }
        } else if (isFollowHandAnchorMode()) {
            applyFollowHandTransparentNavigationBar();
        } else {
            setNavigationBarColorAlpha(fM);
        }
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout == null || !this.mIsNeedShowKeyboard || (viewFindFocus = cOUIPanelContentLayout.findFocus()) == null || !z || (inputMethodManager = this.mInputMethodManager) == null) {
            return;
        }
        inputMethodManager.showSoftInput(viewFindFocus, 0);
    }

    private void positionFollowHandPanelBottomCenterWhenInsufficientSpace() throws Resources.NotFoundException {
        View view = this.mCoordinatorLayout;
        if (view == null || this.mDesignBottomSheetFrameLayout == null) {
            return;
        }
        view.requestLayout();
        applyFollowHandBottomCenterFromMeasuredLayout();
    }

    private void refresBlurCorner() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout == null) {
            Log.e(TAG, "refresBlurCorner mDesignBottomSheetFrameLayout == null");
            return;
        }
        float ratio = cOUIPanelPercentFrameLayout.getRatio();
        COUIBackgroundBlurBuilder cOUIBackgroundBlurBuilder = this.mBackgroundBlurBuilder;
        int i = this.mCornerRadius;
        if (ratio == 2.0f) {
            cOUIBackgroundBlurBuilder.setCornerRadius(i);
            return;
        }
        float f = i;
        cOUIBackgroundBlurBuilder.mCornerRadiusTopLeft = f;
        cOUIBackgroundBlurBuilder.mCornerRadiusTopRight = f;
        cOUIBackgroundBlurBuilder.mCornerRadiusBottomLeft = 0.0f;
        cOUIBackgroundBlurBuilder.mCornerRadiusBottomRight = 0.0f;
    }

    private void refreshColorMask() throws Resources.NotFoundException {
        if (this.mColorMask != 0) {
            this.mColorMask = getContext().getResources().getColor(R.color.coui_color_mask);
            this.mOutsideViewBackgroundAlpha = Color.alpha(r0);
        }
    }

    private void refreshFollowHandScreenEdgeMarginPx() {
        this.mFollowHandScreenEdgeMarginPx = getContext().getResources().getDimensionPixelOffset(R.dimen.layout_grid_margin_small);
    }

    private void refreshParams() {
        if (COUIPanelMultiWindowUtils.isVirtualNavigation(getContext())) {
            return;
        }
        resetParentViewStyle(getContext().getResources().getConfiguration());
        resetNavigationBarColor();
    }

    private void refreshShadowEdgeDrawableCorner() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout;
        if (this.mShadowEdgeDrawable == null || (cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout) == null) {
            return;
        }
        float ratio = cOUIPanelPercentFrameLayout.getRatio();
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.mShadowEdgeDrawable;
        if (ratio == 2.0f) {
            cOUIShadowEdgeDrawable.setCornerRadius(this.mCornerRadius);
        } else {
            int i = this.mCornerRadius;
            cOUIShadowEdgeDrawable.setCornerRadius(i, i, 0.0f, 0.0f);
        }
    }

    private void registerApplicationConfigChangeListener() {
        getContext().registerComponentCallbacks(this.mComponentCallbacks);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerBackCallback(View view) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
        if (onBackInvokedDispatcherFindOnBackInvokedDispatcher == null) {
            COUILog.e(TAG, "OnBackInvokedDispatcher is null！");
            return;
        }
        OnBackInvokedCallback onBackInvokedCallback = this.mOnBackInvokedCallback;
        if (onBackInvokedCallback != null) {
            try {
                onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(onBackInvokedCallback);
            } catch (Exception e) {
                COUILog.e(TAG, "unregisterOnBackInvokedCallback fail: " + e.getMessage());
            }
            this.mOnBackInvokedCallback = null;
        }
        OnBackInvokedCallback onBackInvokedCallback2 = new OnBackInvokedCallback() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.35
            @Override // android.window.OnBackInvokedCallback
            public void onBackInvoked() {
                OnBackInvokedLocalListener onBackInvokedLocalListener = COUIBottomSheetDialog.this.mOnBackInvokedLocalListener;
                COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                if (onBackInvokedLocalListener != null) {
                    cOUIBottomSheetDialog.mOnBackInvokedLocalListener.onBackInvokedLocal();
                } else {
                    cOUIBottomSheetDialog.onBackPressed();
                }
            }
        };
        this.mOnBackInvokedCallback = onBackInvokedCallback2;
        try {
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, onBackInvokedCallback2);
        } catch (Exception e2) {
            COUILog.e(TAG, "registerOnBackInvokedCallback fail: " + e2.getMessage());
        }
    }

    private void registerBehaviorPullUpListener() {
        if (getBehavior() instanceof COUIBottomSheetBehavior) {
            this.mPanelPullUpListener = this.mCanPullUp ? getPanelPullUpListener() : null;
            ((COUIBottomSheetBehavior) getBehavior()).setPullUpListener(this.mPanelPullUpListener);
        }
    }

    private void registerPreDrawListener() {
        View view = this.mOutsideView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
        }
    }

    private void registerPullUpToDismissPanelListener() {
        if (getBehavior() instanceof COUIBottomSheetBehavior) {
            ((COUIBottomSheetBehavior) getBehavior()).setPullUpToDismissPanelListener(this.mPullUpToDismissPanelListener);
        }
    }

    private void releaseApplicationConfigChangeListener() {
        if (this.mComponentCallbacks != null) {
            getContext().unregisterComponentCallbacks(this.mComponentCallbacks);
        }
    }

    private void releaseApplyWindowInsetsListener() {
        Window window = getWindow();
        if (window != null) {
            window.getDecorView().setOnApplyWindowInsetsListener(null);
            this.mWindowInsetsListener = null;
        }
    }

    private void releaseBehaviorPullUpListener() {
        if (getBehavior() instanceof COUIBottomSheetBehavior) {
            ((COUIBottomSheetBehavior) getBehavior()).setPullUpListener(null);
            this.mPanelPullUpListener = null;
        }
    }

    private void releasePullUpToDismissPanelListener() {
        if (getBehavior() instanceof COUIBottomSheetBehavior) {
            ((COUIBottomSheetBehavior) getBehavior()).setPullUpToDismissPanelListener(null);
        }
    }

    private void releaseResizeHelper() {
        COUIPanelAdjustResizeHelper cOUIPanelAdjustResizeHelper = this.mAdjustResizeHelper;
        if (cOUIPanelAdjustResizeHelper != null) {
            cOUIPanelAdjustResizeHelper.releaseData();
            this.mAdjustResizeHelper = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeOSDKViewTreeObserver() {
        com.oplus.wrapper.view.ViewTreeObserver viewTreeObserver = this.mOSDKViewTreeObserver;
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnComputeInternalInsetsListener(this.mOSDKComputeListener);
            this.mOSDKViewTreeObserver = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeOnPreDrawListener() {
        View view = this.mOutsideView;
        if (view != null) {
            view.getViewTreeObserver().removeOnPreDrawListener(this.mOnPreDrawListener);
        }
    }

    private void resetAnimationFlag() {
        this.mAnimationFlag = 0;
    }

    private void resetNavigationBarColor() {
        setNavigationBarColor(getNavColor());
    }

    private void resetParentViewStyle(Configuration configuration) {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout == null) {
            return;
        }
        COUIViewMarginUtil.setMargin(cOUIPanelPercentFrameLayout, 3, 0);
    }

    private void resetWindowImeAnimFlags() {
        this.mAdjustResizeEnable = true;
        int i = 0;
        this.mIsNeedShowKeyboard = false;
        Window window = getWindow();
        getAdjustResizeHelper().setWindowType(window.getAttributes().type);
        int i2 = window.getAttributes().softInputMode & 15;
        if (i2 != 5 || isInMultiWindowMode() || this.mIsInWindowFloatingMode) {
            i = i2;
        } else {
            this.mIsNeedShowKeyboard = true;
        }
        window.setSoftInputMode(i | 48);
    }

    public static int resolveDialogTheme(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.couiBottomSheetDialogStyle, typedValue, true);
        return typedValue.resourceId;
    }

    private int resolveFollowHandVerticalY(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8 = this.mFollowHandCoordinatorOnScreen[1];
        int iMax = Math.max(i8, i4 + i5);
        int i9 = ((i - i2) - i3) - i5;
        int i10 = this.mFollowHandPlacementAllowedFlags;
        boolean z = (i10 & 1) != 0;
        boolean z2 = (i10 & 2) != 0;
        boolean z3 = (i10 & 4) != 0;
        boolean z4 = (i10 & 8) != 0;
        Rect rect = this.mFollowHandAnchorRectInScreen;
        int i11 = rect.bottom;
        int i12 = i11 + i5;
        if (z && i12 >= iMax && i12 <= i9) {
            this.mFollowHandCurrentBranch = BRANCH_FOLLOW_HAND_BELOW_ANCHOR;
            return i12 - i8;
        }
        int i13 = rect.top;
        int i14 = (i13 - i5) - i2;
        if (z2 && i14 >= iMax && i14 <= i9) {
            this.mFollowHandCurrentBranch = BRANCH_FOLLOW_HAND_ABOVE_ANCHOR;
            return i14 - i8;
        }
        if (z3 || z4) {
            if (i9 < iMax) {
                this.mFollowHandCurrentBranch = BRANCH_FOLLOW_HAND_SIDE_CLAMP_OVERFLOW;
                return i6;
            }
            this.mFollowHandCurrentBranch = BRANCH_FOLLOW_HAND_SIDE_ANCHOR;
            return Math.max(i6, Math.min(MathUtils.clamp(((i11 + i13) / 2) - (i2 / 2), iMax, i9) - i8, i7));
        }
        if (z) {
            this.mFollowHandCurrentBranch = BRANCH_FOLLOW_HAND_BELOW_ANCHOR;
            return Math.max(i6, Math.min(MathUtils.clamp(i12, iMax, i9) - i8, i7));
        }
        if (z2) {
            this.mFollowHandCurrentBranch = BRANCH_FOLLOW_HAND_ABOVE_ANCHOR;
            return Math.max(i6, Math.min(MathUtils.clamp(i14, iMax, i9) - i8, i7));
        }
        this.mFollowHandCurrentBranch = BRANCH_FOLLOW_HAND_BELOW_ANCHOR;
        return i6;
    }

    private void restoreFollowHandBottomSheetBehaviorIfDetached() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout == null || this.mFollowHandDetachedBottomSheetBehavior == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = cOUIPanelPercentFrameLayout.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.LayoutParams)) {
            this.mFollowHandDetachedBottomSheetBehavior = null;
            return;
        }
        CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
        if (layoutParams2.getBehavior() == null) {
            layoutParams2.setBehavior(this.mFollowHandDetachedBottomSheetBehavior);
            View view = this.mCoordinatorLayout;
            if (view != null) {
                view.requestLayout();
            }
        }
        this.mFollowHandDetachedBottomSheetBehavior = null;
    }

    private void restoreScreenWidth() {
        if (this.mOriginWidth == -1) {
            return;
        }
        try {
            Resources resources = getContext().getResources();
            Configuration configuration = resources.getConfiguration();
            configuration.screenWidthDp = this.mOriginWidth;
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            Log.d(TAG, "restoreScreenWidth : PreferWidth=" + this.mPreferWidth + " ,OriginWidth=" + this.mOriginWidth);
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
            if (cOUIPanelPercentFrameLayout != null) {
                cOUIPanelPercentFrameLayout.delPreferWidth();
            }
        } catch (Exception unused) {
            Log.d(TAG, "restoreScreenWidth : failed to updateConfiguration");
        }
    }

    private boolean reversalAnimation(final Animator.AnimatorListener animatorListener, boolean z) {
        COUISpringAnimation cOUISpringAnimation;
        COUISpringAnimation cOUISpringAnimation2;
        if (this.mDesignBottomSheetFrameLayout == null || (cOUISpringAnimation = this.mTranslationAndScaleSpringAnimation) == null || !cOUISpringAnimation.mRunning || (cOUISpringAnimation2 = this.mAlphaSpringAnimation) == null || !cOUISpringAnimation2.mRunning) {
            return false;
        }
        if (z) {
            cOUISpringAnimation.animateToFinalPosition(getRevertAnimationFinalPositionToShow());
            this.mAlphaSpringAnimation.animateToFinalPosition(getRevertAnimationFinalPositionToShow());
        } else {
            float revertAnimationFinalPositionToHide = getRevertAnimationFinalPositionToHide();
            if (this.mDesignBottomSheetFrameLayout.getRatio() == 1.0f) {
                revertAnimationFinalPositionToHide = Math.max(getRevertAnimationFinalPositionToHide(), getTranslationDistance());
            }
            this.mTranslationAndScaleSpringAnimation.animateToFinalPosition(revertAnimationFinalPositionToHide);
            this.mAlphaSpringAnimation.animateToFinalPosition(revertAnimationFinalPositionToHide);
            OnAnimationListener onAnimationListener = this.mAnimationListener;
            if (onAnimationListener != null) {
                onAnimationListener.onDismissAnimationStart();
            }
        }
        this.mTranslationAndScaleSpringAnimation.removeEndListener(this.mTranslationAndScaleEndListener);
        COUIDynamicAnimation.OnAnimationEndListener onAnimationEndListener = new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.36
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f, float f2) {
                Animator.AnimatorListener animatorListener2 = animatorListener;
                if (z2) {
                    animatorListener2.onAnimationCancel(null);
                } else {
                    animatorListener2.onAnimationEnd(null);
                }
            }
        };
        this.mTranslationAndScaleEndListener = onAnimationEndListener;
        this.mTranslationAndScaleSpringAnimation.addEndListener(onAnimationEndListener);
        return true;
    }

    private static int sanitizeFollowHandPlacementFlags(int i) {
        int i2 = i & 15;
        if (i2 != 0) {
            return i2;
        }
        return 15;
    }

    private void saveActivityContextToGetMultiWindowInfo(Context context) {
        Activity activityContextToActivity = UIUtil.contextToActivity(context);
        if (activityContextToActivity != null) {
            this.mActivityWeakReference = new WeakReference<>(activityContextToActivity);
        }
    }

    private void scheduleFollowHandShowingAnimAfterLayoutStable(final Animator.AnimatorListener animatorListener) throws Resources.NotFoundException {
        final COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout == null) {
            return;
        }
        android.view.ViewTreeObserver viewTreeObserver = cOUIPanelPercentFrameLayout.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            if (this.mIsShowInDialogFragment) {
                viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.20
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() throws Resources.NotFoundException {
                        int measuredWidth = cOUIPanelPercentFrameLayout.getMeasuredWidth();
                        int measuredHeight = cOUIPanelPercentFrameLayout.getMeasuredHeight();
                        if (measuredWidth == 0 || measuredHeight == 0) {
                            return;
                        }
                        if (cOUIPanelPercentFrameLayout.getViewTreeObserver().isAlive()) {
                            cOUIPanelPercentFrameLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        }
                        COUIBottomSheetDialog.this.startFollowHandShowingAnim(animatorListener);
                    }
                });
            } else {
                startFollowHandShowingAnim(animatorListener);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlphaViewAlpha(float f) {
        View view = this.mBottomSheetDialogAlphaView;
        if (view != null) {
            view.setAlpha(f);
        }
        if (isBluring()) {
            updateBlurAlphaParams(f);
            COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.mShadowEdgeDrawable;
            if (cOUIShadowEdgeDrawable != null) {
                cOUIShadowEdgeDrawable.setAlpha((int) (f * 255.0f));
            }
        }
    }

    private void setBackgroundBlur(boolean z, AnimLevel animLevel, boolean z2) {
        if (!z || COUIVersionUtil.getOSVersionCode() < 40) {
            return;
        }
        if (UIUtil.confirmLevelAnim(animLevel)) {
            this.mAlwayBlur = z2;
            this.mBackgroundBlurBuilder.setAlwayBlur(z2);
        }
        this.mBackgroundBlurBuilder.setUseBackgroundBlur(z, animLevel);
    }

    private void setContentViewLocal(View view) {
        if (this.mIsShowInDialogFragment) {
            super.setContentView(view);
        } else {
            ensureDraggableContentLayout();
            this.mDraggableConstraintLayout.removeContentView();
            this.mDraggableConstraintLayout.addContentView(view);
            super.setContentView(this.mDraggableConstraintLayout);
        }
        this.mContentView = view;
    }

    private void setDefaultSpringStartEndValue() {
        this.mStartValueOfTranslateAnimation = 0.0f;
        this.mEndValueOfTranslateAnimation = 100.0f;
    }

    private void setElevation() throws Resources.NotFoundException {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_bottom_sheet_dialog_elevation);
        int color = getContext().getColor(R.color.coui_panel_follow_hand_spot_shadow_color);
        cOUIPanelPercentFrameLayout.getResources().getDimensionPixelOffset(R.dimen.support_shadow_size_level_for_lowerP);
        ShadowUtils.setElevationToView(cOUIPanelPercentFrameLayout, 3, dimensionPixelOffset, color);
    }

    private void setFocusChangeFalseIfHasnotEdittext() {
        if (this.mFocusChange == null && hasEditText((ViewGroup) getWindow().getDecorView().getRootView())) {
            this.mFocusChange = Boolean.TRUE;
        }
    }

    private void setFrameRate(COUISpringAnimation cOUISpringAnimation) {
        if (!this.mIsVSdk || this.mDesignBottomSheetFrameLayout == null) {
            return;
        }
        int i = this.mADFRFeatureType;
        if (i == 2) {
            COUIBottomSheetDialog$$ExternalSyntheticLambda0 cOUIBottomSheetDialog$$ExternalSyntheticLambda0 = new COUIBottomSheetDialog$$ExternalSyntheticLambda0();
            cOUIBottomSheetDialog$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation.addUpdateListener(cOUIBottomSheetDialog$$ExternalSyntheticLambda0);
            cOUISpringAnimation.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.24
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
                public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                    COUILog.d(COUIBottomSheetDialog.TAG, "COUISpringAnimation LEVEL_HIGH_PRECISION onAnimatorEnd: DynamicFrameRateManager.FRAME_RATE_END");
                    DynamicFrameRateManager.setFrameRate(COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout, 10101, -2, (Bundle) null);
                }
            });
            return;
        }
        if (i == 1) {
            COUILog.d(TAG, "COUISpringAnimation LEVEL_LOW_PRECISION onAnimatorStart: DynamicFrameRateManager.LOW_PRECISION_FRAME_RATE");
            DynamicFrameRateManager.setFrameRate(this.mDesignBottomSheetFrameLayout, 10101, -1, (Bundle) null);
            cOUISpringAnimation.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.25
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
                public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                    COUILog.d(COUIBottomSheetDialog.TAG, "COUISpringAnimation LEVEL_LOW_PRECISION onAnimatorEnd: DynamicFrameRateManager.FRAME_RATE_END");
                    DynamicFrameRateManager.setFrameRate(COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout, 10101, -2, (Bundle) null);
                }
            });
        } else if (i == 0) {
            COUILog.d(TAG, "COUISpringAnimation LEVEL_DEFAULT do nothing");
        }
    }

    private void setHideDragViewHeight() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mDraggableConstraintLayout.getDrawLayout().getLayoutParams();
        int i = this.mHideDragViewHeight;
        if (i > 0) {
            marginLayoutParams.height = i;
        } else {
            marginLayoutParams.height = getContext().getResources().getDimensionPixelSize(R.dimen.coui_panel_drag_view_hide_height);
        }
        marginLayoutParams.topMargin = 0;
        this.mDraggableConstraintLayout.getDrawLayout().setLayoutParams(marginLayoutParams);
    }

    private void setNavigation() {
        if (!this.mIsGestureNavigation) {
            getWindow().setDecorFitsSystemWindows(false);
            getWindow().setNavigationBarContrastEnforced(false);
        } else {
            getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() | 512);
            getWindow().setNavigationBarContrastEnforced(false);
            setNavigationBarColor(0);
        }
    }

    private void setNavigationBarColor(int i) {
        if (unNeedNavigationCustomView()) {
            getWindow().setNavigationBarColor(i);
        } else {
            getWindow().setNavigationBarColor(0);
        }
        setNavigationCustomViewColor(i);
        COUILog.d(TAG, "setNavigationBarColor color: " + Integer.toHexString(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNavigationBarColorAlpha(float f) {
        if (this.mColorMask == 0) {
            return;
        }
        int i = (int) (f * this.mOutsideViewBackgroundAlpha);
        if (i > 0) {
            setNavigationBarColor(Color.argb(i, 0, 0, 0));
        } else {
            setNavigationBarColor(0);
            getWindow().setNavigationBarContrastEnforced(false);
        }
    }

    private void setNavigationCustomViewColor(int i) {
        View view;
        if (unNeedNavigationCustomView() || (view = this.mNavigationCustomView) == null) {
            return;
        }
        if (this.mCouiPanelEdgeToEdgeEnable) {
            view.setBackground(getNavigationDrawable(i));
        } else {
            view.setBackgroundColor(i);
            this.mNavigationCustomView.setAlpha(1.0f);
        }
    }

    private void setNavigationCustomViewHeight(WindowInsets windowInsets) {
        if (unNeedNavigationCustomView() || windowInsets == null || this.mNavigationCustomView == null) {
            return;
        }
        int i = windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom;
        this.mNavigationCustomView.getLayoutParams().height = Math.max(0, i);
    }

    private void setPanelHeight() {
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null) {
            ViewGroup.LayoutParams layoutParams = cOUIPanelContentLayout.getLayoutParams();
            int i = this.mPanelHeight;
            if (i != 0) {
                layoutParams.height = i;
            }
            this.mDraggableConstraintLayout.setLayoutParams(layoutParams);
        }
        WindowInsets windowInsets = this.mApplyWindowInsets;
        if (windowInsets != null) {
            initMaxHeight(windowInsets);
        }
    }

    private void setPanelWidth() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            ViewGroup.LayoutParams layoutParams = cOUIPanelPercentFrameLayout.getLayoutParams();
            int i = this.mPanelWidth;
            if (i != 0) {
                layoutParams.width = i;
            }
            this.mDesignBottomSheetFrameLayout.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPulledUpViewPaddingBottom(int i) {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout;
        if (this.mPulledUpView == null || (cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout) == null) {
            return;
        }
        if (TextUtils.equals(cOUIPanelPercentFrameLayout.getClass().getSimpleName(), this.mPulledUpView.getClass().getSimpleName())) {
            i += this.mPanelPaddingBottom;
        }
        View view = this.mPulledUpView;
        view.setPadding(view.getPaddingLeft(), this.mPulledUpView.getPaddingTop(), this.mPulledUpView.getPaddingRight(), i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShadowEdgeDrawableCallback(View view) {
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.mShadowEdgeDrawable;
        if (cOUIShadowEdgeDrawable != null) {
            cOUIShadowEdgeDrawable.setCallback(view);
        }
    }

    private void setSpringStartPosition(float f) {
        this.mAppearSpringAnim.setStartValue(f);
    }

    private void setStatusBarTransparentAndFont(Window window) {
        int i;
        if (window == null) {
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        int i2 = systemUiVisibility | 1024;
        window.setStatusBarColor(0);
        window.addFlags(Integer.MIN_VALUE);
        if (COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(getContext())) {
            i = i2 & (-8193);
            if (!this.mManualAppearanceLightNavigationBars) {
                i = i2 & (-8209);
            }
        } else {
            i = systemUiVisibility | 9472;
        }
        decorView.setSystemUiVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrokeEffectEnable() {
        if (this.mDesignBottomSheetFrameLayout == null) {
            return;
        }
        if (this.mShadowEdgeDrawable == null) {
            initShadowEdgeDrawable();
        }
        if (this.mAlwayBlur) {
            this.mShadowEdgeDrawable.setDrawableEnabled(true);
            return;
        }
        if (!isBluring()) {
            this.mShadowEdgeDrawable.setDrawableEnabled(false);
            return;
        }
        boolean z = this.mStokeEnable;
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.mShadowEdgeDrawable;
        if (z) {
            cOUIShadowEdgeDrawable.setDrawableEnabled(true);
        } else {
            cOUIShadowEdgeDrawable.setDrawableEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldHandlePanelUpdateNavBarColor() {
        if (this.mIsHandlePanel) {
            return COUIPanelMultiWindowUtils.isNormalLandScreen(getContext(), this.mConfiguration);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldUpdatePanelMarginBottom(WindowInsets windowInsets) {
        return windowInsets == null || this.mApplyWindowInsets == null || this.mDesignBottomSheetFrameLayout == null || windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom != this.mApplyWindowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom || this.mPanelRatio != this.mDesignBottomSheetFrameLayout.getRatio();
    }

    private void snapToTop() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            this.mSnapStartBottom = cOUIPanelPercentFrameLayout.getBottom();
        }
        this.mIsAppearSpringAnimStared = true;
        this.mAppearSpringAnim.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startFollowHandShowingAnim(Animator.AnimatorListener animatorListener) throws Resources.NotFoundException {
        syncFollowHandCoordinatorScreenTopOffset();
        if (haveEnoughSpace()) {
            invalidateFollowHandPosition();
            applyFollowHandTransparentNavigationBar();
            addAnimationFlag(8);
            addAnimationFlag(4);
        } else {
            if (this.mFollowHandFallbackVerticalEdgeWhenInsufficientSpace) {
                positionFollowHandPanelBottomCenterWhenInsufficientSpace();
            } else {
                centerFollowHandPanelOnScreen();
            }
            addAnimationFlag(8);
            addAnimationFlag(4);
            addAnimationFlag(2);
        }
        this.mIsAnimationInFirst = true;
        doTranslationAndScaleSpringAnimaion(animatorListener);
        doAlphaSpringAnimaion(null);
    }

    private void startListeningForBackCallbacks(View view) {
        if (view.isAttachedToWindow()) {
            registerBackCallback(view);
        } else {
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.34
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view2) {
                    COUIBottomSheetDialog.this.registerBackCallback(view2);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                    view2.removeOnAttachStateChangeListener(this);
                    if (COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout != null) {
                        COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                        cOUIBottomSheetDialog.stopListeningForBackCallbacks(cOUIBottomSheetDialog.mDesignBottomSheetFrameLayout);
                    }
                }
            });
        }
    }

    private void startReleaseAnim(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            this.mPanelViewTranslationAnimationSet.addListener(animatorListener);
        }
        this.mPanelViewTranslationAnimationSet.start();
    }

    private void startReleaseAnimInTinyScreen(float f, float f2, float f3, Animator.AnimatorListener animatorListener) {
        this.mPanelViewTranslationAnimationSet.playTogether(createPanelTranslateAnimation(f, f2, this.mTranslateHidingDuration, new COUIOutEaseInterpolator()), createOutsideAlphaAnimation(false, DEFAULT_ALPHA_HIDING_ANIMATOR_DURATION, new COUIEaseInterpolator()));
        startReleaseAnim(animatorListener);
    }

    private void startShowingAnim(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            this.mPanelViewTranslationAnimationSet.addListener(animatorListener);
        }
        this.mPanelViewTranslationAnimationSet.start();
    }

    private void startShowingAnimInTinyScreen(int i, Animator.AnimatorListener animatorListener) {
        this.mPanelViewTranslationAnimationSet.playTogether(createOutsideAlphaAnimation(true, SHOW_HEIGHT_ANIM_DURATION_IN_TINY_SCREEN, (PathInterpolator) OUTSIDE_ALPHA_ANIM_INTERPOLATOR));
        setSpringStartPosition(this.mFirstShowCollapsed ? this.mPeekHeight : getContentViewHeightWithMargins() + i);
        snapToTop();
        startShowingAnim(animatorListener);
    }

    private void stopCurrentRunningViewTranslationAnim() {
        AnimatorSet animatorSet = this.mPanelViewTranslationAnimationSet;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.mIsInterruptingAnim = true;
            this.mPanelViewTranslationAnimationSet.end();
        }
        COUISpringAnimation cOUISpringAnimation = this.mTranslationAndScaleSpringAnimation;
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.cancel();
        }
        COUISpringAnimation cOUISpringAnimation2 = this.mAlphaSpringAnimation;
        if (cOUISpringAnimation2 != null && cOUISpringAnimation2.mRunning) {
            cOUISpringAnimation2.cancel();
        }
        if (this.mIsInTinyScreen && this.mIsAppearSpringAnimStared) {
            this.mAppearSpringAnim.cancel();
        }
    }

    private void stopFeedbackAnimation() {
        Spring spring = this.mDisableFastCloseFeedbackSpring;
        if (spring == null || spring.getVelocity() == 0.0d) {
            return;
        }
        this.mDisableFastCloseFeedbackSpring.setAtRest();
        this.mDisableFastCloseFeedbackSpring = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopListeningForBackCallbacks(View view) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
        if (onBackInvokedDispatcherFindOnBackInvokedDispatcher == null || (onBackInvokedCallback = this.mOnBackInvokedCallback) == null) {
            return;
        }
        onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(onBackInvokedCallback);
        this.mOnBackInvokedCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void superDismiss() {
        if (DEBUG) {
            Log.d(TAG, "superDismiss");
        }
        try {
            this.mIsRevertAnimationFromSettlingAnimation = false;
            clearFollowHandRecordedPlacement();
            restoreFollowHandBottomSheetBehaviorIfDetached();
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
            if (cOUIPanelPercentFrameLayout != null) {
                cOUIPanelPercentFrameLayout.setTranslationY(0.0f);
            }
            super.dismiss();
            OnAnimationListener onAnimationListener = this.mAnimationListener;
            if (onAnimationListener != null) {
                onAnimationListener.onDismissAnimationEnd();
            }
            this.mIsExecutingDismissAnim = false;
            clearAppearanceLightNavigationBars();
        } catch (Exception e) {
            Log.e(TAG, e.getMessage(), e);
        }
    }

    private void syncFollowHandAnchorRectInScreen(View view) {
        if (this.mFollowHandUseAnchorActualDisplayRect) {
            fillAnchorActualDisplayRectInScreen(view, this.mFollowHandAnchorRectInScreen);
            return;
        }
        view.getLocationOnScreen(this.mFollowHandViewLocationOnScreenTemp);
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        float pivotX = view.getPivotX();
        float pivotY = view.getPivotY();
        int iRound = Math.round(((scaleX - 1.0f) * pivotX) + this.mFollowHandViewLocationOnScreenTemp[0]);
        int iRound2 = Math.round(((scaleY - 1.0f) * pivotY) + this.mFollowHandViewLocationOnScreenTemp[1]);
        this.mFollowHandAnchorRectInScreen.set(iRound, iRound2, measuredWidth + iRound, measuredHeight + iRound2);
    }

    private void syncFollowHandCoordinatorBottomSheetBehavior() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = cOUIPanelPercentFrameLayout.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
            if (!isFollowHand()) {
                if (this.mFollowHandDetachedBottomSheetBehavior != null) {
                    restoreFollowHandBottomSheetBehaviorIfDetached();
                    return;
                }
                return;
            }
            CoordinatorLayout.Behavior behavior = layoutParams2.getBehavior();
            if ((behavior != null || this.mFollowHandDetachedBottomSheetBehavior == null) && (behavior instanceof COUIBottomSheetBehavior)) {
                if (this.mFollowHandDetachedBottomSheetBehavior == null) {
                    this.mFollowHandDetachedBottomSheetBehavior = (COUIBottomSheetBehavior) behavior;
                }
                layoutParams2.setBehavior(null);
                View view = this.mCoordinatorLayout;
                if (view != null) {
                    view.requestLayout();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncFollowHandCoordinatorScreenTopOffset() {
        View view;
        if (isFollowHand() && (view = this.mCoordinatorLayout) != null) {
            view.getLocationOnScreen(this.mFollowHandCoordinatorOnScreen);
            return;
        }
        int[] iArr = this.mFollowHandCoordinatorOnScreen;
        iArr[0] = 0;
        iArr[1] = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void translateUpdate(float f) {
        if (this.mDesignBottomSheetFrameLayout != null) {
            if (!isBluring() || Color.alpha(this.mColorMask) <= 0) {
                this.mDesignBottomSheetFrameLayout.setTranslationY(f);
            } else {
                this.mDesignBottomSheetFrameLayout.setTranslationY(Math.round(f));
            }
            if (!this.mIsInterruptingAnim) {
                this.mCurrentParentViewTranslationY = f;
            }
            this.mIsInterruptingAnim = false;
        }
    }

    private void tryRecordFollowHandFirstShowPlacement(int i, int i2) {
        if (isFollowHand() && this.mDesignBottomSheetFrameLayout != null && this.mFollowHandRecordedPlacement == 0) {
            this.mFollowHandRecordedPlacement = i;
            this.mFollowHandRecordedSideVerticalMode = i2;
        }
    }

    private boolean unNeedNavigationCustomView() {
        return this.mIsGestureNavigation || this.mDesignBottomSheetFrameLayout == null;
    }

    private void updateBlurAlphaParams(float f) {
        float fMax = Math.max(0.0f, Math.min(1.0f, f));
        float[] fArr = this.mMixColorLight;
        float[] fArr2 = {fArr[0], fArr[1], fArr[2], fArr[3] * fMax};
        float[] fArr3 = this.mMixColorDark;
        float[] fArr4 = {fArr3[0], fArr3[1], fArr3[2], fArr3[3] * fMax};
        float[] fArr5 = this.mBlendColorLight;
        float[] fArr6 = {fArr5[0], fArr5[1], fArr5[2], fArr5[3] * fMax};
        float[] fArr7 = this.mBlendColorDark;
        float[] fArr8 = {fArr7[0], fArr7[1], fArr7[2], fArr7[3] * fMax};
        int iRound = Math.round(this.mBlurRadius * fMax);
        this.mBackgroundBlurBuilder.setMixColorLight(fArr2);
        this.mBackgroundBlurBuilder.setMixColorDark(fArr4);
        this.mBackgroundBlurBuilder.setBlendColorLight(fArr6);
        this.mBackgroundBlurBuilder.setBlendColorDark(fArr8);
        this.mBackgroundBlurBuilder.setBlurRadius(iRound);
        this.mBackgroundBlurBuilder.refreshBlurParams();
    }

    private void updateBottomSheetCenterVertical() {
        View view = this.mCoordinatorLayout;
        if (view == null) {
            Log.w(TAG, "updateBottomSheetCenterVertical: directly return for mCoordinatorLayout is null");
            return;
        }
        if (this.mDesignBottomSheetFrameLayout == null) {
            Log.i(TAG, "updateBottomSheetCenterVertical: directly return for mDesignBottomSheetFrameLayout is null");
            return;
        }
        int measuredHeight = view.getMeasuredHeight();
        int iMax = (int) Math.max(0.0f, ((measuredHeight - (this.mDesignBottomSheetFrameLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) r1).bottomMargin : 0)) / this.mDesignBottomSheetFrameLayout.getRatio()) - (this.mDesignBottomSheetFrameLayout.getHeight() / this.mDesignBottomSheetFrameLayout.getRatio()));
        if (this.mDesignBottomSheetFrameLayout.getBottom() + iMax <= measuredHeight) {
            this.mDesignBottomSheetFrameLayout.setY(iMax);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBottomSheetDialogAlphaView() {
        boolean zIsBluring = isBluring();
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (!zIsBluring) {
            this.mBottomSheetDialogAlphaView = cOUIPanelPercentFrameLayout;
        } else if (cOUIPanelPercentFrameLayout != null) {
            this.mBottomSheetDialogAlphaView = cOUIPanelPercentFrameLayout.getChildAt(0);
        }
    }

    private void updateFitToContents() {
        if (this.mIsHandlePanel) {
            if (this.mDesignBottomSheetFrameLayout == null) {
                Log.e(TAG, "updateFitToContents: mDesignBottomSheetFrameLayout is null");
                return;
            }
            BottomSheetBehavior<FrameLayout> behavior = getBehavior();
            if (behavior instanceof COUIBottomSheetBehavior) {
                ((COUIBottomSheetBehavior) behavior).setFitToContents(COUIPanelMultiWindowUtils.isNormalLandScreen(getContext(), this.mConfiguration));
            }
        }
    }

    private void updateListeningForBackCallbacks() {
        boolean z = this.mCancelable;
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (z) {
            startListeningForBackCallbacks(cOUIPanelPercentFrameLayout);
        } else {
            stopListeningForBackCallbacks(cOUIPanelPercentFrameLayout);
        }
    }

    private void updatePaddingBottom() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            this.mPanelPaddingBottom = cOUIPanelPercentFrameLayout.getRatio() == 2.0f ? 0 : this.mDefaultPaddingBottom;
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout2 = this.mDesignBottomSheetFrameLayout;
            cOUIPanelPercentFrameLayout2.setPaddingRelative(cOUIPanelPercentFrameLayout2.getPaddingStart(), this.mDesignBottomSheetFrameLayout.getPaddingTop(), this.mDesignBottomSheetFrameLayout.getPaddingEnd(), this.mPanelPaddingBottom);
            ((COUIBottomSheetBehavior) getBehavior()).setPanelPaddingBottom(this.mPanelPaddingBottom);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePanelMarginBottom(Configuration configuration, WindowInsets windowInsets) throws Resources.NotFoundException {
        if (windowInsets == null || configuration == null || this.mDesignBottomSheetFrameLayout == null) {
            return;
        }
        int panelMarginBottom = COUIPanelMultiWindowUtils.getPanelMarginBottom(getContext(), configuration, windowInsets, this.mIsHandlePanel, this.mCouiPanelEdgeToEdgeEnable);
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) this.mDesignBottomSheetFrameLayout.getLayoutParams();
        if (((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin != panelMarginBottom) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = panelMarginBottom;
        }
    }

    public boolean canPullUp() {
        return this.mCanPullUp;
    }

    public void delPreferWidth() {
        restoreScreenWidth();
        this.mPreferWidth = -1;
        this.mOriginWidth = -1;
        Log.d(TAG, "delPreferWidth");
    }

    public void dismiss(boolean z) {
        if (!isShowing() || !z || this.mIsExecutingDismissAnim) {
            superDismiss();
            return;
        }
        hideKeyboard();
        if (getBehavior().getState() != 5) {
            dismissWithInterruptibleAnim();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        COUIPanelContentLayout cOUIPanelContentLayout;
        int action = motionEvent.getAction();
        if ((action == 1 || action == 3) && (cOUIPanelContentLayout = this.mDraggableConstraintLayout) != null && cOUIPanelContentLayout.mIsTurnOnAnim) {
            cOUIPanelContentLayout.mIsTurnOnAnim = false;
            cOUIPanelContentLayout.dragBgEndAnim();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void doBlurInternal() throws ClassNotFoundException {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout == null) {
            Log.e(TAG, "doBlurInternal mDesignBottomSheetFrameLayout == null");
            return;
        }
        cOUIPanelPercentFrameLayout.setUseBackgroundBlur(this.mBackgroundBlurBuilder.mUseBackgroundBlur);
        COUIBackgroundBlurBuilder cOUIBackgroundBlurBuilder = this.mBackgroundBlurBuilder;
        if (cOUIBackgroundBlurBuilder.mUseBackgroundBlur) {
            cOUIBackgroundBlurBuilder.setTargetView(this.mDesignBottomSheetFrameLayout);
            applyBlurParams();
            int oSVersionCode = COUIVersionUtil.getOSVersionCode();
            COUIBackgroundBlurBuilder cOUIBackgroundBlurBuilder2 = this.mBackgroundBlurBuilder;
            if (oSVersionCode <= 37) {
                cOUIBackgroundBlurBuilder2.setSmoothWeight(COUIContextUtil.getAttrFloat(R.attr.couiRoundCornerXXXXLWeight, getContext()));
            } else {
                cOUIBackgroundBlurBuilder2.setSmoothWeight(getContext().getResources().getFloat(R.dimen.weight_16_1_large));
            }
            refresBlurCorner();
            this.mBackgroundBlurBuilder.applyBlurBackground();
        }
    }

    public COUIPanelAdjustResizeHelper getAdjustResizeHelper() {
        if (this.mAdjustResizeHelper == null) {
            this.mAdjustResizeHelper = new COUIPanelAdjustResizeHelper();
        }
        return this.mAdjustResizeHelper;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog
    public BottomSheetBehavior<FrameLayout> getBehavior() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null && this.mFollowHandDetachedBottomSheetBehavior != null) {
            ViewGroup.LayoutParams layoutParams = cOUIPanelPercentFrameLayout.getLayoutParams();
            if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior() == null) {
                return this.mFollowHandDetachedBottomSheetBehavior;
            }
        }
        return super.getBehavior();
    }

    public boolean getCanPerformHapticFeedback() {
        return this.mCanPerformHapticFeedback;
    }

    public Button getCenterButton() {
        if (getWindow() != null) {
            return (Button) getWindow().findViewById(android.R.id.button3);
        }
        return null;
    }

    public View getContentView() {
        return this.mContentView;
    }

    public int getDialogHeight() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            return cOUIPanelPercentFrameLayout.getHeight();
        }
        return 0;
    }

    public int getDialogMaxHeight() {
        View view = this.mCoordinatorLayout;
        if (view != null) {
            return view.getMeasuredHeight();
        }
        return 0;
    }

    public COUIPanelContentLayout getDragableLinearLayout() {
        return this.mDraggableConstraintLayout;
    }

    public boolean getIsHandlePanel() {
        return this.mIsHandlePanel;
    }

    public boolean getIsInWindowFloatingMode() {
        return this.mIsInWindowFloatingMode;
    }

    public Button getLeftButton() {
        if (getWindow() != null) {
            return (Button) getWindow().findViewById(android.R.id.button2);
        }
        return null;
    }

    public float getOutsideViewAlpha(float f) {
        return !this.mIsInTinyScreen ? f : Math.max(0.0f, f - 0.5f) * 2.0f;
    }

    public int getPeekHeight() {
        return this.mPeekHeight;
    }

    public Button getRightButton() {
        if (getWindow() != null) {
            return (Button) getWindow().findViewById(android.R.id.button1);
        }
        return null;
    }

    @Override // android.app.Dialog
    public void hide() {
        COUIPanelContentLayout cOUIPanelContentLayout;
        if (!this.mIsShowInDialogFragment || (cOUIPanelContentLayout = this.mDraggableConstraintLayout) == null || cOUIPanelContentLayout.findFocus() == null) {
            super.hide();
        }
    }

    public void hideDragView() {
        COUIPanelBarView cOUIPanelBarView = this.mPanelBarView;
        if (cOUIPanelBarView != null) {
            cOUIPanelBarView.setVisibility(4);
        }
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout == null || cOUIPanelContentLayout.getDrawLayout() == null) {
            return;
        }
        setHideDragViewHeight();
        this.mDraggableConstraintLayout.getDrawLayout().setVisibility(4);
        if (this.mDraggableConstraintLayout.getDragBgView() != null) {
            this.mDraggableConstraintLayout.getDragBgView().setVisibility(8);
        }
    }

    public boolean isFirstShowCollapsed() {
        return this.mFirstShowCollapsed;
    }

    public boolean isPanelHeightChangeAnimRunning() {
        return ((COUIBottomSheetBehavior) getBehavior()).isPanelHeightChangeAnimRunning();
    }

    public boolean isSkipCollapsed() {
        return this.mSkipCollapsed;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        this.mIsAppearSpringAnimStared = false;
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null && this.mSnapStartBottom != -1) {
            cOUIPanelPercentFrameLayout.layout(cOUIPanelPercentFrameLayout.getLeft(), this.mDesignBottomSheetFrameLayout.getTop(), this.mDesignBottomSheetFrameLayout.getRight(), this.mSnapStartBottom);
        }
        this.mSnapStartBottom = -1;
        BottomSheetDialogAnimatorListener bottomSheetDialogAnimatorListener = this.mBottomSheetDialogAnimatorListener;
        if (bottomSheetDialogAnimatorListener != null) {
            bottomSheetDialogAnimatorListener.onBottomSheetDialogExpanded();
        }
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
    public void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout == null || this.mSnapStartBottom == -1) {
            return;
        }
        if (f < 0.0f) {
            cOUIPanelPercentFrameLayout.layout(cOUIPanelPercentFrameLayout.getLeft(), this.mDesignBottomSheetFrameLayout.getTop(), this.mDesignBottomSheetFrameLayout.getRight(), (int) (this.mSnapStartBottom - f));
        }
        this.mDesignBottomSheetFrameLayout.setTranslationY(Math.round(f));
        if (!this.mIsInterruptingAnim) {
            this.mCurrentParentViewTranslationY = this.mDesignBottomSheetFrameLayout.getTranslationY();
        }
        this.mIsInterruptingAnim = false;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() throws Resources.NotFoundException, ClassNotFoundException {
        super.onAttachedToWindow();
        enforceChangeScreenWidth();
        refreshParams();
        resetWindowImeAnimFlags();
        if (!this.mSkipStatusBarTransparentAndFont) {
            setStatusBarTransparentAndFont(getWindow());
        }
        registerPreDrawListener();
        registerApplicationConfigChangeListener();
        registerBehaviorPullUpListener();
        registerPullUpToDismissPanelListener();
        initWindowInsetsListener();
        setNavigation();
        if (this.mDesignBottomSheetFrameLayout != null) {
            updateListeningForBackCallbacks();
        }
        Configuration configuration = getContext().getResources().getConfiguration();
        this.mConfiguration = configuration;
        if (!this.mIsExecutingDismissAnim) {
            updatePanelMarginBottom(configuration, this.mApplyWindowInsets);
        }
        doBlur();
        updateBottomSheetDialogAlphaView();
        COUIMaterialStateManager.INSTANCE.addOnMaterialStateChangedListener(this);
    }

    @Override // androidx.activity.ComponentDialog, android.app.Dialog
    public void onBackPressed() {
        WeakReference<Activity> weakReference = this.mActivityWeakReference;
        if (weakReference != null && weakReference.get() != null && this.mIsExecutingDismissAnim) {
            this.mActivityWeakReference.get().onBackPressed();
        }
        super.onBackPressed();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mConfiguration = getContext().getResources().getConfiguration();
        int identifier = getContext().getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            this.mStatusBarHeight = getContext().getResources().getDimensionPixelSize(identifier);
        }
        if (this.mIsInTinyScreen) {
            initPhysics();
        }
        initBehavior();
        initWindow();
        initDraggableConstraintLayoutSize();
        if (this.mFrameRate && COUIVersionUtil.checkOPlusViewSubSDK(34, 10)) {
            this.mADFRFeatureType = DynamicFrameRateManager.getDynamicFrameRateType();
            this.mIsVSdk = true;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        releaseResizeHelper();
        releaseApplyWindowInsetsListener();
        cancelAnim(this.mPanelViewTranslationAnimationSet);
        cancelAnim(this.mTranslationAndScaleSpringAnimation);
        cancelAnim(this.mAlphaSpringAnimation);
        releaseApplicationConfigChangeListener();
        releaseBehaviorPullUpListener();
        releasePullUpToDismissPanelListener();
        restoreScreenWidth();
        setShadowEdgeDrawableCallback(null);
        COUIMaterialStateManager.INSTANCE.removeOnMaterialStateChangedListener(this);
        super.onDetachedFromWindow();
        this.mBackgroundBlurBuilder.release();
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public CharSequence onDump() {
        StringBuilder sb = new StringBuilder("COUIBottomSheetDialog: strokeEnabled=");
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.mShadowEdgeDrawable;
        sb.append(cOUIShadowEdgeDrawable != null && cOUIShadowEdgeDrawable.mDrawableEnabled);
        return sb.toString();
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public void onMaterialStateChange(int i, boolean z) {
        if (i == 1) {
            this.mStokeEnable = z;
            setStrokeEffectEnable();
        }
    }

    @Override // android.app.Dialog
    public void onRestoreInstanceState(Bundle bundle) {
        this.mFocusChange = Boolean.valueOf(bundle.getBoolean(STATE_FOCUS_CHANGES, getFocusChange()));
        this.mLastStaticState = bundle.getInt(STATE_LAST_STATIC_CHANGES, 3);
        super.onRestoreInstanceState(bundle);
    }

    @Override // androidx.activity.ComponentDialog, android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        bundleOnSaveInstanceState.putBoolean(STATE_FOCUS_CHANGES, getFocusChange());
        bundleOnSaveInstanceState.putInt(STATE_LAST_STATIC_CHANGES, this.mLastStaticState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (z) {
            setFocusChangeFalseIfHasnotEdittext();
        }
        super.onWindowFocusChanged(z);
    }

    public void refresh() throws ClassNotFoundException {
        if (this.mDraggableConstraintLayout == null || this.mDesignBottomSheetFrameLayout == null) {
            Log.e(TAG, "refresh mDraggableConstraintLayout == null || mDesignBottomSheetFrameLayout == null");
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUIBottomSheetDialog, 0, R.style.DefaultBottomSheetDialog);
        this.mPanelDragViewDrawable = getTypedArrayDrawable(typedArrayObtainStyledAttributes, 8, R.drawable.coui_panel_drag_view);
        this.mPanelDragViewDrawableTintColor = typedArrayObtainStyledAttributes.getColor(9, COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorControls));
        this.mPanelBackground = getTypedArrayDrawable(typedArrayObtainStyledAttributes, 6, R.drawable.coui_default_panel_bg_without_shadow);
        this.mPanelBackgroundTintColor = typedArrayObtainStyledAttributes.getColor(7, COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorSurface));
        typedArrayObtainStyledAttributes.recycle();
        Drawable drawable = this.mPanelDragViewDrawable;
        if (drawable != null && this.mDraggableConstraintLayout != null) {
            drawable.setTint(this.mPanelDragViewDrawableTintColor);
            this.mDraggableConstraintLayout.setDragViewDrawable(this.mPanelDragViewDrawable);
            this.mDraggableConstraintLayout.refresh();
        }
        if (this.mPanelBackground != null) {
            if (getWindow() != null && !COUINavigationBarUtil.isGestureNavigation(getContext())) {
                setNavigationBarColor(getNavColor());
            }
            this.mPanelBackground.setTint(this.mPanelBackgroundTintColor);
            if (isBluring()) {
                applyBlurParams();
                if (this.mDesignBottomSheetFrameLayout.isAttachedToWindow()) {
                    doBlurInternal();
                }
            } else {
                COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
                if (cOUIPanelPercentFrameLayout != null) {
                    cOUIPanelPercentFrameLayout.setBackground(this.mPanelBackground);
                }
                COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
                if (cOUIPanelContentLayout != null) {
                    cOUIPanelContentLayout.setBackground(this.mIsShowInDialogFragment ? this.mPanelBackground : null);
                }
            }
        }
        this.mBackgroundBlurBuilder.setOriginDrawable(this.mPanelBackground);
        if (this.mShadowEdgeDrawable != null) {
            applyShadowEdgeParams();
        }
    }

    public void setAnchorView(View view) {
        if (view != null) {
            this.mAnchorView = view;
            clearFollowHandRecordedPlacement();
            getBehavior().setDraggable(false);
        }
    }

    public void setAnimationListener(OnAnimationListener onAnimationListener) {
        this.mAnimationListener = onAnimationListener;
    }

    public void setBlurryStateChangeListener(COUIBackgroundBlurBuilder.OnBlurryStateChangeListener onBlurryStateChangeListener) {
        this.mBlurryStateChangeListener = onBlurryStateChangeListener;
        onBlurryStateChangeListener.onBlurryStateChanged(isBluring());
    }

    public void setBottomButtonBar(boolean z, String str, View.OnClickListener onClickListener, String str2, View.OnClickListener onClickListener2, String str3, View.OnClickListener onClickListener3) {
        ensureDraggableContentLayout();
        this.mDraggableConstraintLayout.setUpBottomBar(z, str, onClickListener, str2, onClickListener2, str3, onClickListener3);
    }

    public void setBottomSheetDialogAnimatorListener(BottomSheetDialogAnimatorListener bottomSheetDialogAnimatorListener) {
        this.mBottomSheetDialogAnimatorListener = bottomSheetDialogAnimatorListener;
    }

    public void setCanPerformHapticFeedback(boolean z) {
        this.mCanPerformHapticFeedback = z;
    }

    public void setCanPullUp(boolean z) {
        if (this.mCanPullUp != z) {
            this.mCanPullUp = z;
            if (getBehavior() instanceof COUIBottomSheetBehavior) {
                this.mPanelPullUpListener = this.mCanPullUp ? getPanelPullUpListener() : null;
                ((COUIBottomSheetBehavior) getBehavior()).setPullUpListener(this.mPanelPullUpListener);
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.mCancelable != z) {
            this.mCancelable = z;
            if (this.mDesignBottomSheetFrameLayout == null || getWindow() == null) {
                return;
            }
            updateListeningForBackCallbacks();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.mCancelable) {
            this.mCancelable = true;
            if (this.mDesignBottomSheetFrameLayout != null && getWindow() != null) {
                startListeningForBackCallbacks(this.mDesignBottomSheetFrameLayout);
            }
        }
        this.mCanceledOnTouchOutside = z;
    }

    public void setCenterButton(String str, View.OnClickListener onClickListener) {
        ensureDraggableContentLayout();
        this.mDraggableConstraintLayout.setCenterButton(str, onClickListener);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public void setContentView(View view) {
        if (view == null) {
            Path$$ExternalSyntheticBUOutline0.m("ContentView can't be null");
            return;
        }
        COUIThemeOverlay.getInstance().applyThemeOverlays(getContext());
        setContentViewLocal(view);
        initView();
    }

    public void setCouiPanelEdgeToEdgeEnable(boolean z) {
        if (this.mCouiPanelEdgeToEdgeEnable != z) {
            this.mCouiPanelEdgeToEdgeEnable = z;
            initPeekHeight();
            getAdjustResizeHelper().setCouiPanelEdgeToEdgeEnable(this.mCouiPanelEdgeToEdgeEnable);
        }
    }

    public void setDialogOffsetListener(DialogOffsetListener dialogOffsetListener) {
        this.mDialogOffsetListener = dialogOffsetListener;
    }

    public void setDisableSubExpand(boolean z) {
        this.mDisableSubExpand = z;
    }

    public void setDragableLinearLayout(COUIPanelContentLayout cOUIPanelContentLayout, boolean z) {
        this.mDraggableConstraintLayout = cOUIPanelContentLayout;
        if (!this.mIsHandlePanel) {
            hideDragView();
        }
        if (cOUIPanelContentLayout != null) {
            View view = this.mDesignBottomSheetFrameLayout;
            if (view == null) {
                view = (ViewGroup) this.mDraggableConstraintLayout.getParent();
            }
            this.mPulledUpView = view;
            cOUIPanelContentLayout.setLayoutAtMaxHeight(this.mIsShowInMaxHeight);
            if (this.mHandleViewHasPressAnim) {
                cOUIPanelContentLayout.setDragViewPressAnim(true);
            }
            cOUIPanelContentLayout.setDragViewDrawable(this.mPanelDragViewDrawable);
        }
        if (z) {
            refresh();
        } else if (cOUIPanelContentLayout != null) {
            WindowInsets windowInsets = this.mApplyWindowInsets;
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
            cOUIPanelContentLayout.setNavigationMargin(null, windowInsets, cOUIPanelPercentFrameLayout != null && cOUIPanelPercentFrameLayout.getRatio() == 1.0f, this.mCouiPanelEdgeToEdgeEnable);
        }
        initDraggableConstraintLayoutSize();
    }

    public void setDraggable(boolean z) {
        if (this.mIsDraggable != z) {
            this.mIsDraggable = z;
            getBehavior().setDraggable(this.mIsDraggable);
        }
    }

    @Deprecated
    public void setExecuteNavColorAnimAfterDismiss(boolean z) {
        this.mIsExecuteNavColorAnimAfterDismiss = z;
    }

    @Deprecated
    public void setFinalNavColorAfterDismiss(int i) {
        this.mFinalNavColorAfterDismiss = i;
    }

    public void setFirstShowCollapsed(boolean z) {
        this.mFirstShowCollapsed = z;
    }

    public void setFollowHandPlacementAllowedFlags(int i) {
        int iSanitizeFollowHandPlacementFlags = sanitizeFollowHandPlacementFlags(i);
        if (this.mFollowHandPlacementAllowedFlags != iSanitizeFollowHandPlacementFlags) {
            this.mFollowHandPlacementAllowedFlags = iSanitizeFollowHandPlacementFlags;
            clearFollowHandRecordedPlacement();
        }
    }

    public void setFollowHandUseAnchorActualDisplayRect(boolean z) {
        if (this.mFollowHandUseAnchorActualDisplayRect != z) {
            this.mFollowHandUseAnchorActualDisplayRect = z;
            clearFollowHandRecordedPlacement();
        }
    }

    public void setFollowHandVerticalEdgeWhenInsufficientSpace(boolean z) {
        this.mFollowHandFallbackVerticalEdgeWhenInsufficientSpace = z;
    }

    public void setFollowWindowChange(boolean z) {
        this.mFocusChange = Boolean.valueOf(z);
    }

    public void setGlobalDrag(boolean z) {
        this.mGlobalDrag = z;
    }

    public void setHandleViewHasPressAnim(boolean z) {
        if (this.mHandleViewHasPressAnim != z) {
            this.mHandleViewHasPressAnim = z;
            COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
            if (cOUIPanelContentLayout == null) {
                return;
            }
            if (z) {
                cOUIPanelContentLayout.setDragViewPressAnim(true);
            } else {
                cOUIPanelContentLayout.removeDragViewPressAnim();
            }
        }
    }

    public void setHeight(int i) {
        this.mPanelHeight = i;
        setPanelHeight();
    }

    public void setHeightChangeAnim(boolean z) {
        ((COUIBottomSheetBehavior) getBehavior()).setHeightChangeAnim(z);
    }

    public void setIsHandlePanel(boolean z) {
        if (this.mIsHandlePanel != z) {
            this.mIsHandlePanel = z;
            if (this.mDraggableConstraintLayout == null) {
                return;
            }
            if (z) {
                showDragView();
            } else {
                hideDragView();
            }
        }
    }

    public void setIsInTinyScreen(boolean z, boolean z2) {
        this.mIsInTinyScreen = z;
        this.mIsFullScreenInTinyScreen = z2;
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            cOUIPanelPercentFrameLayout.setIsInTinyScreen(z);
        }
    }

    public void setIsInWindowFloatingMode(boolean z) {
        this.mIsInWindowFloatingMode = z;
    }

    public void setIsNeedOutsideViewAnim(boolean z) {
        this.mIsNeedOutsideViewAnim = z;
    }

    public void setIsShowInMaxHeight(boolean z) {
        this.mIsShowInMaxHeight = z;
        int i = z ? -1 : -2;
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null) {
            cOUIPanelContentLayout.setLayoutAtMaxHeight(z);
        }
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            ViewGroup.LayoutParams layoutParams = cOUIPanelPercentFrameLayout.getLayoutParams();
            layoutParams.height = i;
            this.mDesignBottomSheetFrameLayout.setLayoutParams(layoutParams);
            ((COUIBottomSheetBehavior) getBehavior()).setLayoutAtMaxHeight(this.mIsShowInMaxHeight);
        }
    }

    public void setLeftButton(String str, View.OnClickListener onClickListener) {
        ensureDraggableContentLayout();
        this.mDraggableConstraintLayout.setLeftButton(str, onClickListener);
    }

    public void setNavColor(int i) {
        this.mNavColor = i;
        if (getWindow() != null) {
            setNavigationBarColor(getNavColor());
        }
    }

    public void setNavigationBarIconFollowPanel() {
        COUIMaterialStateManager.INSTANCE.getClass();
        if (COUIMaterialStateManager.materialVersionCheck()) {
            this.mManualAppearanceLightNavigationBars = true;
            this.mAppearanceLightNavigationBars = true ^ COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(getContext());
        }
    }

    public void setOnBackInvokedLocalListener(OnBackInvokedLocalListener onBackInvokedLocalListener) {
        this.mOnBackInvokedLocalListener = onBackInvokedLocalListener;
    }

    public void setOnPanelHeightChangeAnimListener(COUIBottomSheetBehavior.OnPanelHeightChangeAnimListener onPanelHeightChangeAnimListener) {
        ((COUIBottomSheetBehavior) getBehavior()).setOnPanelHeightChangeAnimListener(onPanelHeightChangeAnimListener);
    }

    public void setOutSideViewTouchListener(View.OnTouchListener onTouchListener) {
        if (this.mOutsideView == null) {
            this.mOutsideView = findViewById(R.id.panel_outside);
        }
        this.mOutSideViewTouchListener = onTouchListener;
        View view = this.mOutsideView;
        if (view != null) {
            view.setOnTouchListener(onTouchListener);
        }
    }

    public void setOutsideMaskColor(int i) {
        this.mColorMask = i;
        View view = this.mOutsideView;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setPanelBackground(Drawable drawable) {
        if (this.mDesignBottomSheetFrameLayout == null || drawable == null || this.mPanelBackground == drawable) {
            return;
        }
        this.mPanelBackground = drawable;
        COUIBackgroundBlurBuilder cOUIBackgroundBlurBuilder = this.mBackgroundBlurBuilder;
        if (cOUIBackgroundBlurBuilder.mUseBackgroundBlur) {
            cOUIBackgroundBlurBuilder.setOriginDrawable(drawable);
            return;
        }
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null) {
            if (!this.mIsShowInDialogFragment) {
                drawable = null;
            }
            cOUIPanelContentLayout.setBackground(drawable);
        }
        this.mDesignBottomSheetFrameLayout.setBackground(this.mPanelBackground);
    }

    public void setPanelBackgroundTintColor(int i) {
        if (this.mDesignBottomSheetFrameLayout == null || this.mPanelBackground == null || this.mPanelBackgroundTintColor == i) {
            return;
        }
        this.mPanelBackgroundTintColor = i;
        if (getWindow() != null && !COUINavigationBarUtil.isGestureNavigation(getContext())) {
            setNavigationBarColor(getNavColor());
        }
        this.mPanelBackground.setTint(this.mPanelBackgroundTintColor);
        COUIBackgroundBlurBuilder cOUIBackgroundBlurBuilder = this.mBackgroundBlurBuilder;
        if (cOUIBackgroundBlurBuilder.mUseBackgroundBlur) {
            cOUIBackgroundBlurBuilder.setOriginDrawable(this.mPanelBackground);
            return;
        }
        this.mDesignBottomSheetFrameLayout.setBackground(this.mPanelBackground);
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null) {
            cOUIPanelContentLayout.setBackground(this.mIsShowInDialogFragment ? this.mPanelBackground : null);
        }
    }

    public void setPanelBarViewColor(int i) {
        COUIPanelBarView cOUIPanelBarView = this.mPanelBarView;
        if (cOUIPanelBarView != null) {
            cOUIPanelBarView.setBarColor(i);
        }
    }

    public void setPanelDismissTranslateDuration(float f) {
        this.mTranslateHidingDuration = f;
    }

    public void setPanelDragViewDrawable(Drawable drawable) {
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout == null || drawable == null || this.mPanelDragViewDrawable == drawable) {
            return;
        }
        this.mPanelDragViewDrawable = drawable;
        cOUIPanelContentLayout.setDragViewDrawable(drawable);
    }

    public void setPanelDragViewDrawableTintColor(int i) {
        Drawable drawable;
        if (this.mDraggableConstraintLayout == null || (drawable = this.mPanelDragViewDrawable) == null || this.mPanelDragViewDrawableTintColor == i) {
            return;
        }
        this.mPanelDragViewDrawableTintColor = i;
        drawable.setTint(i);
        this.mDraggableConstraintLayout.setDragViewDrawable(this.mPanelDragViewDrawable);
    }

    public void setPeekHeight(int i) {
        this.mPeekHeight = i;
    }

    public void setPhysicsParams(float f, float f2) {
        this.mAppearStiffness = f;
        this.mAppearDampingRatio = f2;
    }

    public void setPreferWidth(int i) {
        this.mPreferWidth = i;
        Fragment$5$$ExternalSyntheticOutline0.m(this.mPreferWidth, TAG, new StringBuilder("setPreferWidth =："));
    }

    public void setRegisterConfigurationChangeCallBack(boolean z) {
        this.mRegisterConfigurationChangeCallBack = z;
    }

    public void setRightButton(String str, View.OnClickListener onClickListener) {
        ensureDraggableContentLayout();
        this.mDraggableConstraintLayout.setRightButton(str, onClickListener);
    }

    public void setShouldRegisterWindowInsetsListener(boolean z) {
        this.mShouldRegisterWindowInsetsListener = z;
    }

    public void setShowInDialogFragment(boolean z) {
        this.mIsShowInDialogFragment = z;
    }

    public void setSkipCollapsed(boolean z) {
        this.mSkipCollapsed = z;
    }

    public void setSkipStatusBarTransparentAndFont(boolean z) {
        this.mSkipStatusBarTransparentAndFont = z;
    }

    public void setSupportExitBlockingAnimation(boolean z) {
        if (!COUIVersionUtil.checkOPlusViewSubSDK(34, 10) || this.mSupportExitBlockingAnimation == z) {
            return;
        }
        this.mSupportExitBlockingAnimation = z;
        operateBlockingAnimation();
    }

    public void setUseNormalSmoothCorner(boolean z) {
        if (RoundCornerUtil.isPathSupportSingleCorner() && RoundCornerUtil.isSmoothRoundRectOn() && COUIVersionUtil.getOSVersionCode() > 37) {
            this.mUseNormalSmoothCorner = z;
        }
    }

    public void setWidth(int i) {
        this.mPanelWidth = i;
        setPanelWidth();
    }

    @Override // android.app.Dialog
    public void show() {
        if (isShowing() && this.mIsExecutingDismissAnim && this.mSupportExitBlockingAnimation) {
            doParentViewTranslationShowingAnim(0, getPanelShowAnimListener());
        } else {
            applyAppearanceLightNavigationBars();
            super.show();
        }
    }

    public void showDragView() {
        COUIPanelBarView cOUIPanelBarView = this.mPanelBarView;
        if (cOUIPanelBarView != null) {
            cOUIPanelBarView.setVisibility(0);
        }
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout == null || cOUIPanelContentLayout.getDrawLayout() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mDraggableConstraintLayout.getDrawLayout().getLayoutParams();
        marginLayoutParams.height = getContext().getResources().getDimensionPixelSize(R.dimen.coui_panel_drag_view_height);
        marginLayoutParams.topMargin = getContext().getResources().getDimensionPixelSize(R.dimen.coui_panel_drag_view_shadow_margin_top);
        this.mDraggableConstraintLayout.getDrawLayout().setLayoutParams(marginLayoutParams);
        this.mDraggableConstraintLayout.getDrawLayout().setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T typeCasting(Class<T> cls, Object obj) {
        if (obj == 0 || !cls.isInstance(obj)) {
            return null;
        }
        return obj;
    }

    public boolean updateFollowHandPanelLocation() throws Resources.NotFoundException {
        if (this.mDesignBottomSheetFrameLayout == null) {
            Log.e(TAG, "update follow hand panel while config change error.");
            return false;
        }
        boolean zIsFollowHand = isFollowHand();
        this.mDesignBottomSheetFrameLayout.setHasAnchor(zIsFollowHand);
        if (!zIsFollowHand) {
            clearFollowHandRecordedPlacement();
        }
        boolean zHaveEnoughSpace = haveEnoughSpace();
        if (zIsFollowHand && zHaveEnoughSpace) {
            View view = this.mOutsideView;
            if (view != null) {
                view.setAlpha(0.0f);
            }
            this.mCurrentOutsideAlpha = 0.0f;
            invalidateFollowHandPosition();
            applyFollowHandTransparentNavigationBar();
        } else if (!zIsFollowHand) {
            updateBottomSheetCenterVertical();
            this.mDesignBottomSheetFrameLayout.setTranslationY(0.0f);
            this.mDesignBottomSheetFrameLayout.setTranslationX(0.0f);
        } else if (this.mFollowHandFallbackVerticalEdgeWhenInsufficientSpace) {
            positionFollowHandPanelBottomCenterWhenInsufficientSpace();
        } else {
            centerFollowHandPanelOnScreen();
        }
        if (this.mColorMask == 0) {
            setElevation();
            return true;
        }
        this.mDesignBottomSheetFrameLayout.setElevation(0.0f);
        View view2 = this.mOutsideView;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        this.mCurrentOutsideAlpha = 1.0f;
        return true;
    }

    public void updateLayoutWhileConfigChange(Configuration configuration) {
        refreshColorMask();
        enforceChangeScreenWidth(configuration);
        this.mConfiguration = configuration;
        refreshFollowHandScreenEdgeMarginPx();
        this.mIsGestureNavigation = COUINavigationBarUtil.isGestureNavigation(getContext()) || UIUtil.isInFreeFormModeWindowMode(getContext());
        getAdjustResizeHelper().resetInnerStatus();
        if (this.mDesignBottomSheetFrameLayout != null) {
            largeScreenLimitMaxSize();
            this.mDesignBottomSheetFrameLayout.updateLayoutWhileConfigChange(configuration);
            if (!this.mIsHandlePanel || COUIPanelMultiWindowUtils.isNormalScreen(getContext(), this.mConfiguration)) {
                resetNavigationBarColor();
            }
            setNavigation();
            if (this.mDesignBottomSheetFrameLayout.getRatio() != this.mPanelRatio) {
                if (this.mBackgroundBlurBuilder.mUseBackgroundBlur) {
                    refresBlurCorner();
                    this.mBackgroundBlurBuilder.refreshCornerRadius();
                    refreshShadowEdgeDrawableCorner();
                }
                if (this.mDesignBottomSheetFrameLayout.getRatio() == 1.0f && this.mAnchorView != null) {
                    superDismiss();
                }
            }
            this.mPanelRatio = this.mDesignBottomSheetFrameLayout.getRatio();
        }
        updateFitToContents();
        updatePaddingBottom();
        initCoordinateInsets(this.mApplyWindowInsets);
        if (!this.mIsExecutingDismissAnim) {
            updatePanelMarginBottom(this.mConfiguration, this.mApplyWindowInsets);
        }
        clearFollowHandRecordedPlacement();
    }

    private void cancelAnim(COUISpringAnimation cOUISpringAnimation) {
        if (cOUISpringAnimation == null || !cOUISpringAnimation.mRunning) {
            return;
        }
        cOUISpringAnimation.cancel();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public void setContentView(int i) {
        setContentView(getLayoutInflater().inflate(i, (ViewGroup) null));
    }

    public void setBackgroundBlur(boolean z) {
        setBackgroundBlur(z, AnimLevel.MID_END, false);
    }

    public void setBackgroundBlur(boolean z, boolean z2) {
        setBackgroundBlur(z, AnimLevel.MID_END, z2);
    }

    public void setBackgroundBlur(boolean z, AnimLevel animLevel) {
        setBackgroundBlur(z, animLevel, false);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        stopFeedbackAnimation();
        dismiss(true);
    }

    public void setHideDragViewHeight(int i) {
        COUIPanelContentLayout cOUIPanelContentLayout;
        this.mHideDragViewHeight = i;
        if (this.mIsHandlePanel || (cOUIPanelContentLayout = this.mDraggableConstraintLayout) == null || cOUIPanelContentLayout.getDrawLayout() == null) {
            return;
        }
        setHideDragViewHeight();
    }

    public void doFeedbackAnimation() {
        if (this.mDesignBottomSheetFrameLayout != null) {
            AnimatorSet animatorSet = this.mPanelViewTranslationAnimationSet;
            if (animatorSet == null || !animatorSet.isRunning()) {
                COUISpringAnimation cOUISpringAnimation = this.mTranslationAndScaleSpringAnimation;
                if (cOUISpringAnimation == null || !cOUISpringAnimation.mRunning) {
                    doFeedbackAnimation(this.mDesignBottomSheetFrameLayout);
                }
            }
        }
    }

    private void setFrameRate(ValueAnimator valueAnimator) {
        if (!this.mIsVSdk || this.mDesignBottomSheetFrameLayout == null) {
            return;
        }
        int i = this.mADFRFeatureType;
        if (i != 2) {
            if (i == 1) {
                valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.23
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        COUILog.d(COUIBottomSheetDialog.TAG, "LEVEL_LOW_PRECISION onAnimatorEnd: DynamicFrameRateManager.FRAME_RATE_END");
                        DynamicFrameRateManager.setFrameRate(COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout, 10101, -2, (Bundle) null);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        super.onAnimationStart(animator);
                        COUILog.d(COUIBottomSheetDialog.TAG, "LEVEL_LOW_PRECISION onAnimatorStart: DynamicFrameRateManager.LOW_PRECISION_FRAME_RATE");
                        DynamicFrameRateManager.setFrameRate(COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout, 10101, -1, (Bundle) null);
                    }
                });
                return;
            } else {
                if (i == 0) {
                    COUILog.d(TAG, "LEVEL_DEFAULT do nothing");
                    return;
                }
                return;
            }
        }
        AnimationVelocityCalculator animationVelocityCalculator = new AnimationVelocityCalculator(valueAnimator);
        COUIBottomSheetDialog$$ExternalSyntheticLambda1 cOUIBottomSheetDialog$$ExternalSyntheticLambda1 = new COUIBottomSheetDialog$$ExternalSyntheticLambda1();
        cOUIBottomSheetDialog$$ExternalSyntheticLambda1.f$0 = this;
        cOUIBottomSheetDialog$$ExternalSyntheticLambda1.f$1 = animationVelocityCalculator;
        cOUIBottomSheetDialog$$ExternalSyntheticLambda1.f$2 = valueAnimator;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(cOUIBottomSheetDialog$$ExternalSyntheticLambda1);
        valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.22
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                COUILog.d(COUIBottomSheetDialog.TAG, "LEVEL_HIGH_PRECISION onAnimatorEnd: DynamicFrameRateManager.FRAME_RATE_END");
                DynamicFrameRateManager.setFrameRate(COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout, 10101, -2, (Bundle) null);
            }
        });
    }

    public void setFrameRate(boolean z) {
        this.mFrameRate = z;
    }

    private void enforceChangeScreenWidth(Configuration configuration) {
        if (this.mPreferWidth == -1) {
            return;
        }
        try {
            Resources resources = getContext().getResources();
            this.mOriginWidth = configuration.screenWidthDp;
            configuration.screenWidthDp = this.mPreferWidth;
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            Log.d(TAG, "enforceChangeScreenWidth : OriginWidth=" + this.mOriginWidth + " ,PreferWidth:" + this.mPreferWidth);
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
            if (cOUIPanelPercentFrameLayout != null) {
                cOUIPanelPercentFrameLayout.setPreferWidth(this.mPreferWidth);
            }
        } catch (Exception unused) {
            Log.d(TAG, "enforceChangeScreenWidth : failed to updateConfiguration");
        }
    }

    public void setDragableLinearLayout(COUIPanelContentLayout cOUIPanelContentLayout) {
        setDragableLinearLayout(cOUIPanelContentLayout, false);
    }

    public COUIBottomSheetDialog(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        this(context, R.style.DefaultBottomSheetDialog);
        setCancelable(z);
        setOnCancelListener(onCancelListener);
    }

    public COUIBottomSheetDialog(Context context, int i, float f, float f2) {
        this(context, i);
        this.mPhysicsFrequency = f;
        this.mPhysicsDampingRatio = f2;
    }

    public COUIBottomSheetDialog(Context context) {
        this(context, 0);
    }
}
