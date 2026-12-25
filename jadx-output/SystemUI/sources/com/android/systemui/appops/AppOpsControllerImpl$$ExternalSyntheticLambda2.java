package com.android.systemui.appops;

import android.app.AppOpsManager;
import android.content.IntentFilter;
import com.android.systemui.appops.AppOpsControllerImpl;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AppOpsControllerImpl$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ AppOpsControllerImpl f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        AppOpsManager.OnOpNotedListener onOpNotedListener = this.f$0;
        boolean z = this.f$1;
        AppOpsManager appOpsManager = onOpNotedListener.mAppOps;
        if (!z) {
            appOpsManager.stopWatchingActive(onOpNotedListener);
            onOpNotedListener.mAppOps.stopWatchingNoted(onOpNotedListener);
            onOpNotedListener.mAudioManager.unregisterAudioRecordingCallback(onOpNotedListener.mAudioRecordingCallback);
            ((IndividualSensorPrivacyControllerImpl) onOpNotedListener.mSensorPrivacyController).removeCallback(onOpNotedListener);
            onOpNotedListener.mBGHandler.removeCallbacksAndMessages(null);
            onOpNotedListener.mDispatcher.unregisterReceiver(onOpNotedListener);
            synchronized (onOpNotedListener.mActiveItems) {
                onOpNotedListener.mActiveItems.clear();
                onOpNotedListener.mRecordingsByUid.clear();
            }
            synchronized (onOpNotedListener.mNotedItems) {
                onOpNotedListener.mNotedItems.clear();
            }
            return;
        }
        List<AppOpsManager.PackageOps> packagesForOps = appOpsManager.getPackagesForOps(AppOpsControllerImpl.OPS);
        if (packagesForOps != null) {
            for (AppOpsManager.PackageOps packageOps : packagesForOps) {
                for (AppOpsManager.OpEntry opEntry : packageOps.getOps()) {
                    for (Map.Entry entry : opEntry.getAttributedOpEntries().entrySet()) {
                        if (((AppOpsManager.AttributedOpEntry) entry.getValue()).isRunning()) {
                            onOpNotedListener.onOpActiveChanged(opEntry.getOpStr(), packageOps.getUid(), packageOps.getPackageName(), (String) entry.getKey(), 0, true, 0, -1);
                        }
                    }
                }
            }
        }
        AppOpsManager appOpsManager2 = onOpNotedListener.mAppOps;
        int[] iArr = AppOpsControllerImpl.OPS;
        appOpsManager2.startWatchingActive(iArr, onOpNotedListener);
        onOpNotedListener.mAppOps.startWatchingNoted(iArr, onOpNotedListener);
        onOpNotedListener.mAudioManager.registerAudioRecordingCallback(onOpNotedListener.mAudioRecordingCallback, onOpNotedListener.mBGHandler);
        ((IndividualSensorPrivacyControllerImpl) onOpNotedListener.mSensorPrivacyController).addCallback(onOpNotedListener);
        boolean z2 = true;
        if (!onOpNotedListener.mAudioManager.isMicrophoneMute() && !((IndividualSensorPrivacyControllerImpl) onOpNotedListener.mSensorPrivacyController).isSensorBlocked(1)) {
            z2 = false;
        }
        onOpNotedListener.mMicMuted = z2;
        onOpNotedListener.mCameraDisabled = ((IndividualSensorPrivacyControllerImpl) onOpNotedListener.mSensorPrivacyController).isSensorBlocked(2);
        AppOpsControllerImpl.H h = onOpNotedListener.mBGHandler;
        AppOpsControllerImpl$$ExternalSyntheticLambda3 appOpsControllerImpl$$ExternalSyntheticLambda3 = new AppOpsControllerImpl$$ExternalSyntheticLambda3();
        appOpsControllerImpl$$ExternalSyntheticLambda3.f$0 = onOpNotedListener;
        VarHandle.storeStoreFence();
        h.post(appOpsControllerImpl$$ExternalSyntheticLambda3);
        onOpNotedListener.mDispatcher.registerReceiverWithHandler(onOpNotedListener, new IntentFilter("android.media.action.MICROPHONE_MUTE_CHANGED"), onOpNotedListener.mBGHandler);
    }
}
