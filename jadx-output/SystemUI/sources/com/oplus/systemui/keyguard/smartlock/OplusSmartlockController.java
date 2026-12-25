package com.oplus.systemui.keyguard.smartlock;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.UserHandle;
import android.provider.Settings;
import android.text.TextUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.oplus.channel.client.data.Action;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.smartlock.ISmartLockCallback;
import com.oplusos.systemui.smartlock.ISmartLockInterface;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSmartlockController {
    public static final String CMD_GRANT_TRUST = "grant_trust";
    public static final String CMD_REVOKE_TRUST = "revoke_trust";
    public static final Companion Companion = new Companion();
    private static final String FUNCTION_STATUS_ACTIVE = "active";
    private static final String FUNCTION_STATUS_STOP = "stop";
    private static final String KEY_ENABLE_TRUST_AGENT_FINISHED = "key_enable_trust_agent_finished";
    public static final String REQUEST_TRUST_AGENT_CMD = "request_trust_agent_cmd";
    private static final String SHARED_PREFERENCES_NAME = "sp_smart_lock_mediator";
    private static final String SMART_LOCK_CLASS_NAME = "com.oplus.systemui.keyguard.smartlock.SmartLockTrustAgentService";
    private static final String SMART_LOCK_ENABLE = "smart_lock_enable";
    private static final String SMART_LOCK_PKG_NAME = "com.android.systemui";
    private static final String SMART_LOCK_SERVICE_ACTION = "com.oplus.smartlcok.SMART_LOCK";
    private static final String SMART_LOCK_TYPE_DEVICE = "trust_device";
    private static final String SMART_LOCK_TYPE_ON_BODY = "on_body";
    private static final String SMART_LOCK_TYPE_PLACE = "trust_place";
    private static final String TAG = "OplusSmartlockController";
    private static volatile OplusSmartlockController instance;
    public volatile boolean isSmartLockEnable;
    private final KeyguardUpdateMonitorCallback mCallback;
    private final ServiceConnection mConnection;
    private final Context mContext;
    private final Runnable mDelayRevokeTrustRunnable;
    public boolean mIsSmartLockTrust;
    private KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    private final ScreenLifecycle.Observer mScreenLifecycle;
    private final ISmartLockCallback mSmartLockCallback;
    private ISmartLockInterface mSmartlockService;
    private final ContentObserver mSmartlockSwitchObserver;
    private final Runnable mStartSmartlockServiceRunnable;
    private final Runnable mStopSmartlockServiceRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusSmartlockController getInstance(Context context) {
            OplusSmartlockController oplusSmartlockController;
            OplusSmartlockController oplusSmartlockController2 = OplusSmartlockController.instance;
            if (oplusSmartlockController2 != null) {
                return oplusSmartlockController2;
            }
            synchronized (OplusSmartlockController.class) {
                oplusSmartlockController = OplusSmartlockController.instance;
                if (oplusSmartlockController == null) {
                    oplusSmartlockController = new OplusSmartlockController(context.getApplicationContext());
                    OplusSmartlockController.instance = oplusSmartlockController;
                }
            }
            return oplusSmartlockController;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.smartlock.OplusSmartlockController$initialize$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusSmartlockController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0.mKeyguardUpdateMonitor;
                    if (keyguardUpdateMonitor != null) {
                        keyguardUpdateMonitor.registerCallback(this.this$0.mCallback);
                        break;
                    }
                    break;
                case 1:
                    try {
                        Intent intent = new Intent(this.this$0.mContext, (Class<?>) SmartLockTrustAgentService.class);
                        intent.putExtra(OplusSmartlockController.REQUEST_TRUST_AGENT_CMD, OplusSmartlockController.CMD_REVOKE_TRUST);
                        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
                        KgdLogUtil.i(OplusSmartlockController.TAG, "mDelayRevokeTrustRunnable startServiceAsUser, userId: " + currentUser);
                        this.this$0.mContext.startServiceAsUser(intent, new UserHandle(currentUser));
                        break;
                    } catch (SecurityException e) {
                        OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("startServiceAsUser SecurityException, ", e.getMessage(), OplusSmartlockController.TAG);
                        return;
                    }
                case 2:
                    if (this.this$0.mSmartlockService == null) {
                        Intent intent2 = new Intent();
                        intent2.setAction(OplusSmartlockController.SMART_LOCK_SERVICE_ACTION);
                        String string = this.this$0.mContext.getApplicationContext().getString(R.string.smartlock_package);
                        if (TextUtils.isEmpty(string)) {
                            KgdLogUtil.w(OplusSmartlockController.TAG, "Start service,packageName is empty,return.");
                            break;
                        } else {
                            intent2.setPackage(string);
                            try {
                                this.this$0.mContext.bindServiceAsUser(intent2, this.this$0.mConnection, 513, new UserHandle(KeyguardUpdateMonitor.getCurrentUser()));
                            } catch (Exception e2) {
                                KgdLogUtil.w(OplusSmartlockController.TAG, "mStartSmartlockServiceRunnable Exception = " + e2.getMessage());
                            }
                        }
                    }
                    if (this.this$0.mSmartlockService == null) {
                        KgdLogUtil.w(OplusSmartlockController.TAG, "mStartSmartlockServiceRunnable run end, mSmartlockService is null!");
                        break;
                    } else {
                        ISmartLockInterface iSmartLockInterface = this.this$0.mSmartlockService;
                        OplusLockIconView$$ExternalSyntheticOutline0.m(iSmartLockInterface != null ? iSmartLockInterface.hashCode() : 0, "mStartSmartlockServiceRunnable run end, mSmartlockService.hashCode() = ", OplusSmartlockController.TAG);
                        break;
                    }
                default:
                    if (this.this$0.mSmartlockService != null) {
                        ISmartLockInterface iSmartLockInterface2 = this.this$0.mSmartlockService;
                        KgdLogUtil.w(OplusSmartlockController.TAG, "mStopPictorialServiceiRunnable run begin mSmartlockService.hashCode() = " + (iSmartLockInterface2 != null ? iSmartLockInterface2.hashCode() : 0));
                    } else {
                        KgdLogUtil.i(OplusSmartlockController.TAG, "mStopPictorialServiceiRunnable run begin mSmartlockService is null!");
                    }
                    if (this.this$0.mSmartlockService != null) {
                        Intent intent3 = new Intent();
                        intent3.setAction(OplusSmartlockController.SMART_LOCK_SERVICE_ACTION);
                        String string2 = this.this$0.mContext.getApplicationContext().getString(R.string.smartlock_package);
                        if (!TextUtils.isEmpty(string2)) {
                            intent3.setPackage(string2);
                            this.this$0.mSmartlockService = null;
                            this.this$0.mContext.unbindService(this.this$0.mConnection);
                            this.this$0.mContext.stopService(intent3);
                            break;
                        } else {
                            KgdLogUtil.w(OplusSmartlockController.TAG, "Stop service,packageName is empty,return.");
                            break;
                        }
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.smartlock.OplusSmartlockController$requestTrustAgent$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC20771 implements Runnable {
        public /* synthetic */ String $cmd;
        public /* synthetic */ OplusSmartlockController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            if (companion.getWorkHandler().hasCallbacks(this.this$0.mDelayRevokeTrustRunnable)) {
                companion.getWorkHandler().removeCallbacks(this.this$0.mDelayRevokeTrustRunnable);
            }
            try {
                Intent intent = new Intent(this.this$0.mContext, (Class<?>) SmartLockTrustAgentService.class);
                intent.putExtra(OplusSmartlockController.REQUEST_TRUST_AGENT_CMD, this.$cmd);
                int currentUser = KeyguardUpdateMonitor.getCurrentUser();
                KgdLogUtil.i(OplusSmartlockController.TAG, "startServiceAsUser, userId: " + currentUser);
                this.this$0.mContext.startServiceAsUser(intent, new UserHandle(currentUser));
            } catch (SecurityException e) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("startServiceAsUser SecurityException, ", e.getMessage(), OplusSmartlockController.TAG);
            }
        }
    }

    public OplusSmartlockController(Context context) {
        this.mContext = context;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStartSmartlockServiceRunnable = anonymousClass1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(3);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStopSmartlockServiceRunnable = anonymousClass12;
        AnonymousClass1 anonymousClass13 = new AnonymousClass1(1);
        anonymousClass13.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDelayRevokeTrustRunnable = anonymousClass13;
        OplusSmartlockController$mCallback$1 oplusSmartlockController$mCallback$1 = new OplusSmartlockController$mCallback$1();
        oplusSmartlockController$mCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = oplusSmartlockController$mCallback$1;
        OplusSmartlockController$mScreenLifecycle$1 oplusSmartlockController$mScreenLifecycle$1 = new OplusSmartlockController$mScreenLifecycle$1();
        oplusSmartlockController$mScreenLifecycle$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mScreenLifecycle = oplusSmartlockController$mScreenLifecycle$1;
        final Handler handler = new Handler(Looper.getMainLooper());
        this.mSmartlockSwitchObserver = new ContentObserver(handler) { // from class: com.oplus.systemui.keyguard.smartlock.OplusSmartlockController$mSmartlockSwitchObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                this.this$0.handleUpdateSmartLockState();
                this.this$0.openConnection();
                KgdLogUtil.i("OplusSmartlockController", "onChange, currentUser = " + KeyguardUpdateMonitor.getCurrentUser() + " , mIsSmartLockEnable = " + this.this$0.isSmartLockEnable);
            }
        };
        this.mSmartLockCallback = new ISmartLockCallback.Stub() { // from class: com.oplus.systemui.keyguard.smartlock.OplusSmartlockController$mSmartLockCallback$1
            @Override // com.oplusos.systemui.smartlock.ISmartLockCallback.Stub, android.os.IInterface
            public IBinder asBinder() {
                return this;
            }

            @Override // com.oplusos.systemui.smartlock.ISmartLockCallback
            public void process(int i, String str) {
                if (i != 256 || (!"active".equals(str) && !Action.LIFE_CIRCLE_VALUE_STOP.equals(str))) {
                    this.this$0.getClass();
                    String str2 = i != 1 ? i != 16 ? i != 256 ? null : "trust_place" : "trust_device" : "on_body";
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    KeyguardStatistic.sendEventData(this.this$0.mContext, "smartlock_status", OplusSmartlockController$mSmartLockCallback$1$$ExternalSyntheticOutline0.m(str2, str));
                    return;
                }
                KgdLogUtil.i("OplusSmartlockController", "receive trust place state changed. updateSmartlockTrustState.");
                boolean zEquals = TextUtils.equals("active", str);
                OplusSmartlockController oplusSmartlockController = this.this$0;
                if (zEquals != oplusSmartlockController.mIsSmartLockTrust) {
                    oplusSmartlockController.mIsSmartLockTrust = zEquals;
                }
            }
        };
        OplusSmartlockController$mConnection$1 oplusSmartlockController$mConnection$1 = new OplusSmartlockController$mConnection$1();
        oplusSmartlockController$mConnection$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConnection = oplusSmartlockController$mConnection$1;
    }

    public static final void access$bindService(OplusSmartlockController oplusSmartlockController) {
        oplusSmartlockController.mContext.getContentResolver().registerContentObserver(Settings.Secure.getUriFor(SMART_LOCK_ENABLE), false, oplusSmartlockController.mSmartlockSwitchObserver, KeyguardUpdateMonitor.getCurrentUser());
        oplusSmartlockController.handleUpdateSmartLockState();
        oplusSmartlockController.openConnection();
    }

    public static final void access$enableTrustAgent(OplusSmartlockController oplusSmartlockController, boolean z) {
        KgdLogUtil.i(TAG, "enableTrustAgent(" + z + ")");
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        OplusSmartlockController$enableTrustAgent$1 oplusSmartlockController$enableTrustAgent$1 = new OplusSmartlockController$enableTrustAgent$1();
        oplusSmartlockController$enableTrustAgent$1.this$0 = oplusSmartlockController;
        oplusSmartlockController$enableTrustAgent$1.$forceUpdate = z;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(oplusSmartlockController$enableTrustAgent$1);
    }

    public static final void access$unbindService(OplusSmartlockController oplusSmartlockController) {
        oplusSmartlockController.mContext.getContentResolver().unregisterContentObserver(oplusSmartlockController.mSmartlockSwitchObserver);
        KgdLogUtil.i(TAG, "closeConnection begin");
        if (oplusSmartlockController.mSmartlockService != null) {
            KgdLogUtil.i(TAG, "now mStopSmartlockServiceRunnable = " + oplusSmartlockController.mStopSmartlockServiceRunnable);
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            boolean zHasSameTaskInWorkLooper = companion.hasSameTaskInWorkLooper(oplusSmartlockController.mStopSmartlockServiceRunnable);
            Runnable runnable = oplusSmartlockController.mStopSmartlockServiceRunnable;
            if (zHasSameTaskInWorkLooper) {
                KgdLogUtil.i(TAG, "stopProviderService ThreadUtil already has the task mStopPictorialServiceiRunnable = " + runnable);
            } else {
                companion.runOnWorkThread(runnable);
            }
        } else {
            KgdLogUtil.w(TAG, "closeConnection mSmartlockService = null");
        }
        KgdLogUtil.i(TAG, "closeConnection end");
    }

    private final int getActiveMode() {
        int smartLockMode = 0;
        try {
            ISmartLockInterface iSmartLockInterface = this.mSmartlockService;
            if (iSmartLockInterface != null) {
                smartLockMode = iSmartLockInterface.getSmartLockMode();
            }
        } catch (Exception e) {
            KgdLogUtil.w(TAG, "getActiveMode Exception = " + e.getMessage());
        }
        OplusLockIconView$$ExternalSyntheticOutline0.m(smartLockMode, "getActiveMode, mode = ", TAG);
        return smartLockMode;
    }

    public static final OplusSmartlockController getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public final void checkSmartLockActiveState() {
        if ((this.mSmartlockService == null || !this.isSmartLockEnable) && !this.mIsSmartLockTrust) {
            return;
        }
        if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardVerifyManager().isStrongAuthTimeOut(KeyguardUpdateMonitor.getCurrentUser())) {
            if (this.mIsSmartLockTrust) {
                KgdLogUtil.i(TAG, "checkSmartLockActiveState, isStrongAuthTimeOut, check false.");
                requestTrustAgent(CMD_REVOKE_TRUST);
                return;
            }
            return;
        }
        ISmartLockInterface iSmartLockInterface = this.mSmartlockService;
        boolean zIsSmartLockActiveMode = false;
        if (iSmartLockInterface != null) {
            try {
                zIsSmartLockActiveMode = iSmartLockInterface.isSmartLockActiveMode();
                if (zIsSmartLockActiveMode) {
                    requestTrustAgent(CMD_GRANT_TRUST);
                } else {
                    requestTrustAgent(CMD_REVOKE_TRUST);
                }
            } catch (Exception e) {
                KgdLogUtil.e(TAG, "isSmartLockActiveMode Exception = ", e);
            }
        } else {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
            if (keyguardUpdateMonitor != null && keyguardUpdateMonitor.getUserHasTrust(KeyguardUpdateMonitor.getCurrentUser())) {
                requestTrustAgent(CMD_REVOKE_TRUST);
            }
        }
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("checkSmartLockActiveState, isActive = ", TAG, zIsSmartLockActiveMode);
        if (zIsSmartLockActiveMode != this.mIsSmartLockTrust) {
            this.mIsSmartLockTrust = zIsSmartLockActiveMode;
        }
    }

    public final void handleUpdateSmartLockState() {
        this.isSmartLockEnable = Settings.Secure.getIntForUser(this.mContext.getContentResolver(), SMART_LOCK_ENABLE, 0, KeyguardUpdateMonitor.getCurrentUser()) == 1;
    }

    public void initialize(KeyguardUpdateMonitor keyguardUpdateMonitor) {
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.mKeyguardUpdateMonitor;
            if (keyguardUpdateMonitor2 != null) {
                keyguardUpdateMonitor2.registerCallback(this.mCallback);
                return;
            }
            return;
        }
        Handler mainHandler = SystemUIThreadUtil.getMainHandler();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        mainHandler.post(anonymousClass1);
    }

    public final void keyguardStateChange(boolean z) {
        if (z) {
            notifySmartLock(65537);
            checkSmartLockActiveState();
            return;
        }
        notifySmartLock(androidx.car.app.model.Action.TYPE_APP_ICON);
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor == null || !keyguardUpdateMonitor.getUserHasTrust(KeyguardUpdateMonitor.getCurrentUser())) {
            openConnection();
            return;
        }
        int activeMode = getActiveMode();
        String str = activeMode != 1 ? activeMode != 16 ? activeMode != 256 ? null : SMART_LOCK_TYPE_PLACE : SMART_LOCK_TYPE_DEVICE : SMART_LOCK_TYPE_ON_BODY;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        KeyguardStatistic.sendEventData(this.mContext, "smartlock_unlock", OplusSmartlockController$mSmartLockCallback$1$$ExternalSyntheticOutline0.m("smartlock_mode", str));
    }

    public final void notifySmartLock(int i) {
        try {
            ISmartLockInterface iSmartLockInterface = this.mSmartlockService;
            if (iSmartLockInterface != null) {
                iSmartLockInterface.notifySmartLock(i);
            }
        } catch (Exception e) {
            KgdLogUtil.w(TAG, "notifySmartLock Exception = " + e.getMessage());
        }
    }

    public final void openConnection() {
        if (!this.isSmartLockEnable) {
            KgdLogUtil.i(TAG, "smart lock not enable");
            return;
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor != null) {
            if (!keyguardUpdateMonitor.mUserManager.isUserUnlocked(KeyguardUpdateMonitor.getCurrentUser())) {
                KgdLogUtil.i(TAG, "user locked, unable to start service");
                return;
            }
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor2 != null && !keyguardUpdateMonitor2.mDeviceProvisioned) {
            KgdLogUtil.i(TAG, "have not gone through the setup wizard, unable to start service");
            return;
        }
        if (KeyguardUtils.Companion.isSystemFbeMode(this.mContext)) {
            KgdLogUtil.i(TAG, "fbe mode, unable to start service");
            return;
        }
        if (this.mSmartlockService == null) {
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            boolean zHasSameTaskInWorkLooper = companion.hasSameTaskInWorkLooper(this.mStartSmartlockServiceRunnable);
            Runnable runnable = this.mStartSmartlockServiceRunnable;
            if (!zHasSameTaskInWorkLooper) {
                companion.runOnWorkThread(runnable);
                return;
            }
            KgdLogUtil.i(TAG, "ThreadUtil already has the task mStartSmartlockServiceRunnable = " + runnable);
        }
    }

    public final void requestTrustAgent(String str) {
        KeyguardFeatureOption keyguardFeatureOption = KeyguardFeatureOption.INSTANCE;
        keyguardFeatureOption.getClass();
        KgdLogUtil.i(TAG, "requestTrustAgent: " + str + ", isSupportSmartLock: " + KeyguardFeatureOption.isSupportSmartLock);
        keyguardFeatureOption.getClass();
        if (KeyguardFeatureOption.isSupportSmartLock) {
            Handler workHandler = KeyguardThreadUtil.Companion.getWorkHandler();
            RunnableC20771 runnableC20771 = new RunnableC20771();
            runnableC20771.this$0 = this;
            runnableC20771.$cmd = str;
            VarHandle.storeStoreFence();
            workHandler.post(runnableC20771);
        }
    }

    public final void requestTrustAgentDelay(String str, Runnable runnable, long j) {
        KeyguardFeatureOption keyguardFeatureOption = KeyguardFeatureOption.INSTANCE;
        keyguardFeatureOption.getClass();
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("requestTrustAgent: ", str, ", isSupportSmartLock: ", KeyguardFeatureOption.isSupportSmartLock, ", delay: ");
        sbM.append(j);
        KgdLogUtil.i(TAG, sbM.toString());
        keyguardFeatureOption.getClass();
        if (KeyguardFeatureOption.isSupportSmartLock) {
            KeyguardThreadUtil.Companion.getWorkHandler().postDelayed(runnable, j);
        }
    }
}
