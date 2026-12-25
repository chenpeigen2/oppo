package com.oplus.systemui.brightness;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.qs.brightness.BrightnessSliderController;
import com.android.systemui.qs.brightness.IBrightnessSliderController;
import com.android.systemui.qs.deprecated.brightness.BrightnessController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.policy.AccessibilityManagerWrapper;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBrightnessDialog extends Dialog {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusBrightnessDialog";
    public static final String TAG_BRIGHTNESS_DIALOG_FRAME = "brightness_dialog";
    private final AccessibilityManagerWrapper accessibilityMgr;
    private BrightnessController brightnessController;
    private final BrightnessController.Factory brightnessControllerFactory;
    private Runnable cancelTimeoutRunnable;
    private Intent intent;
    private final DelayableExecutor mainExecutor;
    private final ShadeInteractor shadeInteractor;
    private final BrightnessSliderController.Factory toggleSliderFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        @VisibleForTesting
        public static /* synthetic */ void getDIALOG_TIMEOUT_MILLIS$annotations() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.brightness.OplusBrightnessDialog$onCreate$2, reason: invalid class name */
    public final class AnonymousClass2 implements Consumer {
        public /* synthetic */ OplusBrightnessDialog this$0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            OplusBrightnessDialog oplusBrightnessDialog = this.this$0;
            Companion companion = OplusBrightnessDialog.Companion;
            if (zBooleanValue) {
                oplusBrightnessDialog.dismiss();
            }
        }
    }

    public OplusBrightnessDialog(Context context, BrightnessSliderController.Factory factory, BrightnessController.Factory factory2, DelayableExecutor delayableExecutor, AccessibilityManagerWrapper accessibilityManagerWrapper, ShadeInteractor shadeInteractor) {
        super(context, R.style.OplusBrightnessDialog);
        this.toggleSliderFactory = factory;
        this.brightnessControllerFactory = factory2;
        this.mainExecutor = delayableExecutor;
        this.accessibilityMgr = accessibilityManagerWrapper;
        this.shadeInteractor = shadeInteractor;
    }

    private final Resources getResources() {
        return getContext().getResources();
    }

    private final WindowManager getWindowManager() {
        Object systemService = getContext().getSystemService("window");
        if (systemService instanceof WindowManager) {
            return (WindowManager) systemService;
        }
        return null;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        Runnable runnable = this.cancelTimeoutRunnable;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 25 || keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 164) {
            Runnable runnable = this.cancelTimeoutRunnable;
            if (runnable != null) {
                runnable.run();
            }
            dismiss();
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        Display defaultDisplay;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(8388659);
        }
        if (window != null) {
            window.clearFlags(2);
        }
        if (window != null) {
            window.requestFeature(1);
        }
        if (window != null) {
            window.getDecorView();
        }
        if (window != null) {
            window.setLayout(-2, -2);
        }
        getContext().getTheme().applyStyle(R.style.Theme_SystemUI_QuickSettings, false);
        if (window != null) {
            window.setType(2038);
        }
        setContentView(R.layout.brightness_mirror_container);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.brightness_mirror_container);
        if (frameLayout != null) {
            frameLayout.setTag(TAG_BRIGHTNESS_DIALOG_FRAME);
        }
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.notification_side_paddings);
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = dimensionPixelSize;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = dimensionPixelSize;
        }
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.notification_guts_option_vertical_padding);
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = dimensionPixelSize2;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = dimensionPixelSize2;
        }
        if (frameLayout != null) {
            frameLayout.setLayoutParams(marginLayoutParams);
        }
        Rect rect = new Rect();
        if (frameLayout != null) {
            OplusBrightnessDialog$setViewAttributes$1 oplusBrightnessDialog$setViewAttributes$1 = new OplusBrightnessDialog$setViewAttributes$1();
            oplusBrightnessDialog$setViewAttributes$1.$bounds = rect;
            oplusBrightnessDialog$setViewAttributes$1.$horizontalMargin = dimensionPixelSize;
            VarHandle.storeStoreFence();
            frameLayout.addOnLayoutChangeListener(oplusBrightnessDialog$setViewAttributes$1);
        }
        IBrightnessSliderController iBrightnessSliderControllerCreate = this.toggleSliderFactory.create(getContext(), frameLayout);
        iBrightnessSliderControllerCreate.doInit();
        if (frameLayout != null) {
            frameLayout.addView(iBrightnessSliderControllerCreate.getRootView(), -1, -2);
        }
        this.brightnessController = this.brightnessControllerFactory.create(iBrightnessSliderControllerCreate);
        int i = getResources().getConfiguration().orientation;
        WindowManager windowManager = getWindowManager();
        Integer numValueOf = (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) ? null : Integer.valueOf(defaultDisplay.getWidth());
        if (i != 1) {
            if (i == 2) {
                Intent intent = this.intent;
                Boolean boolValueOf = intent != null ? Boolean.valueOf(intent.getBooleanExtra("android.intent.extra.BRIGHTNESS_DIALOG_IS_FULL_WIDTH", false)) : null;
                if (numValueOf != null && marginLayoutParams != null) {
                    marginLayoutParams.width = (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) ? numValueOf.intValue() : numValueOf.intValue() / 2) - (dimensionPixelSize * 2);
                }
            }
        } else if (numValueOf != null && marginLayoutParams != null) {
            marginLayoutParams.width = numValueOf.intValue() - (dimensionPixelSize * 2);
        }
        if (frameLayout != null) {
            frameLayout.setLayoutParams(marginLayoutParams);
        }
        if (((Boolean) this.shadeInteractor.isQsExpanded().getValue()).booleanValue() || ((Boolean) this.shadeInteractor.isSeparateQsExpanded().getValue()).booleanValue()) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, OpaqueKey$$ExternalSyntheticOutline0.m(this.shadeInteractor.isQsExpanded().getValue(), "isQsExpanded: "), null, 8);
            LogUtil.i$default(LogUtil.TAG_QS, TAG, OpaqueKey$$ExternalSyntheticOutline0.m(this.shadeInteractor.isSeparateQsExpanded().getValue(), "isSeparateQsExpanded: "), null, 8);
            dismiss();
        }
        View viewFindViewById = findViewById(R.id.brightness_mirror_container);
        if (viewFindViewById != null) {
            Flow flowCombineFlows = JavaAdapterKt.combineFlows(this.shadeInteractor.isQsExpanded(), this.shadeInteractor.isSeparateQsExpanded(), new OplusBrightnessDialog$$ExternalSyntheticLambda0());
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            JavaAdapterKt.collectFlow$default(viewFindViewById, flowCombineFlows, anonymousClass2, null, 24);
        }
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        BrightnessController brightnessController = this.brightnessController;
        if (brightnessController != null) {
            brightnessController.registerCallbacks();
        }
        MetricsLogger.visible(getContext(), 220);
        BrightnessController brightnessController2 = this.brightnessController;
        if (brightnessController2 != null) {
            brightnessController2.registerBrightnessObserver();
        }
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        MetricsLogger.hidden(getContext(), 220);
        BrightnessController brightnessController = this.brightnessController;
        if (brightnessController != null) {
            brightnessController.unregisterCallbacks();
        }
        BrightnessController brightnessController2 = this.brightnessController;
        if (brightnessController2 != null) {
            brightnessController2.unregisterBrightnessObserver();
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        super.show();
        Intent intent = this.intent;
        if (intent != null ? intent.getBooleanExtra("android.intent.extra.FROM_BRIGHTNESS_KEY", false) : false) {
            Runnable runnable = this.cancelTimeoutRunnable;
            if (runnable != null) {
                runnable.run();
            }
            int recommendedTimeoutMillis = this.accessibilityMgr.mAccessibilityManager.getRecommendedTimeoutMillis(3000, 4);
            DelayableExecutor delayableExecutor = this.mainExecutor;
            OplusBrightnessDialog$scheduleTimeout$1 oplusBrightnessDialog$scheduleTimeout$1 = new OplusBrightnessDialog$scheduleTimeout$1();
            oplusBrightnessDialog$scheduleTimeout$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.cancelTimeoutRunnable = delayableExecutor.executeDelayed(oplusBrightnessDialog$scheduleTimeout$1, recommendedTimeoutMillis);
        }
    }

    public final void updateIntent(Intent intent) {
        this.intent = intent;
    }
}
