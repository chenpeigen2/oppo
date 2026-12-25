package com.oplusos.systemui.volume;

import android.content.Context;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class VolumeSettingsValueProxy extends AbsSettingsValueProxy {
    public static final Companion Companion = new Companion();
    public static final String KEY_VIBRATE_WHEN_SILENT_TOGGLE = "vibrate_when_silent";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public final int getVibrateWhenSilentToggleState(Context context) {
            return AbsSettingsValueProxy.Companion.getSystemIntValue(context, "vibrate_when_silent", 0);
        }
    }

    public static final int getVibrateWhenSilentToggleState(Context context) {
        return Companion.getVibrateWhenSilentToggleState(context);
    }
}
