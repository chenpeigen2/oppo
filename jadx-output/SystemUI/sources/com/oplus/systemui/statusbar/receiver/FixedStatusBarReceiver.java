package com.oplus.systemui.statusbar.receiver;

import com.oplusos.systemui.common.receiver.AbstractReceiver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FixedStatusBarReceiver extends AbstractReceiver {
    public static final String ACTION_FIXED_STATUS_BAR = "com.oplusos.screenrecorder.FIXED_STATUS_BAR";
    public static final String EXTRA_FIXED_STATUS_BAR = "recording_settings_fixed_status_bar";
    public static final String EXTRA_FIXED_STATUS_BAR_TIME = "recording_settings_fixed_status_bar_time";
    public static final Companion Companion = new Companion();
    private static final FixedStatusBarReceiver instance = new FixedStatusBarReceiver();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final FixedStatusBarReceiver getInstance() {
            return FixedStatusBarReceiver.instance;
        }
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        return new String[]{ACTION_FIXED_STATUS_BAR};
    }
}
