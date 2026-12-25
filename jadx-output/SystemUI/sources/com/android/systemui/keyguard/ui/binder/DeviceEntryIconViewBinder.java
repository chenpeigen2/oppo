package com.android.systemui.keyguard.ui.binder;

import android.annotation.SuppressLint;
import android.widget.ImageView;
import androidx.compose.ui.graphics.Color;
import com.android.systemui.common.ui.view.TouchHandlingView;
import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryBackgroundViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryForegroundViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.util.kotlin.DisposableHandles;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceEntryIconViewBinder {
    public static final DeviceEntryIconViewBinder INSTANCE = new DeviceEntryIconViewBinder();
    private static final String TAG = "DeviceEntryIconViewBinder";

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: bind-qoVKn5M, reason: not valid java name */
    public static final DisposableHandle m6027bindqoVKn5M(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, WindowRootViewBlurInteractor windowRootViewBlurInteractor, DeviceEntryIconView deviceEntryIconView, DeviceEntryIconViewModel deviceEntryIconViewModel, DeviceEntryForegroundViewModel deviceEntryForegroundViewModel, DeviceEntryBackgroundViewModel deviceEntryBackgroundViewModel, FalsingManager falsingManager, VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, Color color) {
        DisposableHandles disposableHandles = new DisposableHandles();
        TouchHandlingView touchHandlingView = deviceEntryIconView.getTouchHandlingView();
        ImageView iconView = deviceEntryIconView.getIconView();
        ImageView bgView = deviceEntryIconView.getBgView();
        DeviceEntryIconViewBinder$bind$1 deviceEntryIconViewBinder$bind$1 = new DeviceEntryIconViewBinder$bind$1();
        deviceEntryIconViewBinder$bind$1.$falsingManager = falsingManager;
        deviceEntryIconViewBinder$bind$1.$applicationScope = coroutineScope;
        deviceEntryIconViewBinder$bind$1.$viewModel = deviceEntryIconViewModel;
        VarHandle.storeStoreFence();
        touchHandlingView.setListener(deviceEntryIconViewBinder$bind$1);
        DeviceEntryIconViewBinder$bind$layoutChangeListener$1 deviceEntryIconViewBinder$bind$layoutChangeListener$1 = DeviceEntryIconViewBinder$bind$layoutChangeListener$1.INSTANCE;
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(deviceEntryIconView, coroutineDispatcher, new DeviceEntryIconViewBinder$bind$2(deviceEntryIconViewModel, bgView, deviceEntryIconView, null), 2));
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(deviceEntryIconView, null, new DeviceEntryIconViewBinder$bind$3(deviceEntryIconViewModel, touchHandlingView, deviceEntryIconView, mSDLPlayer, vibratorHelper, coroutineScope, null), 3));
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(iconView, null, new DeviceEntryIconViewBinder$bind$4(iconView, color, deviceEntryIconView, deviceEntryForegroundViewModel, null), 3));
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(bgView, coroutineDispatcher, new DeviceEntryIconViewBinder$bind$5(bgView, deviceEntryIconViewBinder$bind$layoutChangeListener$1, windowRootViewBlurInteractor, deviceEntryBackgroundViewModel, null), 2));
        return disposableHandles;
    }
}
