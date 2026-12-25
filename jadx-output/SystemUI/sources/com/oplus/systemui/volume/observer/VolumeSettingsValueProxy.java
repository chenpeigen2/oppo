package com.oplus.systemui.volume.observer;

import android.content.Context;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class VolumeSettingsValueProxy extends AbsSettingsValueProxy {
    public static final Companion Companion = new Companion();
    public static final String SETTINGS_ANIMATION_SCALE = "animator_duration_scale";
    public static final String SETTINGS_MULTI_MEDIA_SWITCH = "multi_app_volume_switch";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final float getAnimationScaleSettingsState(Context context) {
            return AbsSettingsValueProxy.Companion.getSystemFloatValue(context, VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE, 1.0f);
        }

        public final int getMultiMediaSettingsState(Context context) {
            return AbsSettingsValueProxy.Companion.getSystemIntValue(context, VolumeSettingsValueProxy.SETTINGS_MULTI_MEDIA_SWITCH, -1);
        }

        public final void setMultiMediaSettingsState(Context context, int i) {
            AbsSettingsValueProxy.Companion.setSystemIntValue(context, VolumeSettingsValueProxy.SETTINGS_MULTI_MEDIA_SWITCH, i);
        }
    }

    public static final float getAnimationScaleSettingsState(Context context) {
        return Companion.getAnimationScaleSettingsState(context);
    }

    public static final int getMultiMediaSettingsState(Context context) {
        return Companion.getMultiMediaSettingsState(context);
    }

    public static final void setMultiMediaSettingsState(Context context, int i) {
        Companion.setMultiMediaSettingsState(context, i);
    }
}
