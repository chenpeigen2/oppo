package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.os.AsyncTask;
import android.telecom.TelecomManager;
import android.view.View;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.keyguard.OplusPreviewInflater;
import com.oplus.systemui.keyguard.domain.quickaffordance.util.AppInfoUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusAssistantQuickAffordanceConfig extends OplusStartButtonAffordanceConfig {
    private static final String KEY_ASSISTANT = "assistant";
    private static final String TAG = "OplusAssistantQuickAffordanceConfig";
    private final Lazy activityStarter;
    private String assistant;
    private final ContentObserver assistantObserver;
    public final boolean isRegistered;
    private final Lazy keyguardViewMediator;
    private final kotlin.Lazy launchPhoneCallback$delegate;
    private final Flow lockScreenState;
    public boolean mLeftIsVoiceAssist;
    public final boolean onTriggeredWithKeyguardExit;
    private final Lazy oplusKeyguardBottomAreaControllerLazy;
    public static final Companion Companion = new Companion();
    private static final Intent PHONE_INTENT = new Intent("android.intent.action.DIAL");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusAssistantQuickAffordanceConfig(final Context context, Lazy lazy, Lazy lazy2, Lazy lazy3) {
        super(context);
        this.activityStarter = lazy;
        this.oplusKeyguardBottomAreaControllerLazy = lazy2;
        this.keyguardViewMediator = lazy3;
        MultiUserContentHelper.Companion companion = MultiUserContentHelper.Companion;
        this.assistant = companion.getSecureStringValue(context, KEY_ASSISTANT);
        ContentObserver contentObserver = new ContentObserver() { // from class: com.oplus.systemui.keyguard.data.quickaffordance.OplusAssistantQuickAffordanceConfig$assistantObserver$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null);
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                this.this$0.assistant = MultiUserContentHelper.Companion.getSecureStringValue(context, "assistant");
                KeyguardVFXController$$ExternalSyntheticOutline0.m("onChange assistant: ", this.this$0.assistant, "OplusAssistantQuickAffordanceConfig");
            }
        };
        this.assistantObserver = contentObserver;
        Flow[] flowArr = {((OplusKeyguardBottomAreaController) lazy2.get()).updateQuickAffordanceFlow()};
        OplusAssistantQuickAffordanceConfig$special$$inlined$combine$1 oplusAssistantQuickAffordanceConfig$special$$inlined$combine$1 = new OplusAssistantQuickAffordanceConfig$special$$inlined$combine$1();
        oplusAssistantQuickAffordanceConfig$special$$inlined$combine$1.$flows$inlined = flowArr;
        oplusAssistantQuickAffordanceConfig$special$$inlined$combine$1.this$0 = this;
        oplusAssistantQuickAffordanceConfig$special$$inlined$combine$1.$context$inlined = context;
        VarHandle.storeStoreFence();
        this.lockScreenState = oplusAssistantQuickAffordanceConfig$special$$inlined$combine$1;
        this.onTriggeredWithKeyguardExit = true;
        if (!this.isRegistered) {
            companion.registerForUserSwitch(getContext(), companion.getSecureUri(KEY_ASSISTANT), false, contentObserver, -1);
            this.isRegistered = true;
        }
        OplusAssistantQuickAffordanceConfig$$ExternalSyntheticLambda0 oplusAssistantQuickAffordanceConfig$$ExternalSyntheticLambda0 = new OplusAssistantQuickAffordanceConfig$$ExternalSyntheticLambda0();
        oplusAssistantQuickAffordanceConfig$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.launchPhoneCallback$delegate = LazyKt__LazyJVMKt.lazy(oplusAssistantQuickAffordanceConfig$$ExternalSyntheticLambda0);
    }

    public static final boolean access$isPhoneVisible(OplusAssistantQuickAffordanceConfig oplusAssistantQuickAffordanceConfig) {
        PackageManager packageManager = oplusAssistantQuickAffordanceConfig.getContext().getPackageManager();
        return packageManager.hasSystemFeature("android.hardware.telephony") && packageManager.resolveActivity(PHONE_INTENT, 0) != null;
    }

    private final ActivityStarter.Callback getLaunchPhoneCallback() {
        return (ActivityStarter.Callback) this.launchPhoneCallback$delegate.getValue();
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String getKey() {
        return KEY_ASSISTANT;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Flow getLockScreenState() {
        return this.lockScreenState;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public boolean getOnTriggeredWithKeyguardExit() {
        return this.onTriggeredWithKeyguardExit;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public int getPickerIconResourceId() {
        return AppInfoUtil.isSystemApp(getContext()) ? R.drawable.affordance_digital_assistant_new : R.drawable.affordance_assistant_new;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ Object getPickerScreenState(Continuation continuation) {
        return super.getPickerScreenState(continuation);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public View getPreview(Context context) {
        if (this.mLeftIsVoiceAssist) {
            return OplusPreviewInflater.Companion.getInstance(context).inflateVoiceAssitPreview(((AssistManager) Dependency.sDependency.getDependencyInner(AssistManager.class)).getVoiceInteractorComponentName());
        }
        return null;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        onTriggeredWithKeyguardExist();
        if (this.mLeftIsVoiceAssist) {
            OplusAssistantQuickAffordanceConfig$launchVoiceAssist$runnable$1 oplusAssistantQuickAffordanceConfig$launchVoiceAssist$runnable$1 = OplusAssistantQuickAffordanceConfig$launchVoiceAssist$runnable$1.INSTANCE;
            if (((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mCanDismissLockScreen) {
                ((ActivityStarter) this.activityStarter.get()).executeRunnableDismissingKeyguard(oplusAssistantQuickAffordanceConfig$launchVoiceAssist$runnable$1, null, false, false, true);
            } else {
                ((Executor) Dependency.sDependency.getDependencyInner(Dependency.BACKGROUND_EXECUTOR)).execute(oplusAssistantQuickAffordanceConfig$launchVoiceAssist$runnable$1);
            }
        } else {
            TelecomManager telecomManager = (TelecomManager) getContext().getSystemService("telecom");
            if (telecomManager.isInCall()) {
                OplusAssistantQuickAffordanceConfig$launchPhone$1 oplusAssistantQuickAffordanceConfig$launchPhone$1 = new OplusAssistantQuickAffordanceConfig$launchPhone$1();
                oplusAssistantQuickAffordanceConfig$launchPhone$1.$tm = telecomManager;
                VarHandle.storeStoreFence();
                AsyncTask.execute(oplusAssistantQuickAffordanceConfig$launchPhone$1);
            } else {
                ((ActivityStarter) Dependency.sDependency.getDependencyInner(ActivityStarter.class)).startActivity(PHONE_INTENT, false, getLaunchPhoneCallback());
            }
            if (((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).mStatusBarKeyguardViewManager.isSecure()) {
                KgdLogUtil.i(TAG, "refreshByAssist");
                ((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).refreshByAssist();
            }
        }
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        return getContext().getString(R.string.affordance_settings_assistant);
    }
}
