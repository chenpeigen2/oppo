package com.oplus.keyguard.security.view;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.UserHandle;
import android.telephony.OplusOSTelephonyManager;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.euicc.EuiccManager;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.settingslib.metadata.UtilsKt$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputView;
import com.oplus.keyguard.security.widget.EditInputWidget;
import com.oplus.systemui.keyguard.telephony.SimStateHelper;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusKeyguardSimInputViewController extends OplusKeyguardPinBaseInputViewController {
    public static final String ACTION_DISABLE_ESIM = "com.android.keyguard.disable_esim";
    public static final String ACTION_DISMISS_PHONE_ESIM_DIALOG = "com.android.systemui.keyguard.dismiss_phone_esim_dialog";
    public static final Companion Companion = new Companion();
    public static final String LINE_BREAKS = "\n";
    public static final String OPLUS_COMPONENT_SAFE = "oplus.permission.OPLUS_COMPONENT_SAFE";
    public static final String PERMISSION_SELF = "com.android.systemui.permission.SELF";
    public static final String PHONE_PKGNAME = "com.android.phone";
    public static final String SIM = "SIM";
    private static final String TAG = "OplusKeyguardSimInputViewController";
    private final TextView disableEsimButton;
    private final EuiccManager euiccManager;
    public volatile boolean isChecking;
    public final boolean isMultiSimEnable;
    private final ImageView kgdSecurityOk;
    private final BroadcastReceiver mReceiver;
    public boolean mReceiverRegistered;
    private final EditInputWidget simEditInputWidget;
    private final Lazy simStateHelper$delegate;
    public int slotId;
    public int subId;
    private SubscriptionManager subscriptionManager;
    private final TextWatcher textWatcher;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class CheckSimThread extends Thread {
        private final String checkPin;
        private final String checkPuk;
        public final int checkSlotId;
        public final int checkSubId;
        private final OplusOSTelephonyManager mTelephonyManager;

        public CheckSimThread(String str, String str2, int i, int i2) {
            this.checkPin = str;
            this.checkPuk = str2;
            this.checkSubId = i;
            this.checkSlotId = i2;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                StringBuilder sbM = FontRequest$$ExternalSyntheticOutline0.m(getName(), ", checkPin=", str, ", checkPuk=", str2);
                sbM.append(", checkSubId=");
                sbM.append(i);
                sbM.append(", checkSlotId=");
                sbM.append(i2);
                Log.d("SystemUi--Keyguard", "OplusKeyguardSimInputViewController-->".concat(sbM.toString()));
            }
            this.mTelephonyManager = OplusOSTelephonyManager.getDefault(OplusKeyguardSimInputViewController.this.getContext());
        }

        public final String getCheckPin() {
            return this.checkPin;
        }

        public final String getCheckPuk() {
            return this.checkPuk;
        }

        public final int getCheckSlotId() {
            return this.checkSlotId;
        }

        public final int getCheckSubId() {
            return this.checkSubId;
        }

        public final OplusOSTelephonyManager getMTelephonyManager() {
            return this.mTelephonyManager;
        }

        public abstract void onSimCheckResponse(int i, boolean z);

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            super.run();
            int[] iArrSupplySimCheckResult = supplySimCheckResult();
            if (iArrSupplySimCheckResult == null) {
                iArrSupplySimCheckResult = new int[]{-1, -1};
            }
            boolean z = iArrSupplySimCheckResult[0] == 0;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                StringBuilder sb = new StringBuilder("OplusKeyguardSimInputViewController-->");
                String str = this.checkPin;
                Integer numValueOf = str != null ? Integer.valueOf(str.hashCode()) : null;
                String str2 = this.checkPuk;
                Integer numValueOf2 = str2 != null ? Integer.valueOf(str2.hashCode()) : null;
                int i = this.checkSubId;
                int i2 = this.checkSlotId;
                int i3 = iArrSupplySimCheckResult[1];
                StringBuilder sb2 = new StringBuilder("CheckSimThread run, pin=");
                sb2.append(numValueOf);
                sb2.append(", puk=");
                sb2.append(numValueOf2);
                sb2.append(", subId=");
                RectList$$ExternalSyntheticOutline0.m(i, i2, ", slotId=", ", result=", sb2);
                sb2.append(z);
                sb2.append(", remain=");
                sb2.append(i3);
                sb.append(sb2.toString());
                Log.d("SystemUi--Keyguard", sb.toString());
            }
            View view = OplusKeyguardSimInputViewController.this.mView;
            OplusKeyguardSimInputViewController$CheckSimThread$run$2 oplusKeyguardSimInputViewController$CheckSimThread$run$2 = new OplusKeyguardSimInputViewController$CheckSimThread$run$2();
            oplusKeyguardSimInputViewController$CheckSimThread$run$2.this$0 = this;
            oplusKeyguardSimInputViewController$CheckSimThread$run$2.$isSuccess = z;
            oplusKeyguardSimInputViewController$CheckSimThread$run$2.$result = iArrSupplySimCheckResult;
            VarHandle.storeStoreFence();
            view.post(oplusKeyguardSimInputViewController$CheckSimThread$run$2);
        }

        public abstract int[] supplySimCheckResult();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$onViewAttached$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusKeyguardSimInputViewController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.getKeyguardSecurityCallback().userActivity();
                    this.this$0.checkSimPikOrPuk();
                    break;
                default:
                    OplusKeyguardSimInputViewController oplusKeyguardSimInputViewController = this.this$0;
                    if (CustomizeFeatureOption.sIsSupportEsimCard) {
                        oplusKeyguardSimInputViewController.getContext().sendBroadcast(UtilsKt$$ExternalSyntheticOutline0.m(OplusKeyguardSimInputViewController.ACTION_DISMISS_PHONE_ESIM_DIALOG, OplusKeyguardSimInputViewController.PHONE_PKGNAME), "oplus.permission.OPLUS_COMPONENT_SAFE");
                    }
                    OplusKeyguardSimInputViewController.access$disableEsim(this.this$0);
                    break;
            }
        }
    }

    public OplusKeyguardSimInputViewController(OplusKeyguardSimInputView oplusKeyguardSimInputView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3, dagger.Lazy lazy4, dagger.Lazy lazy5, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(oplusKeyguardSimInputView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonController, factory, lazy, lazy2, lazy3, lazy4, lazy5, featureFlags, selectedUserInteractor, bouncerHapticPlayer);
        SimStateHelper.Companion.getClass();
        boolean z = SimStateHelper.isMultiSimEnable;
        this.isMultiSimEnable = z;
        this.slotId = z ? -1 : 0;
        this.subId = -1;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        OplusKeyguardSimInputViewController$$ExternalSyntheticLambda1 oplusKeyguardSimInputViewController$$ExternalSyntheticLambda1 = new OplusKeyguardSimInputViewController$$ExternalSyntheticLambda1();
        oplusKeyguardSimInputViewController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.simStateHelper$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) oplusKeyguardSimInputViewController$$ExternalSyntheticLambda1);
        Object systemService = getContext().getSystemService("euicc");
        this.euiccManager = systemService instanceof EuiccManager ? (EuiccManager) systemService : null;
        this.disableEsimButton = (TextView) oplusKeyguardSimInputView.findViewById(R.id.keyguard_disable_esim_button);
        this.kgdSecurityOk = oplusKeyguardSimInputView.getKgdSecurityOk();
        this.simEditInputWidget = oplusKeyguardSimInputView.getMEditInputWidget();
        Object systemService2 = getContext().getSystemService("telephony_subscription_service");
        this.subscriptionManager = systemService2 instanceof SubscriptionManager ? (SubscriptionManager) systemService2 : null;
        OplusKeyguardSimInputViewController$textWatcher$1 oplusKeyguardSimInputViewController$textWatcher$1 = new OplusKeyguardSimInputViewController$textWatcher$1();
        oplusKeyguardSimInputViewController$textWatcher$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.textWatcher = oplusKeyguardSimInputViewController$textWatcher$1;
        this.mReceiver = new BroadcastReceiver() { // from class: com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$mReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                if ("com.android.keyguard.disable_esim".equals(intent.getAction())) {
                    int resultCode = getResultCode();
                    int intExtra = intent.getIntExtra("android.telephony.euicc.extra.EMBEDDED_SUBSCRIPTION_DETAILED_CODE", 0);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "OplusKeyguardSimInputViewController-->".concat(MutableVectorKt$$ExternalSyntheticOutline0.m("disabling esim, result code = ", resultCode, intExtra, ", detailed code = ", ",")));
                    }
                    if (resultCode != 0) {
                        ((OplusKeyguardSimInputView) this.this$0.mView).showAlertDialog();
                    }
                }
            }
        };
    }

    public static final void access$disableEsim(OplusKeyguardSimInputViewController oplusKeyguardSimInputViewController) {
        if (CustomizeFeatureOption.sIsSupportEsimCard) {
            if (oplusKeyguardSimInputViewController.euiccManager == null) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusKeyguardSimInputViewController-->switchToSubscription() skip, euiccManager is null");
                    return;
                }
                return;
            }
            if (oplusKeyguardSimInputViewController.subId == -1) {
                oplusKeyguardSimInputViewController.updateSubAndSlotId();
            }
            int i = oplusKeyguardSimInputViewController.subId;
            int i2 = oplusKeyguardSimInputViewController.slotId;
            Intent intent = new Intent("com.android.keyguard.disable_esim");
            intent.setPackage(oplusKeyguardSimInputViewController.getContext().getPackageName());
            PendingIntent broadcastAsUser = PendingIntent.getBroadcastAsUser(oplusKeyguardSimInputViewController.getContext(), 0, intent, 201326592, UserHandle.SYSTEM);
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            OplusKeyguardSimInputViewController$switchToSubscription$2 oplusKeyguardSimInputViewController$switchToSubscription$2 = new OplusKeyguardSimInputViewController$switchToSubscription$2();
            oplusKeyguardSimInputViewController$switchToSubscription$2.this$0 = oplusKeyguardSimInputViewController;
            oplusKeyguardSimInputViewController$switchToSubscription$2.$lockedSubId = i;
            oplusKeyguardSimInputViewController$switchToSubscription$2.$lockedSlotId = i2;
            oplusKeyguardSimInputViewController$switchToSubscription$2.$callbackIntent = broadcastAsUser;
            VarHandle.storeStoreFence();
            companion.runOnWorkThread(oplusKeyguardSimInputViewController$switchToSubscription$2);
        }
    }

    public static final SubscriptionInfo access$resolveLockedEsimSubInfo(OplusKeyguardSimInputViewController oplusKeyguardSimInputViewController, int i, int i2) {
        SubscriptionInfo activeSubscriptionInfoForSimSlotIndex;
        SubscriptionManager subscriptionManager = oplusKeyguardSimInputViewController.subscriptionManager;
        Object obj = null;
        if (subscriptionManager == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        SubscriptionInfo activeSubscriptionInfo = subscriptionManager.getActiveSubscriptionInfo(i);
        if (activeSubscriptionInfo != null) {
            arrayList.add(activeSubscriptionInfo);
        }
        if (i2 != -1 && (activeSubscriptionInfoForSimSlotIndex = subscriptionManager.getActiveSubscriptionInfoForSimSlotIndex(i2)) != null) {
            arrayList.add(activeSubscriptionInfoForSimSlotIndex);
        }
        List<SubscriptionInfo> activeSubscriptionInfoList = subscriptionManager.getActiveSubscriptionInfoList();
        if (activeSubscriptionInfoList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : activeSubscriptionInfoList) {
                if (((SubscriptionInfo) obj2).isEmbedded()) {
                    arrayList2.add(obj2);
                }
            }
            arrayList.addAll(arrayList2);
        }
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            Object obj3 = arrayList.get(i3);
            i3++;
            if (((SubscriptionInfo) obj3).isEmbedded()) {
                obj = obj3;
                break;
            }
        }
        return (SubscriptionInfo) obj;
    }

    public static boolean isExpSingleCard() {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isSupportOnlySingleCard()) {
            return false;
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        return !KeyguardFeatureOption.isSupportPukCodeShow;
    }

    public abstract void checkSimPikOrPuk();

    public abstract String getHeadingMessage(int i);

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public int getInitialMessageResId() {
        return 0;
    }

    public abstract String getRemainMessage(int i);

    public final SimStateHelper getSimStateHelper() {
        return (SimStateHelper) this.simStateHelper$delegate.getValue();
    }

    public final int getSlotId() {
        return this.slotId;
    }

    public final int getSubId() {
        return this.subId;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController
    public final boolean isAutoConfirmation() {
        return false;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public final void onPause() {
        super.onPause();
        ((OplusKeyguardSimInputView) this.mView).dismissUnlockDialog();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController, com.android.keyguard.KeyguardInputViewController
    public void onResume(int i) {
        super.onResume(i);
        updateSubAndSlotId();
        ((OplusKeyguardAbsKeyInputView) this.mView).setPasswordEntryEnabled(true, false);
        updateMessage();
        updateEsimButtonVisibility();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputViewController, com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        super.onViewAttached();
        ImageView imageView = this.kgdSecurityOk;
        if (imageView != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            imageView.setOnClickListener(anonymousClass1);
        }
        EditInputWidget editInputWidget = this.simEditInputWidget;
        if (editInputWidget != null) {
            editInputWidget.addTextChangedListener(this.textWatcher);
        }
        updateSubAndSlotId();
        updateEsimButtonVisibility();
        if (!CustomizeFeatureOption.sIsSupportEsimCard || this.mReceiverRegistered) {
            return;
        }
        getContext().registerReceiver(this.mReceiver, new IntentFilter("com.android.keyguard.disable_esim"), "com.android.systemui.permission.SELF", null, 2);
        this.mReceiverRegistered = true;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        super.onViewDetached();
        EditInputWidget editInputWidget = this.simEditInputWidget;
        if (editInputWidget != null) {
            editInputWidget.removeTextChangedListener(this.textWatcher);
        }
        if (this.mReceiverRegistered) {
            try {
                getContext().unregisterReceiver(this.mReceiver);
            } catch (IllegalArgumentException e) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusKeyguardSimInputViewController-->".concat("onViewDetached(), receiver is not registered: " + e));
                }
            }
            this.mReceiverRegistered = false;
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public final void reset() throws Resources.NotFoundException {
        displayDefaultSecurityMessage(false);
        updateSubAndSlotId();
        OplusKeyguardAbsKeyInputView oplusKeyguardAbsKeyInputView = (OplusKeyguardAbsKeyInputView) this.mView;
        OplusKeyguardAbsKeyInputView.Companion companion = OplusKeyguardAbsKeyInputView.Companion;
        oplusKeyguardAbsKeyInputView.setPasswordEntryEnabled(true, false);
        updateMessage();
        ((OplusKeyguardSimInputView) this.mView).dismissUnlockDialog();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputViewController, com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController
    public final void resetState$1() {
        super.resetState$1();
        ((OplusKeyguardAbsKeyInputView) this.mView).setPasswordEntryEnabled(true, false);
    }

    public final void setChecking(boolean z) {
        this.isChecking = z;
    }

    public final void setMessage(String str) {
        KeyguardMessageAreaController messageAreaController = getMessageAreaController();
        if (messageAreaController != null) {
            messageAreaController.setOplusBouncerMessage(2, str, false);
        }
    }

    public final void setSlotId(int i) {
        this.slotId = i;
    }

    public final void setSubId(int i) {
        this.subId = i;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController
    public final boolean shouldLockout(long j) {
        return false;
    }

    public final void updateEsimButtonVisibility() {
        if (!CustomizeFeatureOption.sIsSupportEsimCard || ((getSecurityMode() != KeyguardSecurityModel.SecurityMode.SimPin && getSecurityMode() != KeyguardSecurityModel.SecurityMode.SimPuk) || !getSimStateHelper().isEsimLockedBySlot(this.slotId))) {
            TextView textView = this.disableEsimButton;
            if (textView != null) {
                textView.setOnClickListener(null);
            }
            TextView textView2 = this.disableEsimButton;
            if (textView2 != null) {
                textView2.setVisibility(4);
                return;
            }
            return;
        }
        TextView textView3 = this.disableEsimButton;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        TextView textView4 = this.disableEsimButton;
        if (textView4 != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            textView4.setOnClickListener(anonymousClass1);
        }
    }

    public abstract void updateMessage();

    public final void updateSubAndSlotId() {
        int i = 1;
        if (this.isMultiSimEnable) {
            int[] simPinLockedIds = getSecurityMode() == KeyguardSecurityModel.SecurityMode.SimPin ? getSimStateHelper().getSimPinLockedIds() : getSimStateHelper().getSimPukLockedIds();
            if (simPinLockedIds != null) {
                if (!(simPinLockedIds.length == 0)) {
                    this.slotId = simPinLockedIds[0];
                    this.subId = simPinLockedIds[1];
                }
            }
        } else {
            SimStateHelper simStateHelper = getSimStateHelper();
            simStateHelper.getClass();
            int[] subId = SubscriptionManager.getSubId(0);
            if (subId != null && subId.length != 0 && (simStateHelper.getSimState(subId[0]) == 2 || simStateHelper.getSimState(subId[0]) == 3)) {
                i = subId[0];
            }
            this.subId = i;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("updateSubAndSlotId(), sub=", this.subId, this.slotId, ", slot=", "OplusKeyguardSimInputViewController-->"));
        }
    }
}
