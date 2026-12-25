package com.oplus.systemui.aod.bitmoji.triggers;

import android.media.AudioAttributes;
import android.media.AudioPlaybackConfiguration;
import android.os.Handler;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.bitmoji.triggers.base.AudioTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger;
import com.oplus.systemui.aod.common.AodManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PhoneTrigger extends AudioTrigger {
    public int mPhoneState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UpdateMonitorCallback extends DelayTrigger.TriggerUpdateMonitorCallback {
        public UpdateMonitorCallback() {
            super();
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onPhoneStateChanged(int i) {
            PhoneTrigger phoneTrigger = PhoneTrigger.this;
            String str = phoneTrigger.mTag;
            if (phoneTrigger.mPhoneState != i) {
                phoneTrigger.mPhoneState = i;
                if (phoneTrigger.getHandler() == null) {
                    Log.e(str, "onPhoneStateChanged: handler is null");
                    return;
                }
                if (LogUtil.getNormalDebug()) {
                    MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "onPhoneStateChanged: phoneState= ", LogUtil.TAG_AOD, str);
                }
                boolean z = i == 2;
                Handler handler = phoneTrigger.getHandler();
                PhoneTrigger$UpdateMonitorCallback$$ExternalSyntheticLambda0 phoneTrigger$UpdateMonitorCallback$$ExternalSyntheticLambda0 = new PhoneTrigger$UpdateMonitorCallback$$ExternalSyntheticLambda0();
                phoneTrigger$UpdateMonitorCallback$$ExternalSyntheticLambda0.f$0 = this;
                phoneTrigger$UpdateMonitorCallback$$ExternalSyntheticLambda0.f$1 = z;
                VarHandle.storeStoreFence();
                handler.post(phoneTrigger$UpdateMonitorCallback$$ExternalSyntheticLambda0);
            }
        }
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.AudioTrigger
    public final boolean checkAudioAttributes(AudioAttributes audioAttributes) {
        return audioAttributes.getContentType() == 1 && audioAttributes.getUsage() == 2;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.AudioTrigger
    public final boolean checkConfigIsActive(AudioPlaybackConfiguration audioPlaybackConfiguration) {
        int mode = this.mAudioManager.getMode();
        boolean zIsActive = audioPlaybackConfiguration.isActive();
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, this.mTag, KeyguardLogger$$ExternalSyntheticOutline0.m("checkConfigIsActive: configActive=", zIsActive, ", mode= ", mode));
        }
        return zIsActive || mode == 3 || mode == 2;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String[] getCategories() {
        return new String[]{"messaging"};
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String getCurrentCategory() {
        return "messaging";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public String getMdmLabel() {
        return "phone";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.AudioTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public int getPriority() {
        return 3;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger
    public String getTriggerId() {
        return "messaging";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger
    public KeyguardUpdateMonitorCallback getUpdateMonitorCallback() {
        if (this.mCallback == null) {
            this.mCallback = new UpdateMonitorCallback();
        }
        return this.mCallback;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.AudioTrigger
    public final boolean inCondition() {
        int mode = this.mAudioManager.getMode();
        return AodManager.getInstance(this.mContext).isInCall() || mode == 3 || mode == 2;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.AudioTrigger
    public final boolean isAudioActive() {
        return this.mPlaybackStateActive.get();
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.AudioTrigger
    public final String tagStartCountToCheckPlay() {
        return "Bitmoji#PhoneTrigger";
    }
}
