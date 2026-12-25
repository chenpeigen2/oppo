package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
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
public final class OplusWeChatScanQuickAffordanceConfig extends OplusLinkAffordanceConfig {
    public static final Companion Companion = new Companion();
    private static final String PKG_WECHAT = "com.tencent.mm";
    private static final String QUICK_FUNCTION_FAKE_CLASSNAME_WECHAT_SCAN = "qf.fake.className.fp_ql_setting_wechat_scan";
    private static final String TAG = "OplusWeChatCarQuickAffordanceConfig";
    private static final String WECHAT_EXTRA_KEY = "LauncherUI.From.Scaner.Shortcut";
    private static final String WECHAT_SCAN_ACTION = "com.tencent.mm.action.BIZSHORTCUT";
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

    public OplusWeChatScanQuickAffordanceConfig(Context context, Lazy lazy, Lazy lazy2, UserTracker userTracker, StatusBarKeyguardViewManager statusBarKeyguardViewManager, UserManager userManager) {
        super(context);
        this.activityStarter = lazy;
        this.oplusKeyguardBottomAreaControllerLazy = lazy2;
        this.userTracker = userTracker;
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.userManager = userManager;
        this.lockScreenState = FlowKt.combine(childrenModeFlow(), ((OplusKeyguardBottomAreaController) lazy2.get()).updateQuickAffordanceFlow(), new OplusWeChatScanQuickAffordanceConfig$lockScreenState$1(this, null));
        OplusWeChatScanQuickAffordanceConfig$launchCallback$1 oplusWeChatScanQuickAffordanceConfig$launchCallback$1 = new OplusWeChatScanQuickAffordanceConfig$launchCallback$1();
        oplusWeChatScanQuickAffordanceConfig$launchCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.launchCallback = oplusWeChatScanQuickAffordanceConfig$launchCallback$1;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public String getClassName() {
        return "qf.fake.className.fp_ql_setting_wechat_scan";
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public ComponentName getComponentName() {
        return new ComponentName(PKG_WECHAT, "qf.fake.className.fp_ql_setting_wechat_scan");
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public Intent getHandleStartIntent() {
        Intent intent = new Intent();
        intent.setAction(WECHAT_SCAN_ACTION);
        intent.addFlags(67108864);
        intent.putExtra(WECHAT_EXTRA_KEY, true);
        intent.putExtra("StartFromKeyguard", true);
        return intent;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public Drawable getIcon() {
        return FpQLHelper.Companion.getInstance(getContext()).getUxIconDrawable(getPackageName(), R.drawable.affordance_wechat_scan_new, false);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String getKey() {
        return "wechat_bizshortcut";
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Flow getLockScreenState() {
        return this.lockScreenState;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public String getPackageName() {
        return PKG_WECHAT;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public int getPickerIconResourceId() {
        return R.drawable.affordance_wechat_scan_new;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Object getPickerScreenState(Continuation continuation) {
        if (isAvailable()) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isExpRegion()) {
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
            return context.getString(R.string.fingerprint_ql_wechat_scan_title);
        }
        return null;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        Intent handleStartIntent = getHandleStartIntent();
        if (this.userManager.isUserUnlocked(this.userTracker.getUserId())) {
            AffordanceUtils.INSTANCE.setNeedMultiAppChooser(isNeedMultiAppChooser());
            ((ActivityStarter) this.activityStarter.get()).startActivity(handleStartIntent, false, this.launchCallback);
        } else {
            AffordanceUtils.startActivityUnlocked(getContext(), (ActivityStarter) this.activityStarter.get(), handleStartIntent, this.userTracker.getUserId());
        }
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        String string;
        Context context = getContext();
        return (context == null || (string = context.getString(R.string.fingerprint_ql_wechat_scan_title)) == null) ? "" : string;
    }
}
