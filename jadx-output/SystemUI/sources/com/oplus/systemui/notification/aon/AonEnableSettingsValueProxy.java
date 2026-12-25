package com.oplus.systemui.notification.aon;

import android.content.Context;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AonEnableSettingsValueProxy extends AbsSettingsValueProxy {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean getAonSwitchState(Context context) {
            return AbsSettingsValueProxy.Companion.getSecureIntValue(context, AonEnableObserver.SMART_ANTI_VOYEUR_ENABLE, -1) == 1;
        }

        public final void setAonSwitchState(Context context, int i) {
            if (i == 0 || i == 1) {
                AbsSettingsValueProxy.Companion.setSecureIntValue(context, AonEnableObserver.SMART_ANTI_VOYEUR_ENABLE, i);
            }
        }
    }
}
