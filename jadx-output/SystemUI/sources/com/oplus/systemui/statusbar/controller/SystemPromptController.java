package com.oplus.systemui.statusbar.controller;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.UserHandle;
import android.preference.PreferenceManager;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.telecom.TelecomManager;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.metadata.UtilsKt$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.authentication.shared.model.AuthenticationResultModel$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.systemui.statusbar.receiver.SystemPromptReceiver;
import com.oplus.systemui.statusbar.seeding.OplusSeedlingCardController;
import com.oplus.systemui.statusbar.util.OplusStatusBarUtils;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.feature.StatusBarFeatureOption;
import com.oplusos.systemui.common.observer.DevelopmentSettingsObserver;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.Util;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SystemPromptController implements Dumpable {
    private static final String CALL_STATE = "call_state";
    public static final Companion Companion = new Companion();
    private static final String INCALL_SCREEN_FORGROUND = "incall_screen_forground";
    private static final String INCALL_SCREEN_NAME_TAG = "incall_screen_name_tag";
    private static final String KEY_ACTION_NAME = "action_name";
    private static final String KEY_IN_ASSISTANT_MODE = "in_assistant_mode";
    private static final String KEY_TARGET_PACKAGE = "target_package";
    private static final String TAG = "SystemPromptController";
    private String assistantCallActivityActionName;
    private String assistantCallActivityPackageName;
    private final TelephonyCallback.CallStateListener callStateListener;
    private final Context context;
    public int currentShowMode;
    public int currentUserId;
    private final DumpManager dumpManager;
    public boolean inCallScreen;
    private String inCallScreenClassName;
    public boolean inCallScreenFromBroadcast;
    private final Runnable incallStateChangedRunning;
    public boolean isAssistantCall;
    private final Handler mainHandler;
    public int mode;
    private final NotificationManager notificationManager;
    private final OplusSeedlingCardController oplusSeedlingCardController;
    private final SystemPromptReceiver systemPromptReceiver;
    private final Runnable updateIconRunnable;
    private final CopyOnWriteArrayList<WeakReference<IconVisibleChange>> callbacks = new CopyOnWriteArrayList<>();
    public boolean phoneStateIdle = true;
    private Handler handler = new Handler(Looper.getMainLooper());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface IconVisibleChange {
        default Rect getIconRect() {
            return null;
        }

        void updateIcon(int i, boolean z, int i2, String str);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.controller.SystemPromptController$removeCallback$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Predicate {
        public /* synthetic */ WeakReference $callback;

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            IconVisibleChange iconVisibleChange;
            WeakReference weakReference = (WeakReference) obj;
            if (weakReference == null || (iconVisibleChange = (IconVisibleChange) weakReference.get()) == null) {
                return true;
            }
            return iconVisibleChange.equals(this.$callback.get());
        }
    }

    public SystemPromptController(final Context context, Handler handler, NotificationManager notificationManager, OplusSeedlingCardController oplusSeedlingCardController, DumpManager dumpManager) {
        this.context = context;
        this.mainHandler = handler;
        this.notificationManager = notificationManager;
        this.oplusSeedlingCardController = oplusSeedlingCardController;
        this.dumpManager = dumpManager;
        SystemPromptReceiver systemPromptReceiver = new SystemPromptReceiver(context) { // from class: com.oplus.systemui.statusbar.controller.SystemPromptController$systemPromptReceiver$1
            @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
            public final void onReceive(Context context2, Intent intent) throws Resources.NotFoundException {
                String action = intent.getAction();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("receive action: ", action, "SystemPromptController-->", "SystemUi--Statusbar");
                }
                boolean zAreEqual = Intrinsics.areEqual(action, context2.getString(R.string.incallui_screen_state_action));
                SystemPromptController systemPromptController = this.this$0;
                if (!zAreEqual) {
                    if (Intrinsics.areEqual(action, "android.intent.action.BOOT_COMPLETED")) {
                        SystemPromptController.access$handleBootCompleted(systemPromptController);
                        return;
                    } else {
                        if (Intrinsics.areEqual(action, "android.intent.action.USER_SWITCHED")) {
                            systemPromptController.currentUserId = intent.getIntExtra("android.intent.extra.user_handle", 0);
                            systemPromptController.mode = 0;
                            systemPromptController.delayUpdatePromptIcon();
                            return;
                        }
                        return;
                    }
                }
                systemPromptController.inCallScreenFromBroadcast = intent.getBooleanExtra("incall_screen_forground", true);
                systemPromptController.inCallScreenClassName = intent.getStringExtra("incall_screen_name_tag");
                int intExtra = intent.getIntExtra("call_state", -1);
                systemPromptController.isAssistantCall = intent.getBooleanExtra("in_assistant_mode", false);
                systemPromptController.assistantCallActivityPackageName = intent.getStringExtra("target_package");
                systemPromptController.assistantCallActivityActionName = intent.getStringExtra("action_name");
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                    boolean z = systemPromptController.inCallScreenFromBroadcast;
                    String str = systemPromptController.inCallScreenClassName;
                    boolean z2 = systemPromptController.isAssistantCall;
                    String str2 = systemPromptController.assistantCallActivityPackageName;
                    String str3 = systemPromptController.assistantCallActivityActionName;
                    StringBuilder sbM = AuthenticationResultModel$$ExternalSyntheticOutline0.m("receive ACTION_INCALLSCREEN_STATE_CHANGED mInCallScreenFromBroadcast= ", " mInCallScreenClassName = ", str, z, " callState = ");
                    ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(intExtra, " mIsAssistanCall = ", " mAssistantCallActivityPackageName = ", sbM, z2);
                    sbM.append(str2);
                    sbM.append(" mAssistantCallActivityActionName = ");
                    sbM.append(str3);
                    Log.d("SystemUi--Statusbar", "SystemPromptController-->".concat(sbM.toString()));
                }
                systemPromptController.handler.removeCallbacks(systemPromptController.incallStateChangedRunning);
                systemPromptController.handler.postDelayed(systemPromptController.incallStateChangedRunning, 200L);
            }
        };
        this.systemPromptReceiver = systemPromptReceiver;
        SystemPromptController$updateIconRunnable$1 systemPromptController$updateIconRunnable$1 = new SystemPromptController$updateIconRunnable$1(1);
        systemPromptController$updateIconRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.incallStateChangedRunning = systemPromptController$updateIconRunnable$1;
        SystemPromptController$updateIconRunnable$1 systemPromptController$updateIconRunnable$12 = new SystemPromptController$updateIconRunnable$1(0);
        systemPromptController$updateIconRunnable$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateIconRunnable = systemPromptController$updateIconRunnable$12;
        SystemPromptController$callStateListener$1 systemPromptController$callStateListener$1 = new SystemPromptController$callStateListener$1();
        systemPromptController$callStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.callStateListener = systemPromptController$callStateListener$1;
        this.currentUserId = KeyguardUpdateMonitor.getCurrentUser();
        FlavorTwoFeatureOption.INSTANCE.getClass();
        if (!FlavorTwoFeatureOption.isFlavorTwoDeviceExp()) {
            StatusBarFeatureOption.INSTANCE.getClass();
            if (!StatusBarFeatureOption.isHighlightNoDeveloper) {
                DevelopmentSettingsObserver companion = DevelopmentSettingsObserver.Companion.getInstance();
                SystemPromptController$initDeveloperMode$1 systemPromptController$initDeveloperMode$1 = new SystemPromptController$initDeveloperMode$1();
                systemPromptController$initDeveloperMode$1.this$0 = this;
                VarHandle.storeStoreFence();
                companion.addListener(systemPromptController$initDeveloperMode$1);
                updateDeveloperMode();
            }
        }
        systemPromptReceiver.register(context, UserHandle.ALL, (Handler) null);
        dumpManager.registerDumpable(this);
    }

    public static final void access$changeInCallState(SystemPromptController systemPromptController) throws Resources.NotFoundException {
        if (systemPromptController.inCallScreenClassName == null) {
            systemPromptController.inCallScreenClassName = systemPromptController.context.getString(R.string.incallui_activity);
        }
        boolean zIsActivityAtTop = Util.isActivityAtTop(systemPromptController.inCallScreenClassName);
        systemPromptController.inCallScreen = systemPromptController.inCallScreenFromBroadcast || zIsActivityAtTop;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(", mPhoneStateIdle=", "SystemPromptController-->", TextFieldImplKt$$ExternalSyntheticOutline0.m("changeInCallState() mInCallScreenFromBroadcast = ", ", inCallScreenFromTopStack = ", ", mInCallScreen = ", systemPromptController.inCallScreenFromBroadcast, zIsActivityAtTop), systemPromptController.inCallScreen, systemPromptController.phoneStateIdle));
        }
        if (systemPromptController.inCallScreen) {
            systemPromptController.setInCallMode(false);
        } else {
            if (systemPromptController.phoneStateIdle) {
                return;
            }
            systemPromptController.setInCallMode(true);
        }
    }

    public static final void access$handleBootCompleted(SystemPromptController systemPromptController) {
        Intent intent;
        boolean z = PreferenceManager.getDefaultSharedPreferences(systemPromptController.context).getBoolean("close_developer_reboot", false);
        boolean z2 = CommonSettingsValueProxy.Companion.getDevelopmentSettingsState(systemPromptController.context) != 0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("boot completed!!! ", "  ", "SystemPromptController-->", z2, z));
        }
        if (z2 && z) {
            Intent intent2 = new Intent("oplus.intent.action.settings.DISABLE_DEVELOPMENT");
            Context context = systemPromptController.context;
            Uri uri = Util.ROM_UPDATE_CONTENT_URI;
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent2, 0);
            if (listQueryIntentServices == null || listQueryIntentServices.size() != 1) {
                Log.w("Util", "resolveInfos null or empty");
                intent = null;
            } else {
                ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                intent = new Intent(intent2);
                intent.setComponent(componentName);
            }
            if (intent != null) {
                systemPromptController.context.startService(intent);
            }
        }
    }

    public static final void access$updatePhoneStateIdle(SystemPromptController systemPromptController, String str) throws Resources.NotFoundException {
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, FileProvider$$ExternalSyntheticOutline0.m("updatePhoneStateIdle state:", str), null, 8);
        if (!Intrinsics.areEqual(TelephonyManager.EXTRA_STATE_IDLE, str)) {
            systemPromptController.phoneStateIdle = false;
            return;
        }
        systemPromptController.handler.removeCallbacks(systemPromptController.incallStateChangedRunning);
        systemPromptController.setInCallMode(false);
        systemPromptController.inCallScreen = true;
        systemPromptController.phoneStateIdle = true;
        systemPromptController.isAssistantCall = false;
        systemPromptController.assistantCallActivityActionName = null;
        systemPromptController.assistantCallActivityPackageName = null;
    }

    private static /* synthetic */ void getCallStateListener$annotations() {
    }

    private final void setInCallMode(boolean z) throws Resources.NotFoundException {
        int i = this.mode;
        if (z) {
            this.mode = i | 1;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(Integer.toHexString(this.mode), "SystemPromptController-->", "SystemUi--Statusbar", ExifInterface$$ExternalSyntheticOutline1.m("addPromptMode() oldMode=", Integer.toHexString(i), ", mode=", Integer.toHexString(1), ", sMode="));
            }
            if (i == this.mode) {
                return;
            }
            delayUpdatePromptIcon();
            return;
        }
        if ((i & 1) != 0) {
            this.mode = ~((~i) | 1);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(Integer.toHexString(this.mode), "SystemPromptController-->", "SystemUi--Statusbar", ExifInterface$$ExternalSyntheticOutline1.m("removePromptMode() oldMode:", Integer.toHexString(i), ", mode:", Integer.toHexString(1), ", sMode:"));
        }
        if (i == this.mode) {
            return;
        }
        delayUpdatePromptIcon();
    }

    public final void addCallback(IconVisibleChange iconVisibleChange) {
        this.callbacks.add(new WeakReference<>(iconVisibleChange));
    }

    public final void delayUpdatePromptIcon() throws Resources.NotFoundException {
        boolean zShouldShowSystemPromptView = this.oplusSeedlingCardController.shouldShowSystemPromptView();
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("shouldShowSystemPromptView ", ", shouldShow: ", zShouldShowSystemPromptView, isInCallMode()), null, 8);
        if (!zShouldShowSystemPromptView || !isInCallMode()) {
            updatePromptIcon();
        } else {
            this.mainHandler.removeCallbacks(this.updateIconRunnable);
            this.mainHandler.postDelayed(this.updateIconRunnable, 500L);
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("SystemPromptController state:");
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  mode: ", this.mode, printWriter);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  currentShowMode: ", this.currentShowMode, printWriter);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  inCallScreen: ", this.inCallScreen);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  phoneStateIdle: ", this.phoneStateIdle);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  isAssistantCall: ", this.isAssistantCall);
        ActionReceiver$$ExternalSyntheticOutline1.m("  accaName: ", this.assistantCallActivityActionName, printWriter);
        ActionReceiver$$ExternalSyntheticOutline1.m("  accpName: ", this.assistantCallActivityPackageName, printWriter);
        ActionReceiver$$ExternalSyntheticOutline1.m("  inCallScreenClassName: ", this.inCallScreenClassName, printWriter);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  inCallScreenFromBroadcast: ", this.inCallScreenFromBroadcast);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  currentUserId: ", this.currentUserId, printWriter);
    }

    public final void handleClick() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            KeyguardService$$ExternalSyntheticOutline0.m(this.mode, "handleClick: mode= ", "SystemPromptController-->", "SystemUi--Statusbar");
        }
        if (!isInCallMode() || this.inCallScreen) {
            return;
        }
        if (this.isAssistantCall && this.assistantCallActivityActionName != null && this.assistantCallActivityPackageName != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", "SystemPromptController-->returnToInCallScreen assistant call");
            }
            Intent intent = new Intent();
            intent.setFlags(268435456);
            intent.setAction(this.assistantCallActivityActionName);
            intent.setPackage(this.assistantCallActivityPackageName);
            this.context.startActivity(intent);
            return;
        }
        try {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", "SystemPromptController-->returnToInCallScreen");
            }
            ((TelecomManager) this.context.getSystemService("telecom")).showInCallScreen(false);
        } catch (SecurityException e) {
            LogUtil.e$default(LogUtil.TAG_STATUSBAR, TAG, "showInCallScreen failed e=" + e, null, 8);
        }
    }

    public final boolean isInCallMode() {
        return (this.mode & 1) != 0;
    }

    public final void removeCallback(IconVisibleChange iconVisibleChange) {
        WeakReference weakReference = new WeakReference(iconVisibleChange);
        CopyOnWriteArrayList<WeakReference<IconVisibleChange>> copyOnWriteArrayList = this.callbacks;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$callback = weakReference;
        VarHandle.storeStoreFence();
        copyOnWriteArrayList.removeIf(anonymousClass1);
    }

    public final void updateDeveloperMode() {
        if (StatusBarFeatureOption.INSTANCE.getSendDeveloperModeNotification()) {
            if (!DevelopmentSettingsObserver.Companion.getInstance().isDevelopmentSettingsEnabled) {
                this.notificationManager.cancel(10002);
                return;
            }
            PendingIntent service = PendingIntent.getService(this.context, 0, UtilsKt$$ExternalSyntheticOutline0.m("oplus.intent.action.settings.DISABLE_DEVELOPMENT", FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS), 33554432);
            String string = this.context.getString(R.string.developer_notification_title);
            String string2 = this.context.getString(R.string.developer_notification_content);
            service.getClass();
            Notification.Builder ongoing = new Notification.Builder(this.context, "INS").setSmallIcon(R.drawable.stat_notification_developer).setContentTitle(string).setShowWhen(true).setVisibility(1).setCategory("sys").setContentIntent(service).setOngoing(false);
            if (!TextUtils.isEmpty(string2)) {
                ongoing.setContentText(string2);
            }
            this.notificationManager.notify(null, 10002, ongoing.build());
        }
    }

    public final void updatePromptIcon() throws Resources.NotFoundException {
        String str;
        boolean z;
        IconVisibleChange iconVisibleChange;
        int i = 0;
        this.currentShowMode = 0;
        if (isInCallMode()) {
            this.currentShowMode = 1;
            String string = this.context.getResources().getString(R.string.stream_voice_call);
            z = true;
            i = R.drawable.capsule_stat_highlight_call;
            str = string;
        } else {
            str = "";
            z = false;
        }
        String resourceName = OplusStatusBarUtils.getResourceName(i, this.context);
        int i2 = this.mode;
        int i3 = this.currentShowMode;
        int size = this.callbacks.size();
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("updatePromptIcon: icon = ", resourceName, " ,visible = ", z, " ,sMode = ");
        RectList$$ExternalSyntheticOutline0.m(i2, i3, ", currentShowMode: ", ", callbacks.size = ", sbM);
        sbM.append(size);
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, sbM.toString(), null, 8);
        Iterator<T> it = this.callbacks.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference != null && (iconVisibleChange = (IconVisibleChange) weakReference.get()) != null) {
                iconVisibleChange.updateIcon(i, z, this.currentShowMode, str);
            }
        }
    }
}
