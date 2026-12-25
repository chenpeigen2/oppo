package com.android.systemui.keyguard;

import android.content.Intent;
import android.media.SoundPool;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardViewController;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ KeyguardViewMediator$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                KeyguardViewMediator keyguardViewMediator = (KeyguardViewMediator) this.f$0;
                int i = this.f$1;
                Fragment$5$$ExternalSyntheticOutline0.m(keyguardViewMediator.mGoingAwayRequestedForUserId, "KeyguardViewMediator", new StringBuilder("keyguardGoingAway requested for userId: "));
                try {
                    keyguardViewMediator.mActivityTaskManagerService.keyguardGoingAway(i);
                    return;
                } catch (RemoteException e) {
                    keyguardViewMediator.mSurfaceBehindRemoteAnimationRequested = false;
                    Log.e("KeyguardViewMediator", "Failed to report keyguardGoingAway", e);
                    return;
                }
            case 1:
                KeyguardViewMediator keyguardViewMediator2 = (KeyguardViewMediator) this.f$0;
                int i2 = this.f$1;
                if (keyguardViewMediator2.mLockPatternUtils.isSecure(i2)) {
                    keyguardViewMediator2.mLockPatternUtils.getDevicePolicyManager().reportKeyguardDismissed(i2);
                    return;
                }
                return;
            case 2:
                KeyguardViewMediator keyguardViewMediator3 = (KeyguardViewMediator) this.f$0;
                int i3 = this.f$1;
                KgdLogUtil.i("KeyguardViewMediator", "playSound");
                keyguardViewMediator3.mLockSounds.stop(keyguardViewMediator3.mLockSoundStreamId);
                if (keyguardViewMediator3.mAudioManager.isStreamMute(keyguardViewMediator3.mUiSoundsStreamType)) {
                    return;
                }
                SoundPool soundPool = keyguardViewMediator3.mLockSounds;
                float f = keyguardViewMediator3.mLockSoundVolume;
                int iPlay = soundPool.play(i3, f, f, 1, 0, 1.0f);
                synchronized (keyguardViewMediator3) {
                    keyguardViewMediator3.mLockSoundStreamId = iPlay;
                }
                return;
            case 3:
                KeyguardViewMediator keyguardViewMediator4 = (KeyguardViewMediator) this.f$0;
                int i4 = this.f$1;
                KgdLogUtil.i("KeyguardViewMediator", "playSound");
                keyguardViewMediator4.mLockSounds.stop(keyguardViewMediator4.mLockSoundStreamId);
                if (keyguardViewMediator4.mAudioManager.isStreamMute(keyguardViewMediator4.mUiSoundsStreamType)) {
                    return;
                }
                SoundPool soundPool2 = keyguardViewMediator4.mLockSounds;
                float f2 = keyguardViewMediator4.mLockSoundVolume;
                int iPlay2 = soundPool2.play(i4, f2, f2, 1, 0, 1.0f);
                synchronized (keyguardViewMediator4) {
                    keyguardViewMediator4.mLockSoundStreamId = iPlay2;
                }
                return;
            default:
                KeyguardViewMediator.AnonymousClass15 anonymousClass15 = (KeyguardViewMediator.AnonymousClass15) this.f$0;
                int i5 = this.f$1;
                int selectedUserId = anonymousClass15.this$0.mSelectedUserInteractor.getSelectedUserId();
                KeyguardViewMediator keyguardViewMediator5 = anonymousClass15.this$0;
                if (keyguardViewMediator5.mGoingAwayRequestedForUserId != selectedUserId && !keyguardViewMediator5.mOplusKeyguardViewMediator.isMultiUserBeginSwitch() && anonymousClass15.this$0.mGoingAwayRequestedForUserId != OsBinderCacheUtils.getStudySpaceUserId()) {
                    Log.e("KeyguardViewMediator", "Not executing goingAwayRunnable() due to userId mismatch. Requested: " + anonymousClass15.this$0.mGoingAwayRequestedForUserId + ", current: " + selectedUserId);
                    anonymousClass15.this$0.mUpdateMonitor.setKeyguardGoingAway(false);
                    ((KeyguardViewController) anonymousClass15.this$0.mKeyguardViewControllerLazy.get()).setKeyguardGoingAwayState(false);
                    return;
                }
                Intent intent = KeyguardViewMediator.USER_PRESENT_INTENT;
                Process.myPid();
                Process.myTid();
                try {
                    try {
                        anonymousClass15.this$0.mOplusKeyguardViewMediator.keyguardGoingAway();
                        Log.i("KeyguardViewMediator", "keyguardGoingAway to WMS flags=0x" + Integer.toHexString(i5));
                        anonymousClass15.this$0.mActivityTaskManagerService.keyguardGoingAway(i5);
                    } catch (RemoteException e2) {
                        Log.e("KeyguardViewMediator", "Error while calling WindowManager", e2);
                    }
                    return;
                } finally {
                    OplusSysUiSchedMgr.getInstance().releaseSysResource(OplusSysUiSchedMgr.UafSceneEvent.KEYGUARD_GOING_AWAY);
                }
        }
    }
}
