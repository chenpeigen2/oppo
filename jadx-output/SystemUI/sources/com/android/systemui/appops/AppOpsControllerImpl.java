package com.android.systemui.appops;

import android.app.AppOpsManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.customize.OplusCustomizeCommonManager;
import android.os.oplusdevicepolicy.OplusDevicepolicyManager;
import android.permission.PermissionManager;
import android.util.ArraySet;
import android.util.SparseArray;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.appops.AppOpsController;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.privacy.PrivacyDialogController;
import com.android.systemui.privacy.PrivacyDialogControllerV2;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
import com.android.systemui.util.Assert;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.heytap.accessory.constant.AFConstants;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class AppOpsControllerImpl extends BroadcastReceiver implements AppOpsController, AppOpsManager.OnOpActiveChangedListener, AppOpsManager.OnOpNotedInternalListener, IndividualSensorPrivacyController.Callback, Dumpable {
    public static final int[] OPS;
    public static final int[] OPS_CAMERA;
    public static final int[] OPS_LOC;

    @VisibleForTesting
    protected static final int[] OPS_MIC;
    public List dotHidePkgs;
    public final AppOpsManager mAppOps;
    public final AudioManager mAudioManager;
    public H mBGHandler;
    public final Executor mBgExecutor;
    public boolean mCameraDisabled;
    public final SystemClock mClock;
    public final Context mContext;
    public final BroadcastDispatcher mDispatcher;
    public boolean mListening;
    public boolean mMicMuted;
    public final AnonymousClass2 mRecordDotHideObserver;
    public final IndividualSensorPrivacyController mSensorPrivacyController;
    public final List mCallbacks = new ArrayList();
    public final SparseArray mCallbacksByCode = new SparseArray();
    public final List mActiveItems = new ArrayList();
    public final List mNotedItems = new ArrayList();
    public final SparseArray mRecordingsByUid = new SparseArray();
    public final AnonymousClass1 mAudioRecordingCallback = new AnonymousClass1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.appops.AppOpsControllerImpl$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 extends AudioManager.AudioRecordingCallback {
        public AnonymousClass1() {
        }

        @Override // android.media.AudioManager.AudioRecordingCallback
        public final void onRecordingConfigChanged(List list) {
            synchronized (AppOpsControllerImpl.this.mActiveItems) {
                try {
                    AppOpsControllerImpl.this.mRecordingsByUid.clear();
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        AudioRecordingConfiguration audioRecordingConfiguration = (AudioRecordingConfiguration) list.get(i);
                        ArrayList arrayList = (ArrayList) AppOpsControllerImpl.this.mRecordingsByUid.get(audioRecordingConfiguration.getClientUid());
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            AppOpsControllerImpl.this.mRecordingsByUid.put(audioRecordingConfiguration.getClientUid(), arrayList);
                        }
                        arrayList.add(audioRecordingConfiguration);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            AppOpsControllerImpl.this.updateSensorDisabledStatus();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class H extends Handler {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.appops.AppOpsControllerImpl$H$1, reason: invalid class name */
        /* loaded from: classes2.dex */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ H this$1;
            public /* synthetic */ AppOpItem val$item;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                AppOpsControllerImpl appOpsControllerImpl = AppOpsControllerImpl.this;
                int code = this.val$item.getCode();
                int uid = this.val$item.getUid();
                String packageName = this.val$item.getPackageName();
                synchronized (appOpsControllerImpl.mNotedItems) {
                    try {
                        AppOpItem appOpItemLocked = AppOpsControllerImpl.getAppOpItemLocked(appOpsControllerImpl.mNotedItems, code, uid, packageName);
                        if (appOpItemLocked == null) {
                            return;
                        }
                        appOpsControllerImpl.mNotedItems.remove(appOpItemLocked);
                        synchronized (appOpsControllerImpl.mActiveItems) {
                            z = AppOpsControllerImpl.getAppOpItemLocked(appOpsControllerImpl.mActiveItems, code, uid, packageName) != null;
                        }
                        if (z) {
                            return;
                        }
                        appOpsControllerImpl.notifySuscribersWorker(code, uid, packageName, false);
                    } finally {
                    }
                }
            }
        }

        public H(Looper looper) {
            super(looper);
        }
    }

    static {
        int[] iArr = {27, 100, 120, 136, AFConstants.ACTION_DEVICE_RECONNECT};
        OPS_MIC = iArr;
        int[] iArr2 = {26, 101};
        OPS_CAMERA = iArr2;
        int[] iArr3 = {1, 0, 42};
        OPS_LOC = iArr3;
        int[][] iArr4 = {iArr, iArr2, iArr3, new int[]{24}};
        int length = 0;
        for (int i = 0; i < 4; i++) {
            int[] iArr5 = iArr4[i];
            if (iArr5 != null && iArr5.length != 0) {
                length += iArr5.length;
            }
        }
        int[] iArr6 = new int[length];
        int length2 = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int[] iArr7 = iArr4[i2];
            if (iArr7 != null && iArr7.length != 0) {
                System.arraycopy(iArr7, 0, iArr6, length2, iArr7.length);
                length2 += iArr7.length;
            }
        }
        OPS = iArr6;
    }

    public AppOpsControllerImpl(Context context, Looper looper, Executor executor, DumpManager dumpManager, AudioManager audioManager, IndividualSensorPrivacyController individualSensorPrivacyController, BroadcastDispatcher broadcastDispatcher, SystemClock systemClock) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRecordDotHideObserver = anonymousClass2;
        this.mDispatcher = broadcastDispatcher;
        this.mAppOps = (AppOpsManager) context.getSystemService("appops");
        this.mBGHandler = new H(looper);
        this.mBgExecutor = executor;
        int length = OPS.length;
        for (int i = 0; i < length; i++) {
            this.mCallbacksByCode.put(OPS[i], new ArraySet());
        }
        this.mAudioManager = audioManager;
        this.mSensorPrivacyController = individualSensorPrivacyController;
        this.mMicMuted = audioManager.isMicrophoneMute() || ((IndividualSensorPrivacyControllerImpl) individualSensorPrivacyController).isSensorBlocked(1);
        this.mCameraDisabled = ((IndividualSensorPrivacyControllerImpl) individualSensorPrivacyController).isSensorBlocked(2);
        this.mContext = context;
        this.mClock = systemClock;
        dumpManager.registerDumpable("AppOpsControllerImpl", this);
        OplusDevicepolicyManager oplusDevicepolicyManager = OplusDevicepolicyManager.getInstance();
        if (oplusDevicepolicyManager != null) {
            oplusDevicepolicyManager.registerOplusDevicepolicyObserver("persist.sys.recording_green_dot_hide", this.mRecordDotHideObserver);
            ArrayList<String> stringArrayList = OplusCustomizeCommonManager.getInstance(context).getPolicy(18010, new Bundle()).getStringArrayList("PACKAGE_NAMES");
            if (stringArrayList != null) {
                PrivacyDialogController.Companion.setMDotHidePkgs(stringArrayList);
                PrivacyDialogControllerV2.Companion.setMDotHidePkgs(stringArrayList);
            }
        }
    }

    public static AppOpItem getAppOpItemLocked(List list, int i, int i2, String str) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            AppOpItem appOpItem = (AppOpItem) list.get(i3);
            if (appOpItem.getCode() == i && appOpItem.getUid() == i2 && appOpItem.getPackageName().equals(str)) {
                return appOpItem;
            }
        }
        return null;
    }

    public final void addCallback(int[] iArr, AppOpsController.Callback callback) {
        int length = iArr.length;
        boolean z = false;
        for (int i = 0; i < length; i++) {
            if (this.mCallbacksByCode.contains(iArr[i])) {
                ((Set) this.mCallbacksByCode.get(iArr[i])).add(callback);
                z = true;
            }
        }
        if (z) {
            this.mCallbacks.add(callback);
        }
        if (this.mCallbacks.isEmpty()) {
            return;
        }
        setListening(true);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("AppOpsController state:", "  Listening: ", printWriter);
        sbM.append(this.mListening);
        printWriter.println(sbM.toString());
        printWriter.println("  Active Items:");
        for (int i = 0; i < ((ArrayList) this.mActiveItems).size(); i++) {
            AppOpItem appOpItem = (AppOpItem) ((ArrayList) this.mActiveItems).get(i);
            printWriter.print("    ");
            printWriter.println(appOpItem.toString());
        }
        printWriter.println("  Noted Items:");
        for (int i2 = 0; i2 < ((ArrayList) this.mNotedItems).size(); i2++) {
            AppOpItem appOpItem2 = (AppOpItem) ((ArrayList) this.mNotedItems).get(i2);
            printWriter.print("    ");
            printWriter.println(appOpItem2.toString());
        }
    }

    public final List getActiveAppOps(boolean z) {
        int i;
        Assert.isNotMainThread();
        ArrayList arrayList = new ArrayList();
        synchronized (this.mActiveItems) {
            try {
                int size = ((ArrayList) this.mActiveItems).size();
                for (int i2 = 0; i2 < size; i2++) {
                    AppOpItem appOpItem = (AppOpItem) ((ArrayList) this.mActiveItems).get(i2);
                    if (isUserVisible(appOpItem.getPackageName()) && (z || !appOpItem.mIsDisabled)) {
                        arrayList.add(appOpItem);
                    }
                }
            } finally {
            }
        }
        synchronized (this.mNotedItems) {
            try {
                int size2 = ((ArrayList) this.mNotedItems).size();
                for (i = 0; i < size2; i++) {
                    AppOpItem appOpItem2 = (AppOpItem) ((ArrayList) this.mNotedItems).get(i);
                    if (isUserVisible(appOpItem2.getPackageName())) {
                        arrayList.add(appOpItem2);
                    }
                }
            } finally {
            }
        }
        return arrayList;
    }

    public final boolean isAllRecordingPausedLocked(int i) {
        if (this.mMicMuted) {
            return true;
        }
        List list = (List) this.mRecordingsByUid.get(i);
        if (list == null) {
            return false;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!((AudioRecordingConfiguration) list.get(i2)).isClientSilenced()) {
                return false;
            }
        }
        return true;
    }

    public final boolean isUserVisible(String str) throws Resources.NotFoundException {
        for (String str2 : this.mContext.getResources().getStringArray(R.array.microphone_whitelist)) {
            if (str != null && str.equals(str2)) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("package: ", str, " isUserVisible false", "AppOpsControllerImpl");
                return false;
            }
        }
        List list = this.dotHidePkgs;
        if (list == null || !list.contains(str)) {
            return PermissionManager.shouldShowPackageForIndicatorCached(this.mContext, str);
        }
        return false;
    }

    public final void notifySuscribers(int i, int i2, String str, boolean z) {
        H h = this.mBGHandler;
        AppOpsControllerImpl$$ExternalSyntheticLambda1 appOpsControllerImpl$$ExternalSyntheticLambda1 = new AppOpsControllerImpl$$ExternalSyntheticLambda1();
        appOpsControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
        appOpsControllerImpl$$ExternalSyntheticLambda1.f$1 = i;
        appOpsControllerImpl$$ExternalSyntheticLambda1.f$2 = i2;
        appOpsControllerImpl$$ExternalSyntheticLambda1.f$3 = str;
        appOpsControllerImpl$$ExternalSyntheticLambda1.f$4 = z;
        VarHandle.storeStoreFence();
        h.post(appOpsControllerImpl$$ExternalSyntheticLambda1);
    }

    public final void notifySuscribersWorker(int i, int i2, String str, boolean z) {
        if (this.mCallbacksByCode.contains(i) && isUserVisible(str)) {
            Iterator it = ((Set) this.mCallbacksByCode.get(i)).iterator();
            while (it.hasNext()) {
                ((AppOpsController.Callback) it.next()).onActiveStateChanged(i, i2, str, z);
            }
        }
    }

    public final void onOpActiveChanged(String str, int i, String str2, String str3, int i2, boolean z, int i3, int i4) {
        int i5;
        String str4;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int iStrOpToOp = AppOpsManager.strOpToOp(str);
        if (z && i4 != -1 && i3 != 0 && (i3 & 1) == 0 && (i3 & 8) == 0) {
            return;
        }
        synchronized (this.mActiveItems) {
            try {
                AppOpItem appOpItemLocked = getAppOpItemLocked(this.mActiveItems, iStrOpToOp, i, str2);
                if (appOpItemLocked == null && z) {
                    ((SystemClockImpl) this.mClock).getClass();
                    i5 = i;
                    str4 = str2;
                    AppOpItem appOpItem = new AppOpItem(iStrOpToOp, i5, android.os.SystemClock.elapsedRealtime(), str4);
                    int i6 = 0;
                    while (true) {
                        int[] iArr = OPS_MIC;
                        if (i6 >= iArr.length) {
                            z4 = false;
                            break;
                        } else {
                            if (iStrOpToOp == iArr[i6]) {
                                z4 = true;
                                break;
                            }
                            i6++;
                        }
                    }
                    if (z4) {
                        appOpItem.setDisabled(isAllRecordingPausedLocked(i5));
                    } else {
                        int i7 = 0;
                        while (true) {
                            int[] iArr2 = OPS_CAMERA;
                            if (i7 >= 2) {
                                z5 = false;
                                break;
                            } else {
                                if (iStrOpToOp == iArr2[i7]) {
                                    z5 = true;
                                    break;
                                }
                                i7++;
                            }
                        }
                        if (z5) {
                            appOpItem.setDisabled(this.mCameraDisabled);
                        }
                    }
                    this.mActiveItems.add(appOpItem);
                    z2 = !appOpItem.mIsDisabled;
                } else {
                    i5 = i;
                    str4 = str2;
                    if (appOpItemLocked == null || z) {
                        z2 = false;
                    } else {
                        this.mActiveItems.remove(appOpItemLocked);
                        z2 = true;
                    }
                }
            } finally {
            }
        }
        if (z2) {
            synchronized (this.mNotedItems) {
                z3 = getAppOpItemLocked(this.mNotedItems, iStrOpToOp, i5, str4) != null;
            }
            if (z3) {
                return;
            }
            notifySuscribers(iStrOpToOp, i5, str4, z);
        }
    }

    public final void onOpNoted(int i, int i2, String str, String str2, int i3, int i4) {
        AppOpItem appOpItemLocked;
        int i5;
        int i6;
        String str3;
        boolean z;
        long j;
        boolean z2;
        if (i4 != 0) {
            return;
        }
        synchronized (this.mNotedItems) {
            try {
                appOpItemLocked = getAppOpItemLocked(this.mNotedItems, i, i2, str);
                if (appOpItemLocked == null) {
                    ((SystemClockImpl) this.mClock).getClass();
                    i5 = i;
                    i6 = i2;
                    str3 = str;
                    AppOpItem appOpItem = new AppOpItem(i5, i6, android.os.SystemClock.elapsedRealtime(), str3);
                    this.mNotedItems.add(appOpItem);
                    z = true;
                    appOpItemLocked = appOpItem;
                } else {
                    i5 = i;
                    i6 = i2;
                    str3 = str;
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.mBGHandler.removeCallbacksAndMessages(appOpItemLocked);
        int i7 = 0;
        while (true) {
            int[] iArr = OPS_LOC;
            if (i7 >= 3) {
                j = 5000;
                break;
            } else {
                if (i5 == iArr[i7]) {
                    j = 10000;
                    break;
                }
                i7++;
            }
        }
        H h = this.mBGHandler;
        h.removeCallbacksAndMessages(appOpItemLocked);
        H.AnonymousClass1 anonymousClass1 = new H.AnonymousClass1();
        anonymousClass1.this$1 = h;
        anonymousClass1.val$item = appOpItemLocked;
        VarHandle.storeStoreFence();
        h.postDelayed(anonymousClass1, appOpItemLocked, j);
        if (z) {
            synchronized (this.mActiveItems) {
                z2 = getAppOpItemLocked(this.mActiveItems, i5, i6, str3) != null;
            }
            if (z2) {
                return;
            }
            notifySuscribers(i5, i6, str3, true);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean z = true;
        if (!this.mAudioManager.isMicrophoneMute() && !((IndividualSensorPrivacyControllerImpl) this.mSensorPrivacyController).isSensorBlocked(1)) {
            z = false;
        }
        this.mMicMuted = z;
        updateSensorDisabledStatus();
    }

    @Override // com.android.systemui.statusbar.policy.IndividualSensorPrivacyController.Callback
    public final void onSensorBlockedChanged(int i, boolean z) {
        H h = this.mBGHandler;
        AppOpsControllerImpl$$ExternalSyntheticLambda0 appOpsControllerImpl$$ExternalSyntheticLambda0 = new AppOpsControllerImpl$$ExternalSyntheticLambda0();
        appOpsControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        appOpsControllerImpl$$ExternalSyntheticLambda0.f$1 = i;
        appOpsControllerImpl$$ExternalSyntheticLambda0.f$2 = z;
        VarHandle.storeStoreFence();
        h.post(appOpsControllerImpl$$ExternalSyntheticLambda0);
    }

    @VisibleForTesting
    public void setBGHandler(H h) {
        this.mBGHandler = h;
    }

    @VisibleForTesting
    public void setListening(boolean z) {
        this.mListening = z;
        Executor executor = this.mBgExecutor;
        AppOpsControllerImpl$$ExternalSyntheticLambda2 appOpsControllerImpl$$ExternalSyntheticLambda2 = new AppOpsControllerImpl$$ExternalSyntheticLambda2();
        appOpsControllerImpl$$ExternalSyntheticLambda2.f$0 = this;
        appOpsControllerImpl$$ExternalSyntheticLambda2.f$1 = z;
        VarHandle.storeStoreFence();
        executor.execute(appOpsControllerImpl$$ExternalSyntheticLambda2);
    }

    public final void updateSensorDisabledStatus() {
        boolean z;
        boolean z2;
        boolean zIsAllRecordingPausedLocked;
        synchronized (this.mActiveItems) {
            try {
                int size = ((ArrayList) this.mActiveItems).size();
                for (int i = 0; i < size; i++) {
                    AppOpItem appOpItem = (AppOpItem) ((ArrayList) this.mActiveItems).get(i);
                    int code = appOpItem.getCode();
                    int i2 = 0;
                    while (true) {
                        int[] iArr = OPS_MIC;
                        if (i2 >= iArr.length) {
                            z = false;
                            break;
                        } else {
                            if (code == iArr[i2]) {
                                z = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    if (z) {
                        zIsAllRecordingPausedLocked = isAllRecordingPausedLocked(appOpItem.getUid());
                    } else {
                        int code2 = appOpItem.getCode();
                        int i3 = 0;
                        while (true) {
                            int[] iArr2 = OPS_CAMERA;
                            if (i3 >= 2) {
                                z2 = false;
                                break;
                            } else {
                                if (code2 == iArr2[i3]) {
                                    z2 = true;
                                    break;
                                }
                                i3++;
                            }
                        }
                        zIsAllRecordingPausedLocked = z2 ? this.mCameraDisabled : false;
                    }
                    if (appOpItem.mIsDisabled != zIsAllRecordingPausedLocked) {
                        appOpItem.setDisabled(zIsAllRecordingPausedLocked);
                        notifySuscribers(appOpItem.getCode(), appOpItem.getUid(), appOpItem.getPackageName(), !appOpItem.mIsDisabled);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.appops.AppOpsControllerImpl$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements OplusDevicepolicyManager.OplusDevicePolicyObserver {
        public /* synthetic */ AppOpsControllerImpl this$0;

        public final void onOplusDevicePolicyUpdate(String str, List list) {
            Fragment$5$$ExternalSyntheticOutline0.m("mRecordDotHideObserver onOplusDevicePolicyUpdate name = ", str, "AppOpsControllerImpl");
            this.this$0.dotHidePkgs = list;
            PrivacyDialogController.Companion.setMDotHidePkgs(list);
            PrivacyDialogControllerV2.Companion.setMDotHidePkgs(list);
        }

        public final void onOplusDevicePolicyUpdate(String str, String str2) {
            MotionLayout$$ExternalSyntheticOutline0.m("mRecordDotHideObserver onOplusDevicePolicyUpdate name = ", str, "AppOpsControllerImpl");
        }
    }

    @Override // com.android.systemui.appops.AppOpsController
    public List<AppOpItem> getActiveAppOps() {
        return getActiveAppOps(false);
    }

    @Override // android.app.AppOpsManager.OnOpActiveChangedListener
    public final void onOpActiveChanged(String str, int i, String str2, boolean z) {
        onOpActiveChanged(str, i, str2, null, 0, z, 0, -1);
    }
}
