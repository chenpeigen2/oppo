package com.android.systemui.privacy;

import android.provider.DeviceConfig;
import com.android.systemui.privacy.PrivacyConfig;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrivacyConfig$devicePropertiesChangedListener$1 implements DeviceConfig.OnPropertiesChangedListener {
    public /* synthetic */ PrivacyConfig this$0;

    public final void onPropertiesChanged(DeviceConfig.Properties properties) {
        if ("privacy".equals(properties.getNamespace())) {
            if (properties.getKeyset().contains("camera_mic_icons_enabled")) {
                this.this$0.micCameraAvailable = properties.getBoolean("camera_mic_icons_enabled", true);
                List list = this.this$0.callbacks;
                PrivacyConfig privacyConfig = this.this$0;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    PrivacyConfig.Callback callback = (PrivacyConfig.Callback) ((WeakReference) it.next()).get();
                    if (callback != null) {
                        callback.onFlagMicCameraChanged(privacyConfig.getMicCameraAvailable());
                    }
                }
            }
            if (this.this$0.getLocationAvailable()) {
                List list2 = this.this$0.callbacks;
                PrivacyConfig privacyConfig2 = this.this$0;
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    PrivacyConfig.Callback callback2 = (PrivacyConfig.Callback) ((WeakReference) it2.next()).get();
                    if (callback2 != null) {
                        callback2.onFlagLocationChanged(privacyConfig2.getLocationAvailable());
                    }
                }
            }
            if (properties.getKeyset().contains("media_projection_indicators_enabled")) {
                this.this$0.mediaProjectionAvailable = properties.getBoolean("media_projection_indicators_enabled", true);
                List list3 = this.this$0.callbacks;
                PrivacyConfig privacyConfig3 = this.this$0;
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    PrivacyConfig.Callback callback3 = (PrivacyConfig.Callback) ((WeakReference) it3.next()).get();
                    if (callback3 != null) {
                        privacyConfig3.getMediaProjectionAvailable();
                        callback3.onFlagMediaProjectionChanged();
                    }
                }
            }
        }
    }
}
