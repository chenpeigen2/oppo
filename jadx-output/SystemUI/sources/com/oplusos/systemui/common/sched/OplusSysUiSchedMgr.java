package com.oplusos.systemui.common.sched;

import android.app.ActivityThread;
import android.app.Application;
import android.app.OplusActivityTaskManager;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.util.Log;
import android.view.WindowManagerGlobal;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.oplus.base.ocrscanner.oseesdk.api.JumpStatus;
import com.oplus.dispatch.OCDHandler;
import com.oplus.memory.FilePageManager;
import com.oplus.osense.OsenseResClient;
import com.oplusos.systemui.common.concurrency.OplusUiOffloadThread;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.PerformanceUtils;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSysUiSchedMgr {
    private static final String GAUSSIAN_BLUR_THREAD_NAME = "GaussianBlur";
    private static final String GESTURE_BG_THREAD_NAME = "GestureBackground";
    public static final String SCENE_KEYGUARD_GONE = "keyguard gone";
    private static final String TAG = "OplusSysUiSchedMgr";
    private static final String TRACK_NAME = "UAF-Scene";
    private final Lazy backgroundHandler$delegate;
    private final Lazy delayMs$delegate;
    private final Lazy getThreadAffinityMethod$delegate;
    public int notifyUiSwitchCount;
    private byte[] originalMainThreadAffinity;
    public volatile boolean screenOffThresholdReached;
    private final Lazy setThreadAffinityMethod$delegate;
    private final Lazy sysuiApkPath$delegate;
    private final Lazy sysuiApkStartDexIndex$delegate;
    private final Lazy trimCacheValue$delegate;
    private final Lazy trimMemoryValue$delegate;
    private final Lazy unlockCleanMaxCount$delegate;
    public static final Companion Companion = new Companion();
    private static final OplusSysUiSchedMgr sInstance = new OplusSysUiSchedMgr();
    public boolean isShowingDot = false;
    public boolean isNotificationShadeExpanded = false;
    private final OsenseResClient osenseResClient = OsenseResClient.get(OplusSysUiSchedMgr.class);
    private final AtomicInteger unlockCleanCount = new AtomicInteger(0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusSysUiSchedMgr getInstance() {
            return OplusSysUiSchedMgr.sInstance;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class UafSceneEvent {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UafSceneEvent[] $VALUES;
        public static final UafSceneEvent CAMERA_PAUSE_OR_RESUME;
        public static final UafSceneEvent CONTROL_PANEL_SWITCH;
        public static final UafSceneEvent EDGE_SWIPE_BACK_EXIT;
        public static final UafSceneEvent EDGE_SWIPE_BACK_UI;
        public static final UafSceneEvent FINGERPRINT_UNLOCK;
        public static final UafSceneEvent GESTURE_SWIPE_DETECT;
        public static final UafSceneEvent KEYGUARD_ANIM_RUNNING;
        public static final UafSceneEvent KEYGUARD_GOING_AWAY;
        public static final UafSceneEvent KEYGUARD_GO_SLEEP;
        public static final UafSceneEvent LOCK_SCREEN_SHOW;
        public static final UafSceneEvent NOTIFICATION_CLICK;
        public static final UafSceneEvent PRIVACY_UI_SHOWING;
        public static final UafSceneEvent SEEDLING_ANIMATION;
        public static final UafSceneEvent SEEDLING_EVENT_TRIGGERED;
        public static final UafSceneEvent SHADE_EXPAND_PENDING;
        public static final UafSceneEvent SYSTEMUI_HEADSUP_INCALL_INFLATION;
        public static final UafSceneEvent SYSTEMUI_SHOW_BIOMETRIC_PROMPT;
        public static final UafSceneEvent SYSTEMUI_SHOW_DIMLAYER;
        public static final UafSceneEvent SYSTEM_FOLDSCREEN_SPEED;
        public static final UafSceneEvent SYSTEM_STATUS_ICON_ADDING;
        public static final UafSceneEvent UI_MODE_CHANGED;
        public static final UafSceneEvent VOLUME_DIALOG_SHOWING;
        private final int id;

        static {
            UafSceneEvent uafSceneEvent = new UafSceneEvent("SYSTEM_FOLDSCREEN_SPEED", 0, 1004);
            SYSTEM_FOLDSCREEN_SPEED = uafSceneEvent;
            UafSceneEvent uafSceneEvent2 = new UafSceneEvent("SHADE_EXPAND_PENDING", 1, 3000);
            SHADE_EXPAND_PENDING = uafSceneEvent2;
            UafSceneEvent uafSceneEvent3 = new UafSceneEvent("EDGE_SWIPE_BACK_UI", 2, JumpStatus.JUMP_TO_SCANNER);
            EDGE_SWIPE_BACK_UI = uafSceneEvent3;
            UafSceneEvent uafSceneEvent4 = new UafSceneEvent("EDGE_SWIPE_BACK_EXIT", 3, JumpStatus.JUMP_TO_SCANNER_BASE);
            EDGE_SWIPE_BACK_EXIT = uafSceneEvent4;
            UafSceneEvent uafSceneEvent5 = new UafSceneEvent("VOLUME_DIALOG_SHOWING", 4, JumpStatus.JUMP_TO_SCANNER_FAILED);
            VOLUME_DIALOG_SHOWING = uafSceneEvent5;
            UafSceneEvent uafSceneEvent6 = new UafSceneEvent("PRIVACY_UI_SHOWING", 5, JumpStatus.JUMP_TO_SCANNER_BASE_FAILED);
            PRIVACY_UI_SHOWING = uafSceneEvent6;
            UafSceneEvent uafSceneEvent7 = new UafSceneEvent("NOTIFICATION_CLICK", 6, 3005);
            NOTIFICATION_CLICK = uafSceneEvent7;
            UafSceneEvent uafSceneEvent8 = new UafSceneEvent("SEEDLING_ANIMATION", 7, 3006);
            SEEDLING_ANIMATION = uafSceneEvent8;
            UafSceneEvent uafSceneEvent9 = new UafSceneEvent("SEEDLING_EVENT_TRIGGERED", 8, 3007);
            SEEDLING_EVENT_TRIGGERED = uafSceneEvent9;
            UafSceneEvent uafSceneEvent10 = new UafSceneEvent("UI_MODE_CHANGED", 9, 3008);
            UI_MODE_CHANGED = uafSceneEvent10;
            UafSceneEvent uafSceneEvent11 = new UafSceneEvent("SYSTEMUI_HEADSUP_INCALL_INFLATION", 10, 3009);
            SYSTEMUI_HEADSUP_INCALL_INFLATION = uafSceneEvent11;
            UafSceneEvent uafSceneEvent12 = new UafSceneEvent("FINGERPRINT_UNLOCK", 11, 3100);
            FINGERPRINT_UNLOCK = uafSceneEvent12;
            UafSceneEvent uafSceneEvent13 = new UafSceneEvent("KEYGUARD_GOING_AWAY", 12, 3101);
            KEYGUARD_GOING_AWAY = uafSceneEvent13;
            UafSceneEvent uafSceneEvent14 = new UafSceneEvent("LOCK_SCREEN_SHOW", 13, 3101);
            LOCK_SCREEN_SHOW = uafSceneEvent14;
            UafSceneEvent uafSceneEvent15 = new UafSceneEvent("GESTURE_SWIPE_DETECT", 14, 3999);
            GESTURE_SWIPE_DETECT = uafSceneEvent15;
            UafSceneEvent uafSceneEvent16 = new UafSceneEvent("SYSTEM_STATUS_ICON_ADDING", 15, 3020);
            SYSTEM_STATUS_ICON_ADDING = uafSceneEvent16;
            UafSceneEvent uafSceneEvent17 = new UafSceneEvent("CONTROL_PANEL_SWITCH", 16, 3030);
            CONTROL_PANEL_SWITCH = uafSceneEvent17;
            UafSceneEvent uafSceneEvent18 = new UafSceneEvent("CAMERA_PAUSE_OR_RESUME", 17, 3040);
            CAMERA_PAUSE_OR_RESUME = uafSceneEvent18;
            UafSceneEvent uafSceneEvent19 = new UafSceneEvent("KEYGUARD_ANIM_RUNNING", 18, 3102);
            KEYGUARD_ANIM_RUNNING = uafSceneEvent19;
            UafSceneEvent uafSceneEvent20 = new UafSceneEvent("KEYGUARD_GO_SLEEP", 19, 3103);
            KEYGUARD_GO_SLEEP = uafSceneEvent20;
            UafSceneEvent uafSceneEvent21 = new UafSceneEvent("SYSTEMUI_SHOW_DIMLAYER", 20, 3104);
            SYSTEMUI_SHOW_DIMLAYER = uafSceneEvent21;
            UafSceneEvent uafSceneEvent22 = new UafSceneEvent("SYSTEMUI_SHOW_BIOMETRIC_PROMPT", 21, 3105);
            SYSTEMUI_SHOW_BIOMETRIC_PROMPT = uafSceneEvent22;
            UafSceneEvent[] uafSceneEventArr = {uafSceneEvent, uafSceneEvent2, uafSceneEvent3, uafSceneEvent4, uafSceneEvent5, uafSceneEvent6, uafSceneEvent7, uafSceneEvent8, uafSceneEvent9, uafSceneEvent10, uafSceneEvent11, uafSceneEvent12, uafSceneEvent13, uafSceneEvent14, uafSceneEvent15, uafSceneEvent16, uafSceneEvent17, uafSceneEvent18, uafSceneEvent19, uafSceneEvent20, uafSceneEvent21, uafSceneEvent22};
            $VALUES = uafSceneEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(uafSceneEventArr);
        }

        public UafSceneEvent(String str, int i, int i2) {
            this.id = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static UafSceneEvent valueOf(String str) {
            return (UafSceneEvent) Enum.valueOf(UafSceneEvent.class, str);
        }

        public static UafSceneEvent[] values() {
            return (UafSceneEvent[]) $VALUES.clone();
        }

        public final int getId() {
            return this.id;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.sched.OplusSysUiSchedMgr$trimMemory$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusSysUiSchedMgr this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.freeApkFilePages();
                    this.this$0.unlockCleanCount.incrementAndGet();
                    break;
                default:
                    this.this$0.reportKeyThread(OplusSysUiSchedMgr.GESTURE_BG_THREAD_NAME, Process.myTid(), UafSceneEvent.CAMERA_PAUSE_OR_RESUME, false);
                    break;
            }
        }
    }

    public OplusSysUiSchedMgr() {
        final int i = 0;
        this.trimMemoryValue$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplusos.systemui.common.sched.OplusSysUiSchedMgr$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ApplicationInfo applicationInfo;
                switch (i) {
                    case 0:
                        FeatureOption.INSTANCE.getClass();
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.trim.memory.value", FeatureOption.isLightOs() ? 80 : 20));
                    case 1:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.trim.cache.value", 0));
                    case 2:
                        return Long.valueOf(SystemProperties.getInt("persist.systemui.unlock.clean.time", 25) * 1000);
                    case 3:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.unlock.clean.max.count", 1));
                    case 4:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.dex.clean.start.index", 0));
                    case 5:
                        Application applicationCurrentApplication = ActivityThread.currentApplication();
                        String str = (applicationCurrentApplication == null || (applicationInfo = applicationCurrentApplication.getApplicationInfo()) == null) ? null : applicationInfo.sourceDir;
                        return str == null ? "" : str;
                    case 6:
                        return OplusSysUiSchedMgr.getThreadAffinityMethod_delegate$lambda$6();
                    default:
                        return Process.class.getMethod("setThreadAffinity", Integer.TYPE, byte[].class);
                }
            }
        });
        final int i2 = 1;
        this.trimCacheValue$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplusos.systemui.common.sched.OplusSysUiSchedMgr$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ApplicationInfo applicationInfo;
                switch (i2) {
                    case 0:
                        FeatureOption.INSTANCE.getClass();
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.trim.memory.value", FeatureOption.isLightOs() ? 80 : 20));
                    case 1:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.trim.cache.value", 0));
                    case 2:
                        return Long.valueOf(SystemProperties.getInt("persist.systemui.unlock.clean.time", 25) * 1000);
                    case 3:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.unlock.clean.max.count", 1));
                    case 4:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.dex.clean.start.index", 0));
                    case 5:
                        Application applicationCurrentApplication = ActivityThread.currentApplication();
                        String str = (applicationCurrentApplication == null || (applicationInfo = applicationCurrentApplication.getApplicationInfo()) == null) ? null : applicationInfo.sourceDir;
                        return str == null ? "" : str;
                    case 6:
                        return OplusSysUiSchedMgr.getThreadAffinityMethod_delegate$lambda$6();
                    default:
                        return Process.class.getMethod("setThreadAffinity", Integer.TYPE, byte[].class);
                }
            }
        });
        final int i3 = 2;
        this.delayMs$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplusos.systemui.common.sched.OplusSysUiSchedMgr$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ApplicationInfo applicationInfo;
                switch (i3) {
                    case 0:
                        FeatureOption.INSTANCE.getClass();
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.trim.memory.value", FeatureOption.isLightOs() ? 80 : 20));
                    case 1:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.trim.cache.value", 0));
                    case 2:
                        return Long.valueOf(SystemProperties.getInt("persist.systemui.unlock.clean.time", 25) * 1000);
                    case 3:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.unlock.clean.max.count", 1));
                    case 4:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.dex.clean.start.index", 0));
                    case 5:
                        Application applicationCurrentApplication = ActivityThread.currentApplication();
                        String str = (applicationCurrentApplication == null || (applicationInfo = applicationCurrentApplication.getApplicationInfo()) == null) ? null : applicationInfo.sourceDir;
                        return str == null ? "" : str;
                    case 6:
                        return OplusSysUiSchedMgr.getThreadAffinityMethod_delegate$lambda$6();
                    default:
                        return Process.class.getMethod("setThreadAffinity", Integer.TYPE, byte[].class);
                }
            }
        });
        final int i4 = 3;
        this.unlockCleanMaxCount$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplusos.systemui.common.sched.OplusSysUiSchedMgr$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ApplicationInfo applicationInfo;
                switch (i4) {
                    case 0:
                        FeatureOption.INSTANCE.getClass();
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.trim.memory.value", FeatureOption.isLightOs() ? 80 : 20));
                    case 1:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.trim.cache.value", 0));
                    case 2:
                        return Long.valueOf(SystemProperties.getInt("persist.systemui.unlock.clean.time", 25) * 1000);
                    case 3:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.unlock.clean.max.count", 1));
                    case 4:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.dex.clean.start.index", 0));
                    case 5:
                        Application applicationCurrentApplication = ActivityThread.currentApplication();
                        String str = (applicationCurrentApplication == null || (applicationInfo = applicationCurrentApplication.getApplicationInfo()) == null) ? null : applicationInfo.sourceDir;
                        return str == null ? "" : str;
                    case 6:
                        return OplusSysUiSchedMgr.getThreadAffinityMethod_delegate$lambda$6();
                    default:
                        return Process.class.getMethod("setThreadAffinity", Integer.TYPE, byte[].class);
                }
            }
        });
        final int i5 = 4;
        this.sysuiApkStartDexIndex$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplusos.systemui.common.sched.OplusSysUiSchedMgr$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ApplicationInfo applicationInfo;
                switch (i5) {
                    case 0:
                        FeatureOption.INSTANCE.getClass();
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.trim.memory.value", FeatureOption.isLightOs() ? 80 : 20));
                    case 1:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.trim.cache.value", 0));
                    case 2:
                        return Long.valueOf(SystemProperties.getInt("persist.systemui.unlock.clean.time", 25) * 1000);
                    case 3:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.unlock.clean.max.count", 1));
                    case 4:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.dex.clean.start.index", 0));
                    case 5:
                        Application applicationCurrentApplication = ActivityThread.currentApplication();
                        String str = (applicationCurrentApplication == null || (applicationInfo = applicationCurrentApplication.getApplicationInfo()) == null) ? null : applicationInfo.sourceDir;
                        return str == null ? "" : str;
                    case 6:
                        return OplusSysUiSchedMgr.getThreadAffinityMethod_delegate$lambda$6();
                    default:
                        return Process.class.getMethod("setThreadAffinity", Integer.TYPE, byte[].class);
                }
            }
        });
        final int i6 = 5;
        this.sysuiApkPath$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplusos.systemui.common.sched.OplusSysUiSchedMgr$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ApplicationInfo applicationInfo;
                switch (i6) {
                    case 0:
                        FeatureOption.INSTANCE.getClass();
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.trim.memory.value", FeatureOption.isLightOs() ? 80 : 20));
                    case 1:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.trim.cache.value", 0));
                    case 2:
                        return Long.valueOf(SystemProperties.getInt("persist.systemui.unlock.clean.time", 25) * 1000);
                    case 3:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.unlock.clean.max.count", 1));
                    case 4:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.dex.clean.start.index", 0));
                    case 5:
                        Application applicationCurrentApplication = ActivityThread.currentApplication();
                        String str = (applicationCurrentApplication == null || (applicationInfo = applicationCurrentApplication.getApplicationInfo()) == null) ? null : applicationInfo.sourceDir;
                        return str == null ? "" : str;
                    case 6:
                        return OplusSysUiSchedMgr.getThreadAffinityMethod_delegate$lambda$6();
                    default:
                        return Process.class.getMethod("setThreadAffinity", Integer.TYPE, byte[].class);
                }
            }
        });
        final int i7 = 6;
        this.getThreadAffinityMethod$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplusos.systemui.common.sched.OplusSysUiSchedMgr$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ApplicationInfo applicationInfo;
                switch (i7) {
                    case 0:
                        FeatureOption.INSTANCE.getClass();
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.trim.memory.value", FeatureOption.isLightOs() ? 80 : 20));
                    case 1:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.trim.cache.value", 0));
                    case 2:
                        return Long.valueOf(SystemProperties.getInt("persist.systemui.unlock.clean.time", 25) * 1000);
                    case 3:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.unlock.clean.max.count", 1));
                    case 4:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.dex.clean.start.index", 0));
                    case 5:
                        Application applicationCurrentApplication = ActivityThread.currentApplication();
                        String str = (applicationCurrentApplication == null || (applicationInfo = applicationCurrentApplication.getApplicationInfo()) == null) ? null : applicationInfo.sourceDir;
                        return str == null ? "" : str;
                    case 6:
                        return OplusSysUiSchedMgr.getThreadAffinityMethod_delegate$lambda$6();
                    default:
                        return Process.class.getMethod("setThreadAffinity", Integer.TYPE, byte[].class);
                }
            }
        });
        final int i8 = 7;
        this.setThreadAffinityMethod$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplusos.systemui.common.sched.OplusSysUiSchedMgr$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ApplicationInfo applicationInfo;
                switch (i8) {
                    case 0:
                        FeatureOption.INSTANCE.getClass();
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.trim.memory.value", FeatureOption.isLightOs() ? 80 : 20));
                    case 1:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.trim.cache.value", 0));
                    case 2:
                        return Long.valueOf(SystemProperties.getInt("persist.systemui.unlock.clean.time", 25) * 1000);
                    case 3:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.unlock.clean.max.count", 1));
                    case 4:
                        return Integer.valueOf(SystemProperties.getInt("persist.systemui.dex.clean.start.index", 0));
                    case 5:
                        Application applicationCurrentApplication = ActivityThread.currentApplication();
                        String str = (applicationCurrentApplication == null || (applicationInfo = applicationCurrentApplication.getApplicationInfo()) == null) ? null : applicationInfo.sourceDir;
                        return str == null ? "" : str;
                    case 6:
                        return OplusSysUiSchedMgr.getThreadAffinityMethod_delegate$lambda$6();
                    default:
                        return Process.class.getMethod("setThreadAffinity", Integer.TYPE, byte[].class);
                }
            }
        });
        OplusSysUiSchedMgr$$ExternalSyntheticLambda8 oplusSysUiSchedMgr$$ExternalSyntheticLambda8 = new OplusSysUiSchedMgr$$ExternalSyntheticLambda8();
        oplusSysUiSchedMgr$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        this.backgroundHandler$delegate = LazyKt__LazyJVMKt.lazy(oplusSysUiSchedMgr$$ExternalSyntheticLambda8);
    }

    private final long getDelayMs() {
        return ((Number) this.delayMs$delegate.getValue()).longValue();
    }

    private final Method getGetThreadAffinityMethod() {
        return (Method) this.getThreadAffinityMethod$delegate.getValue();
    }

    public static final OplusSysUiSchedMgr getInstance() {
        return Companion.getInstance();
    }

    private final Method getSetThreadAffinityMethod() {
        return (Method) this.setThreadAffinityMethod$delegate.getValue();
    }

    private final String getSysuiApkPath() {
        return (String) this.sysuiApkPath$delegate.getValue();
    }

    private final int getSysuiApkStartDexIndex() {
        return ((Number) this.sysuiApkStartDexIndex$delegate.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method getThreadAffinityMethod_delegate$lambda$6() {
        return Process.class.getMethod("getThreadAffinity", Integer.TYPE);
    }

    private final int getTrimCacheValue() {
        return ((Number) this.trimCacheValue$delegate.getValue()).intValue();
    }

    private final int getTrimMemoryValue() {
        return ((Number) this.trimMemoryValue$delegate.getValue()).intValue();
    }

    private final int getUnlockCleanMaxCount() {
        return ((Number) this.unlockCleanMaxCount$delegate.getValue()).intValue();
    }

    public final synchronized void bindMainThreadToCpu7() {
        byte[] bArr;
        try {
            if (this.originalMainThreadAffinity != null) {
                return;
            }
            int iMyPid = Process.myPid();
            try {
                try {
                    Object objInvoke = getGetThreadAffinityMethod().invoke(null, Integer.valueOf(iMyPid));
                    bArr = objInvoke instanceof byte[] ? (byte[]) objInvoke : null;
                } catch (Exception e) {
                    LogUtil.e(LogUtil.TAG_COMMON, TAG, "bindMainThreadToCpu7 failed, tid=" + iMyPid, e);
                }
            } catch (LinkageError e2) {
                LogUtil.e(LogUtil.TAG_COMMON, TAG, "Thread affinity API unavailable, tid=" + iMyPid, e2);
            }
            if (bArr != null) {
                for (byte b : bArr) {
                    if (b != 0) {
                        BitSet bitSet = new BitSet();
                        bitSet.set(7);
                        boolean zBooleanValue = ((Boolean) getSetThreadAffinityMethod().invoke(null, Integer.valueOf(iMyPid), bitSet.toByteArray())).booleanValue();
                        if (zBooleanValue) {
                            this.originalMainThreadAffinity = bArr;
                        }
                        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "bindMainThreadToCpu7 tid=" + iMyPid + ", result=" + zBooleanValue, null, 8);
                        return;
                    }
                }
            }
            LogUtil.w$default(LogUtil.TAG_COMMON, TAG, "Cannot read main thread affinity, tid=" + iMyPid, null, 8);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void freeApkFilePages() {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            String[] strArr = {getSysuiApkPath(), "*.apk", "*.jar", "*.ttf"};
            int[] iArr = {getSysuiApkStartDexIndex(), 0, 0, 0};
            LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "freeFilePages fileList=" + Arrays.toString(strArr) + ", startList=" + Arrays.toString(iArr) + ", result=" + FilePageManager.freeFilePages(strArr, iArr, -1, false) + ", cost=" + (SystemClock.uptimeMillis() - jUptimeMillis), null, 8);
        } catch (Exception e) {
            LogUtil.e$default(LogUtil.TAG_COMMON, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("freeFilePages failed: ", e), null, 8);
        }
    }

    public final Handler getBackgroundHandler() {
        return (Handler) this.backgroundHandler$delegate.getValue();
    }

    public final void releaseSysResource(UafSceneEvent uafSceneEvent) {
        try {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "OplusSysUiSchedMgr-->".concat("releaseUafSysResource for event: " + uafSceneEvent));
            }
            this.osenseResClient.releaseSysResource(uafSceneEvent.getId());
            Trace.asyncTraceForTrackEnd(8L, TRACK_NAME, uafSceneEvent.getId());
        } catch (Throwable th) {
            LogUtil.e$default(LogUtil.TAG_COMMON, TAG, "releaseSysResource error for event: " + uafSceneEvent.getId() + ", msg: " + th.getMessage(), null, 8);
        }
    }

    public final void reportKeyThread(String str, int i, UafSceneEvent uafSceneEvent, boolean z) {
        try {
            this.osenseResClient.reportKeyThread(str, i, uafSceneEvent.getId(), (Bundle) null);
            if (z) {
                requestSysResource(uafSceneEvent);
            }
        } catch (Throwable th) {
            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("reportKeyThread error for event: ", str, ", msg: ");
            sbM.append(th.getMessage());
            LogUtil.e$default(LogUtil.TAG_COMMON, TAG, sbM.toString(), null, 8);
        }
    }

    public final void requestSysResource(UafSceneEvent uafSceneEvent, String str) {
        try {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "OplusSysUiSchedMgr-->".concat("requestUafSysResource for event: " + uafSceneEvent + ", extraMsg: " + str));
            }
            Trace.asyncTraceForTrackEnd(8L, TRACK_NAME, uafSceneEvent.getId());
            String str2 = "eventId=" + uafSceneEvent.getId();
            if (!StringsKt__StringsKt.isBlank(str)) {
                str2 = str2 + ", " + str;
            }
            Trace.asyncTraceForTrackBegin(8L, TRACK_NAME, str2, uafSceneEvent.getId());
            this.osenseResClient.requestSysResource(uafSceneEvent.getId(), (Bundle) null);
        } catch (Throwable th) {
            LogUtil.e$default(LogUtil.TAG_COMMON, TAG, "requestUafSysResource error for event: " + uafSceneEvent.getId() + ", msg: " + th.getMessage(), null, 8);
        }
    }

    public final void schedForNotificationShadeExpand(boolean z) {
        boolean z2 = this.isNotificationShadeExpanded;
        if (z) {
            if (!z2) {
                requestSysResource(UafSceneEvent.SHADE_EXPAND_PENDING);
                this.isNotificationShadeExpanded = true;
                return;
            } else {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "OplusSysUiSchedMgr-->NotificationShade is already expanded");
                    return;
                }
                return;
            }
        }
        if (z2) {
            releaseSysResource(UafSceneEvent.SHADE_EXPAND_PENDING);
            this.isNotificationShadeExpanded = false;
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "OplusSysUiSchedMgr-->NotificationShade is not expanded");
        }
    }

    public final void schedForSeedlingAnimation(boolean z, String str, int i, boolean z2) {
        if (!z) {
            releaseSysResource(UafSceneEvent.SEEDLING_ANIMATION);
            if (z2) {
                schedForSystemUiSwitched(0);
                return;
            }
            return;
        }
        PerformanceUtils.notifySFAnimating(i);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "PerformanceUtils-->notifyAnimationSeedling notifySFAnimating done");
        }
        requestSysResource(UafSceneEvent.SEEDLING_ANIMATION, "animationType=" + str);
        if (z2) {
            schedForSystemUiSwitched(1);
        }
    }

    public final void schedForSeedlingEventTriggered(boolean z, String str) {
        if (!z) {
            releaseSysResource(UafSceneEvent.SEEDLING_EVENT_TRIGGERED);
            return;
        }
        requestSysResource(UafSceneEvent.SEEDLING_EVENT_TRIGGERED, "eventType=" + str);
    }

    public final void schedForSystemUiSwitched(int i) {
        int i2 = this.notifyUiSwitchCount;
        try {
            if (i == 1) {
                this.notifyUiSwitchCount = i2 + 1;
            } else {
                int i3 = i2 - 1;
                this.notifyUiSwitchCount = i3;
                if (i3 > 0) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                        Log.d("SystemUi--Common", "OplusSysUiSchedMgr-->".concat("needUiSwitch " + i));
                        return;
                    }
                    return;
                }
            }
            OplusActivityTaskManager.getInstance().notifyUiSwitched("com.android.systemui", i);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "OplusSysUiSchedMgr-->".concat("notifyUiSwitched: " + i));
            }
        } catch (RemoteException e) {
            LogUtil.e$default(LogUtil.TAG_COMMON, TAG, "Failed to call notifyUiSwitched: " + e.getMessage(), null, 8);
        }
    }

    public final void schedForVolumeDialog(boolean z) {
        if (z) {
            requestSysResource(UafSceneEvent.VOLUME_DIALOG_SHOWING);
        } else {
            releaseSysResource(UafSceneEvent.VOLUME_DIALOG_SHOWING);
        }
    }

    public final void setScreenOffThresholdReached(boolean z) {
        this.screenOffThresholdReached = z;
    }

    public final void trimMemory(String str) {
        Trace.traceBegin(8L, "trimMemory for " + str);
        try {
            try {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "OplusSysUiSchedMgr-->".concat("trimMemory for " + str + ", trimMemoryValue: " + getTrimMemoryValue() + ", trimCacheValue: " + getTrimCacheValue()));
                }
                if (getTrimMemoryValue() >= 0) {
                    WindowManagerGlobal.getInstance().trimMemory(getTrimMemoryValue());
                }
                if (getTrimCacheValue() >= 0) {
                    WindowManagerGlobal.getInstance().trimCaches(getTrimCacheValue());
                }
                if (this.screenOffThresholdReached && Intrinsics.areEqual(str, "keyguard gone") && this.unlockCleanCount.get() < getUnlockCleanMaxCount()) {
                    this.screenOffThresholdReached = false;
                    OCDHandler subHandler = OplusUiOffloadThread.Companion.getInstance().getSubHandler();
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
                    anonymousClass2.this$0 = this;
                    VarHandle.storeStoreFence();
                    subHandler.postDelayed(anonymousClass2, getDelayMs());
                }
                Trace.traceEnd(8L);
            } catch (Exception e) {
                LogUtil.e(LogUtil.TAG_COMMON, TAG, "trim error", e);
                Trace.traceEnd(8L);
            }
        } catch (Throwable th) {
            Trace.traceEnd(8L);
            throw th;
        }
    }

    public final synchronized void unbindMainThreadFromCpu7() {
        try {
            byte[] bArr = this.originalMainThreadAffinity;
            if (bArr == null) {
                return;
            }
            int iMyPid = Process.myPid();
            try {
                boolean zBooleanValue = ((Boolean) getSetThreadAffinityMethod().invoke(null, Integer.valueOf(iMyPid), bArr)).booleanValue();
                if (zBooleanValue) {
                    this.originalMainThreadAffinity = null;
                }
                LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "unbindMainThreadFromCpu7 tid=" + iMyPid + ", result=" + zBooleanValue, null, 8);
            } catch (Exception e) {
                LogUtil.e(LogUtil.TAG_COMMON, TAG, "unbindMainThreadFromCpu7 failed, tid=" + iMyPid, e);
            } catch (LinkageError e2) {
                LogUtil.e(LogUtil.TAG_COMMON, TAG, "Cannot restore thread affinity, tid=" + iMyPid, e2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void requestSysResource(UafSceneEvent uafSceneEvent) {
        requestSysResource(uafSceneEvent, "");
    }
}
