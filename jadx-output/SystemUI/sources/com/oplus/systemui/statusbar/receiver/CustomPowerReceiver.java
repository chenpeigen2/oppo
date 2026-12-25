package com.oplus.systemui.statusbar.receiver;

import com.oplusos.systemui.common.receiver.AbstractReceiver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class CustomPowerReceiver extends AbstractReceiver {
    public static final String ACTION_TURN_ON_SAVE_POWER_MODE = "oplus.systemui.OPEN_SAVE_POWER_MODE";
    public static final Companion Companion = new Companion();
    public static final String SUPER_POWER_SAVE_FUNC = "super_powersave_on";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        return new String[]{ACTION_TURN_ON_SAVE_POWER_MODE, SUPER_POWER_SAVE_FUNC};
    }
}
