package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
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
public final class OplusAlipayCarQuickAffordanceConfig extends OplusLinkAffordanceConfig {
    private static final String ALIPAY_TRAFFIC_DEEPLINK = "alipays://platformapi/startapp?appId=200011235&chInfo=ch_oppo_left&sceneCode=KF_DYW04&shareUserId=2088731036052261&partnerId=ch_oppo_left&pikshemo=YES";
    public static final Companion Companion = new Companion();
    private static final String PKG_ALIPAY = "com.eg.android.AlipayGphone";
    private static final String QUICK_FUNCTION_FAKE_CLASSNAME_ALIPAY_SCAN = "qf.fake.className.fp_ql_setting_alipay_traffic";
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

    public OplusAlipayCarQuickAffordanceConfig(Context context, Lazy lazy, Lazy lazy2, UserTracker userTracker, StatusBarKeyguardViewManager statusBarKeyguardViewManager, UserManager userManager) {
        super(context);
        this.activityStarter = lazy;
        this.oplusKeyguardBottomAreaControllerLazy = lazy2;
        this.userTracker = userTracker;
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.userManager = userManager;
        this.lockScreenState = FlowKt.combine(childrenModeFlow(), ((OplusKeyguardBottomAreaController) lazy2.get()).updateQuickAffordanceFlow(), new OplusAlipayCarQuickAffordanceConfig$lockScreenState$1(this, null));
        OplusAlipayCarQuickAffordanceConfig$launchCallback$1 oplusAlipayCarQuickAffordanceConfig$launchCallback$1 = new OplusAlipayCarQuickAffordanceConfig$launchCallback$1();
        oplusAlipayCarQuickAffordanceConfig$launchCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.launchCallback = oplusAlipayCarQuickAffordanceConfig$launchCallback$1;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public String getClassName() {
        return "qf.fake.className.fp_ql_setting_alipay_traffic";
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public ComponentName getComponentName() {
        return new ComponentName("com.eg.android.AlipayGphone", "qf.fake.className.fp_ql_setting_alipay_traffic");
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public Intent getHandleStartIntent() {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(ALIPAY_TRAFFIC_DEEPLINK));
        intent.setPackage("com.eg.android.AlipayGphone");
        intent.addFlags(270532608);
        intent.putExtra("StartFromKeyguard", true);
        return intent;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public Drawable getIcon() {
        return FpQLHelper.Companion.getInstance(getContext()).getUxIconDrawable(getPackageName(), R.drawable.affordance_alipay_car_new, false);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String getKey() {
        return "alipay_car";
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Flow getLockScreenState() {
        return this.lockScreenState;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public String getPackageName() {
        return "com.eg.android.AlipayGphone";
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public int getPickerIconResourceId() {
        return R.drawable.affordance_alipay_car_new;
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
            return context.getString(R.string.fingerprint_ql_alipay_by_car_title);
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
        return getContext().getString(R.string.fingerprint_ql_alipay_by_car_title);
    }
}
