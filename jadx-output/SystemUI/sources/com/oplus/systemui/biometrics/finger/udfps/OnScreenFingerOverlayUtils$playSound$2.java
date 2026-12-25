package com.oplus.systemui.biometrics.finger.udfps;

import android.content.res.Resources;
import android.media.AudioManager;
import android.media.SoundPool;
import android.os.Handler;
import android.util.Log;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OnScreenFingerOverlayUtils$playSound$2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OnScreenFingerOverlayUtils this$0;

    public /* synthetic */ OnScreenFingerOverlayUtils$playSound$2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        int i = 2;
        switch (this.$r8$classId) {
            case 0:
                SoundPool soundPool = this.this$0.mSoundPool;
                soundPool.getClass();
                soundPool.stop(this.this$0.mOpticalTouchSound);
                AudioManager audioManager = this.this$0.mAudioManager;
                Integer numValueOf = audioManager != null ? Integer.valueOf(audioManager.getStreamVolume(2)) : null;
                if (numValueOf != null) {
                    OnScreenFingerOverlayUtils onScreenFingerOverlayUtils = this.this$0;
                    int iIntValue = numValueOf.intValue();
                    if (iIntValue != 0) {
                        SoundPool soundPool2 = onScreenFingerOverlayUtils.mSoundPool;
                        if (soundPool2 != null) {
                            float f = iIntValue;
                            soundPool2.play(onScreenFingerOverlayUtils.mOpticalTouchSound, f, f, 1, 0, 1.0f);
                            break;
                        }
                    } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "OnScreenFingerOverlayUtils-->playSound ring volume is 0");
                        break;
                    }
                }
                break;
            case 1:
                OnScreenFingerOverlayUtils onScreenFingerOverlayUtils2 = this.this$0;
                onScreenFingerOverlayUtils2.loadOpticalAnim();
                Handler workHandler = KeyguardFingerprintUtils.INSTANCE.getWorkHandler();
                if (workHandler != null) {
                    OnScreenFingerOverlayUtils$playSound$2 onScreenFingerOverlayUtils$playSound$2 = new OnScreenFingerOverlayUtils$playSound$2(3);
                    onScreenFingerOverlayUtils$playSound$2.this$0 = onScreenFingerOverlayUtils2;
                    VarHandle.storeStoreFence();
                    workHandler.post(onScreenFingerOverlayUtils$playSound$2);
                    break;
                }
                break;
            case 2:
                this.this$0.keyguardUpdateMonitor.updateFingerprintListeningState(2);
                break;
            default:
                KgdLogUtil.i("OnScreenFingerOverlayUtils", "onReceiveOverlayChanged");
                this.this$0.setIsOverlayReplacing(false);
                Handler mainHandler = SystemUIThreadUtil.getMainHandler();
                OnScreenFingerOverlayUtils onScreenFingerOverlayUtils3 = this.this$0;
                OnScreenFingerOverlayUtils$playSound$2 onScreenFingerOverlayUtils$playSound$22 = new OnScreenFingerOverlayUtils$playSound$2(i);
                onScreenFingerOverlayUtils$playSound$22.this$0 = onScreenFingerOverlayUtils3;
                VarHandle.storeStoreFence();
                mainHandler.post(onScreenFingerOverlayUtils$playSound$22);
                break;
        }
    }
}
