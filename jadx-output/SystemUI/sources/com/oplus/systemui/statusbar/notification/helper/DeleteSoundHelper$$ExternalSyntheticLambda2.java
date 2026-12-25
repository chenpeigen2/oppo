package com.oplus.systemui.statusbar.notification.helper;

import android.provider.Settings;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class DeleteSoundHelper$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DeleteSoundHelper f$0;

    public /* synthetic */ DeleteSoundHelper$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        DeleteSoundHelper deleteSoundHelper = this.f$0;
        switch (i) {
            case 0:
                deleteSoundHelper.play();
                break;
            case 1:
                deleteSoundHelper.mDeleteSoundSwitch = Settings.Secure.getIntForUser(deleteSoundHelper.mResolver, "global_delete_sound", 1, -2) == 1;
                if (LogUtil.getNormalDebug()) {
                    ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_COMMON, "DeleteSoundManager", new StringBuilder("onChange: mDeleteSoundSwitchObserver mDeleteSoundSwitch = "), deleteSoundHelper.mDeleteSoundSwitch);
                    break;
                }
                break;
            default:
                deleteSoundHelper.mPrepared = true;
                deleteSoundHelper.play();
                break;
        }
    }
}
