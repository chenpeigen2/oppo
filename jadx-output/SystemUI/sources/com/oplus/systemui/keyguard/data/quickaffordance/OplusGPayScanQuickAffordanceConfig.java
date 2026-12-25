package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.UserManager;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.keyguard.data.quickaffordance.utils.AffordanceUtils;
import com.oplusos.systemui.common.feature.FeatureOption;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusGPayScanQuickAffordanceConfig extends OplusLinkAffordanceConfig {
    private static final String CLASSNAME = "com.google.nbu.paisa.flutter.gpay.app.LauncherActivity";
    public static final Companion Companion = new Companion();
    private static final String GPAY_QR_SCANNER_EXTRA = "some unique action key";
    private static final String GPAY_QR_SCANNER_VALUE = "QR_SCANNER";
    private static final String PKG = "com.google.android.apps.nbu.paisa.user";
    private final Lazy activityStarter;
    private final ActivityStarter.Callback launchCallback;
    private final Flow lockScreenState;
    private final Lazy oplusKeyguardBottomAreaControllerLazy;
    private final StatusBarKeyguardViewManager statusBarKeyguardViewManager;
    private final UserManager userManager;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusGPayScanQuickAffordanceConfig(Context context, Lazy lazy, Lazy lazy2, UserTracker userTracker, StatusBarKeyguardViewManager statusBarKeyguardViewManager, UserManager userManager) {
        super(context);
        this.activityStarter = lazy;
        this.oplusKeyguardBottomAreaControllerLazy = lazy2;
        this.userTracker = userTracker;
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.userManager = userManager;
        this.lockScreenState = FlowKt.combine(childrenModeFlow(), ((OplusKeyguardBottomAreaController) lazy2.get()).updateQuickAffordanceFlow(), ExportAffordanceRusManager.INSTANCE.disabledPackagesFlow(context), new OplusGPayScanQuickAffordanceConfig$lockScreenState$1(this, null));
        OplusGPayScanQuickAffordanceConfig$launchCallback$1 oplusGPayScanQuickAffordanceConfig$launchCallback$1 = new OplusGPayScanQuickAffordanceConfig$launchCallback$1();
        oplusGPayScanQuickAffordanceConfig$launchCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.launchCallback = oplusGPayScanQuickAffordanceConfig$launchCallback$1;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public String getClassName() {
        return CLASSNAME;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public ComponentName getComponentName() {
        return new ComponentName(PKG, CLASSNAME);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public Intent getHandleStartIntent() {
        Intent intent = new Intent("android.intent.action.RUN");
        intent.setComponent(new ComponentName(PKG, CLASSNAME));
        Bundle bundle = new Bundle();
        bundle.putString(GPAY_QR_SCANNER_EXTRA, GPAY_QR_SCANNER_VALUE);
        intent.addFlags(335544320);
        intent.putExtra("StartFromKeyguard", true);
        intent.putExtras(bundle);
        return intent;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public Drawable getIcon() {
        return FpQLHelper.Companion.getInstance(getContext()).getUxIconDrawable(getPackageName(), R.drawable.affordance_google_pay_scan_new, false);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String getKey() {
        return "google_pay_scan";
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Flow getLockScreenState() {
        return this.lockScreenState;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public String getPackageName() {
        return PKG;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public int getPickerIconResourceId() {
        return R.drawable.affordance_google_pay_scan_new;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Object getPickerScreenState(Continuation continuation) {
        if (isAvailable()) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isExpRegion() && !ExportAffordanceRusManager.INSTANCE.isDisabled(getContext(), PKG)) {
                return new KeyguardQuickAffordanceConfig.PickerScreenState.Default(null);
            }
        }
        return KeyguardQuickAffordanceConfig.PickerScreenState.UnavailableOnDevice.INSTANCE;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ View getPreview(Context context) {
        return super.getPreview(context);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public String getTitle() {
        Context context = getContext();
        if (context != null) {
            return context.getString(R.string.fingerprint_ql_google_pay_scan_title);
        }
        return null;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        Intent handleStartIntent = getHandleStartIntent();
        boolean zIsNeedMultiAppChooser = isNeedMultiAppChooser();
        setQuickStartIfNeed(handleStartIntent, zIsNeedMultiAppChooser);
        if (this.userManager.isUserUnlocked(this.userTracker.getUserId())) {
            AffordanceUtils.INSTANCE.setNeedMultiAppChooser(zIsNeedMultiAppChooser);
            ((ActivityStarter) this.activityStarter.get()).startActivity(handleStartIntent, false, this.launchCallback);
        } else {
            AffordanceUtils.startActivityUnlocked(getContext(), (ActivityStarter) this.activityStarter.get(), handleStartIntent, this.userTracker.getUserId());
        }
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        return getContext().getString(R.string.fingerprint_ql_google_pay_scan_title);
    }
}
