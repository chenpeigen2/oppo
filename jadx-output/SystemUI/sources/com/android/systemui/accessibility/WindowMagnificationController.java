package com.android.systemui.accessibility;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.hardware.input.InputManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.util.Log;
import android.util.Property;
import android.util.Range;
import android.util.Size;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.AttachedSurfaceControl;
import android.view.Display;
import android.view.InputDevice;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.math.MathUtils;
import com.android.internal.accessibility.common.MagnificationConstants;
import com.android.internal.accessibility.util.AccessibilityUtils;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.R;
import com.android.systemui.accessibility.MagnificationGestureDetector;
import com.android.systemui.accessibility.MagnificationImpl;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import java.util.Collections;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WindowMagnificationController implements View.OnTouchListener, SurfaceHolder.Callback, MagnificationGestureDetector.OnGestureListener, ComponentCallbacks {
    public static final Range A11Y_ACTION_SCALE_RANGE;
    public static final float[] COLOR_BLACK_ARRAY;
    public static final boolean DEBUG;

    @VisibleForTesting
    static final double HORIZONTAL_LOCK_BASE;
    public boolean mAllowDiagonalScrolling;
    public boolean mAllowMagnifyKeyboard;
    public boolean mAllowMagnifyTyping;
    public final WindowMagnificationAnimationController mAnimationController;
    public int mBorderDragSize;
    public View mBottomDrag;
    public ImageView mBottomLeftCornerView;
    public ImageView mBottomRightCornerView;
    public float mBounceEffectAnimationScale;
    public int mBounceEffectDuration;
    public int mButtonRepositionThresholdFromEdge;
    public ImageView mCloseView;
    public final Configuration mConfiguration;
    public final Context mContext;
    public final int mDisplayId;
    public ImageView mDragView;
    public boolean mEditSizeEnable;
    public final MagnificationGestureDetector mGestureDetector;
    public final Handler mHandler;
    public final AnonymousClass1 mInputDeviceListener;
    public final InputManager mInputManager;
    public boolean mIsDragging;
    public boolean mIsMouseOrKeyboardConnected;
    public View mLeftDrag;
    public Locale mLocale;
    public final Rect mMagnificationFrame;
    public final Rect mMagnificationFrameBoundary;
    public int mMagnificationFrameOffsetX;
    public int mMagnificationFrameOffsetY;
    public final SparseArray mMagnificationSizeScaleOptions;
    public int mMinWindowSize;
    public View mMirrorBorderView;
    public SurfaceControl mMirrorSurface;
    public int mMirrorSurfaceMargin;
    public SurfaceView mMirrorSurfaceView;
    public final WindowMagnificationController$$ExternalSyntheticLambda2 mMirrorSurfaceViewLayoutChangeListener;
    public View mMirrorView;
    public final Rect mMirrorViewBounds;
    public final WindowMagnificationController$$ExternalSyntheticLambda2 mMirrorViewLayoutChangeListener;
    public SurfaceControl mMirrorViewLeash;
    public final AnonymousClass2 mMirrorViewRunnable;
    public int mOuterBorderSize;
    public boolean mOverlapWithGestureInsets;
    public NumberFormat mPercentFormat;
    public final Resources mResources;
    public View mRightDrag;

    @VisibleForTesting
    int mRotation;
    public float mScale;
    public final MagnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0 mScvhSupplier;
    public int mSettingsButtonIndex;
    public boolean mSettingsPanelVisibility;
    public final Rect mSourceBounds;
    public SurfaceControlViewHost mSurfaceControlViewHost;
    public final SysUiState mSysUiState;
    public int mSystemGestureTop;
    public final Rect mTmpRect;
    public View mTopDrag;
    public ImageView mTopLeftCornerView;
    public ImageView mTopRightCornerView;
    public final SurfaceControl.Transaction mTransaction;
    public final WindowMagnificationController$$ExternalSyntheticLambda0 mUpdateStateDescriptionRunnable;
    public final Rect mWindowBounds;
    public final WindowMagnificationController$$ExternalSyntheticLambda0 mWindowInsetChangeRunnable;

    @VisibleForTesting
    WindowMagnificationFrameSizePrefs mWindowMagnificationFrameSizePrefs;
    public final WindowMagnifierCallback mWindowMagnifierCallback;
    public final WindowManager mWm;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.WindowMagnificationController$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements InputManager.InputDeviceListener {
        public /* synthetic */ WindowMagnificationController this$0;

        @Override // android.hardware.input.InputManager.InputDeviceListener
        public final void onInputDeviceAdded(int i) {
            onInputDeviceChanged(i);
        }

        @Override // android.hardware.input.InputManager.InputDeviceListener
        public final void onInputDeviceChanged(int i) {
            WindowMagnificationController windowMagnificationController = this.this$0;
            boolean z = windowMagnificationController.mIsMouseOrKeyboardConnected;
            windowMagnificationController.mIsMouseOrKeyboardConnected = false;
            for (int i2 : windowMagnificationController.mInputManager.getInputDeviceIds()) {
                InputDevice inputDevice = this.this$0.mInputManager.getInputDevice(i2);
                if (inputDevice != null && inputDevice.isEnabled() && !inputDevice.isVirtual() && (inputDevice.supportsSource(8194) || inputDevice.isFullKeyboard())) {
                    this.this$0.mIsMouseOrKeyboardConnected = true;
                    break;
                }
            }
            WindowMagnificationController windowMagnificationController2 = this.this$0;
            if (z == windowMagnificationController2.mIsMouseOrKeyboardConnected || !windowMagnificationController2.updateSystemGestureInsetsTop()) {
                return;
            }
            windowMagnificationController2.updateSysUIState(false);
        }

        @Override // android.hardware.input.InputManager.InputDeviceListener
        public final void onInputDeviceRemoved(int i) {
            onInputDeviceChanged(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.WindowMagnificationController$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements Runnable {
        public Rect mPreviousBounds;
        public /* synthetic */ WindowMagnificationController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.mMirrorView != null) {
                if (this.mPreviousBounds.width() != this.this$0.mMirrorViewBounds.width() || this.mPreviousBounds.height() != this.this$0.mMirrorViewBounds.height()) {
                    this.this$0.mMirrorView.setSystemGestureExclusionRects(Collections.singletonList(new Rect(0, 0, this.this$0.mMirrorViewBounds.width(), this.this$0.mMirrorViewBounds.height())));
                    this.mPreviousBounds.set(this.this$0.mMirrorViewBounds);
                }
                this.this$0.updateSysUIState(false);
                WindowMagnificationController windowMagnificationController = this.this$0;
                WindowMagnifierCallback windowMagnifierCallback = windowMagnificationController.mWindowMagnifierCallback;
                int i = windowMagnificationController.mDisplayId;
                Rect rect = windowMagnificationController.mMirrorViewBounds;
                MagnificationConnectionImpl magnificationConnectionImpl = ((MagnificationImpl.AnonymousClass3) windowMagnifierCallback).this$0.mMagnificationConnectionImpl;
                if (magnificationConnectionImpl != null) {
                    magnificationConnectionImpl.onWindowMagnifierBoundsChanged(i, rect);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class MirrorWindowA11yDelegate extends View.AccessibilityDelegate {
        public MirrorWindowA11yDelegate() {
        }

        private CharSequence getClickAccessibilityActionLabel() {
            WindowMagnificationController windowMagnificationController = WindowMagnificationController.this;
            if (windowMagnificationController.mEditSizeEnable) {
                return windowMagnificationController.mContext.getResources().getString(R.string.magnification_exit_edit_mode_click_label);
            }
            boolean z = windowMagnificationController.mSettingsPanelVisibility;
            Context context = windowMagnificationController.mContext;
            return z ? context.getResources().getString(R.string.magnification_close_settings_click_label) : context.getResources().getString(R.string.magnification_open_settings_click_label);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), getClickAccessibilityActionLabel()));
            accessibilityNodeInfo.setClickable(true);
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_zoom_in, WindowMagnificationController.this.mContext.getString(R.string.accessibility_control_zoom_in)));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_zoom_out, WindowMagnificationController.this.mContext.getString(R.string.accessibility_control_zoom_out)));
            WindowMagnificationController windowMagnificationController = WindowMagnificationController.this;
            if (windowMagnificationController.mEditSizeEnable) {
                int iWidth = windowMagnificationController.mMagnificationFrame.width();
                WindowMagnificationController windowMagnificationController2 = WindowMagnificationController.this;
                if ((windowMagnificationController2.mMirrorSurfaceMargin * 2) + iWidth < windowMagnificationController2.mWindowBounds.width()) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_increase_window_width, WindowMagnificationController.this.mContext.getString(R.string.accessibility_control_increase_window_width)));
                }
                int iHeight = WindowMagnificationController.this.mMagnificationFrame.height();
                WindowMagnificationController windowMagnificationController3 = WindowMagnificationController.this;
                if ((windowMagnificationController3.mMirrorSurfaceMargin * 2) + iHeight < windowMagnificationController3.mWindowBounds.height()) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_increase_window_height, WindowMagnificationController.this.mContext.getString(R.string.accessibility_control_increase_window_height)));
                }
                int iWidth2 = WindowMagnificationController.this.mMagnificationFrame.width();
                WindowMagnificationController windowMagnificationController4 = WindowMagnificationController.this;
                if ((windowMagnificationController4.mMirrorSurfaceMargin * 2) + iWidth2 > windowMagnificationController4.mMinWindowSize) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_decrease_window_width, WindowMagnificationController.this.mContext.getString(R.string.accessibility_control_decrease_window_width)));
                }
                int iHeight2 = WindowMagnificationController.this.mMagnificationFrame.height();
                WindowMagnificationController windowMagnificationController5 = WindowMagnificationController.this;
                if ((windowMagnificationController5.mMirrorSurfaceMargin * 2) + iHeight2 > windowMagnificationController5.mMinWindowSize) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_decrease_window_height, WindowMagnificationController.this.mContext.getString(R.string.accessibility_control_decrease_window_height)));
                }
            } else {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_move_up, WindowMagnificationController.this.mContext.getString(R.string.accessibility_control_move_up)));
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_move_down, WindowMagnificationController.this.mContext.getString(R.string.accessibility_control_move_down)));
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_move_left, WindowMagnificationController.this.mContext.getString(R.string.accessibility_control_move_left)));
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_move_right, WindowMagnificationController.this.mContext.getString(R.string.accessibility_control_move_right)));
            }
            accessibilityNodeInfo.setContentDescription(WindowMagnificationController.this.mContext.getString(R.string.magnification_window_title));
            WindowMagnificationController windowMagnificationController6 = WindowMagnificationController.this;
            accessibilityNodeInfo.setStateDescription(windowMagnificationController6.formatStateDescription(windowMagnificationController6.getScale()));
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            float fraction = WindowMagnificationController.this.mContext.getResources().getFraction(R.fraction.magnification_resize_window_size_amount, 1, 1);
            if (i == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                WindowMagnificationController windowMagnificationController = WindowMagnificationController.this;
                if (windowMagnificationController.mEditSizeEnable) {
                    windowMagnificationController.setEditMagnifierSizeMode(false);
                } else {
                    windowMagnificationController.handleSingleTap(windowMagnificationController.mDragView);
                }
            } else if (i == R.id.accessibility_action_zoom_in) {
                performScale(WindowMagnificationController.this.mScale + 1.0f);
            } else if (i == R.id.accessibility_action_zoom_out) {
                performScale(WindowMagnificationController.this.mScale - 1.0f);
            } else if (i == R.id.accessibility_action_move_up) {
                WindowMagnificationController windowMagnificationController2 = WindowMagnificationController.this;
                windowMagnificationController2.move(0, -windowMagnificationController2.mSourceBounds.height());
            } else if (i == R.id.accessibility_action_move_down) {
                WindowMagnificationController windowMagnificationController3 = WindowMagnificationController.this;
                windowMagnificationController3.move(0, windowMagnificationController3.mSourceBounds.height());
            } else if (i == R.id.accessibility_action_move_left) {
                WindowMagnificationController windowMagnificationController4 = WindowMagnificationController.this;
                windowMagnificationController4.move(-windowMagnificationController4.mSourceBounds.width(), 0);
            } else if (i == R.id.accessibility_action_move_right) {
                WindowMagnificationController windowMagnificationController5 = WindowMagnificationController.this;
                windowMagnificationController5.move(windowMagnificationController5.mSourceBounds.width(), 0);
            } else if (i == R.id.accessibility_action_increase_window_width) {
                WindowMagnificationController windowMagnificationController6 = WindowMagnificationController.this;
                WindowMagnificationController.m5430$$Nest$msetMagnificationFrameSize(windowMagnificationController6, (int) ((fraction + 1.0f) * WindowMagnificationController.this.mMagnificationFrame.width()), windowMagnificationController6.mMagnificationFrame.height());
            } else if (i == R.id.accessibility_action_increase_window_height) {
                WindowMagnificationController windowMagnificationController7 = WindowMagnificationController.this;
                WindowMagnificationController.m5430$$Nest$msetMagnificationFrameSize(windowMagnificationController7, windowMagnificationController7.mMagnificationFrame.width(), (int) ((fraction + 1.0f) * WindowMagnificationController.this.mMagnificationFrame.height()));
            } else if (i == R.id.accessibility_action_decrease_window_width) {
                WindowMagnificationController windowMagnificationController8 = WindowMagnificationController.this;
                WindowMagnificationController.m5430$$Nest$msetMagnificationFrameSize(windowMagnificationController8, (int) ((1.0f - fraction) * WindowMagnificationController.this.mMagnificationFrame.width()), windowMagnificationController8.mMagnificationFrame.height());
            } else {
                if (i != R.id.accessibility_action_decrease_window_height) {
                    return super.performAccessibilityAction(view, i, bundle);
                }
                WindowMagnificationController windowMagnificationController9 = WindowMagnificationController.this;
                WindowMagnificationController.m5430$$Nest$msetMagnificationFrameSize(windowMagnificationController9, windowMagnificationController9.mMagnificationFrame.width(), (int) ((1.0f - fraction) * WindowMagnificationController.this.mMagnificationFrame.height()));
            }
            WindowMagnificationController windowMagnificationController10 = WindowMagnificationController.this;
            WindowMagnifierCallback windowMagnifierCallback = windowMagnificationController10.mWindowMagnifierCallback;
            int i2 = windowMagnificationController10.mDisplayId;
            MagnificationConnectionImpl magnificationConnectionImpl = ((MagnificationImpl.AnonymousClass3) windowMagnifierCallback).this$0.mMagnificationConnectionImpl;
            if (magnificationConnectionImpl != null) {
                magnificationConnectionImpl.onAccessibilityActionPerformed(i2);
            }
            return true;
        }

        public final void performScale(float f) {
            float fFloatValue = ((Float) WindowMagnificationController.A11Y_ACTION_SCALE_RANGE.clamp(Float.valueOf(f))).floatValue();
            WindowMagnificationController windowMagnificationController = WindowMagnificationController.this;
            WindowMagnifierCallback windowMagnifierCallback = windowMagnificationController.mWindowMagnifierCallback;
            int i = windowMagnificationController.mDisplayId;
            MagnificationConnectionImpl magnificationConnectionImpl = ((MagnificationImpl.AnonymousClass3) windowMagnifierCallback).this$0.mMagnificationConnectionImpl;
            if (magnificationConnectionImpl != null) {
                magnificationConnectionImpl.onPerformScaleAction(i, fFloatValue, true);
            }
        }
    }

    /* renamed from: -$$Nest$msetMagnificationFrameSize, reason: not valid java name */
    public static void m5430$$Nest$msetMagnificationFrameSize(WindowMagnificationController windowMagnificationController, int i, int i2) {
        int i3 = windowMagnificationController.mMirrorSurfaceMargin * 2;
        windowMagnificationController.setWindowSizeAndCenter(Float.NaN, Float.NaN, i + i3, i3 + i2);
    }

    static {
        DEBUG = Log.isLoggable("WindowMagnificationController", 3) || Build.IS_DEBUGGABLE;
        A11Y_ACTION_SCALE_RANGE = new Range(Float.valueOf(1.0f), Float.valueOf(MagnificationConstants.SCALE_MAX_VALUE));
        COLOR_BLACK_ARRAY = new float[]{0.0f, 0.0f, 0.0f};
        HORIZONTAL_LOCK_BASE = Math.tan(Math.toRadians(50.0d));
    }

    public WindowMagnificationController(Context context, MagnificationImpl.AnonymousClass1 anonymousClass1, WindowMagnificationAnimationController windowMagnificationAnimationController, SurfaceControl.Transaction transaction, MagnificationImpl.AnonymousClass3 anonymousClass3, SysUiState sysUiState, SecureSettings secureSettings, MagnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0 magnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0, WindowManager windowManager, InputManager inputManager) {
        SparseArray sparseArray = new SparseArray();
        this.mMagnificationSizeScaleOptions = sparseArray;
        this.mSettingsButtonIndex = 2;
        this.mMagnificationFrame = new Rect();
        this.mTmpRect = new Rect();
        this.mMirrorViewBounds = new Rect();
        this.mSourceBounds = new Rect();
        this.mMagnificationFrameOffsetX = 0;
        this.mMagnificationFrameOffsetY = 0;
        this.mMagnificationFrameBoundary = new Rect();
        this.mSystemGestureTop = -1;
        this.mAllowDiagonalScrolling = false;
        this.mAllowMagnifyTyping = false;
        this.mAllowMagnifyKeyboard = false;
        this.mEditSizeEnable = false;
        this.mSettingsPanelVisibility = false;
        this.mIsMouseOrKeyboardConnected = false;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1();
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mInputDeviceListener = anonymousClass12;
        this.mContext = context;
        this.mHandler = anonymousClass1;
        this.mAnimationController = windowMagnificationAnimationController;
        WindowMagnificationController$$ExternalSyntheticLambda0 windowMagnificationController$$ExternalSyntheticLambda0 = new WindowMagnificationController$$ExternalSyntheticLambda0(0);
        windowMagnificationController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        windowMagnificationAnimationController.setOnAnimationEndRunnable(windowMagnificationController$$ExternalSyntheticLambda0);
        windowMagnificationAnimationController.setWindowMagnificationController(this);
        this.mWindowMagnifierCallback = anonymousClass3;
        this.mSysUiState = sysUiState;
        this.mScvhSupplier = magnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0;
        this.mConfiguration = new Configuration(context.getResources().getConfiguration());
        this.mWindowMagnificationFrameSizePrefs = new WindowMagnificationFrameSizePrefs(context);
        this.mInputManager = inputManager;
        Display display = context.getDisplay();
        this.mDisplayId = context.getDisplayId();
        this.mRotation = display.getRotation();
        this.mWm = windowManager;
        Rect rect = new Rect(windowManager.getCurrentWindowMetrics().getBounds());
        this.mWindowBounds = rect;
        Resources resources = context.getResources();
        this.mResources = resources;
        this.mScale = secureSettings.getFloatForUser("accessibility_display_magnification_scale", resources.getInteger(R.integer.magnification_default_scale), -2);
        this.mAllowDiagonalScrolling = secureSettings.getIntForUser("accessibility_allow_diagonal_scrolling", 1, -2) == 1;
        this.mAllowMagnifyTyping = secureSettings.getIntForUser("accessibility_magnification_follow_typing_enabled", 1, -2) == 1;
        this.mAllowMagnifyKeyboard = secureSettings.getIntForUser("accessibility_magnification_magnify_nav_and_ime", AccessibilityUtils.getMagnificationMagnifyKeyboardDefaultValue(context), -2) == 1;
        sparseArray.clear();
        sparseArray.put(1, Float.valueOf(1.4f));
        sparseArray.put(2, Float.valueOf(1.8f));
        sparseArray.put(3, Float.valueOf(2.5f));
        setBounceEffectDuration(resources.getInteger(android.R.integer.config_shortAnimTime));
        updateDimensions();
        Size sizeRestoreMagnificationWindowFrameIndexAndSizeIfPossible = restoreMagnificationWindowFrameIndexAndSizeIfPossible();
        setMagnificationFrame(sizeRestoreMagnificationWindowFrameIndexAndSizeIfPossible.getWidth(), sizeRestoreMagnificationWindowFrameIndexAndSizeIfPossible.getHeight(), rect.width() / 2, rect.height() / 2);
        computeBounceAnimationScale();
        this.mTransaction = transaction;
        this.mGestureDetector = new MagnificationGestureDetector(context, anonymousClass1, this);
        WindowMagnificationController$$ExternalSyntheticLambda0 windowMagnificationController$$ExternalSyntheticLambda02 = new WindowMagnificationController$$ExternalSyntheticLambda0(1);
        windowMagnificationController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mWindowInsetChangeRunnable = windowMagnificationController$$ExternalSyntheticLambda02;
        windowMagnificationController$$ExternalSyntheticLambda02.run();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.mPreviousBounds = new Rect();
        VarHandle.storeStoreFence();
        this.mMirrorViewRunnable = anonymousClass2;
        WindowMagnificationController$$ExternalSyntheticLambda2 windowMagnificationController$$ExternalSyntheticLambda2 = new WindowMagnificationController$$ExternalSyntheticLambda2(0);
        windowMagnificationController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMirrorSurfaceViewLayoutChangeListener = windowMagnificationController$$ExternalSyntheticLambda2;
        WindowMagnificationController$$ExternalSyntheticLambda2 windowMagnificationController$$ExternalSyntheticLambda22 = new WindowMagnificationController$$ExternalSyntheticLambda2(1);
        windowMagnificationController$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMirrorViewLayoutChangeListener = windowMagnificationController$$ExternalSyntheticLambda22;
        WindowMagnificationController$$ExternalSyntheticLambda0 windowMagnificationController$$ExternalSyntheticLambda03 = new WindowMagnificationController$$ExternalSyntheticLambda0(2);
        windowMagnificationController$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateStateDescriptionRunnable = windowMagnificationController$$ExternalSyntheticLambda03;
    }

    private String getAccessibilityWindowTitle() {
        return this.mResources.getString(android.R.string.app_suspended_more_details);
    }

    private Size getDefaultMagnificationWindowFrameSize() {
        int magnificationWindowSizeFromIndex = getMagnificationWindowSizeFromIndex(2) - (this.mMirrorSurfaceMargin * 2);
        return new Size(magnificationWindowSizeFromIndex, magnificationWindowSizeFromIndex);
    }

    private void setBounceEffectDuration(int i) {
        this.mBounceEffectDuration = i;
    }

    public final void applyResourcesValues() {
        this.mMirrorBorderView.setBackground(this.mResources.getDrawable(this.mEditSizeEnable ? R.drawable.accessibility_window_magnification_background_change : R.drawable.accessibility_window_magnification_background));
        SurfaceView surfaceView = this.mMirrorSurfaceView;
        if (surfaceView != null) {
            surfaceView.setCornerRadius(TypedValue.applyDimension(1, this.mEditSizeEnable ? 16.0f : 28.0f, this.mContext.getResources().getDisplayMetrics()));
        }
        boolean z = this.mEditSizeEnable;
        ImageView imageView = this.mDragView;
        if (z) {
            imageView.setVisibility(8);
            this.mCloseView.setVisibility(0);
            this.mTopRightCornerView.setVisibility(0);
            this.mTopLeftCornerView.setVisibility(0);
            this.mBottomRightCornerView.setVisibility(0);
            this.mBottomLeftCornerView.setVisibility(0);
            return;
        }
        imageView.setVisibility(0);
        this.mCloseView.setVisibility(8);
        this.mTopRightCornerView.setVisibility(8);
        this.mTopLeftCornerView.setVisibility(8);
        this.mBottomRightCornerView.setVisibility(8);
        this.mBottomLeftCornerView.setVisibility(8);
    }

    public final void applyTouchableRegion() {
        if (this.mMirrorView == null) {
            return;
        }
        AttachedSurfaceControl rootSurfaceControl = this.mSurfaceControlViewHost.getRootSurfaceControl();
        Region region = new Region(0, 0, this.mMirrorView.getWidth(), this.mMirrorView.getHeight());
        int i = this.mBorderDragSize;
        region.op(new Region(i, i, this.mMirrorView.getWidth() - this.mBorderDragSize, this.mMirrorView.getHeight() - this.mBorderDragSize), Region.Op.DIFFERENCE);
        Rect rect = new Rect();
        this.mDragView.getHitRect(rect);
        Rect rect2 = new Rect();
        this.mTopLeftCornerView.getHitRect(rect2);
        Rect rect3 = new Rect();
        this.mTopRightCornerView.getHitRect(rect3);
        Rect rect4 = new Rect();
        this.mBottomLeftCornerView.getHitRect(rect4);
        Rect rect5 = new Rect();
        this.mBottomRightCornerView.getHitRect(rect5);
        Rect rect6 = new Rect();
        this.mCloseView.getHitRect(rect6);
        Region.Op op = Region.Op.UNION;
        region.op(rect, op);
        region.op(rect2, op);
        region.op(rect3, op);
        region.op(rect4, op);
        region.op(rect5, op);
        region.op(rect6, op);
        rootSurfaceControl.setTouchableRegion(region);
    }

    public final void calculateMagnificationFrameBoundary() {
        int iWidth = this.mMagnificationFrame.width() / 2;
        int iHeight = this.mMagnificationFrame.height() / 2;
        float f = this.mScale;
        int i = iWidth - ((int) (iWidth / f));
        int i2 = iHeight - ((int) (iHeight / f));
        this.mMagnificationFrameBoundary.set(-Math.max(i - this.mMagnificationFrameOffsetX, 0), -Math.max(i2 - this.mMagnificationFrameOffsetY, 0), this.mWindowBounds.width() + Math.max(i + this.mMagnificationFrameOffsetX, 0), this.mWindowBounds.height() + Math.max(i2 + this.mMagnificationFrameOffsetY, 0));
    }

    public final void changeMagnificationFrameSize(int i, int i2, int i3, int i4) {
        Configuration configuration = this.mContext.getResources().getConfiguration();
        boolean z = false;
        if (configuration != null && (configuration.screenLayout & 192) == 128) {
            z = true;
        }
        int iMin = Math.min(this.mWindowBounds.width(), this.mWindowBounds.height()) / 3;
        int iHeight = this.mWindowBounds.height() - (this.mMirrorSurfaceMargin * 2);
        int iWidth = this.mWindowBounds.width() - (this.mMirrorSurfaceMargin * 2);
        Rect rect = new Rect();
        rect.set(this.mMagnificationFrame);
        if (z) {
            rect.left += i3;
            rect.right += i;
        } else {
            rect.right += i3;
            rect.left += i;
        }
        rect.top += i2;
        rect.bottom += i4;
        if (rect.width() < iMin || rect.height() < iMin || rect.width() > iWidth || rect.height() > iHeight) {
            return;
        }
        this.mMagnificationFrame.set(rect);
        computeBounceAnimationScale();
        calculateMagnificationFrameBoundary();
        modifyWindowMagnification(true);
    }

    public final void computeBounceAnimationScale() {
        float fWidth = (this.mMirrorSurfaceMargin * 2) + this.mMagnificationFrame.width();
        this.mBounceEffectAnimationScale = Math.min(fWidth / (fWidth - (this.mOuterBorderSize * 2)), 1.05f);
    }

    public final void deleteWindowMagnification$1() {
        if (isActivated()) {
            this.mInputManager.unregisterInputDeviceListener(this.mInputDeviceListener);
            SurfaceControl surfaceControl = this.mMirrorSurface;
            if (surfaceControl != null) {
                this.mTransaction.remove(surfaceControl).apply();
                this.mMirrorSurface = null;
            }
            SurfaceView surfaceView = this.mMirrorSurfaceView;
            if (surfaceView != null) {
                surfaceView.removeOnLayoutChangeListener(this.mMirrorSurfaceViewLayoutChangeListener);
            }
            if (this.mMirrorView != null) {
                this.mHandler.removeCallbacks(this.mMirrorViewRunnable);
                this.mMirrorView.removeOnLayoutChangeListener(this.mMirrorViewLayoutChangeListener);
                this.mMirrorView = null;
            }
            SurfaceControlViewHost surfaceControlViewHost = this.mSurfaceControlViewHost;
            if (surfaceControlViewHost != null) {
                try {
                    this.mTransaction.reparent(surfaceControlViewHost.getSurfacePackage().getSurfaceControl(), null).apply();
                    this.mSurfaceControlViewHost.release();
                    this.mSurfaceControlViewHost = null;
                } catch (Exception e) {
                    Log.e("WindowMagnificationController", "surfaceControlViewHost release e:", e);
                }
            }
            SurfaceControl surfaceControl2 = this.mMirrorViewLeash;
            if (surfaceControl2 != null) {
                this.mTransaction.reparent(surfaceControl2, null).apply();
                this.mMirrorViewLeash.release();
                this.mMirrorViewLeash = null;
            }
            this.mMirrorViewBounds.setEmpty();
            this.mSourceBounds.setEmpty();
            updateSysUIState(false);
            setEditMagnifierSizeMode(false);
            this.mContext.unregisterComponentCallbacks(this);
            WindowMagnifierCallback windowMagnifierCallback = this.mWindowMagnifierCallback;
            int i = this.mDisplayId;
            Rect rect = new Rect();
            MagnificationConnectionImpl magnificationConnectionImpl = ((MagnificationImpl.AnonymousClass3) windowMagnifierCallback).this$0.mMagnificationConnectionImpl;
            if (magnificationConnectionImpl != null) {
                magnificationConnectionImpl.onSourceBoundsChanged(i, rect);
            }
        }
    }

    public final CharSequence formatStateDescription(float f) {
        Locale locale = this.mContext.getResources().getConfiguration().getLocales().get(0);
        if (!locale.equals(this.mLocale)) {
            this.mLocale = locale;
            this.mPercentFormat = NumberFormat.getPercentInstance(locale);
        }
        return this.mPercentFormat.format(f);
    }

    public float getMagnificationFrameCenterX() {
        if (isActivated()) {
            return this.mMagnificationFrame.exactCenterX();
        }
        return Float.NaN;
    }

    public float getMagnificationFrameCenterY() {
        if (isActivated()) {
            return this.mMagnificationFrame.exactCenterY();
        }
        return Float.NaN;
    }

    public final int getMagnificationWindowSizeFromIndex(int i) {
        int iMin = (int) ((Math.min(this.mWindowBounds.width(), this.mWindowBounds.height()) / 3) * ((Float) this.mMagnificationSizeScaleOptions.get(i, Float.valueOf(1.0f))).floatValue());
        return iMin - (iMin % 2);
    }

    public float getMagnifierWindowX() {
        if (isActivated()) {
            return this.mMirrorViewBounds.left;
        }
        return Float.NaN;
    }

    public float getMagnifierWindowY() {
        if (isActivated()) {
            return this.mMirrorViewBounds.top;
        }
        return Float.NaN;
    }

    public float getScale() {
        if (isActivated()) {
            return this.mScale;
        }
        return Float.NaN;
    }

    public final void handleSingleTap(View view) {
        int id = view.getId();
        int i = 1;
        if (id == R.id.drag_handle) {
            WindowMagnifierCallback windowMagnifierCallback = this.mWindowMagnifierCallback;
            int i2 = this.mDisplayId;
            MagnificationImpl.AnonymousClass3 anonymousClass3 = (MagnificationImpl.AnonymousClass3) windowMagnifierCallback;
            MagnificationImpl.AnonymousClass1 anonymousClass1 = anonymousClass3.this$0.mHandler;
            MagnificationImpl$$ExternalSyntheticLambda2 magnificationImpl$$ExternalSyntheticLambda2 = new MagnificationImpl$$ExternalSyntheticLambda2(i);
            magnificationImpl$$ExternalSyntheticLambda2.f$0 = anonymousClass3;
            magnificationImpl$$ExternalSyntheticLambda2.f$1 = i2;
            VarHandle.storeStoreFence();
            anonymousClass1.post(magnificationImpl$$ExternalSyntheticLambda2);
            return;
        }
        if (id == R.id.close_button) {
            setEditMagnifierSizeMode(false);
            return;
        }
        View view2 = this.mMirrorView;
        if (view2 == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view2, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 1.0f, this.mBounceEffectAnimationScale, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 1.0f, this.mBounceEffectAnimationScale, 1.0f));
        objectAnimatorOfPropertyValuesHolder.setDuration(this.mBounceEffectDuration);
        objectAnimatorOfPropertyValuesHolder.start();
    }

    public final boolean isActivated() {
        return this.mMirrorView != null;
    }

    @VisibleForTesting
    public boolean isDiagonalScrollingEnabled() {
        return this.mAllowDiagonalScrolling;
    }

    @VisibleForTesting
    public boolean isMagnifyKeyboardEnabled() {
        return this.mAllowMagnifyKeyboard;
    }

    @VisibleForTesting
    public boolean isMagnifyTypingEnabled() {
        return this.mAllowMagnifyTyping;
    }

    public final void maybeRepositionButton() {
        if (this.mMirrorView == null) {
            return;
        }
        float f = this.mWindowBounds.right - this.mButtonRepositionThresholdFromEdge;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mDragView.getLayoutParams();
        int i = ((float) this.mMirrorViewBounds.right) >= f ? 83 : 85;
        if (i != layoutParams.gravity) {
            layoutParams.gravity = i;
            this.mDragView.setLayoutParams(layoutParams);
            ImageView imageView = this.mDragView;
            WindowMagnificationController$$ExternalSyntheticLambda0 windowMagnificationController$$ExternalSyntheticLambda0 = new WindowMagnificationController$$ExternalSyntheticLambda0(3);
            windowMagnificationController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            imageView.post(windowMagnificationController$$ExternalSyntheticLambda0);
        }
    }

    public final void modifyWindowMagnification(boolean z) {
        if (isActivated() && this.mMirrorSurface != null) {
            Rect rect = this.mMagnificationFrame;
            float f = this.mScale;
            Rect rect2 = this.mTmpRect;
            rect2.set(this.mSourceBounds);
            int iWidth = rect.width() / 2;
            int iHeight = rect.height() / 2;
            int i = iWidth - ((int) (iWidth / f));
            int i2 = iHeight - ((int) (iHeight / f));
            this.mSourceBounds.set(rect.left + i, rect.top + i2, rect.right - i, rect.bottom - i2);
            this.mSourceBounds.offset(-this.mMagnificationFrameOffsetX, -this.mMagnificationFrameOffsetY);
            Rect rect3 = this.mSourceBounds;
            if (rect3.left < 0) {
                rect3.offsetTo(0, rect3.top);
            } else if (rect3.right > this.mWindowBounds.width()) {
                this.mSourceBounds.offsetTo(this.mWindowBounds.width() - this.mSourceBounds.width(), this.mSourceBounds.top);
            }
            Rect rect4 = this.mSourceBounds;
            if (rect4.top < 0) {
                rect4.offsetTo(rect4.left, 0);
            } else if (rect4.bottom > this.mWindowBounds.height()) {
                Rect rect5 = this.mSourceBounds;
                rect5.offsetTo(rect5.left, this.mWindowBounds.height() - this.mSourceBounds.height());
            }
            if (!this.mSourceBounds.equals(rect2)) {
                this.mTmpRect.set(0, 0, this.mMagnificationFrame.width(), this.mMagnificationFrame.height());
                this.mTransaction.setGeometry(this.mMirrorSurface, this.mSourceBounds, this.mTmpRect, 0);
                if (!this.mAnimationController.mValueAnimator.isRunning()) {
                    WindowMagnifierCallback windowMagnifierCallback = this.mWindowMagnifierCallback;
                    int i3 = this.mDisplayId;
                    Rect rect6 = this.mSourceBounds;
                    MagnificationConnectionImpl magnificationConnectionImpl = ((MagnificationImpl.AnonymousClass3) windowMagnifierCallback).this$0.mMagnificationConnectionImpl;
                    if (magnificationConnectionImpl != null) {
                        magnificationConnectionImpl.onSourceBoundsChanged(i3, rect6);
                    }
                }
            }
        }
        if (isActivated()) {
            int iWidth2 = (this.mMirrorSurfaceMargin * 2) + this.mMagnificationFrame.width();
            int iHeight2 = this.mMagnificationFrame.height();
            int i4 = this.mMirrorSurfaceMargin;
            int i5 = (i4 * 2) + iHeight2;
            int i6 = this.mOuterBorderSize;
            int iClamp = MathUtils.clamp(this.mMagnificationFrame.left - i4, -i6, (this.mWindowBounds.right - iWidth2) + i6);
            int i7 = this.mOuterBorderSize;
            int iClamp2 = MathUtils.clamp(this.mMagnificationFrame.top - this.mMirrorSurfaceMargin, -i7, ((this.mIsMouseOrKeyboardConnected ? this.mWindowBounds.bottom : this.mSystemGestureTop) - i5) + i7);
            if (z) {
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.mMirrorView.getLayoutParams();
                layoutParams.width = iWidth2;
                layoutParams.height = i5;
                this.mSurfaceControlViewHost.relayout(layoutParams);
                this.mTransaction.setCrop(this.mMirrorViewLeash, new Rect(0, 0, iWidth2, i5));
            }
            this.mMirrorViewBounds.set(iClamp, iClamp2, iWidth2 + iClamp, i5 + iClamp2);
            this.mTransaction.setPosition(this.mMirrorViewLeash, iClamp, iClamp2);
            if (z) {
                this.mSurfaceControlViewHost.getRootSurfaceControl().applyTransactionOnDraw(this.mTransaction);
            } else {
                this.mTransaction.apply();
            }
            if (!this.mIsDragging) {
                View view = this.mMirrorView;
                WindowMagnificationController$$ExternalSyntheticLambda0 windowMagnificationController$$ExternalSyntheticLambda0 = new WindowMagnificationController$$ExternalSyntheticLambda0(4);
                windowMagnificationController$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                view.post(windowMagnificationController$$ExternalSyntheticLambda0);
            }
            this.mMirrorViewRunnable.run();
        }
    }

    public final void move(int i, int i2) {
        moveWindowMagnifier(i, i2);
        WindowMagnifierCallback windowMagnifierCallback = this.mWindowMagnifierCallback;
        int i3 = this.mDisplayId;
        MagnificationConnectionImpl magnificationConnectionImpl = ((MagnificationImpl.AnonymousClass3) windowMagnifierCallback).this$0.mMagnificationConnectionImpl;
        if (magnificationConnectionImpl != null) {
            magnificationConnectionImpl.onMove(i3);
        }
    }

    public final void moveWindowMagnifier(float f, float f2) {
        if (this.mAnimationController.mValueAnimator.isRunning() || this.mMirrorSurfaceView == null) {
            return;
        }
        if (!this.mAllowDiagonalScrolling) {
            if (Math.abs(f2) / Math.abs(f) <= HORIZONTAL_LOCK_BASE) {
                f2 = 0.0f;
            } else {
                f = 0.0f;
            }
        }
        if (updateMagnificationFramePosition((int) f, (int) f2)) {
            modifyWindowMagnification(false);
        }
    }

    public final void notifyWindowSizeRestored(int i) {
        this.mSettingsButtonIndex = i;
        if (isActivated()) {
            WindowMagnifierCallback windowMagnifierCallback = this.mWindowMagnifierCallback;
            int i2 = this.mDisplayId;
            MagnificationImpl.AnonymousClass3 anonymousClass3 = (MagnificationImpl.AnonymousClass3) windowMagnifierCallback;
            MagnificationImpl.AnonymousClass1 anonymousClass1 = anonymousClass3.this$0.mHandler;
            MagnificationImpl$4$$ExternalSyntheticLambda2 magnificationImpl$4$$ExternalSyntheticLambda2 = new MagnificationImpl$4$$ExternalSyntheticLambda2(2);
            magnificationImpl$4$$ExternalSyntheticLambda2.f$0 = anonymousClass3;
            magnificationImpl$4$$ExternalSyntheticLambda2.f$1 = i2;
            magnificationImpl$4$$ExternalSyntheticLambda2.f$2 = i;
            VarHandle.storeStoreFence();
            anonymousClass1.post(magnificationImpl$4$$ExternalSyntheticLambda2);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        boolean z;
        int iDiff = configuration.diff(this.mConfiguration);
        this.mConfiguration.setTo(configuration);
        boolean z2 = DEBUG;
        if (z2) {
            Log.d("WindowMagnificationController", "onConfigurationChanged = " + Configuration.configurationDiffToString(iDiff));
        }
        if (iDiff == 0) {
            return;
        }
        updateSystemGestureInsetsTop();
        if ((iDiff & 128) != 0) {
            Display display = this.mContext.getDisplay();
            int i = this.mRotation;
            int rotation = display.getRotation();
            this.mRotation = rotation;
            int i2 = (((i - rotation) + 4) % 4) * 90;
            if (i2 == 0 || i2 == 180) {
                Log.w("WindowMagnificationController", "onRotate -- rotate with the device. skip it");
            } else {
                Rect rect = new Rect(this.mWm.getCurrentWindowMetrics().getBounds());
                if (rect.width() == this.mWindowBounds.height() && rect.height() == this.mWindowBounds.width()) {
                    this.mWindowBounds.set(rect);
                    Matrix matrix = new Matrix();
                    matrix.setRotate(i2);
                    if (i2 == 90) {
                        matrix.postTranslate(this.mWindowBounds.width(), 0.0f);
                    } else if (i2 == 270) {
                        matrix.postTranslate(0.0f, this.mWindowBounds.height());
                    }
                    RectF rectF = new RectF(this.mMagnificationFrame);
                    float f = -this.mMirrorSurfaceMargin;
                    rectF.inset(f, f);
                    matrix.mapRect(rectF);
                    setWindowSizeAndCenter((int) rectF.centerX(), (int) rectF.centerY(), (int) rectF.width(), (int) rectF.height());
                } else {
                    Log.w("WindowMagnificationController", "onRotate -- unexpected window height/width");
                }
            }
        }
        if ((iDiff & 4) != 0 && isActivated()) {
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.mMirrorView.getLayoutParams();
            layoutParams.accessibilityTitle = getAccessibilityWindowTitle();
            this.mSurfaceControlViewHost.relayout(layoutParams);
        }
        boolean z3 = true;
        if ((iDiff & 4096) != 0) {
            updateDimensions();
            computeBounceAnimationScale();
            z = true;
        } else {
            z = false;
        }
        if ((iDiff & 1024) != 0) {
            Rect rect2 = new Rect(this.mWindowBounds);
            Rect bounds = this.mWm.getCurrentWindowMetrics().getBounds();
            if (bounds.equals(rect2)) {
                if (z2) {
                    Log.d("WindowMagnificationController", "handleScreenSizeChanged -- window bounds is not changed");
                }
                z3 = false;
            } else {
                this.mWindowBounds.set(bounds);
                Size sizeRestoreMagnificationWindowFrameIndexAndSizeIfPossible = restoreMagnificationWindowFrameIndexAndSizeIfPossible();
                setMagnificationFrame(sizeRestoreMagnificationWindowFrameIndexAndSizeIfPossible.getWidth(), sizeRestoreMagnificationWindowFrameIndexAndSizeIfPossible.getHeight(), (int) ((getMagnificationFrameCenterX() * this.mWindowBounds.width()) / rect2.width()), (int) ((getMagnificationFrameCenterY() * this.mWindowBounds.height()) / rect2.height()));
                calculateMagnificationFrameBoundary();
            }
            z |= z3;
        }
        if (isActivated() && z) {
            deleteWindowMagnification$1();
            updateWindowMagnificationInternal(Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN);
        }
    }

    @Override // com.android.systemui.accessibility.MagnificationGestureDetector.OnGestureListener
    public final boolean onDrag(View view, int i, int i2) {
        if (!this.mEditSizeEnable) {
            move(i, i2);
            return true;
        }
        if (view == this.mLeftDrag) {
            changeMagnificationFrameSize(i, 0, 0, 0);
        } else if (view == this.mRightDrag) {
            changeMagnificationFrameSize(0, 0, i, 0);
        } else if (view == this.mTopDrag) {
            changeMagnificationFrameSize(0, i2, 0, 0);
        } else if (view == this.mBottomDrag) {
            changeMagnificationFrameSize(0, 0, 0, i2);
        } else if (view == this.mTopLeftCornerView) {
            changeMagnificationFrameSize(i, i2, 0, 0);
        } else if (view == this.mTopRightCornerView) {
            changeMagnificationFrameSize(0, i2, i, 0);
        } else if (view == this.mBottomLeftCornerView) {
            changeMagnificationFrameSize(i, 0, 0, i2);
        } else {
            if (view != this.mBottomRightCornerView) {
                return false;
            }
            changeMagnificationFrameSize(0, 0, i, i2);
        }
        return true;
    }

    @Override // com.android.systemui.accessibility.MagnificationGestureDetector.OnGestureListener
    public final boolean onFinish() {
        maybeRepositionButton();
        this.mIsDragging = false;
        return false;
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // com.android.systemui.accessibility.MagnificationGestureDetector.OnGestureListener
    public final void onSingleTap(View view) {
        handleSingleTap(view);
    }

    @Override // com.android.systemui.accessibility.MagnificationGestureDetector.OnGestureListener
    public final void onStart() {
        this.mIsDragging = true;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (view == this.mDragView || view == this.mLeftDrag || view == this.mTopDrag || view == this.mRightDrag || view == this.mBottomDrag || view == this.mTopLeftCornerView || view == this.mTopRightCornerView || view == this.mBottomLeftCornerView || view == this.mBottomRightCornerView || view == this.mCloseView) {
            return this.mGestureDetector.onTouch(view, motionEvent);
        }
        return false;
    }

    public final Size restoreMagnificationWindowFrameIndexAndSizeIfPossible() {
        if (!this.mWindowMagnificationFrameSizePrefs.isPreferenceSavedForCurrentDensity()) {
            notifyWindowSizeRestored(2);
            return getDefaultMagnificationWindowFrameSize();
        }
        int indexForCurrentDensity = this.mWindowMagnificationFrameSizePrefs.getIndexForCurrentDensity();
        notifyWindowSizeRestored(indexForCurrentDensity);
        if (indexForCurrentDensity == 0) {
            return this.mWindowMagnificationFrameSizePrefs.getSizeForCurrentDensity();
        }
        int magnificationWindowSizeFromIndex = getMagnificationWindowSizeFromIndex(indexForCurrentDensity) - (this.mMirrorSurfaceMargin * 2);
        return new Size(magnificationWindowSizeFromIndex, magnificationWindowSizeFromIndex);
    }

    public void setDiagonalScrolling(boolean z) {
        this.mAllowDiagonalScrolling = z;
    }

    public void setEditMagnifierSizeMode(boolean z) {
        this.mEditSizeEnable = z;
        applyResourcesValues();
        if (isActivated()) {
            updateDimensions();
            applyTouchableRegion();
        }
        if (z) {
            this.mSettingsButtonIndex = 0;
        } else {
            this.mWindowMagnificationFrameSizePrefs.saveIndexAndSizeForCurrentDensity(this.mSettingsButtonIndex, new Size(this.mMagnificationFrame.width(), this.mMagnificationFrame.height()));
        }
    }

    public final void setMagnificationFrame(int i, int i2, int i3, int i4) {
        this.mWindowMagnificationFrameSizePrefs.saveIndexAndSizeForCurrentDensity(this.mSettingsButtonIndex, new Size(i, i2));
        int i5 = i3 - (i / 2);
        int i6 = i4 - (i2 / 2);
        this.mMagnificationFrame.set(i5, i6, i + i5, i2 + i6);
    }

    public void setMagnifyKeyboard(boolean z) {
        this.mAllowMagnifyKeyboard = z;
    }

    public void setMagnifyTyping(boolean z) {
        this.mAllowMagnifyTyping = z;
    }

    public void setScale(float f) {
        if (this.mAnimationController.mValueAnimator.isRunning() || !isActivated() || this.mScale == f) {
            return;
        }
        updateWindowMagnificationInternal(f, Float.NaN, Float.NaN, Float.NaN, Float.NaN);
        this.mHandler.removeCallbacks(this.mUpdateStateDescriptionRunnable);
        this.mHandler.postDelayed(this.mUpdateStateDescriptionRunnable, 100L);
    }

    public final void setWindowSizeAndCenter(float f, float f2, int i, int i2) {
        int iClamp = MathUtils.clamp(i, this.mMinWindowSize, this.mWindowBounds.width());
        int iClamp2 = MathUtils.clamp(i2, this.mMinWindowSize, this.mWindowBounds.height());
        if (Float.isNaN(f)) {
            f = this.mMagnificationFrame.centerX();
        }
        if (Float.isNaN(f2)) {
            f2 = this.mMagnificationFrame.centerY();
        }
        int i3 = this.mMirrorSurfaceMargin;
        setMagnificationFrame(iClamp - (i3 * 2), iClamp2 - (i3 * 2), (int) f, (int) f2);
        calculateMagnificationFrameBoundary();
        updateMagnificationFramePosition(0, 0);
        modifyWindowMagnification(true);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        SurfaceControl surfaceControl;
        int i = this.mDisplayId;
        try {
            surfaceControl = new SurfaceControl();
            WindowManagerGlobal.getWindowManagerService().mirrorDisplay(i, surfaceControl);
        } catch (RemoteException e) {
            Log.e("WindowMagnificationController", "Unable to reach window manager", e);
            surfaceControl = null;
        }
        this.mMirrorSurface = surfaceControl;
        if (surfaceControl != null && surfaceControl.isValid()) {
            this.mTransaction.setColor(this.mMirrorSurfaceView.getSurfaceControl(), COLOR_BLACK_ARRAY);
            this.mTransaction.show(this.mMirrorSurface).reparent(this.mMirrorSurface, this.mMirrorSurfaceView.getSurfaceControl()).apply();
            modifyWindowMagnification(false);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    }

    public final void updateDimensions() {
        this.mMirrorSurfaceMargin = this.mResources.getDimensionPixelSize(R.dimen.magnification_mirror_surface_margin);
        this.mBorderDragSize = this.mResources.getDimensionPixelSize(R.dimen.magnification_border_drag_size);
        this.mOuterBorderSize = this.mResources.getDimensionPixelSize(R.dimen.magnification_outer_border_margin);
        this.mButtonRepositionThresholdFromEdge = this.mResources.getDimensionPixelSize(R.dimen.magnification_button_reposition_threshold_from_edge);
        this.mMinWindowSize = this.mResources.getDimensionPixelSize(android.R.dimen.action_bar_toggle_internal_padding);
    }

    public final boolean updateMagnificationFramePosition(int i, int i2) {
        this.mTmpRect.set(this.mMagnificationFrame);
        this.mTmpRect.offset(i, i2);
        Rect rect = this.mTmpRect;
        int i3 = rect.left;
        Rect rect2 = this.mMagnificationFrameBoundary;
        int i4 = rect2.left;
        if (i3 < i4) {
            rect.offsetTo(i4, rect.top);
        } else {
            int i5 = rect.right;
            int i6 = rect2.right;
            if (i5 > i6) {
                int iWidth = i6 - this.mMagnificationFrame.width();
                Rect rect3 = this.mTmpRect;
                rect3.offsetTo(iWidth, rect3.top);
            }
        }
        Rect rect4 = this.mTmpRect;
        int i7 = rect4.top;
        Rect rect5 = this.mMagnificationFrameBoundary;
        int i8 = rect5.top;
        if (i7 < i8) {
            rect4.offsetTo(rect4.left, i8);
        } else {
            int i9 = rect4.bottom;
            int i10 = rect5.bottom;
            if (i9 > i10) {
                int iHeight = i10 - this.mMagnificationFrame.height();
                Rect rect6 = this.mTmpRect;
                rect6.offsetTo(rect6.left, iHeight);
            }
        }
        if (this.mTmpRect.equals(this.mMagnificationFrame)) {
            return false;
        }
        this.mMagnificationFrame.set(this.mTmpRect);
        return true;
    }

    public final void updateSysUIState(boolean z) {
        int i;
        boolean z2 = isActivated() && this.mIsMouseOrKeyboardConnected && (i = this.mSystemGestureTop) > 0 && this.mMirrorViewBounds.bottom > i;
        if (z || z2 != this.mOverlapWithGestureInsets) {
            this.mOverlapWithGestureInsets = z2;
            ((SysUiStateImpl) this.mSysUiState.setFlag(524288L, z2)).commitUpdate(this.mDisplayId);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean updateSystemGestureInsetsTop() {
        /*
            r3 = this;
            android.view.WindowManager r0 = r3.mWm
            android.view.WindowMetrics r0 = r0.getCurrentWindowMetrics()
            android.view.WindowInsets r1 = r0.getWindowInsets()
            int r2 = android.view.WindowInsets.Type.systemGestures()
            android.graphics.Insets r1 = r1.getInsets(r2)
            boolean r2 = r3.mIsMouseOrKeyboardConnected
            if (r2 == 0) goto L25
            int r2 = r1.bottom
            if (r2 == 0) goto L23
            android.graphics.Rect r0 = r0.getBounds()
            int r0 = r0.bottom
            int r1 = r1.bottom
            goto L2d
        L23:
            r0 = -1
            goto L2e
        L25:
            android.graphics.Rect r0 = r0.getBounds()
            int r0 = r0.bottom
            int r1 = r1.bottom
        L2d:
            int r0 = r0 - r1
        L2e:
            int r1 = r3.mSystemGestureTop
            if (r0 == r1) goto L36
            r3.mSystemGestureTop = r0
            r3 = 1
            return r3
        L36:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.WindowMagnificationController.updateSystemGestureInsetsTop():boolean");
    }

    public final void updateWindowMagnificationInternal(float f, float f2, float f3, float f4, float f5) {
        if (Float.compare(f, 1.0f) < 0) {
            deleteWindowMagnification$1();
            return;
        }
        if (!isActivated()) {
            onConfigurationChanged(this.mResources.getConfiguration());
            this.mContext.registerComponentCallbacks(this);
        }
        this.mMagnificationFrameOffsetX = Float.isNaN(f4) ? this.mMagnificationFrameOffsetX : (int) ((this.mMagnificationFrame.width() / 2) * f4);
        int iHeight = Float.isNaN(f5) ? this.mMagnificationFrameOffsetY : (int) ((this.mMagnificationFrame.height() / 2) * f5);
        this.mMagnificationFrameOffsetY = iHeight;
        float f6 = iHeight + f3;
        float fExactCenterX = Float.isNaN(f2) ? 0.0f : (this.mMagnificationFrameOffsetX + f2) - this.mMagnificationFrame.exactCenterX();
        float fExactCenterY = Float.isNaN(f3) ? 0.0f : f6 - this.mMagnificationFrame.exactCenterY();
        if (Float.isNaN(f)) {
            f = this.mScale;
        }
        this.mScale = f;
        calculateMagnificationFrameBoundary();
        updateMagnificationFramePosition((int) fExactCenterX, (int) fExactCenterY);
        if (isActivated()) {
            modifyWindowMagnification(false);
            return;
        }
        int iWidth = (this.mMirrorSurfaceMargin * 2) + this.mMagnificationFrame.width();
        int iHeight2 = (this.mMirrorSurfaceMargin * 2) + this.mMagnificationFrame.height();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(iWidth, iHeight2, 2039, 40, -2);
        layoutParams.receiveInsetsIgnoringZOrder = true;
        layoutParams.setTitle(this.mContext.getString(R.string.magnification_window_title));
        layoutParams.accessibilityTitle = getAccessibilityWindowTitle();
        layoutParams.setTrustedOverlay();
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.window_magnifier_view, (ViewGroup) null);
        this.mMirrorView = viewInflate;
        this.mMirrorSurfaceView = (SurfaceView) viewInflate.findViewById(R.id.surface_view);
        this.mMirrorBorderView = this.mMirrorView.findViewById(R.id.magnification_inner_border);
        this.mMirrorSurfaceView.addOnLayoutChangeListener(this.mMirrorSurfaceViewLayoutChangeListener);
        this.mMirrorView.addOnLayoutChangeListener(this.mMirrorViewLayoutChangeListener);
        this.mMirrorView.setAccessibilityDelegate(new MirrorWindowA11yDelegate());
        View view = this.mMirrorView;
        WindowMagnificationController$$ExternalSyntheticLambda6 windowMagnificationController$$ExternalSyntheticLambda6 = new WindowMagnificationController$$ExternalSyntheticLambda6();
        windowMagnificationController$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        view.setOnApplyWindowInsetsListener(windowMagnificationController$$ExternalSyntheticLambda6);
        SurfaceControlViewHost surfaceControlViewHost = (SurfaceControlViewHost) this.mScvhSupplier.get();
        this.mSurfaceControlViewHost = surfaceControlViewHost;
        surfaceControlViewHost.setView(this.mMirrorView, layoutParams);
        SurfaceControl surfaceControl = this.mSurfaceControlViewHost.getSurfacePackage().getSurfaceControl();
        this.mMirrorViewLeash = surfaceControl;
        Rect rect = this.mMagnificationFrame;
        int i = rect.left;
        int i2 = this.mMirrorSurfaceMargin;
        int i3 = i - i2;
        int i4 = rect.top - i2;
        this.mTransaction.setCrop(surfaceControl, new Rect(0, 0, iWidth, iHeight2)).setPosition(this.mMirrorViewLeash, i3, i4).setLayer(this.mMirrorViewLeash, Integer.MAX_VALUE).show(this.mMirrorViewLeash).apply();
        this.mMirrorViewBounds.set(i3, i4, iWidth + i3, iHeight2 + i4);
        ((AccessibilityManager) this.mContext.getSystemService(AccessibilityManager.class)).attachAccessibilityOverlayToDisplay(this.mDisplayId, this.mMirrorViewLeash);
        SurfaceHolder holder = this.mMirrorSurfaceView.getHolder();
        holder.addCallback(this);
        holder.setFormat(1);
        this.mDragView = (ImageView) this.mMirrorView.findViewById(R.id.drag_handle);
        this.mLeftDrag = this.mMirrorView.findViewById(R.id.left_handle);
        this.mTopDrag = this.mMirrorView.findViewById(R.id.top_handle);
        this.mRightDrag = this.mMirrorView.findViewById(R.id.right_handle);
        this.mBottomDrag = this.mMirrorView.findViewById(R.id.bottom_handle);
        this.mCloseView = (ImageView) this.mMirrorView.findViewById(R.id.close_button);
        this.mTopRightCornerView = (ImageView) this.mMirrorView.findViewById(R.id.top_right_corner);
        this.mTopLeftCornerView = (ImageView) this.mMirrorView.findViewById(R.id.top_left_corner);
        this.mBottomRightCornerView = (ImageView) this.mMirrorView.findViewById(R.id.bottom_right_corner);
        this.mBottomLeftCornerView = (ImageView) this.mMirrorView.findViewById(R.id.bottom_left_corner);
        this.mDragView.setOnTouchListener(this);
        this.mLeftDrag.setOnTouchListener(this);
        this.mTopDrag.setOnTouchListener(this);
        this.mRightDrag.setOnTouchListener(this);
        this.mBottomDrag.setOnTouchListener(this);
        this.mCloseView.setOnTouchListener(this);
        this.mTopLeftCornerView.setOnTouchListener(this);
        this.mTopRightCornerView.setOnTouchListener(this);
        this.mBottomLeftCornerView.setOnTouchListener(this);
        this.mBottomRightCornerView.setOnTouchListener(this);
        applyResourcesValues();
        this.mInputManager.registerInputDeviceListener(this.mInputDeviceListener, this.mHandler);
        this.mInputDeviceListener.onInputDeviceChanged(-1);
    }
}
