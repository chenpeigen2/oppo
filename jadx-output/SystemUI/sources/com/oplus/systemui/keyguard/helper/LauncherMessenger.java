package com.oplus.systemui.keyguard.helper;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.wm.shell.transition.Transitions;
import com.oplus.uifirst.OplusUIFirstManager;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LauncherMessenger implements Handler.Callback {
    public static final Companion Companion = new Companion();
    public static final String KEY_BIG_CLOCK_POSITION_PARAMS = "keyguardBigClockPositionParams";
    public static final String KEY_CLOCK_LOCATION = "clockLocation";
    public static final String KEY_CLOCK_SIZE = "clockSize";
    public static final String KEY_COLOR = "color";
    public static final String KEY_END_TO = "endTo";
    public static final String KEY_ERROR_CODE = "error_code";
    public static final String KEY_EVENT_ID = "EventID";
    public static final String KEY_FOLLOW_HAND_PROGRESS = "followHandProgress";
    public static final String KEY_ICON_SIZE_UX = "iconSizeUx";
    public static final String KEY_IS_SUPPORT_ONESHOT = "isSupportOneShot";
    public static final String KEY_KGD_MACHINE_STATE = "kgd_machine_state";
    public static final String KEY_LIVE_WALLPAPER = "liveWallpaper";
    public static final String KEY_STATIC_WALLPAPER = "staticWallpaper";
    public static final String KEY_STYLE_DATA = "StyleData";
    public static final String KEY_SURFACE_CONTROL = "surfaceControl";
    public static final String KEY_SURFACE_VIEW_HOST_CONTROL = "SurfaceViewHostControl";
    public static final String KEY_SYNC_KGD_UNLOCK_ANIM = "syncKgdUnlockAnim";
    public static final String KEY_SYNC_LAUNCHER_ALLOW_SET_POSTIION = "allowSetPosition";
    public static final String KEY_TIME_STAMP = "TimeStamp";
    public static final String KEY_UI_STATE = "uiState";
    public static final String KEY_UI_STATE_CLOCK_POSITION = "uiStateClockPosition";
    public static final String KEY_UNLOCK_COLUMN_NUM = "unlockColumnNum";
    public static final String KEY_UNLOCK_LAUNCHER_GRID_HEIGHT = "unlockLauncherGridHeight";
    public static final String KEY_UNLOCK_LAUNCHER_PADDING_TOP = "unlockLauncherPaddingTop";
    public static final String KEY_UNLOCK_ROW_NUM = "unlockRowNum";
    public static final String KEY_UNLOCK_ROW_SPAN = "unlockRowSpan";
    public static final String KEY_UNLOCK_SPAN_Y = "unlockSpanY";
    public static final String KEY_UNLOCK_VIEW_HEIGHT = "unlockViewHeight";
    public static final String KEY_UNLOCK_VIEW_WIDTH = "unlockViewWidth";
    public static final String KEY_VELOCITY = "velocity";
    public static final String KEY_WALLPAPER = "wallpaper";
    public static final String KEY_WORKSHOP_AOD_DURATION = "workshopAodDuration";
    public static final String KEY_WORKSHOP_AOD_TRANSLATE_X = "workshopAodTranslateX";
    public static final String KEY_WORKSHOP_AOD_TRANSLATE_Y = "workshopAodTranslateY";
    private static final String LAUNCHER_CLASS_FOR_KEYGUARD_BIND = "com.android.keyguardservice.KeyGuardDismissedService";
    private static final String LAUNCHER_PKG = "com.android.launcher";
    private static final String META_DATA_VERSION = "keyguard_service_version";
    private static final String MSG_CONTENT_ONESHOT_ANSWER_ONESHOT_SUPPORT = "ans_keyguard_oneshot";
    private static final String MSG_CONTENT_ONESHOT_ASK_ONESHOT_SUPPORT = "ask_launcher_oneshot";
    private static final String MSG_CONTENT_ONESHOT_CANCEL_TO_KEYGUARD = "cancel_to_keyguard";
    private static final String MSG_CONTENT_ONESHOT_CANCEL_TO_LAUNCHER = "cancel_to_launcher";
    private static final String MSG_CONTENT_ONESHOT_ERROR_TO_KEYGUARD = "error_to_keyguard";
    private static final String MSG_CONTENT_ONESHOT_ERROR_TO_LAUNCHER = "error_to_launcher";
    private static final String MSG_CONTENT_ONESHOT_KGD_ANIM_END = "kgd_anim_end";
    private static final String MSG_CONTENT_ONESHOT_KGD_ANIM_RELEASE = "kgd_anim_release";
    private static final String MSG_CONTENT_ONESHOT_LA_ANIM_END = "la_anim_end";
    private static final String MSG_CONTENT_ONESHOT_LA_ANIM_RELEASE = "la_anim_release";
    private static final String MSG_CONTENT_ONESHOT_LOCK_ANIM_CANCEL = "lock_anim_cancel";
    private static final String MSG_CONTENT_ONESHOT_LOCK_READY = "lock_ready";
    private static final String MSG_CONTENT_ONESHOT_LOCK_START = "lock_start";
    private static final String MSG_CONTENT_ONESHOT_REGISTER_REPLY = "register_reply";
    private static final String MSG_CONTENT_ONESHOT_REGISTER_WORKER_REPLY = "register_worker_reply";
    private static final String MSG_CONTENT_ONESHOT_REQ_LAUNCHER_SURFACE_CONTROL = "req_launcher_sc";
    private static final String MSG_CONTENT_ONESHOT_RES_KEYGUARD_SURFACE_CONTROL = "res_keyguard_sc";
    private static final String MSG_CONTENT_ONESHOT_SYNC_KGD_UNLOCK_ANIM = "sync_kgd_unlock_anim";
    private static final String MSG_CONTENT_ONESHOT_SYNC_KGD_VHSC_TO_LAUNCHER = "sync_kgd_vhsc_to_launcher";
    private static final String MSG_CONTENT_ONESHOT_SYNC_LAUNCHER_ONESHOT_STATE = "sync_launcher_oneshot_state";
    private static final String MSG_CONTENT_ONESHOT_SYNC_LAUNCHER_VHSC_TO_KGD = "sync_launcher_vhsc_to_kgd";
    private static final String MSG_CONTENT_ONESHOT_UNLOCK_ANIM_CANCEL = "unlock_anim_cancel";
    private static final String MSG_CONTENT_ONESHOT_UNLOCK_READY = "unlock_ready";
    private static final String MSG_CONTENT_ONESHOT_UNLOCK_START = "unlock_start";
    private static final String MSG_CONTENT_ONESHOT_UPDATE_KEYGUARD_STATE = "update_keyguard_state";
    private static final String MSG_CONTENT_ONESHOT_UPDATE_LAUNCHER_STATE = "update_launcher_state";
    private static final String TAG = "LauncherMessenger";
    private static volatile LauncherMessenger instance;
    private final Runnable bindLauncherServiceRunnable;
    public boolean launcherPageHided;
    private final Context mContext;
    private Message message;
    private Message messageBackUp;
    private Messenger messenger;
    private OnEventListener onEventListener;
    private OneShotReplyListener oneShotReplyListener;
    private final Handler replyHandler;
    private final Messenger replyMessenger;
    public boolean serviceConnecting;
    private final ServiceConnection serviceConnection;
    private final Runnable unbindLauncherServiceRunnable;
    private final Handler workerReplyHandler;
    private final Messenger workerReplyMessenger;
    public volatile int version = 1;
    private final Handler handler = new Handler(Looper.getMainLooper());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.helper.LauncherMessenger$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ LauncherMessenger this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() throws RemoteException {
            switch (this.$r8$classId) {
                case 0:
                    LauncherMessenger launcherMessenger = this.this$0;
                    launcherMessenger.version = LauncherMessenger.access$queryServiceVersion(launcherMessenger);
                    return;
                case 1:
                    ComponentName componentName = new ComponentName("com.android.launcher", LauncherMessenger.LAUNCHER_CLASS_FOR_KEYGUARD_BIND);
                    Intent intent = new Intent();
                    intent.setComponent(componentName);
                    UserHandle userHandle = new UserHandle(KeyguardUpdateMonitor.getCurrentUser());
                    OplusLockIconView$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor.getCurrentUser(), "mBindLauncherServiceRunnable KeyguardUpdateMonitor.getCurrentUser() = ", LauncherMessenger.TAG);
                    this.this$0.mContext.bindServiceAsUser(intent, this.this$0.serviceConnection, 1, userHandle);
                    return;
                case 2:
                    this.this$0.bindLauncherService();
                    return;
                case 3:
                    LauncherMessenger.access$registerReplyMessenger(this.this$0);
                    LauncherMessenger.access$registerWorkerMessenger(this.this$0);
                    return;
                case 4:
                    this.this$0.bindLauncherService();
                    return;
                default:
                    KgdLogUtil.i(LauncherMessenger.TAG, "mUnbindLauncherServiceRunnable mMessenger = " + this.this$0.messenger);
                    try {
                        LauncherMessenger launcherMessenger2 = this.this$0;
                        synchronized (LauncherMessenger.class) {
                            if (launcherMessenger2.messenger != null) {
                                launcherMessenger2.mContext.unbindService(launcherMessenger2.serviceConnection);
                                launcherMessenger2.messenger = null;
                            }
                        }
                        return;
                    } catch (IllegalArgumentException e) {
                        KgdLogUtil.e(LauncherMessenger.TAG, "unBindService IllegalArgumentException", e);
                        return;
                    } catch (Exception e2) {
                        KgdLogUtil.e(LauncherMessenger.TAG, "unBindService exception", e2);
                        return;
                    }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final LauncherMessenger getInstance(Context context) {
            LauncherMessenger launcherMessenger;
            LauncherMessenger launcherMessenger2 = LauncherMessenger.instance;
            if (launcherMessenger2 != null) {
                return launcherMessenger2;
            }
            synchronized (LauncherMessenger.class) {
                launcherMessenger = LauncherMessenger.instance;
                if (launcherMessenger == null) {
                    launcherMessenger = new LauncherMessenger(context.getApplicationContext());
                    LauncherMessenger.instance = launcherMessenger;
                }
            }
            return launcherMessenger;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnEventListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OneShotReplyListener {
        void onReplyReceived(int i, Bundle bundle);
    }

    public LauncherMessenger(Context context) {
        this.mContext = context;
        int i = 1;
        Looper mainLooper = Looper.getMainLooper();
        int i2 = 0;
        LauncherMessenger$replyHandler$1 launcherMessenger$replyHandler$1 = new LauncherMessenger$replyHandler$1(i2);
        launcherMessenger$replyHandler$1.this$0 = this;
        VarHandle.storeStoreFence();
        Handler handler = new Handler(mainLooper, launcherMessenger$replyHandler$1);
        this.replyHandler = handler;
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        Looper looper = companion.getWorkHandler().getLooper();
        LauncherMessenger$replyHandler$1 launcherMessenger$replyHandler$12 = new LauncherMessenger$replyHandler$1(i);
        launcherMessenger$replyHandler$12.this$0 = this;
        VarHandle.storeStoreFence();
        Handler handler2 = new Handler(looper, launcherMessenger$replyHandler$12);
        this.workerReplyHandler = handler2;
        this.replyMessenger = new Messenger(handler);
        this.workerReplyMessenger = new Messenger(handler2);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(5);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.unbindLauncherServiceRunnable = anonymousClass1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(i);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.bindLauncherServiceRunnable = anonymousClass12;
        LauncherMessenger$serviceConnection$1 launcherMessenger$serviceConnection$1 = new LauncherMessenger$serviceConnection$1();
        launcherMessenger$serviceConnection$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.serviceConnection = launcherMessenger$serviceConnection$1;
        AnonymousClass1 anonymousClass13 = new AnonymousClass1(i2);
        anonymousClass13.this$0 = this;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass13);
    }

    public static final int access$queryServiceVersion(LauncherMessenger launcherMessenger) {
        Bundle bundle;
        try {
            bundle = launcherMessenger.mContext.getPackageManager().getServiceInfo(new ComponentName("com.android.launcher", LAUNCHER_CLASS_FOR_KEYGUARD_BIND), PackageManager.ComponentInfoFlags.of(128L)).metaData;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
        }
        if (bundle == null) {
            return 1;
        }
        return bundle.getInt(META_DATA_VERSION, 1);
    }

    public static final void access$registerReplyMessenger(LauncherMessenger launcherMessenger) throws RemoteException {
        launcherMessenger.getClass();
        try {
            Message messageObtain = Message.obtain((Handler) null, 1200);
            messageObtain.replyTo = launcherMessenger.replyMessenger;
            Messenger messenger = launcherMessenger.messenger;
            if (messenger != null) {
                messenger.send(messageObtain);
                KeyguardOneshotControllerDebugger.logFlow("send message: " + launcherMessenger.convertMessageToContentString(1200) + "[1200]", null);
                KgdLogUtil.i(TAG, "registerReplyMessenger: sent 1200");
            }
        } catch (RemoteException e) {
            KgdLogUtil.w(TAG, "registerReplyMessenger failed: " + e);
        }
    }

    public static final void access$registerWorkerMessenger(LauncherMessenger launcherMessenger) throws RemoteException {
        launcherMessenger.getClass();
        try {
            Message messageObtain = Message.obtain((Handler) null, 1201);
            messageObtain.replyTo = launcherMessenger.workerReplyMessenger;
            Messenger messenger = launcherMessenger.messenger;
            if (messenger != null) {
                messenger.send(messageObtain);
                KeyguardOneshotControllerDebugger.logFlow("send message: " + launcherMessenger.convertMessageToContentString(1201) + "[1201]", null);
                KgdLogUtil.i(TAG, "registerWorkerMessenger: sent 1201");
            }
        } catch (RemoteException e) {
            KgdLogUtil.w(TAG, "registerWorkerMessenger failed: " + e);
        }
    }

    public static /* synthetic */ void sendOneShotMessage$default(LauncherMessenger launcherMessenger, int i, Bundle bundle, int i2) {
        if ((i2 & 2) != 0) {
            bundle = null;
        }
        launcherMessenger.sendOneShotMessage(i, bundle, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLauncherPageHided(boolean z) {
        this.launcherPageHided = z;
    }

    public final void bindLauncherService() {
        synchronized (this) {
            this.serviceConnecting = true;
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            if (!companion.hasSameTaskInWorkLooper(this.bindLauncherServiceRunnable)) {
                companion.runOnWorkThread(this.bindLauncherServiceRunnable);
            }
        }
    }

    public final String convertMessageToContentString(int i) {
        if (i == 1010) {
            return MSG_CONTENT_ONESHOT_SYNC_KGD_UNLOCK_ANIM;
        }
        if (i == 1200) {
            return MSG_CONTENT_ONESHOT_REGISTER_REPLY;
        }
        if (i == 1201) {
            return MSG_CONTENT_ONESHOT_REGISTER_WORKER_REPLY;
        }
        if (i == 1210) {
            return MSG_CONTENT_ONESHOT_UPDATE_KEYGUARD_STATE;
        }
        if (i == 1211) {
            return MSG_CONTENT_ONESHOT_UPDATE_LAUNCHER_STATE;
        }
        if (i == 1220) {
            return MSG_CONTENT_ONESHOT_ERROR_TO_LAUNCHER;
        }
        if (i == 1221) {
            return MSG_CONTENT_ONESHOT_ERROR_TO_KEYGUARD;
        }
        if (i == 1250) {
            return MSG_CONTENT_ONESHOT_SYNC_KGD_VHSC_TO_LAUNCHER;
        }
        if (i == 1251) {
            return MSG_CONTENT_ONESHOT_SYNC_LAUNCHER_VHSC_TO_KGD;
        }
        switch (i) {
            case 1000:
                return MSG_CONTENT_ONESHOT_UNLOCK_START;
            case 1001:
                return MSG_CONTENT_ONESHOT_UNLOCK_READY;
            case 1002:
                return MSG_CONTENT_ONESHOT_KGD_ANIM_END;
            case 1003:
                return MSG_CONTENT_ONESHOT_KGD_ANIM_RELEASE;
            case 1004:
                return MSG_CONTENT_ONESHOT_UNLOCK_ANIM_CANCEL;
            default:
                switch (i) {
                    case Transitions.TRANSIT_DESKTOP_MODE_TYPES /* 1100 */:
                        return MSG_CONTENT_ONESHOT_LOCK_START;
                    case 1101:
                        return MSG_CONTENT_ONESHOT_LOCK_READY;
                    case 1102:
                        return MSG_CONTENT_ONESHOT_LA_ANIM_END;
                    case 1103:
                        return MSG_CONTENT_ONESHOT_LA_ANIM_RELEASE;
                    case 1104:
                        return MSG_CONTENT_ONESHOT_LOCK_ANIM_CANCEL;
                    default:
                        switch (i) {
                            case 1240:
                                return MSG_CONTENT_ONESHOT_ASK_ONESHOT_SUPPORT;
                            case 1241:
                                return MSG_CONTENT_ONESHOT_ANSWER_ONESHOT_SUPPORT;
                            case 1242:
                                return MSG_CONTENT_ONESHOT_REQ_LAUNCHER_SURFACE_CONTROL;
                            case 1243:
                                return MSG_CONTENT_ONESHOT_RES_KEYGUARD_SURFACE_CONTROL;
                            case 1244:
                                return MSG_CONTENT_ONESHOT_CANCEL_TO_LAUNCHER;
                            case 1245:
                                return MSG_CONTENT_ONESHOT_CANCEL_TO_KEYGUARD;
                            case 1246:
                                return MSG_CONTENT_ONESHOT_SYNC_LAUNCHER_ONESHOT_STATE;
                            default:
                                return null;
                        }
                }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    sendMessageToLauncher(i);
                    return true;
                }
                if (i == 5) {
                    sendMessageToLauncher(i);
                    return true;
                }
                if (i != 6) {
                    KgdLogUtil.w(TAG, "Unhandled message");
                    return false;
                }
                sendMessageToLauncher(i);
                return true;
            }
            if (this.launcherPageHided) {
                sendMessageToLauncher(i);
                return true;
            }
            if (this.serviceConnecting) {
                Message messageObtain = Message.obtain((Handler) null, 2);
                this.messageBackUp = messageObtain;
                if (messageObtain != null) {
                    messageObtain.arg1 = 0;
                    return true;
                }
            }
        } else if (!this.launcherPageHided) {
            sendMessageToLauncher(i);
        }
        return true;
    }

    public final void onSystemReady() {
        Handler handler = this.handler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.postDelayed(anonymousClass1, 1000L);
    }

    public final void registerOnEventListener(OnEventListener onEventListener) {
        this.onEventListener = onEventListener;
    }

    public final void sendMessage() {
        handleMessage(Message.obtain((Handler) null, 6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    public final void sendMessageToLauncher(int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "LauncherMessenger-->".concat("sendMessageToLauncher what = " + i + " mMessenger = " + this.messenger));
        }
        synchronized (LauncherMessenger.class) {
            try {
                Message messageObtain = Message.obtain((Handler) null, i);
                this.message = messageObtain;
                ?? r8 = i == 1 ? 1 : 0;
                if (messageObtain != null) {
                    messageObtain.arg1 = r8;
                }
                if (this.messenger == null) {
                    bindLauncherService();
                }
                if (this.messenger != null) {
                    try {
                        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                        try {
                            OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 1);
                            Messenger messenger = this.messenger;
                            if (messenger != null) {
                                messenger.send(this.message);
                            }
                            OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
                            this.message = null;
                            setLauncherPageHided(r8);
                        } catch (Throwable th) {
                            OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
                            throw th;
                        }
                    } catch (RemoteException e) {
                        KgdLogUtil.w(TAG, "sendMessageToLauncher RemoteException = " + e);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void sendOneShotMessage(int i, Bundle bundle, boolean z) {
        if (z) {
            String strConvertMessageToContentString = convertMessageToContentString(i);
            if (strConvertMessageToContentString != null) {
                KeyguardOneshotControllerDebugger.logFlow(ConstraintSet$$ExternalSyntheticOutline0.m(i, "send message: ", strConvertMessageToContentString, "[", "]"), bundle);
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                KeyguardService$$ExternalSyntheticOutline0.m(i, "sendOneShotMessage what=", "LauncherMessenger-->", "SystemUi--Keyguard");
            }
        }
        synchronized (LauncherMessenger.class) {
            try {
                if (this.messenger == null) {
                    bindLauncherService();
                }
                Message messageObtain = Message.obtain((Handler) null, i);
                if (bundle == null) {
                    bundle = new Bundle();
                }
                messageObtain.setData(bundle);
                messageObtain.replyTo = this.replyMessenger;
                if (this.messenger != null) {
                    try {
                        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                        try {
                            OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 1);
                            Messenger messenger = this.messenger;
                            if (messenger != null) {
                                messenger.send(messageObtain);
                            }
                            OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
                        } catch (Throwable th) {
                            OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
                            throw th;
                        }
                    } catch (RemoteException e) {
                        KgdLogUtil.w(TAG, "sendOneShotMessage RemoteException: " + e);
                    }
                } else {
                    KgdLogUtil.w(TAG, "sendOneShotMessage: messenger is null, message pending bind");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void setOneShotReplyListener(OneShotReplyListener oneShotReplyListener) {
        this.oneShotReplyListener = oneShotReplyListener;
    }

    public final void unBindLauncherService() {
        synchronized (this) {
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            if (!companion.hasSameTaskInWorkLooper(this.unbindLauncherServiceRunnable)) {
                companion.runOnWorkThread(this.unbindLauncherServiceRunnable);
            }
        }
    }
}
