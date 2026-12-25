package com.oplus.systemui.usb;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.hardware.usb.UsbPortStatus;
import android.os.UserHandle;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0;
import com.oplus.systemui.usb.OplusUsbUI;
import com.oplusos.systemui.common.battery.OplusBatteryController;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusUsbUI implements CoreStartable {
    private static final String CAN_CHANGE_POWER_ROLE = "canChangePowerRole";
    private static final String PORT_STATUS = "portStatus";
    private static final String TAG = "OplusUsbUI";
    private static final String USB_PORT_CHANGED = "android.hardware.usb.action.USB_PORT_CHANGED";
    private static final String USB_VDM_DATA = "android.hardware.usb.action.OPLUS_USB_VDM_DATA";
    private static final String VALID_VDM_DATA = "0x44332211";
    private static final String VALID_VDM_DATA_PID = "0x00010007";
    private static final String VALID_VDM_DATA_VID = "0x000022d9";
    private static final String VDM_DATA = "vdmData";
    private final DelayableExecutor bgExecutor;
    private final BroadcastDispatcher broadcastDispatcher;
    private volatile Runnable mCancelRunnable;
    private final Context mContext;
    public volatile long mLastValidVdmDataTime;
    public static final Companion Companion = new Companion();
    private static final ComponentName SERVER_COMPONENT = new ComponentName("com.android.systemui", "com.oplus.systemui.usb.UsbService");
    private static final int[] SCENE_USB_RELATED = {108, AFConstants.ACTION_DEVICE_INTERNAL_CONNECT, 131};
    private final AtomicBoolean mWaitingForVdmData = new AtomicBoolean(false);
    private final AtomicBoolean mReceivedVdmData = new AtomicBoolean(false);
    public final long vdmWaitMs = RangesKt___RangesKt.coerceIn(FeatureOption.INSTANCE.getReverseChargingVdmDelay(), 300L, 1500L);
    private final OplusUsbUI$receiver$1 receiver = new BroadcastReceiver() { // from class: com.oplus.systemui.usb.OplusUsbUI$receiver$1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            OplusUsbUI.AnonymousClass1 anonymousClass1 = new OplusUsbUI.AnonymousClass1(1);
            anonymousClass1.this$0 = intent;
            VarHandle.storeStoreFence();
            LogUtil.i$default(LogUtil.TAG_COMMON, "OplusUsbUI", null, anonymousClass1, 4);
            String action = intent.getAction();
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode != 499242808) {
                    if (iHashCode == 1545922754 && action.equals("android.hardware.usb.action.OPLUS_USB_VDM_DATA")) {
                        FeatureOption.INSTANCE.getClass();
                        if (FeatureOption.isSupportGameBetopJoystick()) {
                            OplusUsbUI.access$handlerUsbVdmData(this.this$0, intent);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (action.equals("android.hardware.usb.action.USB_PORT_CHANGED")) {
                    FeatureOption.INSTANCE.getClass();
                    if (FeatureOption.isSupportReverseCharging()) {
                        Intent intent2 = new Intent();
                        intent2.setComponent(OplusUsbUI.Companion.getSERVER_COMPONENT());
                        Context contextAccess$getCurrentUserContext = OplusUsbUI.access$getCurrentUserContext(this.this$0, context);
                        if (contextAccess$getCurrentUserContext != null) {
                            OplusUsbUI.access$handlerUsbPortChange(this.this$0, contextAccess$getCurrentUserContext, intent, intent2);
                        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            Log.d("SystemUi--Common", "OplusUsbUI-->handlerUsbPortChange userContext is null return");
                        }
                    }
                }
            }
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ComponentName getSERVER_COMPONENT() {
            return OplusUsbUI.SERVER_COMPONENT;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.usb.OplusUsbUI$start$1, reason: invalid class name */
    public final class AnonymousClass1 implements LogUtil.IDebug {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // com.oplusos.systemui.common.util.LogUtil.IDebug
        public final String debugInfo() {
            switch (this.$r8$classId) {
                case 0:
                    return "OplusUsbUI  start  " + ((OplusUsbUI) this.this$0).mContext;
                default:
                    return "receive: " + ((Intent) this.this$0);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r7v5, types: [com.oplus.systemui.usb.OplusUsbUI$receiver$1] */
    public OplusUsbUI(Context context, BroadcastDispatcher broadcastDispatcher, DelayableExecutor delayableExecutor) {
        this.mContext = context;
        this.broadcastDispatcher = broadcastDispatcher;
        this.bgExecutor = delayableExecutor;
    }

    public static final Context access$getCurrentUserContext(OplusUsbUI oplusUsbUI, Context context) {
        try {
            Context contextCreatePackageContextAsUser = context.createPackageContextAsUser(context.getPackageName(), 0, new UserHandle(oplusUsbUI.getCurrentUserId()));
            contextCreatePackageContextAsUser.getClass();
            return contextCreatePackageContextAsUser;
        } catch (PackageManager.NameNotFoundException e) {
            if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                return null;
            }
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("Create package context as user exception: ", e.getMessage(), "OplusUsbUI-->", "SystemUi--Common");
            return null;
        }
    }

    public static final void access$handlerUsbPortChange(OplusUsbUI oplusUsbUI, Context context, Intent intent, Intent intent2) {
        if (context.getUserId() != oplusUsbUI.getCurrentUserId()) {
            OplusUsbUI$checkUserId$1 oplusUsbUI$checkUserId$1 = new OplusUsbUI$checkUserId$1();
            oplusUsbUI$checkUserId$1.$context = context;
            oplusUsbUI$checkUserId$1.this$0 = oplusUsbUI;
            VarHandle.storeStoreFence();
            LogUtil.i$default(LogUtil.TAG_COMMON, TAG, null, oplusUsbUI$checkUserId$1, 4);
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra(CAN_CHANGE_POWER_ROLE, false);
        UsbPortStatus parcelableExtra = intent.getParcelableExtra(PORT_STATUS);
        OplusUsbBackend.getInstance(context).setCanChangePowerRole(booleanExtra);
        boolean z = (parcelableExtra != null ? parcelableExtra.getCurrentDataRole() : 0) == 1;
        boolean z2 = (parcelableExtra != null ? parcelableExtra.getCurrentDataRole() : 0) == 2;
        boolean isServiceRunning = OplusUsbBackend.getInstance(context).getIsServiceRunning();
        boolean z3 = OplusBatteryController.Companion.getInstance().getPlugged() == 1;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("handlerUsbPortChange canChangePowerRole:", " ,isServiceRunning:", "  ,isAcConnected:", booleanExtra, isServiceRunning);
            KeyguardLogger$$ExternalSyntheticOutline0.m(" ,isDataRoleHost:", " ,usbPortStatus:", sbM, z3, z);
            sbM.append(parcelableExtra);
            sbM.append(" ,isDataRoleDevice:");
            sbM.append(z2);
            Log.d("SystemUi--Common", "OplusUsbUI-->".concat(sbM.toString()));
        }
        if (parcelableExtra == null || !parcelableExtra.isConnected()) {
            OplusUsbBackend.getInstance(context).setIsServiceRunning(false);
            OplusUsbBackend oplusUsbBackend = OplusUsbBackend.getInstance(context);
            oplusUsbBackend.mCachedServerIntent = null;
            oplusUsbBackend.mCurrentBlockedValue.set(-1);
            context.stopService(intent2);
            oplusUsbUI.cancelPendingDelay();
            return;
        }
        intent2.putExtra(CAN_CHANGE_POWER_ROLE, booleanExtra);
        intent2.putExtra("currentPowerRole", parcelableExtra.getCurrentPowerRole());
        intent2.putExtra("currentDataRole", parcelableExtra.getCurrentDataRole());
        if (isServiceRunning) {
            intent2.putExtra("updatePowerState", true);
            context.startService(intent2);
            return;
        }
        if (z2 && booleanExtra && !z3) {
            FlavorOneFeatureOption.INSTANCE.getClass();
            if (FlavorOneFeatureOption.isFlavorOneDevice() && FlavorOneFeatureOption.sIsUsbPortSupport) {
                oplusUsbUI.startServiceWithChecks(context, intent2);
                return;
            }
        }
        if (z && booleanExtra && !z3) {
            oplusUsbUI.startServiceWithChecks(context, intent2);
        }
    }

    public static final void access$handlerUsbVdmData(OplusUsbUI oplusUsbUI, Intent intent) {
        String stringExtra = intent.getStringExtra(VDM_DATA);
        boolean z = false;
        if (stringExtra != null && stringExtra.length() != 0 && (StringsKt__StringsKt.contains((CharSequence) stringExtra, (CharSequence) VALID_VDM_DATA, false) || (StringsKt__StringsKt.contains((CharSequence) stringExtra, (CharSequence) VALID_VDM_DATA_PID, false) && StringsKt__StringsKt.contains((CharSequence) stringExtra, (CharSequence) VALID_VDM_DATA_VID, false)))) {
            z = true;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", KeyguardSettingProvider$$ExternalSyntheticOutline0.m("handlerUsbVdmData: vdmData: ", stringExtra, ",isValidVdmData: ", z, "OplusUsbUI-->"));
        }
        if (z) {
            oplusUsbUI.mLastValidVdmDataTime = System.currentTimeMillis();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                long j = oplusUsbUI.mLastValidVdmDataTime;
                boolean z2 = oplusUsbUI.mWaitingForVdmData.get();
                StringBuilder sb = new StringBuilder("handlerUsbVdmData: record valid VDM_DATA time: ");
                sb.append(j);
                sb.append(", isWaitingForVdmData: ");
                sb.append(z2);
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(" ", "OplusUsbUI-->", "SystemUi--Common", sb);
            }
            if (oplusUsbUI.mWaitingForVdmData.get()) {
                oplusUsbUI.mReceivedVdmData.set(true);
                oplusUsbUI.cancelPendingDelay();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCurrentUserId() {
        return ActivityManagerWrapper.getInstance().getCurrentUserId();
    }

    public final void cancelPendingDelay() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "OplusUsbUI-->cancelPendingDelay");
        }
        this.mWaitingForVdmData.set(false);
        this.mReceivedVdmData.set(true);
        Runnable runnable = this.mCancelRunnable;
        if (runnable != null) {
            runnable.run();
        }
        this.mCancelRunnable = null;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, null, anonymousClass1, 4);
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isSupportReverseCharging()) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(USB_PORT_CHANGED);
            if (FeatureOption.isSupportGameBetopJoystick()) {
                intentFilter.addAction(USB_VDM_DATA);
            }
            intentFilter.setPriority(100);
            BroadcastDispatcher.registerReceiver$default(this.broadcastDispatcher, this.receiver, intentFilter, null, UserHandle.ALL, 0, 48);
            OplusUsbBackend.getInstance(this.mContext).setBackgroundExecutor(this.bgExecutor);
        }
    }

    public final void startServiceWithChecks(Context context, Intent intent) {
        if (OplusUsbBackend.getInstance(context).shouldBlockService()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "OplusUsbUI-->startServiceWithChecks: caching service intent, should block");
            }
            OplusUsbBackend.getInstance(context).mCachedServerIntent = intent;
            return;
        }
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isSupportGameBetopJoystick()) {
            OplusUsbBackend.getInstance(context).setIsServiceRunning(true);
            context.startService(intent);
            return;
        }
        if (System.currentTimeMillis() - this.mLastValidVdmDataTime < 300) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "OplusUsbUI-->handleServiceStartWithDelay: recent valid VDM_DATA received, skip start UsbService");
            }
            cancelPendingDelay();
            return;
        }
        this.mReceivedVdmData.set(false);
        this.mWaitingForVdmData.set(true);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "OplusUsbUI-->handleServiceStartWithDelay: start delay to wait for VDM_DATA");
        }
        if (this.mCancelRunnable == null) {
            DelayableExecutor delayableExecutor = this.bgExecutor;
            OplusUsbUI$handleServiceStartWithDelay$3 oplusUsbUI$handleServiceStartWithDelay$3 = new OplusUsbUI$handleServiceStartWithDelay$3();
            oplusUsbUI$handleServiceStartWithDelay$3.this$0 = this;
            oplusUsbUI$handleServiceStartWithDelay$3.$context = context;
            oplusUsbUI$handleServiceStartWithDelay$3.$serverIntent = intent;
            VarHandle.storeStoreFence();
            this.mCancelRunnable = delayableExecutor.executeDelayed(oplusUsbUI$handleServiceStartWithDelay$3, this.vdmWaitMs);
        }
    }
}
