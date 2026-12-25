package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.telecom.TelecomManager;
import android.view.View;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPhoneQuickAffordanceConfig extends OplusLinkAffordanceConfig {
    public static final Companion Companion = new Companion();
    private static final Intent PHONE_INTENT = new Intent("android.intent.action.DIAL");
    public static final String PKG_PHONE = "com.android.contacts";
    public static final String PKG_PHONE_CLASSNAME = "com.android.contacts.DialtactsActivityAlias";
    public static final String TAG = "OplusPhoneQuickAffordanceConfig";
    private final Lazy activityStarter;
    private final Lazy keyguardViewMediator;
    private final ActivityStarter.Callback launchPhoneCallback;
    private final Flow lockScreenState;
    private final Lazy oplusKeyguardBottomAreaControllerLazy;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final Intent getPHONE_INTENT() {
            return OplusPhoneQuickAffordanceConfig.PHONE_INTENT;
        }
    }

    public OplusPhoneQuickAffordanceConfig(Context context, Lazy lazy, UserTracker userTracker, Lazy lazy2, Lazy lazy3) {
        super(context);
        this.activityStarter = lazy;
        this.userTracker = userTracker;
        this.oplusKeyguardBottomAreaControllerLazy = lazy2;
        this.keyguardViewMediator = lazy3;
        this.lockScreenState = FlowKt.combine(childrenModeFlow(), ((OplusKeyguardBottomAreaController) lazy2.get()).updateQuickAffordanceFlow(), new OplusPhoneQuickAffordanceConfig$lockScreenState$1(this, null));
        OplusPhoneQuickAffordanceConfig$launchPhoneCallback$1 oplusPhoneQuickAffordanceConfig$launchPhoneCallback$1 = new OplusPhoneQuickAffordanceConfig$launchPhoneCallback$1();
        oplusPhoneQuickAffordanceConfig$launchPhoneCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.launchPhoneCallback = oplusPhoneQuickAffordanceConfig$launchPhoneCallback$1;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public String getClassName() {
        return PKG_PHONE_CLASSNAME;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String getKey() {
        return "dail";
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Flow getLockScreenState() {
        return this.lockScreenState;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public String getPackageName() {
        return PKG_PHONE;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public int getPickerIconResourceId() {
        return R.drawable.affordance_dial_new;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ Object getPickerScreenState(Continuation continuation) {
        return super.getPickerScreenState(continuation);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public View getPreview(Context context) {
        return null;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        TelecomManager telecomManager = (TelecomManager) getContext().getSystemService("telecom");
        if (telecomManager.isInCall()) {
            OplusPhoneQuickAffordanceConfig$launchPhone$1 oplusPhoneQuickAffordanceConfig$launchPhone$1 = new OplusPhoneQuickAffordanceConfig$launchPhone$1();
            oplusPhoneQuickAffordanceConfig$launchPhone$1.$tm = telecomManager;
            VarHandle.storeStoreFence();
            AsyncTask.execute(oplusPhoneQuickAffordanceConfig$launchPhone$1);
        } else {
            Intent intent = PHONE_INTENT;
            intent.setPackage(telecomManager.getDefaultDialerPackage());
            ((ActivityStarter) Dependency.sDependency.getDependencyInner(ActivityStarter.class)).startActivity(intent, false, this.launchPhoneCallback);
        }
        if (((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).mStatusBarKeyguardViewManager.isSecure() && !((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mCanDismissLockScreen) {
            KgdLogUtil.i(TAG, "refreshByAssist");
            ((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).refreshByAssist();
        }
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        return getContext().getString(R.string.default_app_dialer_and_incall);
    }
}
