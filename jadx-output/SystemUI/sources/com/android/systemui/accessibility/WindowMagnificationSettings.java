package com.android.systemui.accessibility;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.util.MathUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import com.android.internal.accessibility.common.MagnificationConstants;
import com.android.internal.accessibility.util.AccessibilityUtils;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.graphics.SfVsyncFrameCallbackProvider;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.accessibility.AccessibilityLogger;
import com.android.systemui.accessibility.MagnificationGestureDetector;
import com.android.systemui.accessibility.MagnificationImpl;
import com.android.systemui.accessibility.MagnificationSettingsController;
import com.android.systemui.common.ui.view.SeekBarWithIconButtonsView;
import com.android.systemui.util.settings.SecureSettings;
import com.google.android.material.materialswitch.MaterialSwitch;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class WindowMagnificationSettings implements MagnificationGestureDetector.OnGestureListener {
    public final AccessibilityLogger mA11yLogger;
    public final boolean mAllowDiagonalScrolling;
    public MaterialSwitch mAllowDiagonalScrollingSwitch;
    public LinearLayout mAllowDiagonalScrollingView;
    public final AnonymousClass5 mButtonClickListener;
    public final WindowMagnificationSettingsCallback mCallback;
    public final Context mContext;
    public Button mEditButton;
    public ImageButton mFullScreenButton;
    public final MagnificationGestureDetector mGestureDetector;
    public ImageButton mLargeButton;

    @VisibleForTesting
    ContentObserver mMagnificationCapabilityObserver;

    @VisibleForTesting
    ContentObserver mMagnifyKeyboardObserver;
    public MaterialSwitch mMagnifyKeyboardSwitch;
    public LinearLayout mMagnifyKeyboardView;

    @VisibleForTesting
    ContentObserver mMagnifyTypingObserver;
    public MaterialSwitch mMagnifyTypingSwitch;
    public LinearLayout mMagnifyTypingView;
    public ImageButton mMediumButton;
    public OplusMagnificationSettingsEx mOplusMagnificationSettingsEx;

    @VisibleForTesting
    final WindowManager.LayoutParams mParams;
    public final AnonymousClass6 mScreenOffReceiver;
    public final SecureSettings mSecureSettings;
    public int mSeekBarMagnitude;
    public LinearLayout mSettingView;
    public final SfVsyncFrameCallbackProvider mSfVsyncFrameProvider;
    public LinearLayout mSizeButtonView;
    public LinearLayout mSizeView;
    public ImageButton mSmallButton;
    public final WindowMagnificationSettings$$ExternalSyntheticLambda5 mWindowInsetChangeRunnable;
    public final WindowManager mWindowManager;
    public SeekBarWithIconButtonsView mZoomSeekbar;

    @VisibleForTesting
    final Rect mDraggableWindowBounds = new Rect();
    public boolean mIsVisible = false;
    public boolean mSingleTapDetected = false;
    public int mLastSelectedButtonIndex = 2;
    public float mScale = 1.0f;
    public final AnonymousClass4 mPanelDelegate = new View.AccessibilityDelegate() { // from class: com.android.systemui.accessibility.WindowMagnificationSettings.4
        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_move_up, WindowMagnificationSettings.this.mContext.getString(R.string.accessibility_control_move_up)));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_move_down, WindowMagnificationSettings.this.mContext.getString(R.string.accessibility_control_move_down)));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_move_left, WindowMagnificationSettings.this.mContext.getString(R.string.accessibility_control_move_left)));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_move_right, WindowMagnificationSettings.this.mContext.getString(R.string.accessibility_control_move_right)));
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Rect bounds = WindowMagnificationSettings.this.mWindowManager.getCurrentWindowMetrics().getBounds();
            if (i == R.id.accessibility_action_move_up) {
                WindowMagnificationSettings.this.moveButton$1(0, -bounds.height());
                return true;
            }
            if (i == R.id.accessibility_action_move_down) {
                WindowMagnificationSettings.this.moveButton$1(0, bounds.height());
                return true;
            }
            if (i == R.id.accessibility_action_move_left) {
                WindowMagnificationSettings.this.moveButton$1(-bounds.width(), 0);
                return true;
            }
            if (i != R.id.accessibility_action_move_right) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            WindowMagnificationSettings.this.moveButton$1(bounds.width(), 0);
            return true;
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.WindowMagnificationSettings$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContentObserver {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ WindowMagnificationSettings this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(WindowMagnificationSettings windowMagnificationSettings, Handler handler, int i) {
            super(handler);
            this.$r8$classId = i;
            this.this$0 = windowMagnificationSettings;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            switch (this.$r8$classId) {
                case 0:
                    LinearLayout linearLayout = this.this$0.mSettingView;
                    WindowMagnificationSettings$1$$ExternalSyntheticLambda0 windowMagnificationSettings$1$$ExternalSyntheticLambda0 = new WindowMagnificationSettings$1$$ExternalSyntheticLambda0(0);
                    windowMagnificationSettings$1$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    linearLayout.post(windowMagnificationSettings$1$$ExternalSyntheticLambda0);
                    break;
                case 1:
                    LinearLayout linearLayout2 = this.this$0.mSettingView;
                    WindowMagnificationSettings$1$$ExternalSyntheticLambda0 windowMagnificationSettings$1$$ExternalSyntheticLambda02 = new WindowMagnificationSettings$1$$ExternalSyntheticLambda0(1);
                    windowMagnificationSettings$1$$ExternalSyntheticLambda02.f$0 = this;
                    VarHandle.storeStoreFence();
                    linearLayout2.post(windowMagnificationSettings$1$$ExternalSyntheticLambda02);
                    break;
                default:
                    LinearLayout linearLayout3 = this.this$0.mSettingView;
                    WindowMagnificationSettings$1$$ExternalSyntheticLambda0 windowMagnificationSettings$1$$ExternalSyntheticLambda03 = new WindowMagnificationSettings$1$$ExternalSyntheticLambda0(2);
                    windowMagnificationSettings$1$$ExternalSyntheticLambda03.f$0 = this;
                    VarHandle.storeStoreFence();
                    linearLayout3.post(windowMagnificationSettings$1$$ExternalSyntheticLambda03);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.WindowMagnificationSettings$5, reason: invalid class name */
    public final class AnonymousClass5 implements View.OnClickListener {
        public /* synthetic */ WindowMagnificationSettings this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int id = view.getId();
            if (id == R.id.magnifier_small_button) {
                this.this$0.setMagnifierSize(1);
                return;
            }
            if (id == R.id.magnifier_medium_button) {
                this.this$0.setMagnifierSize(2);
                return;
            }
            if (id == R.id.magnifier_large_button) {
                this.this$0.setMagnifierSize(3);
                return;
            }
            if (id == R.id.magnifier_full_button) {
                this.this$0.setMagnifierSize(4);
            } else if (id == R.id.magnifier_edit_button) {
                this.this$0.editMagnifierSizeMode();
            } else if (id == R.id.magnifier_done_button) {
                this.this$0.hideSettingPanel(true);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ZoomSeekbarChangeListener implements SeekBarWithIconButtonsView.OnSeekBarWithIconButtonsChangeListener {
        public /* synthetic */ WindowMagnificationSettings this$0;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                float f = i;
                float f2 = (f / r2.mSeekBarMagnitude) + 1.0f;
                this.this$0.getMagnificationSettingsEx().updateZoomScaleText(f2, this.this$0.mSettingView);
                ((MagnificationSettingsController.AnonymousClass1) this.this$0.mCallback).onMagnifierScale(f2, false);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
        }

        @Override // com.android.systemui.common.ui.view.SeekBarWithIconButtonsView.OnSeekBarWithIconButtonsChangeListener
        public final void onUserInteractionFinalized(SeekBar seekBar, int i) {
            float progress = seekBar.getProgress();
            float f = (progress / r3.mSeekBarMagnitude) + 1.0f;
            this.this$0.getMagnificationSettingsEx().updateZoomScaleText(f, this.this$0.mSettingView);
            ((MagnificationSettingsController.AnonymousClass1) this.this$0.mCallback).onMagnifierScale(f, true);
        }
    }

    public static void $r8$lambda$bxyNh4R18ABcZjryutC1scHvM5M(WindowMagnificationSettings windowMagnificationSettings) {
        Rect draggableWindowBounds = windowMagnificationSettings.getDraggableWindowBounds();
        if (windowMagnificationSettings.mDraggableWindowBounds.equals(draggableWindowBounds)) {
            return;
        }
        windowMagnificationSettings.mDraggableWindowBounds.set(draggableWindowBounds);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.android.systemui.accessibility.WindowMagnificationSettings$4] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.android.systemui.accessibility.WindowMagnificationSettings$6] */
    @VisibleForTesting
    public WindowMagnificationSettings(Context context, WindowMagnificationSettingsCallback windowMagnificationSettingsCallback, SfVsyncFrameCallbackProvider sfVsyncFrameCallbackProvider, SecureSettings secureSettings, WindowManager windowManager, AccessibilityLogger accessibilityLogger) {
        int i = 0;
        int i2 = 2;
        this.mAllowDiagonalScrolling = false;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mButtonClickListener = anonymousClass5;
        this.mScreenOffReceiver = new BroadcastReceiver() { // from class: com.android.systemui.accessibility.WindowMagnificationSettings.6
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                WindowMagnificationSettings.this.hideSettingPanel(true);
            }
        };
        this.mContext = context;
        this.mWindowManager = windowManager;
        this.mSfVsyncFrameProvider = sfVsyncFrameCallbackProvider;
        this.mCallback = windowMagnificationSettingsCallback;
        this.mSecureSettings = secureSettings;
        this.mA11yLogger = accessibilityLogger;
        int i3 = 1;
        this.mAllowDiagonalScrolling = secureSettings.getIntForUser("accessibility_allow_diagonal_scrolling", 1, -2) == 1;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2024, 8, -2);
        layoutParams.gravity = 8388659;
        layoutParams.accessibilityTitle = context.getString(android.R.string.app_suspended_more_details);
        layoutParams.layoutInDisplayCutoutMode = 3;
        this.mParams = layoutParams;
        WindowMagnificationSettings$$ExternalSyntheticLambda5 windowMagnificationSettings$$ExternalSyntheticLambda5 = new WindowMagnificationSettings$$ExternalSyntheticLambda5(i3);
        windowMagnificationSettings$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        this.mWindowInsetChangeRunnable = windowMagnificationSettings$$ExternalSyntheticLambda5;
        inflateView();
        this.mGestureDetector = new MagnificationGestureDetector(context, context.getMainThreadHandler(), this);
        this.mMagnificationCapabilityObserver = new AnonymousClass1(this, context.getMainThreadHandler(), i);
        this.mMagnifyTypingObserver = new AnonymousClass1(this, context.getMainThreadHandler(), i3);
        this.mMagnifyKeyboardObserver = new AnonymousClass1(this, context.getMainThreadHandler(), i2);
    }

    private Rect getDraggableWindowBounds() {
        WindowMetrics currentWindowMetrics = this.mWindowManager.getCurrentWindowMetrics();
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
        Rect rect = new Rect(currentWindowMetrics.getBounds());
        rect.offsetTo(0, 0);
        WindowManager.LayoutParams layoutParams = this.mParams;
        rect.inset(0, 0, layoutParams.width, layoutParams.height);
        rect.inset(insetsIgnoringVisibility);
        return rect;
    }

    private int getMagnificationCapability() {
        return this.mSecureSettings.getIntForUser("accessibility_magnification_capability", 1, -2);
    }

    private int getMagnificationMode() {
        return this.mSecureSettings.getIntForUser("accessibility_magnification_mode", getMagnificationCapability() != 2 ? 1 : 2, -2);
    }

    private float getMagnificationScale() {
        return this.mScale;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public OplusMagnificationSettingsEx getMagnificationSettingsEx() {
        if (this.mOplusMagnificationSettingsEx == null) {
            this.mOplusMagnificationSettingsEx = ((AccessibilityDependencyEx) DependencyEx.sDependency.getDependency(AccessibilityDependencyEx.class)).getOplusMagnificationSettingsEx();
        }
        return this.mOplusMagnificationSettingsEx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDiagonalScrolling(boolean z) {
        this.mSecureSettings.putIntForUser("accessibility_allow_diagonal_scrolling", z ? 1 : 0, -2);
        MagnificationSettingsController magnificationSettingsController = ((MagnificationSettingsController.AnonymousClass1) this.mCallback).this$0;
        MagnificationSettingsController.Callback callback = magnificationSettingsController.mSettingsControllerCallback;
        int i = magnificationSettingsController.mDisplayId;
        MagnificationImpl.AnonymousClass3 anonymousClass3 = (MagnificationImpl.AnonymousClass3) callback;
        MagnificationImpl.AnonymousClass1 anonymousClass1 = anonymousClass3.this$0.mHandler;
        MagnificationImpl$4$$ExternalSyntheticLambda0 magnificationImpl$4$$ExternalSyntheticLambda0 = new MagnificationImpl$4$$ExternalSyntheticLambda0(4);
        magnificationImpl$4$$ExternalSyntheticLambda0.f$0 = anonymousClass3;
        magnificationImpl$4$$ExternalSyntheticLambda0.f$1 = i;
        magnificationImpl$4$$ExternalSyntheticLambda0.f$2 = z;
        VarHandle.storeStoreFence();
        anonymousClass1.post(magnificationImpl$4$$ExternalSyntheticLambda0);
    }

    private void setEditMagnifierSizeMode(boolean z) {
        MagnificationSettingsController magnificationSettingsController = ((MagnificationSettingsController.AnonymousClass1) this.mCallback).this$0;
        MagnificationSettingsController.Callback callback = magnificationSettingsController.mSettingsControllerCallback;
        int i = magnificationSettingsController.mDisplayId;
        MagnificationImpl.AnonymousClass3 anonymousClass3 = (MagnificationImpl.AnonymousClass3) callback;
        MagnificationImpl magnificationImpl = anonymousClass3.this$0;
        MagnificationImpl.AnonymousClass1 anonymousClass1 = magnificationImpl.mHandler;
        MagnificationImpl$4$$ExternalSyntheticLambda0 magnificationImpl$4$$ExternalSyntheticLambda0 = new MagnificationImpl$4$$ExternalSyntheticLambda0(3);
        magnificationImpl$4$$ExternalSyntheticLambda0.f$0 = anonymousClass3;
        magnificationImpl$4$$ExternalSyntheticLambda0.f$1 = i;
        magnificationImpl$4$$ExternalSyntheticLambda0.f$2 = z;
        VarHandle.storeStoreFence();
        anonymousClass1.post(magnificationImpl$4$$ExternalSyntheticLambda0);
        magnificationImpl.mA11yLogger.log(z ? AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_SIZE_EDITING_ACTIVATED : AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_SIZE_EDITING_DEACTIVATED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMagnifierSize(int i) {
        int i2 = 1;
        if (i == 4) {
            transitToMagnificationMode(1);
        } else {
            if (i == 0) {
                return;
            }
            MagnificationSettingsController magnificationSettingsController = ((MagnificationSettingsController.AnonymousClass1) this.mCallback).this$0;
            MagnificationSettingsController.Callback callback = magnificationSettingsController.mSettingsControllerCallback;
            int i3 = magnificationSettingsController.mDisplayId;
            MagnificationImpl.AnonymousClass3 anonymousClass3 = (MagnificationImpl.AnonymousClass3) callback;
            MagnificationImpl.AnonymousClass1 anonymousClass1 = anonymousClass3.this$0.mHandler;
            MagnificationImpl$4$$ExternalSyntheticLambda2 magnificationImpl$4$$ExternalSyntheticLambda2 = new MagnificationImpl$4$$ExternalSyntheticLambda2(i2);
            magnificationImpl$4$$ExternalSyntheticLambda2.f$0 = anonymousClass3;
            magnificationImpl$4$$ExternalSyntheticLambda2.f$1 = i3;
            magnificationImpl$4$$ExternalSyntheticLambda2.f$2 = i;
            VarHandle.storeStoreFence();
            anonymousClass1.post(magnificationImpl$4$$ExternalSyntheticLambda2);
            transitToMagnificationMode(2);
        }
        AccessibilityLogger accessibilityLogger = this.mA11yLogger;
        if (accessibilityLogger != null) {
            accessibilityLogger.logWithPosition(AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_WINDOW_SIZE_SELECTED, i);
        }
        updateSelectedButton(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMagnifyKeyboard(boolean z) {
        this.mSecureSettings.putIntForUser("accessibility_magnification_magnify_nav_and_ime", z ? 1 : 0, -2);
        MagnificationSettingsController magnificationSettingsController = ((MagnificationSettingsController.AnonymousClass1) this.mCallback).this$0;
        MagnificationSettingsController.Callback callback = magnificationSettingsController.mSettingsControllerCallback;
        int i = magnificationSettingsController.mDisplayId;
        MagnificationImpl.AnonymousClass3 anonymousClass3 = (MagnificationImpl.AnonymousClass3) callback;
        MagnificationImpl magnificationImpl = anonymousClass3.this$0;
        MagnificationImpl.AnonymousClass1 anonymousClass1 = magnificationImpl.mHandler;
        MagnificationImpl$4$$ExternalSyntheticLambda0 magnificationImpl$4$$ExternalSyntheticLambda0 = new MagnificationImpl$4$$ExternalSyntheticLambda0(0);
        magnificationImpl$4$$ExternalSyntheticLambda0.f$0 = anonymousClass3;
        magnificationImpl$4$$ExternalSyntheticLambda0.f$1 = i;
        magnificationImpl$4$$ExternalSyntheticLambda0.f$2 = z;
        VarHandle.storeStoreFence();
        anonymousClass1.post(magnificationImpl$4$$ExternalSyntheticLambda0);
        magnificationImpl.mA11yLogger.log(z ? AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_PANEL_MAGNIFY_IME_ENABLED : AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_PANEL_MAGNIFY_IME_DISABLED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMagnifyTyping(boolean z) {
        this.mSecureSettings.putIntForUser("accessibility_magnification_follow_typing_enabled", z ? 1 : 0, -2);
        MagnificationSettingsController magnificationSettingsController = ((MagnificationSettingsController.AnonymousClass1) this.mCallback).this$0;
        MagnificationSettingsController.Callback callback = magnificationSettingsController.mSettingsControllerCallback;
        int i = magnificationSettingsController.mDisplayId;
        MagnificationImpl.AnonymousClass3 anonymousClass3 = (MagnificationImpl.AnonymousClass3) callback;
        MagnificationImpl magnificationImpl = anonymousClass3.this$0;
        MagnificationImpl.AnonymousClass1 anonymousClass1 = magnificationImpl.mHandler;
        MagnificationImpl$4$$ExternalSyntheticLambda0 magnificationImpl$4$$ExternalSyntheticLambda0 = new MagnificationImpl$4$$ExternalSyntheticLambda0(1);
        magnificationImpl$4$$ExternalSyntheticLambda0.f$0 = anonymousClass3;
        magnificationImpl$4$$ExternalSyntheticLambda0.f$1 = i;
        magnificationImpl$4$$ExternalSyntheticLambda0.f$2 = z;
        VarHandle.storeStoreFence();
        anonymousClass1.post(magnificationImpl$4$$ExternalSyntheticLambda0);
        magnificationImpl.mA11yLogger.log(z ? AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_PANEL_FOLLOW_TYPING_ENABLED : AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_PANEL_FOLLOW_TYPING_DISABLED);
    }

    public final void editMagnifierSizeMode() {
        setEditMagnifierSizeMode(true);
        updateSelectedButton(0);
        AccessibilityLogger accessibilityLogger = this.mA11yLogger;
        if (accessibilityLogger != null) {
            accessibilityLogger.logWithPosition(AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_WINDOW_SIZE_SELECTED, 0);
        }
        hideSettingPanel(true);
    }

    @VisibleForTesting
    public ViewGroup getSettingView() {
        return this.mSettingView;
    }

    public final void hideSettingPanel(boolean z) {
        if (this.mIsVisible) {
            ContentObserver contentObserver = this.mMagnificationCapabilityObserver;
            SecureSettings secureSettings = this.mSecureSettings;
            secureSettings.unregisterContentObserverSync(contentObserver);
            secureSettings.unregisterContentObserverSync(this.mMagnifyTypingObserver);
            secureSettings.unregisterContentObserverSync(this.mMagnifyKeyboardObserver);
            this.mWindowManager.removeView(this.mSettingView);
            this.mIsVisible = false;
            if (z) {
                WindowManager.LayoutParams layoutParams = this.mParams;
                layoutParams.x = 0;
                layoutParams.y = 0;
            }
            this.mContext.unregisterReceiver(this.mScreenOffReceiver);
            ((MagnificationSettingsController.AnonymousClass1) this.mCallback).onSettingsPanelVisibilityChanged(false);
        }
    }

    public final void inflateView() {
        LinearLayout linearLayout = (LinearLayout) View.inflate(this.mContext, R.layout.window_magnification_settings_view, null);
        this.mSettingView = linearLayout;
        linearLayout.setFocusable(true);
        this.mSettingView.setFocusableInTouchMode(true);
        LinearLayout linearLayout2 = this.mSettingView;
        WindowMagnificationSettings$$ExternalSyntheticLambda0 windowMagnificationSettings$$ExternalSyntheticLambda0 = new WindowMagnificationSettings$$ExternalSyntheticLambda0();
        windowMagnificationSettings$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        linearLayout2.setOnTouchListener(windowMagnificationSettings$$ExternalSyntheticLambda0);
        this.mSettingView.setAccessibilityDelegate(this.mPanelDelegate);
        LinearLayout linearLayout3 = this.mSettingView;
        WindowMagnificationSettings$$ExternalSyntheticLambda1 windowMagnificationSettings$$ExternalSyntheticLambda1 = new WindowMagnificationSettings$$ExternalSyntheticLambda1();
        windowMagnificationSettings$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        linearLayout3.setOnApplyWindowInsetsListener(windowMagnificationSettings$$ExternalSyntheticLambda1);
        this.mSizeView = (LinearLayout) this.mSettingView.findViewById(R.id.magnifier_size_view);
        Button button = (Button) this.mSettingView.findViewById(R.id.magnifier_edit_button);
        this.mEditButton = button;
        AnonymousClass5 anonymousClass5 = this.mButtonClickListener;
        button.setOnClickListener(anonymousClass5);
        this.mSizeButtonView = (LinearLayout) this.mSettingView.findViewById(R.id.magnifier_size_button_view);
        ImageButton imageButton = (ImageButton) this.mSettingView.findViewById(R.id.magnifier_small_button);
        this.mSmallButton = imageButton;
        imageButton.setOnClickListener(anonymousClass5);
        ImageButton imageButton2 = (ImageButton) this.mSettingView.findViewById(R.id.magnifier_medium_button);
        this.mMediumButton = imageButton2;
        imageButton2.setOnClickListener(anonymousClass5);
        ImageButton imageButton3 = (ImageButton) this.mSettingView.findViewById(R.id.magnifier_large_button);
        this.mLargeButton = imageButton3;
        imageButton3.setOnClickListener(anonymousClass5);
        ImageButton imageButton4 = (ImageButton) this.mSettingView.findViewById(R.id.magnifier_full_button);
        this.mFullScreenButton = imageButton4;
        imageButton4.setOnClickListener(anonymousClass5);
        this.mAllowDiagonalScrollingView = (LinearLayout) this.mSettingView.findViewById(R.id.magnifier_horizontal_lock_view);
        MaterialSwitch materialSwitch = (MaterialSwitch) this.mSettingView.findViewById(R.id.magnifier_horizontal_lock_switch);
        this.mAllowDiagonalScrollingSwitch = materialSwitch;
        materialSwitch.setChecked(this.mAllowDiagonalScrolling);
        MaterialSwitch materialSwitch2 = this.mAllowDiagonalScrollingSwitch;
        WindowMagnificationSettings$$ExternalSyntheticLambda2 windowMagnificationSettings$$ExternalSyntheticLambda2 = new WindowMagnificationSettings$$ExternalSyntheticLambda2(0);
        windowMagnificationSettings$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        materialSwitch2.setOnCheckedChangeListener(windowMagnificationSettings$$ExternalSyntheticLambda2);
        this.mMagnifyKeyboardView = (LinearLayout) this.mSettingView.findViewById(R.id.magnifier_keyboard_view);
        MaterialSwitch materialSwitch3 = (MaterialSwitch) this.mSettingView.findViewById(R.id.magnifier_keyboard_switch);
        this.mMagnifyKeyboardSwitch = materialSwitch3;
        materialSwitch3.setChecked(isMagnifyKeyboardEnabled());
        MaterialSwitch materialSwitch4 = this.mMagnifyKeyboardSwitch;
        WindowMagnificationSettings$$ExternalSyntheticLambda2 windowMagnificationSettings$$ExternalSyntheticLambda22 = new WindowMagnificationSettings$$ExternalSyntheticLambda2(1);
        windowMagnificationSettings$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        materialSwitch4.setOnCheckedChangeListener(windowMagnificationSettings$$ExternalSyntheticLambda22);
        this.mMagnifyTypingView = (LinearLayout) this.mSettingView.findViewById(R.id.magnifier_typing_view);
        MaterialSwitch materialSwitch5 = (MaterialSwitch) this.mSettingView.findViewById(R.id.magnifier_typing_switch);
        this.mMagnifyTypingSwitch = materialSwitch5;
        materialSwitch5.setChecked(isMagnifyTypingEnabled());
        MaterialSwitch materialSwitch6 = this.mMagnifyTypingSwitch;
        WindowMagnificationSettings$$ExternalSyntheticLambda2 windowMagnificationSettings$$ExternalSyntheticLambda23 = new WindowMagnificationSettings$$ExternalSyntheticLambda2(2);
        windowMagnificationSettings$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        materialSwitch6.setOnCheckedChangeListener(windowMagnificationSettings$$ExternalSyntheticLambda23);
        SeekBarWithIconButtonsView seekBarWithIconButtonsView = (SeekBarWithIconButtonsView) this.mSettingView.findViewById(R.id.magnifier_zoom_slider);
        this.mZoomSeekbar = seekBarWithIconButtonsView;
        seekBarWithIconButtonsView.setMax((int) ((MagnificationConstants.SCALE_MAX_VALUE - 1.0f) * seekBarWithIconButtonsView.getChangeMagnitude()));
        this.mSeekBarMagnitude = this.mZoomSeekbar.getChangeMagnitude();
        setScaleSeekbar(this.mScale);
        SeekBarWithIconButtonsView seekBarWithIconButtonsView2 = this.mZoomSeekbar;
        ZoomSeekbarChangeListener zoomSeekbarChangeListener = new ZoomSeekbarChangeListener();
        zoomSeekbarChangeListener.this$0 = this;
        VarHandle.storeStoreFence();
        seekBarWithIconButtonsView2.setOnSeekBarWithIconButtonsChangeListener(zoomSeekbarChangeListener);
        ((Button) this.mSettingView.findViewById(R.id.magnifier_done_button)).setOnClickListener(anonymousClass5);
        updateSelectedButton(this.mLastSelectedButtonIndex);
    }

    @VisibleForTesting
    public boolean isDiagonalScrollingEnabled() {
        return this.mAllowDiagonalScrolling;
    }

    @VisibleForTesting
    public boolean isMagnifyKeyboardEnabled() {
        return this.mSecureSettings.getIntForUser("accessibility_magnification_magnify_nav_and_ime", AccessibilityUtils.getMagnificationMagnifyKeyboardDefaultValue(this.mContext), -2) == 1;
    }

    @VisibleForTesting
    public boolean isMagnifyTypingEnabled() {
        return this.mSecureSettings.getIntForUser("accessibility_magnification_follow_typing_enabled", 1, -2) == 1;
    }

    public final void moveButton$1(int i, int i2) {
        SfVsyncFrameCallbackProvider sfVsyncFrameCallbackProvider = this.mSfVsyncFrameProvider;
        WindowMagnificationSettings$$ExternalSyntheticLambda7 windowMagnificationSettings$$ExternalSyntheticLambda7 = new WindowMagnificationSettings$$ExternalSyntheticLambda7();
        windowMagnificationSettings$$ExternalSyntheticLambda7.f$0 = this;
        windowMagnificationSettings$$ExternalSyntheticLambda7.f$1 = i;
        windowMagnificationSettings$$ExternalSyntheticLambda7.f$2 = i2;
        VarHandle.storeStoreFence();
        sfVsyncFrameCallbackProvider.postFrameCallback(windowMagnificationSettings$$ExternalSyntheticLambda7);
    }

    public final void onConfigurationChanged(int i) throws Resources.NotFoundException {
        if ((i & 512) != 0 || (Integer.MIN_VALUE & i) != 0 || (1073741824 & i) != 0 || (i & 4) != 0 || (i & 4096) != 0 || (268435456 & i) != 0) {
            this.mParams.accessibilityTitle = this.mContext.getString(android.R.string.app_suspended_more_details);
            boolean z = this.mIsVisible;
            hideSettingPanel(false);
            inflateView();
            if (z) {
                showSettingPanel(false);
                return;
            }
            return;
        }
        if ((i & 128) == 0 && (i & 1024) == 0) {
            return;
        }
        updatePanelSize(this.mContext);
        this.mDraggableWindowBounds.set(getDraggableWindowBounds());
        WindowManager.LayoutParams layoutParams = this.mParams;
        Rect rect = this.mDraggableWindowBounds;
        layoutParams.x = rect.right;
        layoutParams.y = rect.bottom;
        updateButtonViewLayoutIfNeeded();
    }

    @Override // com.android.systemui.accessibility.MagnificationGestureDetector.OnGestureListener
    public final boolean onDrag(View view, int i, int i2) {
        moveButton$1(i, i2);
        return true;
    }

    @Override // com.android.systemui.accessibility.MagnificationGestureDetector.OnGestureListener
    public final boolean onFinish() throws Resources.NotFoundException {
        if (!this.mSingleTapDetected) {
            showSettingPanel(true);
        }
        this.mSingleTapDetected = false;
        return true;
    }

    @Override // com.android.systemui.accessibility.MagnificationGestureDetector.OnGestureListener
    public final void onSingleTap(View view) {
        this.mSingleTapDetected = true;
    }

    @Override // com.android.systemui.accessibility.MagnificationGestureDetector.OnGestureListener
    public final void onStart() {
    }

    public void setMagnificationScale(float f) {
        this.mScale = f;
        if (this.mIsVisible) {
            setScaleSeekbar(f);
        }
    }

    public void setScaleSeekbar(float f) {
        int max = (int) ((f - 1.0f) * this.mSeekBarMagnitude);
        if (max < 0) {
            max = 0;
        } else if (max > this.mZoomSeekbar.getMax()) {
            max = this.mZoomSeekbar.getMax();
        }
        this.mZoomSeekbar.setProgress(max);
        getMagnificationSettingsEx().updateZoomScaleText(f, this.mSettingView);
    }

    public final void showSettingPanel(boolean z) throws Resources.NotFoundException {
        if (!this.mIsVisible) {
            updateUIControlsIfNeeded();
            updatePanelSize(this.mContext);
            this.mMagnifyTypingSwitch.setChecked(isMagnifyTypingEnabled());
            this.mSettingView.requestLayout();
            this.mMagnifyKeyboardSwitch.setChecked(isMagnifyKeyboardEnabled());
            this.mSettingView.requestLayout();
            setScaleSeekbar(getMagnificationScale());
            if (z) {
                this.mDraggableWindowBounds.set(getDraggableWindowBounds());
                WindowManager.LayoutParams layoutParams = this.mParams;
                Rect rect = this.mDraggableWindowBounds;
                layoutParams.x = rect.right;
                layoutParams.y = rect.bottom;
            }
            this.mWindowManager.addView(this.mSettingView, this.mParams);
            ContentObserver contentObserver = this.mMagnificationCapabilityObserver;
            SecureSettings secureSettings = this.mSecureSettings;
            secureSettings.registerContentObserverForUserSync("accessibility_magnification_capability", contentObserver, -2);
            secureSettings.registerContentObserverForUserSync("accessibility_magnification_follow_typing_enabled", this.mMagnifyTypingObserver, -2);
            secureSettings.registerContentObserverForUserSync("accessibility_magnification_magnify_nav_and_ime", this.mMagnifyKeyboardObserver, -2);
            LinearLayout linearLayout = this.mSettingView;
            WindowMagnificationSettings$$ExternalSyntheticLambda5 windowMagnificationSettings$$ExternalSyntheticLambda5 = new WindowMagnificationSettings$$ExternalSyntheticLambda5(0);
            windowMagnificationSettings$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            linearLayout.post(windowMagnificationSettings$$ExternalSyntheticLambda5);
            this.mIsVisible = true;
            ((MagnificationSettingsController.AnonymousClass1) this.mCallback).onSettingsPanelVisibilityChanged(true);
        }
        this.mContext.registerReceiver(this.mScreenOffReceiver, new IntentFilter("android.intent.action.SCREEN_OFF"));
    }

    public final void transitToMagnificationMode(int i) {
        MagnificationSettingsController magnificationSettingsController = ((MagnificationSettingsController.AnonymousClass1) this.mCallback).this$0;
        MagnificationSettingsController.Callback callback = magnificationSettingsController.mSettingsControllerCallback;
        int i2 = magnificationSettingsController.mDisplayId;
        MagnificationImpl.AnonymousClass3 anonymousClass3 = (MagnificationImpl.AnonymousClass3) callback;
        MagnificationImpl.AnonymousClass1 anonymousClass1 = anonymousClass3.this$0.mHandler;
        MagnificationImpl$4$$ExternalSyntheticLambda2 magnificationImpl$4$$ExternalSyntheticLambda2 = new MagnificationImpl$4$$ExternalSyntheticLambda2(0);
        magnificationImpl$4$$ExternalSyntheticLambda2.f$0 = anonymousClass3;
        magnificationImpl$4$$ExternalSyntheticLambda2.f$1 = i2;
        magnificationImpl$4$$ExternalSyntheticLambda2.f$2 = i;
        VarHandle.storeStoreFence();
        anonymousClass1.post(magnificationImpl$4$$ExternalSyntheticLambda2);
    }

    @VisibleForTesting
    public void updateButtonViewLayoutIfNeeded() {
        if (this.mIsVisible) {
            WindowManager.LayoutParams layoutParams = this.mParams;
            int i = layoutParams.x;
            Rect rect = this.mDraggableWindowBounds;
            layoutParams.x = MathUtils.constrain(i, rect.left, rect.right);
            WindowManager.LayoutParams layoutParams2 = this.mParams;
            int i2 = layoutParams2.y;
            Rect rect2 = this.mDraggableWindowBounds;
            layoutParams2.y = MathUtils.constrain(i2, rect2.top, rect2.bottom);
            this.mWindowManager.updateViewLayout(this.mSettingView, this.mParams);
        }
    }

    public final void updatePanelSize(Context context) throws Resources.NotFoundException {
        WindowMetrics currentWindowMetrics = this.mWindowManager.getCurrentWindowMetrics();
        int iWidth = currentWindowMetrics.getBounds().width();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.magnification_setting_button_done_width);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.magnification_setting_background_padding);
        this.mParams.width = Math.min(iWidth, (dimensionPixelSize2 * 2) + dimensionPixelSize);
        Rect rect = new Rect(currentWindowMetrics.getBounds());
        rect.inset(currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout()));
        int iHeight = rect.height();
        this.mSettingView.measure(View.MeasureSpec.makeMeasureSpec(this.mParams.width, 1073741824), View.MeasureSpec.makeMeasureSpec(iHeight, Integer.MIN_VALUE));
        this.mParams.height = this.mSettingView.getMeasuredHeight();
    }

    public final void updateSelectedButton(int i) {
        int i2 = this.mLastSelectedButtonIndex;
        if (i2 == 1) {
            this.mSmallButton.setSelected(false);
        } else if (i2 == 2) {
            this.mMediumButton.setSelected(false);
        } else if (i2 == 3) {
            this.mLargeButton.setSelected(false);
        } else if (i2 == 4) {
            this.mFullScreenButton.setSelected(false);
        }
        if (i == 1) {
            this.mSmallButton.setSelected(true);
        } else if (i == 2) {
            this.mMediumButton.setSelected(true);
        } else if (i == 3) {
            this.mLargeButton.setSelected(true);
        } else if (i == 4) {
            this.mFullScreenButton.setSelected(true);
        }
        this.mLastSelectedButtonIndex = i;
    }

    public final void updateUIControlsIfNeeded() {
        int magnificationCapability = getMagnificationCapability();
        int indexForCurrentDensity = this.mLastSelectedButtonIndex;
        WindowMagnificationFrameSizePrefs windowMagnificationFrameSizePrefs = new WindowMagnificationFrameSizePrefs(this.mContext);
        if (magnificationCapability != 1) {
            if (magnificationCapability == 2) {
                this.mSizeView.setVisibility(0);
                this.mEditButton.setVisibility(0);
                this.mSizeButtonView.setVisibility(0);
                this.mFullScreenButton.setVisibility(8);
                this.mAllowDiagonalScrollingView.setVisibility(0);
                this.mMagnifyKeyboardView.setVisibility(8);
                this.mMagnifyTypingView.setVisibility(0);
                if (indexForCurrentDensity == 4) {
                    indexForCurrentDensity = windowMagnificationFrameSizePrefs.getIndexForCurrentDensity();
                }
            } else if (magnificationCapability == 3) {
                boolean z = getMagnificationMode() == 1;
                this.mSizeView.setVisibility(0);
                this.mEditButton.setVisibility(z ? 4 : 0);
                this.mSizeButtonView.setVisibility(0);
                this.mFullScreenButton.setVisibility(0);
                this.mAllowDiagonalScrollingView.setVisibility(z ? 8 : 0);
                this.mMagnifyKeyboardView.setVisibility(z ? 0 : 8);
                this.mMagnifyTypingView.setVisibility(0);
                if (!z) {
                    indexForCurrentDensity = windowMagnificationFrameSizePrefs.getIndexForCurrentDensity();
                }
            }
            updateSelectedButton(indexForCurrentDensity);
            this.mSettingView.requestLayout();
        }
        this.mSizeView.setVisibility(8);
        this.mSizeButtonView.setVisibility(8);
        this.mAllowDiagonalScrollingView.setVisibility(8);
        this.mMagnifyKeyboardView.setVisibility(0);
        this.mMagnifyTypingView.setVisibility(0);
        indexForCurrentDensity = 4;
        updateSelectedButton(indexForCurrentDensity);
        this.mSettingView.requestLayout();
    }
}
