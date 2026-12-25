package com.android.systemui.settings.brightness;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowMetrics;
import androidx.activity.ComponentActivity;
import androidx.compose.ui.platform.ComposeView;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.oplus.IntentUtils;
import com.android.systemui.R;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.policy.AccessibilityManagerWrapper;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.volume.dialog.domain.interactor.ExpandedAudioTileDetailsFeatureInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class BrightnessDialog extends ComponentActivity {

    @VisibleForTesting
    static final int DIALOG_TIMEOUT_MILLIS = 3000;
    public final AccessibilityManagerWrapper mAccessibilityMgr;
    public final BrightnessSliderViewModel.Factory mBrightnessSliderViewModelFactory;
    public ExecutorImpl.ExecutionToken mCancelTimeoutRunnable;
    public final DelayableExecutor mMainExecutor;
    public final Lazy mShadeInteractorLazy;

    public BrightnessDialog(DelayableExecutor delayableExecutor, AccessibilityManagerWrapper accessibilityManagerWrapper, Lazy lazy, BrightnessSliderViewModel.Factory factory, BroadcastSender broadcastSender, ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor) {
        this.mMainExecutor = delayableExecutor;
        this.mAccessibilityMgr = accessibilityManagerWrapper;
        this.mShadeInteractorLazy = lazy;
        this.mBrightnessSliderViewModelFactory = factory;
        expandedAudioTileDetailsFeatureInteractor.getClass();
    }

    private int getWindowAvailableWidth() {
        WindowMetrics currentWindowMetrics = getWindowManager().getCurrentWindowMetrics();
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
        return currentWindowMetrics.getBounds().width() - (insetsIgnoringVisibility.right + insetsIgnoringVisibility.left);
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 25 || keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 164) {
            ExecutorImpl.ExecutionToken executionToken = this.mCancelTimeoutRunnable;
            if (executionToken != null) {
                executionToken.run();
            }
            finish();
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (IntentUtils.getBooleanExtra("android.intent.extra.FROM_BRIGHTNESS_KEY", getIntent(), false)) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                ExecutorImpl.ExecutionToken executionToken = this.mCancelTimeoutRunnable;
                if (executionToken != null) {
                    executionToken.run();
                    this.mCancelTimeoutRunnable = null;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                scheduleTimeout();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        if (getUserId() != 0) {
            finish();
            return;
        }
        Lazy lazy = this.mShadeInteractorLazy;
        if (((Boolean) ((ShadeInteractor) lazy.get()).isQsExpanded().getValue()).booleanValue()) {
            finish();
            return;
        }
        Window window = getWindow();
        window.addPrivateFlags(16);
        window.setGravity(8388659);
        window.clearFlags(2);
        window.requestFeature(1);
        window.getDecorView();
        window.setLayout(-2, -2);
        getTheme().applyStyle(R.style.Theme_SystemUI_QuickSettings, false);
        ComposeView composeView = new ComposeView(this);
        ComposeDialogComposableProvider.INSTANCE.setComposableBrightness(composeView, new ComposableProvider(this.mBrightnessSliderViewModelFactory, false));
        composeView.setId(R.id.brightness_dialog_slider);
        setContentView(composeView);
        ((ViewGroup) composeView.getParent()).setClipChildren(false);
        setBrightnessDialogViewAttributes(composeView);
        StateFlow stateFlowIsQsExpanded = ((ShadeInteractor) lazy.get()).isQsExpanded();
        BrightnessDialog$$ExternalSyntheticLambda1 brightnessDialog$$ExternalSyntheticLambda1 = new BrightnessDialog$$ExternalSyntheticLambda1();
        brightnessDialog$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(composeView, stateFlowIsQsExpanded, brightnessDialog$$ExternalSyntheticLambda1);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        if (IntentUtils.getBooleanExtra("android.intent.extra.FROM_BRIGHTNESS_KEY", getIntent(), false)) {
            scheduleTimeout();
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        MetricsLogger.hidden(this, 220);
    }

    public final void scheduleTimeout() {
        ExecutorImpl.ExecutionToken executionToken = this.mCancelTimeoutRunnable;
        if (executionToken != null) {
            executionToken.run();
        }
        int recommendedTimeoutMillis = this.mAccessibilityMgr.mAccessibilityManager.getRecommendedTimeoutMillis(3000, 4);
        BrightnessDialog$$ExternalSyntheticLambda0 brightnessDialog$$ExternalSyntheticLambda0 = new BrightnessDialog$$ExternalSyntheticLambda0();
        brightnessDialog$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCancelTimeoutRunnable = this.mMainExecutor.executeDelayed(brightnessDialog$$ExternalSyntheticLambda0, recommendedTimeoutMillis);
    }

    public void setBrightnessDialogViewAttributes(View view) throws Resources.NotFoundException {
        Configuration configuration = getResources().getConfiguration();
        view.setVisibility(0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.topMargin = 0;
        marginLayoutParams.bottomMargin = 0;
        marginLayoutParams.leftMargin = 0;
        marginLayoutParams.rightMargin = 0;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.rounded_slider_background_padding);
        view.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        int windowingMode = configuration.windowConfiguration.getWindowingMode();
        if (windowingMode == 6 || windowingMode == 5) {
            marginLayoutParams.topMargin += 50;
        }
        int i = configuration.orientation;
        int windowAvailableWidth = getWindowAvailableWidth();
        if (i == 2) {
            if (!IntentUtils.getBooleanExtra("android.intent.extra.BRIGHTNESS_DIALOG_IS_FULL_WIDTH", getIntent(), false)) {
                windowAvailableWidth /= 2;
            }
            marginLayoutParams.width = windowAvailableWidth;
        } else if (i == 1) {
            marginLayoutParams.width = windowAvailableWidth;
        }
        view.setLayoutParams(marginLayoutParams);
        Rect rect = new Rect();
        BrightnessDialog$$ExternalSyntheticLambda2 brightnessDialog$$ExternalSyntheticLambda2 = new BrightnessDialog$$ExternalSyntheticLambda2();
        brightnessDialog$$ExternalSyntheticLambda2.f$0 = rect;
        VarHandle.storeStoreFence();
        view.addOnLayoutChangeListener(brightnessDialog$$ExternalSyntheticLambda2);
    }
}
