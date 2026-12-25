package com.android.systemui.controls.settings;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ControlsSettingsDialogManager {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String PREFS_SETTINGS_DIALOG_ATTEMPTS = "show_settings_attempts";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String PREFS_SETTINGS_DIALOG_ATTEMPTS = "show_settings_attempts";

        public static /* synthetic */ void getMAX_NUMBER_ATTEMPTS_CONTROLS_DIALOG$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
        }

        public static /* synthetic */ void getPREFS_SETTINGS_DIALOG_ATTEMPTS$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
        }
    }

    void maybeShowDialog(Context context, Function0 function0);
}
