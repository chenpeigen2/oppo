package com.oplus.systemui.shutdown;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.FloatEvaluator;
import android.animation.IntEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewRootImpl;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.PathInterpolator;
import android.widget.Button;
import android.widget.TextView;
import com.android.internal.widget.OplusViewExplorerByTouchHelper;
import com.android.systemui.R;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.animation.SpringAnimation;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.systemui.keyguard.lockdead.LockDeadUtil;
import com.oplus.systemui.keyguard.telephony.SimStateHelper;
import com.oplus.systemui.shutdown.BaseGlobalActionsDialogExt;
import com.oplus.systemui.shutdown.OplusGlobalActionsDialog;
import com.oplus.systemui.shutdown.ShutdownViewControl;
import com.oplus.systemui.shutdown.subdisplay.ShutdownView;
import com.oplus.util.OplusAccessibilityUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusShutdownView extends View implements ViewRootImpl.ConfigChangedCallback {
    public final String mAccessContent;
    public final RectF mAccessibilityHandlerRect;
    public Drawable mActionsBackgroundDrawable;
    public float mBackgroundAlpha;
    public float mBarAlpha;
    public final int mBarHeight;
    public int mBarHeightDelta;
    public final Paint mBarMaskPaint;
    public final Paint mBarPaint;
    public final int mBarRadius;
    public final RectF mBarRectF;
    public int mBarWidth;
    public final Rect mCancelRect;
    public final String mCancelText;
    public float mCanvasStranslateXForHandler;
    public float mCanvasStranslateXForHandlerFloat;
    public final Path mClipPath;
    public final AnonymousClass1 mColorViewTalkBalkInteraction;
    public final int mControlDefaultBgColor;
    public final int mDefaultBarRadius;
    public final int mDefaultHandlerColor;
    public final int mDefaultManuallyLockTop;
    public final RectF mDismissDownAreaRectF;
    public final RectF mDismissLeftAreaRectF;
    public final RectF mDismissRightAreaRectF;
    public final RectF mDismissUpAreaRectF;
    public float mEmergencyAlpha;
    public final int mEmergencyBarHeight;
    public final int mEmergencyBarOffset;
    public final Paint mEmergencyBarPaint;
    public final RectF mEmergencyBarRectF;
    public final int mEmergencyBarWidth;
    public final int mEmergencyButtonOffset;
    public final Drawable mEmergencyCallDrawable;
    public final int mEmergencyIconWidth;
    public final int mEmergencyMarginDrawable;
    public final Rect mEmergencyRect;
    public final String mEmergencyText;
    public final TextPaint mEmergencyTextPaint;
    public final FloatEvaluator mFloatEvaluator;
    public float mForceRebootHintAlpha;
    public TextView mForceRebootHintTextView;
    public final float mGradientEndMultiplier;
    public final float mGrandientStartMultiplier;
    public float mHandlerAlpha;
    public int mHandlerColor;
    public final int mHandlerHotZone;
    public final Paint mHandlerPaint;
    public final RectF mHandlerRectF;
    public float mHandlerScale;
    public float mHandlerTransition;
    public final int mHandlerWidth;
    public final boolean mIsPortrait;
    public final Rect mLockRect;
    public float mManuallyLockAlpha;
    public final RectF mManuallyLockBarRectF;
    public final Paint mManuallyLockButtonPaint;
    public final int mManuallyLockDisappearColor;
    public final int mManuallyLockDrawableMargin;
    public boolean mManuallyLockEnable;
    public final int mManuallyLockPressColor;
    public boolean mManuallyLockPressed;
    public final Drawable mManuallyLockedDrawable;
    public final TextPaint mManuallyPaint;
    public final String mManuallyText;
    public OperationListener mOperationListener;
    public final OplusPathAdapter mOplusPath;
    public int mOplusShutdownViewHeight;
    public int mOplusShutdownViewWidth;
    public float mRadiusEmergency;
    public final int mRebootLineWidth;
    public final int mRebootOffset;
    public float mRebootRatio;
    public float mRebootScale;
    public float mRebootTextAlpha;
    public final int mRebootTextHeight;
    public final int mRebootTextOffset;
    public final String mRebootTextOnBar;
    public final int mRebootWidth;
    public final Resources mResources;
    public float mRoadAlpha1;
    public float mRoadAlpha2;
    public float mRoadAlpha3;
    public View mRootView;
    public final float mRootViewAlpha;
    public final int mShutdownLineWidth;
    public float mShutdownRatio;
    public float mShutdownScale;
    public float mShutdownTextAlpha;
    public final String mShutdownTextOnBar;
    public final float mSmoothRoundRectWeight;
    public final TextPaint mTextOnBarPaint;
    public TouchEventListener mTouchEventListener;
    public final OplusViewExplorerByTouchHelper mTouchHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shutdown.OplusShutdownView$1, reason: invalid class name */
    public final class AnonymousClass1 implements OplusViewExplorerByTouchHelper.OplusViewTalkBalkInteraction {
        public /* synthetic */ OplusShutdownView this$0;

        public CharSequence getClassName() {
            return Button.class.getName();
        }

        public int getCurrentPosition() {
            return -2;
        }

        public int getDisablePosition() {
            return -2;
        }

        public final void getItemBounds(int i, Rect rect) {
            if (i == 0) {
                RectF rectF = this.this$0.mHandlerRectF;
                rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                return;
            }
            OplusShutdownView oplusShutdownView = this.this$0;
            if (i == 1) {
                rect.set(oplusShutdownView.mCancelRect);
                return;
            }
            if (i == 2) {
                RectF rectF2 = oplusShutdownView.mEmergencyBarRectF;
                rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            } else if (oplusShutdownView.mManuallyLockEnable && i == 3) {
                RectF rectF3 = oplusShutdownView.mManuallyLockBarRectF;
                rect.set((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
            }
        }

        public int getItemCounts() {
            return this.this$0.mManuallyLockEnable ? 4 : 3;
        }

        public final CharSequence getItemDescription(int i) {
            if (i == 0) {
                return this.this$0.mAccessContent;
            }
            OplusShutdownView oplusShutdownView = this.this$0;
            return i == 1 ? oplusShutdownView.mCancelText : i == 2 ? oplusShutdownView.mEmergencyText : (oplusShutdownView.mManuallyLockEnable && i == 3) ? oplusShutdownView.mManuallyText : AnonymousClass1.class.getSimpleName();
        }

        public final int getVirtualViewAt(float f, float f2) {
            if (this.this$0.mHandlerRectF.contains(f, f2)) {
                return 0;
            }
            if (this.this$0.mEmergencyBarRectF.contains(f, f2)) {
                return 2;
            }
            OplusShutdownView oplusShutdownView = this.this$0;
            if (oplusShutdownView.mManuallyLockEnable && oplusShutdownView.mManuallyLockBarRectF.contains(f, f2)) {
                return 3;
            }
            return this.this$0.mCancelRect.contains((int) f, (int) f2) ? 1 : -1;
        }

        public final void performAction(int i, int i2, boolean z) {
            OperationListener operationListener;
            ShutdownViewControl.OnCancelListener onCancelListener;
            if (i == 1) {
                OperationListener operationListener2 = this.this$0.mOperationListener;
                if (operationListener2 != null && (onCancelListener = ((ShutdownViewControl.AnonymousClass4) operationListener2).this$0.mOnCancelListener) != null) {
                    ((OplusGlobalActionsDialog.AnonymousClass3) onCancelListener).onCancel();
                }
            } else if (i == 2) {
                OperationListener operationListener3 = this.this$0.mOperationListener;
                if (operationListener3 != null) {
                    ShutdownViewControl shutdownViewControl = ((ShutdownViewControl.AnonymousClass4) operationListener3).this$0;
                    shutdownViewControl.mOplusShutdownView.setEmergencyPressed(false);
                    ShutdownViewControl.OnEmergencyListener onEmergencyListener = shutdownViewControl.mOnEmergencyListener;
                    if (onEmergencyListener != null) {
                        ((OplusGlobalActionsDialog.AnonymousClass3) onEmergencyListener).onEmergency();
                    }
                }
                this.this$0.mTouchHelper.sendEventForVirtualView(2, 1);
            }
            OplusShutdownView oplusShutdownView = this.this$0;
            if (oplusShutdownView.mManuallyLockEnable && i == 3 && (operationListener = oplusShutdownView.mOperationListener) != null) {
                ShutdownViewControl shutdownViewControl2 = ((ShutdownViewControl.AnonymousClass4) operationListener).this$0;
                shutdownViewControl2.mOplusShutdownView.setManuallyLockPressed(false);
                ShutdownViewControl.OnManuallyLockListener onManuallyLockListener = shutdownViewControl2.mOnManuallyLockListener;
                if (onManuallyLockListener != null) {
                    ((BaseGlobalActionsDialogExt.AnonymousClass1) onManuallyLockListener).onManuallyLockChanged();
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OperationListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OrientationChangeListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface TouchEventListener {
    }

    public OplusShutdownView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.mCanvasStranslateXForHandler = 0.0f;
        this.mEmergencyBarRectF = new RectF();
        this.mDismissUpAreaRectF = new RectF();
        this.mDismissDownAreaRectF = new RectF();
        this.mDismissLeftAreaRectF = new RectF();
        this.mDismissRightAreaRectF = new RectF();
        this.mBarRectF = new RectF();
        Rect rect = new Rect();
        this.mCancelRect = rect;
        this.mEmergencyRect = new Rect();
        this.mHandlerRectF = new RectF();
        RectF rectF = new RectF();
        this.mAccessibilityHandlerRect = rectF;
        this.mLockRect = new Rect();
        this.mManuallyLockBarRectF = new RectF();
        this.mBarHeightDelta = 0;
        this.mHandlerScale = 1.0f;
        this.mBackgroundAlpha = 1.0f;
        this.mRootViewAlpha = 1.0f;
        this.mRebootScale = 1.0f;
        this.mRebootRatio = 1.0f;
        this.mShutdownScale = 1.0f;
        this.mShutdownRatio = 1.0f;
        this.mRoadAlpha1 = 0.0f;
        this.mRoadAlpha2 = 0.0f;
        this.mRoadAlpha3 = 0.0f;
        this.mHandlerAlpha = 1.0f;
        this.mEmergencyAlpha = 1.0f;
        this.mRebootTextAlpha = 1.0f;
        this.mShutdownTextAlpha = 1.0f;
        Paint paint = new Paint();
        this.mBarPaint = paint;
        Paint paint2 = new Paint();
        this.mBarMaskPaint = paint2;
        Paint paint3 = new Paint();
        Paint paint4 = new Paint();
        Paint paint5 = new Paint();
        this.mHandlerPaint = paint5;
        Paint paint6 = new Paint();
        TextPaint textPaint = new TextPaint();
        TextPaint textPaint2 = new TextPaint();
        this.mEmergencyTextPaint = textPaint2;
        Paint paint7 = new Paint();
        new Path();
        new Path();
        new Rect();
        new ArgbEvaluator();
        this.mFloatEvaluator = new FloatEvaluator();
        this.mOplusShutdownViewHeight = 0;
        this.mOplusShutdownViewWidth = 0;
        this.mForceRebootHintAlpha = 0.0f;
        TextPaint textPaint3 = new TextPaint();
        Paint paint8 = new Paint();
        this.mEmergencyBarPaint = paint8;
        TextPaint textPaint4 = new TextPaint();
        this.mTextOnBarPaint = textPaint4;
        this.mCanvasStranslateXForHandlerFloat = 0.0f;
        TextPaint textPaint5 = new TextPaint();
        this.mManuallyPaint = textPaint5;
        Paint paint9 = new Paint();
        this.mManuallyLockButtonPaint = paint9;
        this.mManuallyLockEnable = false;
        this.mManuallyLockAlpha = 1.0f;
        this.mSmoothRoundRectWeight = 2.0f;
        this.mGrandientStartMultiplier = 2.0f;
        this.mGradientEndMultiplier = 3.4f;
        Path path = new Path();
        this.mClipPath = path;
        this.mOplusPath = new OplusPathAdapter(path, 1);
        this.mDefaultManuallyLockTop = AFConstants.DEVICE_BOND_STATE_NONE;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mColorViewTalkBalkInteraction = anonymousClass1;
        ((View) this).mContext = context;
        FeatureOption.INSTANCE.getClass();
        this.mIsPortrait = true;
        Drawable drawable = getResources().getDrawable(R.drawable.sos_icon);
        Drawable drawable2 = getResources().getDrawable(R.drawable.oplus_manually_lock_normal);
        this.mManuallyLockedDrawable = drawable2;
        drawable2.setAlpha(0);
        this.mManuallyText = getResources().getString(R.string.oplus_global_action_manually_lock_text);
        this.mEmergencyCallDrawable = drawable;
        drawable.setAlpha(0);
        this.mCancelText = getResources().getString(R.string.oplus_global_action_power_cancel_text);
        this.mEmergencyText = getResources().getString(R.string.emergency_help);
        getResources().getString(R.string.oplus_global_action_force_reboot_hint);
        this.mCanvasStranslateXForHandler = getWidth();
        getResources().getConfiguration().getLocales().get(0).getLanguage().startsWith(ShutdownView.CONFIGURATION_MY);
        OplusViewExplorerByTouchHelper oplusViewExplorerByTouchHelper = new OplusViewExplorerByTouchHelper(this);
        this.mTouchHelper = oplusViewExplorerByTouchHelper;
        oplusViewExplorerByTouchHelper.setOplusViewTalkBalkInteraction(anonymousClass1);
        setAccessibilityDelegate(this.mTouchHelper);
        setImportantForAccessibility(1);
        this.mAccessContent = getResources().getString(R.string.oplus_global_action_shut_down_access);
        new ColorDrawable(getResources().getColor(R.color.oplus_background_color));
        new ColorDrawable(getResources().getColor(R.color.oplus_background_color));
        Resources resources = getResources();
        this.mResources = resources;
        this.mBarWidth = resources.getDimensionPixelSize(R.dimen.oplus_bar_width);
        this.mBarHeight = this.mResources.getDimensionPixelSize(R.dimen.oplus_bar_height);
        this.mEmergencyBarWidth = this.mResources.getDimensionPixelSize(R.dimen.oplus_emergency_bar_width);
        this.mEmergencyBarHeight = this.mResources.getDimensionPixelSize(R.dimen.oplus_emergency_bar_height);
        this.mRebootWidth = this.mResources.getDimensionPixelSize(R.dimen.oplus_reboot_width);
        this.mResources.getDimensionPixelSize(R.dimen.oplus_reboot_padd);
        this.mRebootOffset = this.mResources.getDimensionPixelSize(R.dimen.oplus_reboot_offset);
        this.mRebootTextOffset = this.mResources.getDimensionPixelSize(R.dimen.oplus_reboot_text_offset);
        this.mRebootTextHeight = this.mResources.getDimensionPixelSize(R.dimen.oplus_reboot_text_height);
        this.mResources.getDimensionPixelSize(R.dimen.oplus_emergency_text_height);
        this.mHandlerWidth = this.mResources.getDimensionPixelSize(R.dimen.oplus_handler_width);
        this.mHandlerHotZone = this.mResources.getDimensionPixelSize(R.dimen.oplus_handler_hot_zone);
        this.mEmergencyIconWidth = this.mResources.getDimensionPixelSize(R.dimen.oplus_cancel_width);
        this.mResources.getDimensionPixelSize(R.dimen.oplus_cancel_margin_right);
        this.mEmergencyMarginDrawable = this.mResources.getDimensionPixelSize(R.dimen.oplus_cancel_drawable_margin);
        this.mShutdownLineWidth = this.mResources.getDimensionPixelSize(R.dimen.oplus_shutdown_line_width);
        this.mManuallyLockDrawableMargin = this.mResources.getDimensionPixelSize(R.dimen.oplus_manually_lock_drawable_margin);
        this.mResources.getDimensionPixelSize(R.dimen.oplus_manually_lock_width);
        this.mManuallyLockPressColor = this.mResources.getColor(R.color.oplus_manually_lock_button_pressed);
        this.mManuallyLockDisappearColor = this.mResources.getColor(R.color.oplus_background_color);
        this.mRebootLineWidth = this.mResources.getDimensionPixelSize(R.dimen.oplus_reboot_line_width);
        this.mResources.getDimensionPixelSize(R.dimen.oplus_force_reboot_margin_bottom);
        this.mResources.getDimensionPixelSize(R.dimen.oplus_landscape_force_reboot_margin_bottom);
        this.mResources.getDimensionPixelSize(R.dimen.oplus_force_reboot_text_max_height);
        this.mResources.getDimensionPixelSize(R.dimen.oplus_cancel_offset);
        this.mResources.getDimensionPixelSize(R.dimen.oplus_emergency_text_max_width);
        this.mResources.getColor(R.color.oplus_shutdown_color);
        this.mResources.getColor(R.color.oplus_reboot_color);
        this.mHandlerColor = this.mResources.getColor(R.color.oplus_handler_color);
        this.mResources.getColor(R.color.oplus_shutdown_color);
        this.mResources.getColor(R.color.oplus_reboot_color);
        this.mDefaultHandlerColor = this.mResources.getColor(R.color.oplus_handler_color);
        getResources().getDrawable(R.drawable.oplus_shutdown);
        getResources().getDrawable(R.drawable.oplus_reboot);
        this.mRebootTextOnBar = getResources().getString(R.string.oplus_global_action_reboot_text_on_bar);
        this.mShutdownTextOnBar = getResources().getString(R.string.oplus_global_action_shutdown_text_on_bar);
        this.mEmergencyBarOffset = this.mResources.getDimensionPixelSize(R.dimen.oplus_emergency_bar_offset);
        this.mResources.getDimensionPixelSize(R.dimen.oplus_manually_lock_bar_offset);
        this.mControlDefaultBgColor = this.mResources.getColor(R.color.oplus_bar_color);
        int dimensionPixelSize = this.mResources.getDimensionPixelSize(R.dimen.oplus_default_bar_radius);
        this.mDefaultBarRadius = dimensionPixelSize;
        this.mRadiusEmergency = dimensionPixelSize / 2.0f;
        this.mBarRadius = dimensionPixelSize;
        this.mResources.getDimensionPixelSize(R.dimen.oplus_reboot_landscape_horizontal_offset);
        this.mResources.getDimensionPixelSize(R.dimen.oplus_reboot_landscape_vertical_offset);
        this.mResources.getDimensionPixelSize(R.dimen.oplus_text_margin_to_bitmap);
        this.mResources.getDimensionPixelSize(R.dimen.oplus_shutdown_landscape_horizontal_offset);
        this.mResources.getDimensionPixelSize(R.dimen.oplus_shutdown_landscape_vertical_offset);
        this.mEmergencyButtonOffset = this.mResources.getDimensionPixelSize(R.dimen.oplus_emergency_button_offset);
        this.mDefaultManuallyLockTop = this.mResources.getDimensionPixelSize(R.dimen.oplus_manually_lock_margin_top);
        this.mBarAlpha = 0.2f;
        paint.setColor(this.mResources.getColor(R.color.oplus_bar_color));
        paint.setAntiAlias(true);
        paint.setAlpha((int) (this.mBarAlpha * 255.0f));
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint2.setAntiAlias(true);
        paint2.setColor(this.mControlDefaultBgColor);
        paint2.setStyle(style);
        paint8.setAntiAlias(true);
        paint8.setStyle(style);
        paint3.setAntiAlias(true);
        Paint.Style style2 = Paint.Style.STROKE;
        paint3.setStyle(style2);
        paint3.setStrokeWidth(this.mRebootLineWidth);
        Paint.Join join = Paint.Join.ROUND;
        paint3.setStrokeJoin(join);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        paint7.setAntiAlias(true);
        paint7.setStyle(Paint.Style.FILL_AND_STROKE);
        paint7.setStrokeWidth(6.0f);
        paint7.setStrokeJoin(join);
        paint7.setStrokeCap(cap);
        paint4.setAntiAlias(true);
        paint4.setStyle(style2);
        paint4.setStrokeJoin(join);
        paint4.setStrokeCap(cap);
        paint4.setStrokeWidth(this.mShutdownLineWidth);
        paint5.setAntiAlias(true);
        paint5.setStyle(style);
        paint6.setColor(this.mResources.getColor(R.color.oplus_road_color));
        paint6.setStyle(style);
        paint6.setStrokeCap(cap);
        paint6.setStrokeJoin(join);
        paint6.setStrokeWidth(this.mResources.getDimensionPixelSize(R.dimen.oplus_road_line_width));
        paint6.setAntiAlias(true);
        int dimensionPixelSize2 = this.mResources.getDimensionPixelSize(R.dimen.oplus_shutdown_text_size);
        textPaint.setColor(this.mResources.getColor(R.color.oplus_shutdown_text_color));
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(dimensionPixelSize2);
        int dimensionPixelSize3 = this.mResources.getDimensionPixelSize(R.dimen.oplus_textsize_on_shutdown_bar);
        textPaint4.setColor(this.mResources.getColor(R.color.coui_color_secondary_neutral_dark));
        textPaint4.setAntiAlias(true);
        textPaint4.setTextSize(dimensionPixelSize3);
        int dimensionPixelSize4 = this.mResources.getDimensionPixelSize(R.dimen.oplus_cancel_text_size);
        textPaint2.setAntiAlias(true);
        textPaint2.setAlpha(0);
        textPaint2.setColor(this.mResources.getColor(R.color.coui_color_secondary_neutral_dark));
        textPaint2.setTextSize(dimensionPixelSize4);
        textPaint3.setTextSize(this.mResources.getDimensionPixelSize(R.dimen.oplus_force_reboot_text_size));
        textPaint3.setAntiAlias(true);
        textPaint3.setColor(this.mResources.getColor(R.color.oplus_force_reboot_text_color));
        int dimensionPixelSize5 = getResources().getDimensionPixelSize(R.dimen.oplus_manually_lock_text_size);
        textPaint5.setAntiAlias(true);
        textPaint5.setColor(getResources().getColor(R.color.coui_color_secondary_neutral_dark));
        textPaint5.setAlpha(0);
        textPaint5.setTextSize(dimensionPixelSize5);
        paint9.setAntiAlias(true);
        paint9.setStyle(style);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        rect.left = 0;
        rect.right = i2;
        rect.top = 0;
        rect.bottom = i3;
        rectF.left = 0.0f;
        rectF.right = i2;
        rectF.top = 0.0f;
        rectF.bottom = i3;
    }

    private float getCanvasTranslateValue() {
        if (this.mIsPortrait) {
            float width = getWidth();
            this.mCanvasStranslateXForHandler = width - (this.mCanvasStranslateXForHandlerFloat * (width - (((getWidth() / 2.0f) - (this.mBarWidth / 2.0f)) - 75.0f)));
        } else {
            float f = -getHeight();
            this.mCanvasStranslateXForHandler = (this.mCanvasStranslateXForHandlerFloat * ((((this.mBarWidth / 2.0f) + ((-getHeight()) / 2.0f)) + 75.0f) - f)) + f;
        }
        return this.mCanvasStranslateXForHandler;
    }

    public final void clearAccessibilityFocus() {
        OplusViewExplorerByTouchHelper oplusViewExplorerByTouchHelper = this.mTouchHelper;
        if (oplusViewExplorerByTouchHelper != null) {
            oplusViewExplorerByTouchHelper.clearFocusedVirtualView();
        }
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        OplusViewExplorerByTouchHelper oplusViewExplorerByTouchHelper = this.mTouchHelper;
        if (oplusViewExplorerByTouchHelper == null || !oplusViewExplorerByTouchHelper.dispatchHoverEvent(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final void drawSmoothRoundRect(Canvas canvas, RectF rectF, int i, Paint paint) {
        this.mClipPath.reset();
        float f = i;
        this.mOplusPath.addSmoothRoundRect(rectF, f, f, this.mSmoothRoundRectWeight, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.mClipPath);
        canvas.drawPaint(paint);
        canvas.restore();
    }

    public int getBarWidth() {
        return this.mBarWidth;
    }

    public float getCanvasStranslateXForHandler() {
        return this.mCanvasStranslateXForHandler;
    }

    public float getForceRebootHintAlpha() {
        return this.mForceRebootHintAlpha;
    }

    public float getHandlerTransition() {
        return this.mHandlerTransition;
    }

    public float getRebootRatio() {
        return this.mRebootRatio;
    }

    public float getRebootScale() {
        return this.mRebootScale;
    }

    public int getRebootTransitionThreshold() {
        return getShutdownTransitionThreshold() * (-1);
    }

    public float getRoadAlpha1() {
        return this.mRoadAlpha1;
    }

    public float getRoadAlpha2() {
        return this.mRoadAlpha2;
    }

    public float getRoadAlpha3() {
        return this.mRoadAlpha3;
    }

    public float getShutdownRatio() {
        return this.mShutdownRatio;
    }

    public float getShutdownScale() {
        return this.mShutdownScale;
    }

    public int getShutdownTransitionThreshold() {
        return ((this.mBarHeight / 2) - (this.mRebootWidth / 2)) - this.mRebootOffset;
    }

    public final boolean isShowEmergency() {
        SimStateHelper simStateHelper = SimStateHelper.getInstance(((View) this).mContext);
        FeatureOption featureOption = FeatureOption.INSTANCE;
        featureOption.getClass();
        boolean z = !FeatureOption.isExpRegion() && simStateHelper.showNoNetwork();
        featureOption.getClass();
        return !FeatureOption.isWifiOnly() && (simStateHelper.isAirPlaneMode() || !z);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) throws Resources.NotFoundException {
        float fCenterX;
        float fCenterY;
        int color;
        float f;
        float f2;
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null, 31);
        RectF rectF = this.mBarRectF;
        int i = this.mOplusShutdownViewWidth;
        int i2 = this.mBarWidth;
        float f3 = (i - i2) / 2.0f;
        rectF.left = f3;
        rectF.right = f3 + i2;
        int i3 = this.mOplusShutdownViewHeight;
        int i4 = this.mBarHeight;
        float f4 = ((i3 - i4) / 2.0f) + this.mBarHeightDelta;
        rectF.top = f4;
        rectF.bottom = (f4 + i4) - (r7 * 2);
        this.mBarPaint.setAlpha((int) (this.mBarAlpha * 255.0f));
        drawSmoothRoundRect(canvas, this.mBarRectF, this.mBarRadius, this.mBarPaint);
        int color2 = this.mBarMaskPaint.getColor();
        if (this.mIsPortrait) {
            float f5 = this.mHandlerTransition;
            if (f5 != 0.0f) {
                Resources resources = this.mResources;
                if (f5 < 0.0f) {
                    color = resources.getColor(R.color.coui_color_container_theme_green);
                    RectF rectF2 = this.mBarRectF;
                    float fHeight = rectF2.top - rectF2.height();
                    float f6 = this.mHandlerTransition;
                    f = this.mBarRectF.top - ((int) (f6 * this.mGradientEndMultiplier));
                    f2 = fHeight - ((int) (this.mGrandientStartMultiplier * f6));
                } else {
                    color = resources.getColor(R.color.coui_color_container_theme_red);
                    RectF rectF3 = this.mBarRectF;
                    float fHeight2 = rectF3.height() + rectF3.bottom;
                    float f7 = this.mHandlerTransition;
                    f = this.mBarRectF.bottom - ((int) (f7 * this.mGradientEndMultiplier));
                    f2 = fHeight2 - ((int) (this.mGrandientStartMultiplier * f7));
                }
                int i5 = color;
                float f8 = f;
                float f9 = this.mBarRectF.left;
                this.mBarMaskPaint.setShader(new LinearGradient(f9, f2, f9, f8, i5, 0, Shader.TileMode.CLAMP));
                drawSmoothRoundRect(canvas, this.mBarRectF, this.mBarRadius, this.mBarMaskPaint);
            }
        }
        if (!this.mIsPortrait) {
            if (this.mHandlerTransition < 0.0f) {
                RectF rectF4 = this.mBarRectF;
                float fWidth = rectF4.left - rectF4.width();
                float f10 = this.mHandlerTransition;
                RectF rectF5 = this.mBarRectF;
                float f11 = rectF5.top;
                this.mBarMaskPaint.setShader(new LinearGradient(fWidth - ((int) (f10 * 2.0f)), f11, rectF5.left - ((int) (f10 * 3.4f)), f11, -13971071, color2, Shader.TileMode.CLAMP));
                RectF rectF6 = new RectF();
                RectF rectF7 = this.mBarRectF;
                float fWidth2 = rectF7.left - rectF7.width();
                float f12 = this.mHandlerTransition;
                rectF6.left = fWidth2 - ((int) (f12 * 2.0f));
                RectF rectF8 = this.mBarRectF;
                rectF6.right = rectF8.left - ((int) (f12 * 3.4f));
                rectF6.top = rectF8.top;
                rectF6.bottom = rectF8.bottom;
                canvas.drawRect(rectF6, this.mBarMaskPaint);
            }
            if (this.mHandlerTransition > 0.0f) {
                RectF rectF9 = this.mBarRectF;
                float fWidth3 = rectF9.width() + rectF9.right;
                float f13 = this.mHandlerTransition;
                RectF rectF10 = this.mBarRectF;
                float f14 = rectF10.top;
                this.mBarMaskPaint.setShader(new LinearGradient(fWidth3 - ((int) (f13 * 2.0f)), f14, rectF10.right - ((int) (f13 * 3.4f)), f14, -1428409, color2, Shader.TileMode.CLAMP));
                RectF rectF11 = new RectF();
                RectF rectF12 = this.mBarRectF;
                float f15 = rectF12.right;
                rectF11.left = f15 - ((int) (this.mHandlerTransition * 3.4f));
                rectF11.right = (rectF12.width() + f15) - ((int) (this.mHandlerTransition * 2.0f));
                RectF rectF13 = this.mBarRectF;
                rectF11.top = rectF13.top;
                rectF11.bottom = rectF13.bottom;
                canvas.drawRect(rectF11, this.mBarMaskPaint);
            }
        }
        if (isShowEmergency()) {
            RectF rectF14 = this.mEmergencyBarRectF;
            float f16 = (this.mBarRectF.left + (this.mBarWidth / 2)) - (this.mEmergencyBarHeight / 2);
            rectF14.left = f16;
            float f17 = this.mEmergencyBarWidth;
            rectF14.right = f16 + f17;
            float f18 = this.mOplusShutdownViewHeight - this.mEmergencyBarOffset;
            rectF14.bottom = f18;
            rectF14.top = f18 - f17;
            this.mEmergencyBarPaint.setColor(this.mManuallyLockPressColor);
            this.mEmergencyBarPaint.setAlpha((int) (this.mEmergencyAlpha * 255.0f));
            canvas.drawCircle(this.mEmergencyBarRectF.centerX(), this.mEmergencyBarRectF.centerY(), this.mRadiusEmergency, this.mEmergencyBarPaint);
            this.mEmergencyCallDrawable.setAlpha((int) (this.mEmergencyAlpha * 255.0f));
            Rect rect = this.mEmergencyRect;
            float fCenterX2 = this.mEmergencyBarRectF.centerX();
            int i6 = this.mEmergencyIconWidth;
            rect.left = (int) (fCenterX2 - (i6 / 2));
            Rect rect2 = this.mEmergencyRect;
            rect2.right = rect2.left + i6;
            float fCenterY2 = this.mEmergencyBarRectF.centerY();
            int i7 = this.mEmergencyIconWidth;
            rect2.top = (int) (fCenterY2 - (i7 / 2));
            Rect rect3 = this.mEmergencyRect;
            rect3.bottom = rect3.top + i7;
            this.mEmergencyCallDrawable.setBounds(rect3);
            this.mEmergencyCallDrawable.draw(canvas);
            this.mEmergencyTextPaint.setAlpha(((int) (this.mEmergencyAlpha * 255.0f)) / 2);
            String str = this.mEmergencyText;
            StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(str, 0, str.length(), this.mEmergencyTextPaint, this.mOplusShutdownViewWidth).setAlignment(Layout.Alignment.ALIGN_CENTER).setLineSpacing(0.0f, 1.0f).setIncludePad(true).setTextDirection(TextDirectionHeuristics.LOCALE).build();
            int iCenterX = this.mEmergencyRect.centerX() - (staticLayoutBuild.getWidth() / 2);
            int i8 = (int) (this.mEmergencyBarRectF.bottom + this.mEmergencyMarginDrawable);
            canvas.save();
            canvas.translate(iCenterX, i8);
            staticLayoutBuild.draw(canvas);
            canvas.restore();
        }
        canvas.restoreToCount(iSaveLayer);
        this.mTextOnBarPaint.setAlpha(((int) (this.mRebootTextAlpha * 255.0f)) / 2);
        String str2 = this.mRebootTextOnBar;
        TextPaint textPaint = this.mTextOnBarPaint;
        int i9 = this.mOplusShutdownViewWidth;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(str2, textPaint, i9, alignment, 1.0f, 0.0f, true);
        int iCenterX2 = ((int) this.mBarRectF.centerX()) - (staticLayout.getWidth() / 2);
        int i10 = ((int) this.mBarRectF.top) - this.mRebootTextOffset;
        canvas.save();
        canvas.translate(iCenterX2, i10);
        staticLayout.draw(canvas);
        canvas.restore();
        this.mTextOnBarPaint.setAlpha(((int) (this.mShutdownTextAlpha * 255.0f)) / 2);
        StaticLayout staticLayout2 = new StaticLayout(this.mShutdownTextOnBar, this.mTextOnBarPaint, this.mOplusShutdownViewWidth, alignment, 1.0f, 0.0f, true);
        int iCenterX3 = ((int) this.mBarRectF.centerX()) - (staticLayout2.getWidth() / 2);
        int i11 = (((int) this.mBarRectF.bottom) + this.mRebootTextOffset) - this.mRebootTextHeight;
        staticLayout2.getLineCount();
        canvas.save();
        canvas.translate(iCenterX3, i11);
        staticLayout2.draw(canvas);
        canvas.restore();
        this.mHandlerPaint.setColor(this.mHandlerColor);
        this.mHandlerPaint.setAlpha((int) (this.mHandlerAlpha * 255.0f));
        boolean z = this.mIsPortrait;
        RectF rectF15 = this.mBarRectF;
        if (z) {
            fCenterX = rectF15.centerX();
            fCenterY = (this.mOplusShutdownViewHeight / 2) + this.mHandlerTransition;
        } else {
            fCenterX = rectF15.centerX() + this.mHandlerTransition;
            fCenterY = this.mBarRectF.centerY();
        }
        RectF rectF16 = this.mHandlerRectF;
        float f19 = this.mHandlerHotZone / 2;
        rectF16.top = fCenterY - f19;
        rectF16.bottom = fCenterY + f19;
        rectF16.left = fCenterX - f19;
        rectF16.right = f19 + fCenterX;
        float f20 = fCenterX;
        RectF rectF17 = new RectF();
        float f21 = this.mHandlerWidth / 2;
        rectF17.top = fCenterY - f21;
        rectF17.bottom = fCenterY + f21;
        rectF17.left = f20 - f21;
        rectF17.right = f20 + f21;
        canvas.save();
        float f22 = this.mHandlerScale;
        canvas.scale(f22, f22, rectF17.centerX(), rectF17.centerY());
        canvas.drawArc(rectF17, 0.0f, 360.0f, true, this.mHandlerPaint);
        canvas.restore();
        if (this.mManuallyLockEnable) {
            int i12 = (int) (this.mManuallyLockAlpha * 255.0f);
            boolean z2 = this.mIsPortrait;
            int i13 = z2 ? this.mBarHeight : this.mBarWidth;
            int i14 = z2 ? this.mBarWidth : this.mBarHeight;
            if (z2) {
                i13 = i14;
            }
            if (z2) {
                RectF rectF18 = this.mManuallyLockBarRectF;
                rectF18.left = 0.0f;
                float f23 = i13;
                rectF18.right = 0.0f + f23;
                float f24 = this.mDefaultManuallyLockTop;
                rectF18.top = f24;
                rectF18.bottom = f24 + f23;
            }
            if (!z2) {
                RectF rectF19 = this.mManuallyLockBarRectF;
                rectF19.left = 0.0f;
                float f25 = i13 + 0.0f;
                rectF19.right = f25;
                rectF19.top = 0.0f;
                rectF19.bottom = f25;
            }
            int i15 = this.mDefaultBarRadius;
            boolean z3 = this.mManuallyLockPressed;
            Paint paint = this.mManuallyLockButtonPaint;
            if (z3) {
                paint.setColor(this.mManuallyLockPressColor);
            } else if (i12 < 10) {
                paint.setColor(this.mManuallyLockDisappearColor);
            } else {
                paint.setColor(this.mBarPaint.getColor());
            }
            float f26 = i15;
            canvas.drawRoundRect(this.mManuallyLockBarRectF, f26, f26, this.mManuallyLockButtonPaint);
        }
        if (this.mManuallyLockEnable) {
            int i16 = (int) (this.mManuallyLockAlpha * 255.0f);
            this.mManuallyLockedDrawable.setAlpha(i16);
            this.mManuallyPaint.setAlpha(i16 / 2);
            this.mManuallyPaint.measureText(this.mManuallyText);
            int i17 = this.mManuallyPaint.getFontMetricsInt().bottom;
            if (this.mIsPortrait) {
                Rect rect4 = this.mLockRect;
                float fCenterX3 = this.mManuallyLockBarRectF.centerX();
                int i18 = this.mEmergencyIconWidth;
                rect4.left = (int) (fCenterX3 - (i18 / 2));
                Rect rect5 = this.mLockRect;
                rect5.right = rect5.left + i18;
                int i19 = (int) (this.mManuallyLockBarRectF.top + this.mEmergencyButtonOffset);
                rect5.top = i19;
                rect5.bottom = i19 + i18;
                StaticLayout staticLayout3 = new StaticLayout(this.mManuallyText, this.mManuallyPaint, this.mBarWidth, alignment, 1.0f, 0.0f, true);
                int iCenterX4 = this.mLockRect.centerX() - (staticLayout3.getWidth() / 2);
                int i20 = this.mLockRect.bottom + this.mManuallyLockDrawableMargin;
                canvas.save();
                canvas.translate(iCenterX4, i20);
                staticLayout3.draw(canvas);
                canvas.restore();
            } else {
                getWidth();
                float f27 = this.mBarRectF.right;
                Rect rect6 = this.mLockRect;
                float fCenterX4 = this.mManuallyLockBarRectF.centerX();
                int i21 = this.mEmergencyIconWidth;
                rect6.left = (int) (fCenterX4 - (i21 / 2));
                Rect rect7 = this.mLockRect;
                rect7.right = rect7.left + i21;
                int i22 = (int) (this.mManuallyLockBarRectF.top + this.mEmergencyButtonOffset);
                rect7.top = i22;
                rect7.bottom = i22 + i21;
                StaticLayout staticLayout4 = new StaticLayout(this.mManuallyText, this.mManuallyPaint, this.mBarWidth, alignment, 1.0f, 0.0f, true);
                int iCenterX5 = this.mLockRect.centerX() - (staticLayout4.getWidth() / 2);
                int i23 = this.mLockRect.bottom + this.mManuallyLockDrawableMargin;
                canvas.save();
                canvas.translate(iCenterX5, i23);
                staticLayout4.draw(canvas);
                canvas.restore();
            }
            this.mManuallyLockedDrawable.setBounds(this.mLockRect);
            this.mManuallyLockedDrawable.draw(canvas);
        }
        RectF rectF20 = this.mDismissUpAreaRectF;
        rectF20.top = 0.0f;
        RectF rectF21 = this.mBarRectF;
        rectF20.bottom = rectF21.top;
        rectF20.right = rectF21.right;
        rectF20.left = rectF21.left;
        RectF rectF22 = this.mDismissDownAreaRectF;
        rectF22.top = rectF21.bottom;
        rectF22.bottom = isShowEmergency() ? this.mEmergencyBarRectF.top : this.mOplusShutdownViewHeight;
        RectF rectF23 = this.mDismissDownAreaRectF;
        RectF rectF24 = this.mBarRectF;
        rectF23.right = rectF24.right;
        rectF23.left = rectF24.left;
        RectF rectF25 = this.mDismissRightAreaRectF;
        rectF25.top = 0.0f;
        float f28 = this.mOplusShutdownViewHeight;
        rectF25.bottom = f28;
        rectF25.left = rectF24.right;
        rectF25.right = this.mOplusShutdownViewWidth;
        RectF rectF26 = this.mDismissLeftAreaRectF;
        rectF26.top = 0.0f;
        rectF26.bottom = f28;
        rectF26.left = 0.0f;
        rectF26.right = rectF24.left;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.mOplusShutdownViewHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        this.mOplusShutdownViewWidth = measuredWidth;
        setMeasuredDimension(measuredWidth, this.mOplusShutdownViewHeight);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        SpringAnimation springAnimation;
        SpringAnimation springAnimation2;
        AnimatorSet animatorSet;
        ShutdownViewControl.OnCancelListener onCancelListener;
        TouchEventListener touchEventListener;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        final int i = 0;
        final int i2 = 1;
        if (actionMasked == 0) {
            TouchEventListener touchEventListener2 = this.mTouchEventListener;
            if (touchEventListener2 != null) {
                final ShutdownViewControl.AnonymousClass4 anonymousClass4 = (ShutdownViewControl.AnonymousClass4) touchEventListener2;
                ShutdownViewControl shutdownViewControl = anonymousClass4.this$0;
                shutdownViewControl.mIsPressDismissArea = shutdownViewControl.mOplusShutdownView.mDismissUpAreaRectF.contains(x, y) || shutdownViewControl.mOplusShutdownView.mDismissDownAreaRectF.contains(x, y) || shutdownViewControl.mOplusShutdownView.mDismissRightAreaRectF.contains(x, y) || shutdownViewControl.mOplusShutdownView.mDismissLeftAreaRectF.contains(x, y);
                SpringAnimation springAnimation3 = shutdownViewControl.mToShutdownSpringAnimation;
                if ((springAnimation3 != null && springAnimation3.isRunning()) || (((springAnimation = shutdownViewControl.mToBaseSpringAnimation) != null && springAnimation.isRunning()) || (((springAnimation2 = shutdownViewControl.mToRebootSpringAnimation) != null && springAnimation2.isRunning()) || ((animatorSet = shutdownViewControl.mToBaseScaleAndRatioAnimator) != null && animatorSet.isRunning())))) {
                    shutdownViewControl.mSlideAnimRunning = true;
                    return true;
                }
                shutdownViewControl.mSlideAnimRunning = false;
                shutdownViewControl.mDownX = x;
                shutdownViewControl.mDownY = y;
                shutdownViewControl.mIsPressHandler = shutdownViewControl.mOplusShutdownView.mHandlerRectF.contains(x, y);
                OplusShutdownView oplusShutdownView = shutdownViewControl.mOplusShutdownView;
                if (OplusAccessibilityUtil.isTalkbackEnabled(oplusShutdownView.getContext()) && AccessibilityManager.getInstance(oplusShutdownView.getContext()).isTouchExplorationEnabled()) {
                    boolean zContains = shutdownViewControl.mOplusShutdownView.mAccessibilityHandlerRect.contains(x, y);
                    shutdownViewControl.mIsPressHandler = zContains;
                    shutdownViewControl.mIsPressDismissArea = !zContains;
                }
                shutdownViewControl.mIsPressEmergency = shutdownViewControl.mOplusShutdownView.mEmergencyBarRectF.contains(x, y);
                shutdownViewControl.mOplusShutdownView.mManuallyLockBarRectF.contains(x, y);
                shutdownViewControl.mIsPressManuallyLock = false;
                if (shutdownViewControl.mIsPressHandler) {
                    LockDeadUtil.sendShutDownBroadcast(shutdownViewControl.getShutdownView().getContext().getApplicationContext());
                    shutdownViewControl.mScaleAndRatioAnimator.start();
                    shutdownViewControl.mOplusShutdownView.setRoadAlpha1(0.0f);
                    shutdownViewControl.mOplusShutdownView.setRoadAlpha2(0.0f);
                    shutdownViewControl.mOplusShutdownView.setRoadAlpha3(0.0f);
                }
                if (shutdownViewControl.mIsPressEmergency) {
                    if (shutdownViewControl.isRunningAnimation) {
                        return false;
                    }
                    if (shutdownViewControl.sosBeginAnimation == null) {
                        float f = shutdownViewControl.initialSosRadius * 2.0f;
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, ShutdownViewControl.AnonymousClass4.getScaleRatio(f, f));
                        shutdownViewControl.sosBeginAnimation = valueAnimatorOfFloat;
                        valueAnimatorOfFloat.setDuration(200L);
                        shutdownViewControl.sosBeginAnimation.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                        ValueAnimator valueAnimator = shutdownViewControl.sosBeginAnimation;
                        ShutdownViewControl$6$1 shutdownViewControl$6$1 = new ShutdownViewControl$6$1(i);
                        shutdownViewControl$6$1.this$1 = anonymousClass4;
                        VarHandle.storeStoreFence();
                        valueAnimator.addUpdateListener(shutdownViewControl$6$1);
                        shutdownViewControl.sosBeginAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.shutdown.ShutdownViewControl$6$2
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                switch (i) {
                                    case 0:
                                        anonymousClass4.this$0.mOplusShutdownView.setEmergencyPressed(true);
                                        break;
                                    default:
                                        anonymousClass4.this$0.mOplusShutdownView.setEmergencyPressed(false);
                                        ShutdownViewControl.OnEmergencyListener onEmergencyListener = anonymousClass4.this$0.mOnEmergencyListener;
                                        if (onEmergencyListener != null) {
                                            ((OplusGlobalActionsDialog.AnonymousClass3) onEmergencyListener).onEmergency();
                                            anonymousClass4.this$0.isRunningAnimation = false;
                                            break;
                                        }
                                        break;
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationStart(Animator animator) {
                                switch (i) {
                                    case 0:
                                        anonymousClass4.this$0.isRunningAnimation = true;
                                        break;
                                    default:
                                        super.onAnimationStart(animator);
                                        break;
                                }
                            }
                        });
                    }
                    shutdownViewControl.sosBeginAnimation.start();
                }
            }
        } else if (actionMasked == 1) {
            TouchEventListener touchEventListener3 = this.mTouchEventListener;
            if (touchEventListener3 != null) {
                final ShutdownViewControl.AnonymousClass4 anonymousClass42 = (ShutdownViewControl.AnonymousClass4) touchEventListener3;
                ShutdownViewControl shutdownViewControl2 = anonymousClass42.this$0;
                if (shutdownViewControl2.mIsPressDismissArea && (onCancelListener = shutdownViewControl2.mOnCancelListener) != null) {
                    ((OplusGlobalActionsDialog.AnonymousClass3) onCancelListener).onCancel();
                }
                if (shutdownViewControl2.mSlideAnimRunning) {
                    Log.d("ShutdownViewControl", "onUP slideAnimRunning");
                    return true;
                }
                if (shutdownViewControl2.mIsPressHandler) {
                    float f2 = x - shutdownViewControl2.mDownX;
                    if (shutdownViewControl2.mOplusShutdownView.mIsPortrait) {
                        f2 = y - shutdownViewControl2.mDownY;
                    }
                    float f3 = shutdownViewControl2.mRebootThreshold;
                    if (f2 <= f3) {
                        shutdownViewControl2.mToRebootSpringAnimation.animateToFinalPosition(f3);
                    } else {
                        float f4 = shutdownViewControl2.mShutdownThreshold;
                        if (f2 >= f4) {
                            shutdownViewControl2.mToShutdownSpringAnimation.animateToFinalPosition(f4);
                        } else {
                            shutdownViewControl2.animateBack(f2);
                        }
                    }
                }
                if (shutdownViewControl2.mIsPressEmergency) {
                    if (shutdownViewControl2.sosEndAnimation == null) {
                        float f5 = shutdownViewControl2.initialSosRadius * 2.0f;
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(ShutdownViewControl.AnonymousClass4.getScaleRatio(f5, f5), 1.0f);
                        shutdownViewControl2.sosEndAnimation = valueAnimatorOfFloat2;
                        valueAnimatorOfFloat2.setDuration(340L);
                        shutdownViewControl2.sosEndAnimation.setInterpolator(new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f));
                        ValueAnimator valueAnimator2 = shutdownViewControl2.sosEndAnimation;
                        ShutdownViewControl$6$1 shutdownViewControl$6$12 = new ShutdownViewControl$6$1(i2);
                        shutdownViewControl$6$12.this$1 = anonymousClass42;
                        VarHandle.storeStoreFence();
                        valueAnimator2.addUpdateListener(shutdownViewControl$6$12);
                        shutdownViewControl2.sosEndAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.shutdown.ShutdownViewControl$6$2
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                switch (i2) {
                                    case 0:
                                        anonymousClass42.this$0.mOplusShutdownView.setEmergencyPressed(true);
                                        break;
                                    default:
                                        anonymousClass42.this$0.mOplusShutdownView.setEmergencyPressed(false);
                                        ShutdownViewControl.OnEmergencyListener onEmergencyListener = anonymousClass42.this$0.mOnEmergencyListener;
                                        if (onEmergencyListener != null) {
                                            ((OplusGlobalActionsDialog.AnonymousClass3) onEmergencyListener).onEmergency();
                                            anonymousClass42.this$0.isRunningAnimation = false;
                                            break;
                                        }
                                        break;
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationStart(Animator animator) {
                                switch (i2) {
                                    case 0:
                                        anonymousClass42.this$0.isRunningAnimation = true;
                                        break;
                                    default:
                                        super.onAnimationStart(animator);
                                        break;
                                }
                            }
                        });
                    }
                    shutdownViewControl2.sosEndAnimation.start();
                }
                if (shutdownViewControl2.mIsPressManuallyLock) {
                    shutdownViewControl2.mOplusShutdownView.setManuallyLockPressed(false);
                    ShutdownViewControl.OnManuallyLockListener onManuallyLockListener = shutdownViewControl2.mOnManuallyLockListener;
                    if (onManuallyLockListener != null) {
                        ((BaseGlobalActionsDialogExt.AnonymousClass1) onManuallyLockListener).onManuallyLockChanged();
                        return true;
                    }
                }
            }
        } else if (actionMasked == 2) {
            TouchEventListener touchEventListener4 = this.mTouchEventListener;
            if (touchEventListener4 != null) {
                ShutdownViewControl shutdownViewControl3 = ((ShutdownViewControl.AnonymousClass4) touchEventListener4).this$0;
                if (shutdownViewControl3.mSlideAnimRunning) {
                    Log.d("ShutdownViewControl", "OnMove slideAnimRunning");
                    return true;
                }
                if (shutdownViewControl3.mIsPressHandler) {
                    if (shutdownViewControl3.mScaleAndRatioAnimator.isRunning()) {
                        shutdownViewControl3.mScaleAndRatioAnimator.end();
                    }
                    float f6 = x - shutdownViewControl3.mDownX;
                    if (shutdownViewControl3.mOplusShutdownView.mIsPortrait) {
                        f6 = y - shutdownViewControl3.mDownY;
                    }
                    float f7 = shutdownViewControl3.mRebootThreshold;
                    if (f6 < f7) {
                        f6 = f7;
                    }
                    float f8 = shutdownViewControl3.mShutdownThreshold;
                    if (f6 > f8) {
                        f6 = f8;
                    }
                    float fAbs = Math.abs(f6) / shutdownViewControl3.mShutdownThreshold;
                    shutdownViewControl3.mMoveRatio = fAbs;
                    int iFloatValue = (int) (shutdownViewControl3.mFloatEvaluator.evaluate(fAbs, (Number) 1, (Number) 0).floatValue() * 255.0f);
                    OplusShutdownView oplusShutdownView2 = shutdownViewControl3.mOplusShutdownView;
                    if (f6 < 0.0f) {
                        oplusShutdownView2.setHint(0);
                        shutdownViewControl3.mRebootAnimationView.setProgress(shutdownViewControl3.mMoveRatio);
                    } else {
                        oplusShutdownView2.setHint(1);
                        shutdownViewControl3.mShutDownAnimationView.setProgress(shutdownViewControl3.mMoveRatio);
                    }
                    shutdownViewControl3.mRebootAnimationView.setAlpha(iFloatValue);
                    shutdownViewControl3.mShutDownAnimationView.setAlpha(iFloatValue);
                    shutdownViewControl3.mArrowDownAnimationView.setAlpha(iFloatValue);
                    shutdownViewControl3.mArrowUpAnimationView.setAlpha(iFloatValue);
                    View view = shutdownViewControl3.mLocatePhoneView;
                    if (view != null) {
                        view.setAlpha(iFloatValue / 255.0f);
                    }
                    shutdownViewControl3.mRebootTransitionAnimation.animateToFinalPosition(f6);
                    ViewConfiguration.get(shutdownViewControl3.mOplusShutdownView.getContext()).getScaledTouchSlop();
                }
                if (shutdownViewControl3.mIsPressEmergency) {
                    boolean zContains2 = shutdownViewControl3.mOplusShutdownView.mEmergencyBarRectF.contains(x, y);
                    shutdownViewControl3.mIsPressEmergency = zContains2;
                    shutdownViewControl3.mOplusShutdownView.setEmergencyPressed(zContains2);
                }
                if (shutdownViewControl3.mIsPressManuallyLock) {
                    boolean zContains3 = shutdownViewControl3.mOplusShutdownView.mManuallyLockBarRectF.contains(x, y);
                    shutdownViewControl3.mIsPressManuallyLock = zContains3;
                    shutdownViewControl3.mOplusShutdownView.setManuallyLockPressed(zContains3);
                    return true;
                }
            }
        } else if (actionMasked == 3 && (touchEventListener = this.mTouchEventListener) != null) {
            ShutdownViewControl shutdownViewControl4 = ((ShutdownViewControl.AnonymousClass4) touchEventListener).this$0;
            if (shutdownViewControl4.mIsPressHandler) {
                shutdownViewControl4.mToBaseSpringAnimation.animateToFinalPosition(0.0f);
            }
            if (shutdownViewControl4.mIsPressEmergency) {
                shutdownViewControl4.mOplusShutdownView.setEmergencyPressed(false);
            }
            if (shutdownViewControl4.mIsPressManuallyLock) {
                shutdownViewControl4.mOplusShutdownView.setManuallyLockPressed(false);
                return true;
            }
        }
        return true;
    }

    public void setActionsBackgroundDrawable(Drawable drawable) {
        this.mActionsBackgroundDrawable = drawable;
    }

    public void setBackgroundAlpha(float f) {
        this.mBackgroundAlpha = f;
        invalidate();
    }

    public void setBarAlpha(float f) {
        this.mBarAlpha = f;
        invalidate();
    }

    public void setBarHeightDelta(int i) {
        this.mBarHeightDelta = i;
        invalidate();
    }

    public void setBarWidth(int i) {
        this.mBarWidth = i;
        invalidate();
    }

    public void setCanvasStranslateXForHandler(float f) {
        this.mCanvasStranslateXForHandlerFloat = f;
        invalidate();
    }

    public void setContainerView(View view) {
    }

    public void setEmergencyAlpha(float f) {
        this.mEmergencyAlpha = f;
        invalidate();
    }

    public void setEmergencyPressed(boolean z) {
        invalidate();
    }

    public void setForceRebootHintAlpha(float f) {
        this.mForceRebootHintAlpha = f;
        invalidate();
    }

    public void setForceRebootHintTextView(TextView textView) {
        this.mForceRebootHintTextView = textView;
    }

    public void setForegroundAlpha(float f) {
        invalidate();
    }

    public void setHandlerAlpha(float f) {
        this.mHandlerAlpha = f;
        invalidate();
    }

    public void setHandlerScale(float f) {
        this.mHandlerScale = f;
        invalidate();
    }

    public final void setHandlerTransition(float f, boolean z) {
        this.mHandlerTransition = f;
        float shutdownTransitionThreshold = getShutdownTransitionThreshold();
        float fAbs = Math.abs(f);
        float f2 = fAbs / shutdownTransitionThreshold;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (f != 0.0f) {
            float fFloatValue = this.mFloatEvaluator.evaluate(f2, (Number) 0, (Number) 1).floatValue();
            this.mBackgroundAlpha = fFloatValue;
            Drawable drawable = this.mActionsBackgroundDrawable;
            if (drawable != null) {
                drawable.setAlpha((int) (fFloatValue * 255.0f));
            }
            FloatEvaluator floatEvaluator = this.mFloatEvaluator;
            if (f < 0.0f) {
                this.mRebootScale = floatEvaluator.evaluate(f2, (Number) 1, (Number) 1).floatValue();
                this.mRebootRatio = this.mFloatEvaluator.evaluate(f2, (Number) Float.valueOf(0.67f), (Number) 1).floatValue();
                this.mShutdownTextAlpha = this.mFloatEvaluator.evaluate(f2, (Number) 1, (Number) 0).floatValue();
            } else {
                this.mShutdownScale = floatEvaluator.evaluate(f2, (Number) 1, (Number) 1).floatValue();
                this.mShutdownRatio = this.mFloatEvaluator.evaluate(f2, (Number) Float.valueOf(0.75f), (Number) 1).floatValue();
                this.mRebootTextAlpha = this.mFloatEvaluator.evaluate(f2, (Number) 1, (Number) 0).floatValue();
            }
            this.mHandlerScale = this.mFloatEvaluator.evaluate(f2, (Number) Float.valueOf(1.0f), (Number) Float.valueOf(1.14f)).floatValue();
            IntEvaluator intEvaluator = new IntEvaluator();
            this.mBarMaskPaint.setColor(((intEvaluator.evaluate(f2, Integer.valueOf(Color.red(this.mControlDefaultBgColor)), (Integer) 0).intValue() << 16) - 16777216) + (intEvaluator.evaluate(f2, Integer.valueOf(Color.green(this.mControlDefaultBgColor)), (Integer) 0).intValue() << 8) + intEvaluator.evaluate(f2, Integer.valueOf(Color.blue(this.mControlDefaultBgColor)), (Integer) 0).intValue());
            this.mEmergencyAlpha = this.mFloatEvaluator.evaluate(f2, (Number) 1, (Number) 0).floatValue();
            this.mFloatEvaluator.evaluate(f2, (Number) 1, (Number) 0).getClass();
            this.mFloatEvaluator.evaluate(f2, (Number) 1, (Number) 0).getClass();
            this.mForceRebootHintAlpha = this.mFloatEvaluator.evaluate(f2, (Number) 0, (Number) Float.valueOf(0.5f)).floatValue();
            this.mManuallyLockAlpha = this.mFloatEvaluator.evaluate(f2, (Number) 1, (Number) 0).floatValue();
        }
        if (fAbs - (shutdownTransitionThreshold / 2.0f) <= 0.0f) {
            this.mHandlerColor = this.mDefaultHandlerColor;
            invalidate();
            return;
        }
        Drawable drawable2 = this.mActionsBackgroundDrawable;
        if (drawable2 != null) {
            drawable2.setAlpha((int) (this.mBackgroundAlpha * 255.0f));
        }
        View view = this.mRootView;
        if (view != null) {
            view.setAlpha(this.mRootViewAlpha);
        }
        TextView textView = this.mForceRebootHintTextView;
        if (textView != null) {
            textView.setAlpha(this.mForceRebootHintAlpha);
        }
        if (z) {
            return;
        }
        invalidate();
    }

    public void setHint(int i) {
    }

    public void setIconAlpha(float f) {
        invalidate();
    }

    public void setIconScale(float f) {
        invalidate();
    }

    public void setIsControlsShowing(boolean z) {
    }

    public void setManuallyAlpha(float f) {
        int i = (int) (255.0f * f);
        this.mManuallyLockedDrawable.setAlpha(i);
        this.mManuallyPaint.setAlpha(i / 2);
        this.mManuallyLockAlpha = f;
    }

    public void setManuallyLockEnable(boolean z) {
        this.mManuallyLockEnable = z;
    }

    public void setManuallyLockPressed(boolean z) {
        this.mManuallyLockPressed = z;
        invalidate();
    }

    public void setOperationListener(OperationListener operationListener) {
        this.mOperationListener = operationListener;
    }

    public void setOrientationChangeListener(OrientationChangeListener orientationChangeListener) {
    }

    public void setRebootAndShutdownTextAlpha(float f) {
        this.mRebootTextAlpha = f;
        this.mShutdownTextAlpha = f;
        invalidate();
    }

    public void setRebootRatio(float f) {
        this.mRebootRatio = f;
        invalidate();
    }

    public void setRebootScale(float f) {
        this.mRebootScale = f;
        invalidate();
    }

    public void setRebootTransition(int i) {
        invalidate();
    }

    public void setRoadAlpha1(float f) {
        this.mRoadAlpha1 = f;
        invalidate();
    }

    public void setRoadAlpha2(float f) {
        this.mRoadAlpha2 = f;
        invalidate();
    }

    public void setRoadAlpha3(float f) {
        this.mRoadAlpha3 = f;
        invalidate();
    }

    public void setRoadTransition(int i) {
        invalidate();
    }

    public void setRootView(View view) {
        this.mRootView = view;
    }

    public void setScale(float f) {
        invalidate();
    }

    public void setSettingView(View view) {
    }

    public void setShutdownRatio(float f) {
        this.mShutdownRatio = f;
        invalidate();
    }

    public void setShutdownScale(float f) {
        this.mShutdownScale = f;
        invalidate();
    }

    public void setShutdownTransition(int i) {
        invalidate();
    }

    public void setTouchEventListener(TouchEventListener touchEventListener) {
        this.mTouchEventListener = touchEventListener;
    }

    public void setHandlerTransition(float f) {
        setHandlerTransition(f, false);
    }

    public OplusShutdownView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OplusShutdownView(Context context) {
        this(context, null);
    }
}
