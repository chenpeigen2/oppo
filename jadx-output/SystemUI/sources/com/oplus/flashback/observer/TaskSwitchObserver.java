package com.oplus.flashback.observer;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.flashback.manager.FlashBackManager;
import com.oplus.flashback.utils.DumpHelper;
import com.oplus.flashback.utils.IDumper;
import com.oplus.flashback.utils.LogUtils;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TaskSwitchObserver implements IDumper {
    public static final TaskSwitchObserver INSTANCE;
    private static final String TAG = "TaskSwitchObserver";
    private static IAppSwitchCallback mAppSwitchCallback;
    private static final HashSet<String> mBlackListedPackages;
    private static String mFrontAppName;
    private static final Object mLock;
    private static String mPrimaryAppName;
    private static String mSecondaryAppName;
    private static final ArrayList<String> mSecurePackages;

    static {
        TaskSwitchObserver taskSwitchObserver = new TaskSwitchObserver();
        INSTANCE = taskSwitchObserver;
        mBlackListedPackages = new HashSet<>();
        mSecurePackages = new ArrayList<>();
        mFrontAppName = "";
        mLock = new Object();
        DumpHelper.registerDumper("front", taskSwitchObserver);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean isFront(java.lang.String r3) {
        /*
            boolean r0 = com.oplus.flashback.manager.ConfigurationManager.mDebugShowInForeground
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            java.lang.Object r0 = com.oplus.flashback.observer.TaskSwitchObserver.mLock
            monitor-enter(r0)
            java.lang.String r2 = com.oplus.flashback.observer.TaskSwitchObserver.mPrimaryAppName     // Catch: java.lang.Throwable -> L1a
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)     // Catch: java.lang.Throwable -> L1a
            if (r2 != 0) goto L1c
            java.lang.String r2 = com.oplus.flashback.observer.TaskSwitchObserver.mSecondaryAppName     // Catch: java.lang.Throwable -> L1a
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)     // Catch: java.lang.Throwable -> L1a
            if (r3 == 0) goto L1d
            goto L1c
        L1a:
            r3 = move-exception
            goto L1f
        L1c:
            r1 = 1
        L1d:
            monitor-exit(r0)
            return r1
        L1f:
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.observer.TaskSwitchObserver.isFront(java.lang.String):boolean");
    }

    @Override // com.oplus.flashback.utils.IDumper
    public void dump(PrintWriter printWriter, String... strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("FrontApp:", "  mPrimaryAppName: ", printWriter);
        sbM.append(mPrimaryAppName);
        printWriter.println(sbM.toString());
        printWriter.println("  mSecondaryAppName: " + mSecondaryAppName);
    }

    @Override // com.oplus.flashback.utils.IDumper
    public void help(PrintWriter printWriter) {
        printWriter.println("TaskSwitchObserver:");
        printWriter.println("1. adb shell dumpsys activity service FlashViewsService front");
    }

    public final void onTaskStackChanged(String str, String str2) {
        IAppSwitchCallback iAppSwitchCallback;
        IAppSwitchCallback iAppSwitchCallback2;
        if (LogUtils.DEBUG_ALL) {
            LogUtils.i(TAG, "onTaskStackChanged " + str + ", " + str2);
        }
        synchronized (mLock) {
            try {
                if (!isFront(str)) {
                    INSTANCE.getClass();
                    if (str != null) {
                        IAppSwitchCallback iAppSwitchCallback3 = mAppSwitchCallback;
                        if (iAppSwitchCallback3 != null) {
                            ((FlashBackManager) iAppSwitchCallback3).onAppEnter(str, -1);
                        }
                        ZoomWindowObserver.INSTANCE.removeZoomWindow(str);
                    }
                }
                if (!isFront(str2)) {
                    INSTANCE.getClass();
                    if (str2 != null) {
                        IAppSwitchCallback iAppSwitchCallback4 = mAppSwitchCallback;
                        if (iAppSwitchCallback4 != null) {
                            ((FlashBackManager) iAppSwitchCallback4).onAppEnter(str2, -1);
                        }
                        ZoomWindowObserver.INSTANCE.removeZoomWindow(str2);
                    }
                }
                if (!Intrinsics.areEqual(mPrimaryAppName, str) && !Intrinsics.areEqual(mPrimaryAppName, str2)) {
                    TaskSwitchObserver taskSwitchObserver = INSTANCE;
                    String str3 = mPrimaryAppName;
                    taskSwitchObserver.getClass();
                    if (str3 != null && (iAppSwitchCallback2 = mAppSwitchCallback) != null) {
                        ((FlashBackManager) iAppSwitchCallback2).onAppExit(str3, -1);
                    }
                }
                if (!Intrinsics.areEqual(mSecondaryAppName, str) && !Intrinsics.areEqual(mSecondaryAppName, str2)) {
                    TaskSwitchObserver taskSwitchObserver2 = INSTANCE;
                    String str4 = mSecondaryAppName;
                    taskSwitchObserver2.getClass();
                    if (str4 != null && (iAppSwitchCallback = mAppSwitchCallback) != null) {
                        ((FlashBackManager) iAppSwitchCallback).onAppExit(str4, -1);
                    }
                }
                mPrimaryAppName = str;
                mSecondaryAppName = str2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void registerAppSwitchCallback(IAppSwitchCallback iAppSwitchCallback) throws NoSuchMethodException, SecurityException {
        mAppSwitchCallback = iAppSwitchCallback;
        ZoomWindowObserver.INSTANCE.registerAppSwitchCallback(iAppSwitchCallback);
    }
}
