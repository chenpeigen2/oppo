package com.oplus.systemui.separate;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Parcelable;
import android.os.UserHandle;
import android.permission.PermissionManager;
import android.safetycenter.SafetyCenterManager;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.appops.AppOpsController;
import com.android.systemui.appops.AppOpsControllerImpl;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.qs.QSPrivary;
import com.android.systemui.privacy.AbstractOngoingPrivacyChip;
import com.android.systemui.privacy.PrivacyDialogController;
import com.android.systemui.privacy.PrivacyDialogControllerV2;
import com.android.systemui.privacy.PrivacyDialogDelegate;
import com.android.systemui.privacy.PrivacyItemController;
import com.android.systemui.privacy.PrivacyType;
import com.android.systemui.settings.UserTracker;
import com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController;
import com.oplus.systemui.qs.anim.OplusQSActivityStarter;
import com.oplus.systemui.scenario.host.api.data.repository.ScenarioAssistantRepository;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusSeparateQSPrivacyManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusSeparateQSPrivacyManager";
    private final Lazy activityStarter;
    private final AppOpsController appOpsController;
    private final View.OnAttachStateChangeListener attachStateChangeListener;
    private final Executor backgroundExecutor;
    private final BroadcastDispatcher broadcastDispatcher;
    private final Context context;
    private final FeatureFlags featureFlags;
    private String lastPrivacyPackageName;
    private final Lazy oplusActivityStarter;
    private final Lazy oplusQSPrivacyDialogController;
    private final PackageManager packageManager;
    private final PermissionManager permissionManager;
    private final PrivacyItemController.Callback picCallback;
    private final AbstractOngoingPrivacyChip privacyChip;
    private final PrivacyDialogController privacyDialogController;
    private final PrivacyDialogControllerV2 privacyDialogController2;
    private final PrivacyItemController privacyItemController;
    private QSPrivary.QSPrivacyInfo qsPrivacyInfo;
    private final CopyOnWriteArrayList<QSPrivary.CallBack> qsPrivaryCallBacks = new CopyOnWriteArrayList<>();
    private QSPrivaryImpl qsPrivaryImpl;
    public boolean safetyCenterEnabled;
    private final SafetyCenterManager safetyCenterManager;
    private final OplusSeparateQSPrivacyManager$safetyCenterReceiver$1 safetyCenterReceiver;
    private final ScenarioAssistantRepository scenarioRepository;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.separate.OplusSeparateQSPrivacyManager$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusSeparateQSPrivacyManager this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    OplusSeparateQSPrivacyManager oplusSeparateQSPrivacyManager = this.this$0;
                    oplusSeparateQSPrivacyManager.safetyCenterEnabled = oplusSeparateQSPrivacyManager.safetyCenterManager.isSafetyCenterEnabled();
                    break;
                default:
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.this$0.permGroupUsage());
                    Intent intent = new Intent("android.intent.action.VIEW_SAFETY_CENTER_QS");
                    intent.putParcelableArrayListExtra("android.permission.extra.PERMISSION_USAGES", arrayList);
                    intent.setFlags(268435456);
                    OplusSeparateQSPrivacyManager.access$handleStartActivity(this.this$0, intent);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class QSPrivaryImpl implements QSPrivary {
        private final Context context;

        public QSPrivaryImpl(Context context) {
            this.context = context;
        }

        @Override // com.android.systemui.plugins.qs.QSPrivary
        public void addCallBack(QSPrivary.CallBack callBack) {
            OplusSeparateQSPrivacyManager oplusSeparateQSPrivacyManager = OplusSeparateQSPrivacyManager.this;
            oplusSeparateQSPrivacyManager.qsPrivaryCallBacks.add(callBack);
            QSPrivary.QSPrivacyInfo qSPrivacyInfo = oplusSeparateQSPrivacyManager.qsPrivacyInfo;
            if (qSPrivacyInfo != null) {
                callBack.onPrivacyItemsChanged(this.context, qSPrivacyInfo);
            }
        }

        public final Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.qs.QSPrivary
        public CharSequence getFinalText(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
            String string = (charSequence2 == null || charSequence3 == null) ? charSequence2 != null ? this.context.getString(R.string.ongoing_privacy_dialog_attribution_label, charSequence2) : charSequence3 != null ? this.context.getString(R.string.ongoing_privacy_dialog_attribution_text, charSequence3) : null : this.context.getString(R.string.ongoing_privacy_dialog_attribution_proxy_label, charSequence2, charSequence3);
            return string != null ? TextUtils.concat(charSequence, " ", string) : charSequence;
        }

        @Override // com.android.systemui.plugins.qs.QSPrivary
        public String getManageBtnText() {
            return this.context.getString(R.string.privacy_dialog_manage_service);
        }

        @Override // com.android.systemui.plugins.qs.QSPrivary
        public List<QSPrivary.QSPrivacyElement> getPrivacyElementList() {
            List<PrivacyDialogDelegate.PrivacyElement> list = OplusSeparateQSPrivacyManager.this.getList();
            ArrayList arrayList = new ArrayList();
            for (PrivacyDialogDelegate.PrivacyElement privacyElement : list) {
                arrayList.add(new QSPrivary.QSPrivacyElement(privacyElement.getPackageName(), privacyElement.getUserId(), privacyElement.getApplicationName(), privacyElement.getPermGroupName(), privacyElement.getNavigationIntent(), privacyElement.getAttributionTag(), privacyElement.getAttributionLabel(), privacyElement.getProxyLabel(), privacyElement.getActive()));
            }
            LogUtil.i$default(LogUtil.TAG_QS, OplusSeparateQSPrivacyManager.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(arrayList.size(), "getPrivacyElementList size: "), null, 8);
            return arrayList;
        }

        @Override // com.android.systemui.plugins.qs.QSPrivary
        public boolean getSafetyCenterEnabled() {
            return OplusSeparateQSPrivacyManager.this.safetyCenterEnabled;
        }

        @Override // com.android.systemui.plugins.qs.QSPrivary
        public Flow getScenarioPreviewInfo() {
            StateFlow scenarioInfo = OplusSeparateQSPrivacyManager.this.scenarioRepository.getScenarioInfo();
            OplusSeparateQSPrivacyManager$QSPrivaryImpl$getScenarioPreviewInfo$$inlined$map$1 oplusSeparateQSPrivacyManager$QSPrivaryImpl$getScenarioPreviewInfo$$inlined$map$1 = new OplusSeparateQSPrivacyManager$QSPrivaryImpl$getScenarioPreviewInfo$$inlined$map$1();
            oplusSeparateQSPrivacyManager$QSPrivaryImpl$getScenarioPreviewInfo$$inlined$map$1.$this_unsafeTransform$inlined = scenarioInfo;
            VarHandle.storeStoreFence();
            return FlowKt.distinctUntilChanged(oplusSeparateQSPrivacyManager$QSPrivaryImpl$getScenarioPreviewInfo$$inlined$map$1);
        }

        @Override // com.android.systemui.plugins.qs.QSPrivary
        public String getUsageText(QSPrivary.QSPrivacyElement qSPrivacyElement) {
            String string;
            if (qSPrivacyElement.getAttributionLabel() == null && qSPrivacyElement.getProxyLabel() == null) {
                string = this.context.getString(qSPrivacyElement.getActive() ? R.string.privacy_dialog_active_app_usage : R.string.privacy_dialog_recent_app_usage, qSPrivacyElement.getApplicationName());
            } else if (qSPrivacyElement.getAttributionLabel() == null || qSPrivacyElement.getProxyLabel() == null) {
                int i = qSPrivacyElement.getActive() ? R.string.privacy_dialog_active_app_usage_1 : R.string.privacy_dialog_recent_app_usage_1;
                Context context = this.context;
                CharSequence applicationName = qSPrivacyElement.getApplicationName();
                CharSequence attributionLabel = qSPrivacyElement.getAttributionLabel();
                if (attributionLabel == null) {
                    attributionLabel = qSPrivacyElement.getProxyLabel();
                }
                string = context.getString(i, applicationName, attributionLabel);
            } else {
                string = this.context.getString(qSPrivacyElement.getActive() ? R.string.privacy_dialog_active_app_usage_2 : R.string.privacy_dialog_recent_app_usage_2, qSPrivacyElement.getApplicationName(), qSPrivacyElement.getAttributionLabel(), qSPrivacyElement.getProxyLabel());
            }
            string.getClass();
            return string;
        }

        @Override // com.android.systemui.plugins.qs.QSPrivary
        public final boolean isFeatureFlagsEnable() {
            return OplusSeparateQSPrivacyManager.this.featureFlags.isEnabled(Flags.ENABLE_NEW_PRIVACY_DIALOG);
        }

        @Override // com.android.systemui.plugins.qs.QSPrivary
        public String permGroupToPrivacyType(String str) {
            int iHashCode = str.hashCode();
            return iHashCode != -1140935117 ? iHashCode != 828638019 ? (iHashCode == 1581272376 && str.equals("android.permission-group.MICROPHONE")) ? PrivacyType.TYPE_MICROPHONE.getName(this.context) : "" : !str.equals("android.permission-group.LOCATION") ? "" : PrivacyType.TYPE_LOCATION.getName(this.context) : str.equals("android.permission-group.CAMERA") ? PrivacyType.TYPE_CAMERA.getName(this.context) : "";
        }

        @Override // com.android.systemui.plugins.qs.QSPrivary
        public void removeCallBack(QSPrivary.CallBack callBack) {
            OplusSeparateQSPrivacyManager.this.qsPrivaryCallBacks.remove(callBack);
        }

        @Override // com.android.systemui.plugins.qs.QSPrivary
        public void showDialog(View view) {
            boolean safetyCenterEnabled = getSafetyCenterEnabled();
            OplusSeparateQSPrivacyManager oplusSeparateQSPrivacyManager = OplusSeparateQSPrivacyManager.this;
            if (!safetyCenterEnabled) {
                ((OplusQSPrivacyDialogController) oplusSeparateQSPrivacyManager.oplusQSPrivacyDialogController.get()).showDialog(view);
            } else if (isFeatureFlagsEnable()) {
                ((OplusQSPrivacyDialogController) oplusSeparateQSPrivacyManager.oplusQSPrivacyDialogController.get()).showDialog(view);
            } else {
                showSafetyCenter();
            }
        }

        @Override // com.android.systemui.plugins.qs.QSPrivary
        public final void showPrivacyDialog() {
            OplusSeparateQSPrivacyManager.this.privacyDialogController.showDialog(this.context);
        }

        @Override // com.android.systemui.plugins.qs.QSPrivary
        public final void showSafetyCenter() {
            OplusSeparateQSPrivacyManager oplusSeparateQSPrivacyManager = OplusSeparateQSPrivacyManager.this;
            Executor executor = oplusSeparateQSPrivacyManager.backgroundExecutor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
            anonymousClass1.this$0 = oplusSeparateQSPrivacyManager;
            VarHandle.storeStoreFence();
            executor.execute(anonymousClass1);
        }

        @Override // com.android.systemui.plugins.qs.QSPrivary
        public final void showV2PrivacyDialog() {
            PrivacyDialogControllerV2 privacyDialogControllerV2 = OplusSeparateQSPrivacyManager.this.privacyDialogController2;
            Context context = this.context;
            PrivacyDialogControllerV2.Companion companion = PrivacyDialogControllerV2.Companion;
            privacyDialogControllerV2.showDialog(context, null);
        }

        @Override // com.android.systemui.plugins.qs.QSPrivary
        public void startActivity(String str, int i, Intent intent, View view) {
            LogUtil.i$default(LogUtil.TAG_QS, OplusSeparateQSPrivacyManager.TAG, "startActivity navigationIntent = " + intent, null, 8);
            OplusSeparateQSPrivacyManager.access$handleStartActivity(OplusSeparateQSPrivacyManager.this, str, i, intent, view);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [android.content.BroadcastReceiver, com.oplus.systemui.separate.OplusSeparateQSPrivacyManager$safetyCenterReceiver$1] */
    public OplusSeparateQSPrivacyManager(Context context, PermissionManager permissionManager, PackageManager packageManager, PrivacyItemController privacyItemController, UserTracker userTracker, Executor executor, AppOpsController appOpsController, Lazy lazy, Lazy lazy2, SafetyCenterManager safetyCenterManager, BroadcastDispatcher broadcastDispatcher, FeatureFlags featureFlags, PrivacyDialogController privacyDialogController, PrivacyDialogControllerV2 privacyDialogControllerV2, Lazy lazy3, AbstractOngoingPrivacyChip abstractOngoingPrivacyChip, ScenarioAssistantRepository scenarioAssistantRepository) {
        this.context = context;
        this.permissionManager = permissionManager;
        this.packageManager = packageManager;
        this.privacyItemController = privacyItemController;
        this.userTracker = userTracker;
        this.backgroundExecutor = executor;
        this.appOpsController = appOpsController;
        this.activityStarter = lazy;
        this.oplusActivityStarter = lazy2;
        this.safetyCenterManager = safetyCenterManager;
        this.broadcastDispatcher = broadcastDispatcher;
        this.featureFlags = featureFlags;
        this.privacyDialogController = privacyDialogController;
        this.privacyDialogController2 = privacyDialogControllerV2;
        this.oplusQSPrivacyDialogController = lazy3;
        this.privacyChip = abstractOngoingPrivacyChip;
        this.scenarioRepository = scenarioAssistantRepository;
        OplusSeparateQSPrivacyManager$picCallback$1 oplusSeparateQSPrivacyManager$picCallback$1 = new OplusSeparateQSPrivacyManager$picCallback$1();
        oplusSeparateQSPrivacyManager$picCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.picCallback = oplusSeparateQSPrivacyManager$picCallback$1;
        ?? r2 = new BroadcastReceiver() { // from class: com.oplus.systemui.separate.OplusSeparateQSPrivacyManager$safetyCenterReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                OplusSeparateQSPrivacyManager oplusSeparateQSPrivacyManager = this.this$0;
                oplusSeparateQSPrivacyManager.safetyCenterEnabled = oplusSeparateQSPrivacyManager.safetyCenterManager.isSafetyCenterEnabled();
            }
        };
        this.safetyCenterReceiver = r2;
        OplusSeparateQSPrivacyManager$attachStateChangeListener$1 oplusSeparateQSPrivacyManager$attachStateChangeListener$1 = new OplusSeparateQSPrivacyManager$attachStateChangeListener$1();
        oplusSeparateQSPrivacyManager$attachStateChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.attachStateChangeListener = oplusSeparateQSPrivacyManager$attachStateChangeListener$1;
        privacyItemController.addCallback(oplusSeparateQSPrivacyManager$picCallback$1);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
        if (abstractOngoingPrivacyChip.isAttachedToWindow()) {
            BroadcastDispatcher.registerReceiver$default(broadcastDispatcher, r2, new IntentFilter("android.safetycenter.action.SAFETY_CENTER_ENABLED_CHANGED"), executor, null, 0, 56);
        }
        abstractOngoingPrivacyChip.addOnAttachStateChangeListener(oplusSeparateQSPrivacyManager$attachStateChangeListener$1);
    }

    public static final void access$handleStartActivity(OplusSeparateQSPrivacyManager oplusSeparateQSPrivacyManager, String str, int i, Intent intent, View view) {
        if (intent == null) {
            intent = oplusSeparateQSPrivacyManager.getDefaultManageAppPermissionsIntent(str, i);
        }
        if (view != null) {
            ((OplusQSActivityStarter) oplusSeparateQSPrivacyManager.oplusActivityStarter.get()).onAnimationButtonClicked(view, intent, OplusQSActivityStarter.QSTransitionAnimator.QUICKENTRANCE);
        } else {
            ((ActivityStarter) oplusSeparateQSPrivacyManager.activityStarter.get()).startActivity(intent, true);
        }
    }

    public final QSPrivary bindQSPrivary() {
        if (this.qsPrivaryImpl == null) {
            this.qsPrivaryImpl = new QSPrivaryImpl(this.context);
        }
        return this.qsPrivaryImpl;
    }

    public final View.OnAttachStateChangeListener getAttachStateChangeListener() {
        return this.attachStateChangeListener;
    }

    public final Intent getDefaultManageAppPermissionsIntent(String str, int i) {
        Intent intent = new Intent("android.intent.action.MANAGE_APP_PERMISSIONS");
        intent.putExtra("android.intent.extra.PACKAGE_NAME", str);
        intent.putExtra("android.intent.extra.USER", UserHandle.of(i));
        return intent;
    }

    public final CharSequence getLabelForPackage(int i, String str) {
        try {
            CharSequence charSequenceLoadLabel = this.packageManager.getApplicationInfoAsUser(str, 0, UserHandle.getUserId(i)).loadLabel(this.packageManager);
            charSequenceLoadLabel.getClass();
            return charSequenceLoadLabel;
        } catch (PackageManager.NameNotFoundException unused) {
            MotionLayout$$ExternalSyntheticOutline0.m("Label not found for: ", str, TAG);
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.android.systemui.privacy.PrivacyDialogDelegate.PrivacyElement> getList() {
        /*
            Method dump skipped, instructions count: 645
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.separate.OplusSeparateQSPrivacyManager.getList():java.util.List");
    }

    public final List permGroupUsage() {
        return this.permissionManager.getIndicatorAppOpUsageData(((AppOpsControllerImpl) this.appOpsController).mMicMuted);
    }

    public static final void access$handleStartActivity(OplusSeparateQSPrivacyManager oplusSeparateQSPrivacyManager, Intent intent) {
        ((ActivityStarter) oplusSeparateQSPrivacyManager.activityStarter.get()).startActivity(intent, true);
    }
}
