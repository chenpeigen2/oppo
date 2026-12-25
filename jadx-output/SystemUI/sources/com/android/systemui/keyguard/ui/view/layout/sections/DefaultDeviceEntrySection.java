package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder;
import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryBackgroundViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryForegroundViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.TouchHandlingViewLogger;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.shade.NotificationPanelView;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.google.android.msdl.domain.MSDLPlayer;
import dagger.Lazy;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DefaultDeviceEntrySection extends KeyguardSection {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DefaultDeviceEntrySection";
    private final CoroutineScope applicationScope;
    private final AuthController authController;
    private final Logger blueprintLogger;
    private final Context context;
    private final Lazy deviceEntryBackgroundViewModel;
    private final Lazy deviceEntryForegroundViewModel;
    public final int deviceEntryIconViewId = R.id.device_entry_icon_view;
    private final Lazy deviceEntryIconViewModel;
    private DisposableHandle disposableHandle;
    private final Lazy falsingManager;
    private final FeatureFlags featureFlags;
    private final LogBuffer logBuffer;
    private final CoroutineDispatcher mainDispatcher;
    private final Lazy msdlPlayer;
    private final NotificationPanelView notificationPanelView;
    private final Lazy vibratorHelper;
    private final WindowManager windowManager;
    private final WindowRootViewBlurInteractor windowRootViewBlurInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DefaultDeviceEntrySection(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, AuthController authController, WindowManager windowManager, WindowRootViewBlurInteractor windowRootViewBlurInteractor, Context context, NotificationPanelView notificationPanelView, FeatureFlags featureFlags, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, LogBuffer logBuffer, LogBuffer logBuffer2) {
        this.applicationScope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.authController = authController;
        this.windowManager = windowManager;
        this.windowRootViewBlurInteractor = windowRootViewBlurInteractor;
        this.context = context;
        this.notificationPanelView = notificationPanelView;
        this.featureFlags = featureFlags;
        this.deviceEntryIconViewModel = lazy;
        this.deviceEntryForegroundViewModel = lazy2;
        this.deviceEntryBackgroundViewModel = lazy3;
        this.falsingManager = lazy4;
        this.vibratorHelper = lazy5;
        this.msdlPlayer = lazy6;
        this.logBuffer = logBuffer;
        this.blueprintLogger = new Logger(logBuffer2, TAG);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void addViews(ConstraintLayout constraintLayout) {
        new DeviceEntryIconView(this.context, null, 0, new TouchHandlingViewLogger(this.logBuffer, TAG), 4).setId(this.deviceEntryIconViewId);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void applyConstraints(ConstraintSet constraintSet) throws Resources.NotFoundException {
        boolean zBooleanValue = ((Boolean) ((DeviceEntryIconViewModel) this.deviceEntryIconViewModel.get()).isUdfpsSupported().getValue()).booleanValue();
        Logger logger = this.blueprintLogger;
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, new DefaultDeviceEntrySection$$ExternalSyntheticLambda0(), null);
        logMessageObtain.setBool1(zBooleanValue);
        logger.getBuffer().commit(logMessageObtain);
        float scaleFactor = this.authController.getScaleFactor();
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R$dimen.lock_icon_margin_bottom);
        Rect bounds = this.windowManager.getCurrentWindowMetrics().getBounds();
        float systemWindowInsetRight = bounds.right;
        if (this.featureFlags.isEnabled(Flags.LOCKSCREEN_ENABLE_LANDSCAPE)) {
            WindowInsets windowInsets = this.windowManager.getCurrentWindowMetrics().getWindowInsets();
            systemWindowInsetRight -= windowInsets.getSystemWindowInsetRight() + windowInsets.getSystemWindowInsetLeft();
        }
        float f = bounds.bottom;
        int i = (int) ((DisplayMetrics.DENSITY_DEVICE_STABLE / 160.0f) * 36.0f);
        Point udfpsLocation = this.authController.getUdfpsLocation();
        if (!zBooleanValue || udfpsLocation == null) {
            centerIcon$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(new Point((int) (systemWindowInsetRight / 2.0f), (int) (f - ((dimensionPixelSize + i) * scaleFactor))), i * scaleFactor, constraintSet);
        } else {
            centerIcon$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(udfpsLocation, this.authController.getUdfpsRadius(), constraintSet);
        }
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void bindData(ConstraintLayout constraintLayout) {
        DeviceEntryIconView deviceEntryIconView = (DeviceEntryIconView) constraintLayout.findViewById(this.deviceEntryIconViewId);
        if (deviceEntryIconView != null) {
            DisposableHandle disposableHandle = this.disposableHandle;
            if (disposableHandle != null) {
                disposableHandle.dispose();
            }
            this.disposableHandle = DeviceEntryIconViewBinder.m6027bindqoVKn5M(this.applicationScope, this.mainDispatcher, this.windowRootViewBlurInteractor, deviceEntryIconView, (DeviceEntryIconViewModel) this.deviceEntryIconViewModel.get(), (DeviceEntryForegroundViewModel) this.deviceEntryForegroundViewModel.get(), (DeviceEntryBackgroundViewModel) this.deviceEntryBackgroundViewModel.get(), (FalsingManager) this.falsingManager.get(), (VibratorHelper) this.vibratorHelper.get(), (MSDLPlayer) this.msdlPlayer.get(), null);
        }
    }

    public final void centerIcon$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(Point point, float f, ConstraintSet constraintSet) {
        Rect rect = new Rect();
        int i = point.x;
        int i2 = (int) f;
        int i3 = point.y;
        rect.set(i - i2, i3 - i2, i + i2, i3 + i2);
        int i4 = rect.right - rect.left;
        int i5 = this.deviceEntryIconViewId;
        constraintSet.constrainWidth(i5, i4);
        constraintSet.constrainHeight(i5, rect.bottom - rect.top);
        constraintSet.connect(i5, 3, 0, 3, rect.top);
        constraintSet.connect(i5, 6, 0, 6, rect.left);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void removeViews(ConstraintLayout constraintLayout) {
        ExtensionsKt.removeView(constraintLayout, this.deviceEntryIconViewId);
        DisposableHandle disposableHandle = this.disposableHandle;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
    }
}
