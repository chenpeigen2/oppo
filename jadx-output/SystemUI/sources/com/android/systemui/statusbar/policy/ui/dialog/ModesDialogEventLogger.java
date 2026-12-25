package com.android.systemui.statusbar.policy.ui.dialog;

import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.systemui.qs.QSModesEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ModesDialogEventLogger {
    private final UiEventLogger uiEventLogger;

    public ModesDialogEventLogger(UiEventLogger uiEventLogger) {
        this.uiEventLogger = uiEventLogger;
    }

    public final void logDialogSettings() {
        this.uiEventLogger.log(QSModesEvent.QS_MODES_SETTINGS);
    }

    public final void logModeOff(ZenMode zenMode) {
        this.uiEventLogger.log(zenMode.isManualDnd() ? QSModesEvent.QS_MODES_DND_OFF : QSModesEvent.QS_MODES_MODE_OFF, 0, zenMode.getOwnerPackage());
    }

    public final void logModeOn(ZenMode zenMode) {
        this.uiEventLogger.log(zenMode.isManualDnd() ? QSModesEvent.QS_MODES_DND_ON : QSModesEvent.QS_MODES_MODE_ON, 0, zenMode.getOwnerPackage());
    }

    public final void logModeSettings(ZenMode zenMode) {
        this.uiEventLogger.log(zenMode.isManualDnd() ? QSModesEvent.QS_MODES_DND_SETTINGS : QSModesEvent.QS_MODES_MODE_SETTINGS, 0, zenMode.getOwnerPackage());
    }

    public final void logOpenDurationDialog(ZenMode zenMode) {
        if (zenMode.isManualDnd()) {
            this.uiEventLogger.log(QSModesEvent.QS_MODES_DURATION_DIALOG);
        }
    }
}
