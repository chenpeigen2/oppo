package com.oplus.systemui.aod.zenmode;

import android.provider.Settings;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ZenAodLayout$showZenAodTask$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ZenAodLayout this$0;

    public /* synthetic */ ZenAodLayout$showZenAodTask$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.performAodUpdate(false);
                break;
            default:
                int intForUser = Settings.Secure.getIntForUser(this.this$0.getContext().getContentResolver(), ZenAodConstants.SETTINGS_KEY_ZEN_AOD_REST, 0, -2);
                LogUtil.i$default(LogUtil.TAG_AOD, "ZenAodLayout", TextFieldBuffer$$ExternalSyntheticOutline0.m(intForUser, this.this$0.mClockState, "on rest change ", ", mClockState= "), null, 8);
                if (intForUser == 1) {
                    this.this$0.changeStateTo(2, false);
                    ZenAodLayout.access$setRestFinishAlarm(this.this$0);
                    Settings.Secure.putIntForUser(this.this$0.getContext().getContentResolver(), ZenAodConstants.SETTINGS_KEY_ZEN_AOD_REST, 0, -2);
                    break;
                }
                break;
        }
    }
}
