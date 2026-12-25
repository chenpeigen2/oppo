package com.android.systemui.media;

import android.graphics.drawable.Drawable;
import android.media.RoutingSessionInfo;
import android.media.session.MediaController;
import com.android.settingslib.media.MediaDevice;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class OplusMediaDeviceManagerEx {
    public MediaDeviceDrawableResult getMediaDrawable(MediaDevice mediaDevice) {
        Drawable iconWithoutBackground = mediaDevice != null ? mediaDevice.getIconWithoutBackground() : null;
        return new MediaDeviceDrawableResult(iconWithoutBackground, iconWithoutBackground, 0);
    }

    public String getPhoneName(MediaDevice mediaDevice, MediaController mediaController, RoutingSessionInfo routingSessionInfo) {
        CharSequence name;
        String string;
        if (routingSessionInfo != null && (name = routingSessionInfo.getName()) != null && (string = name.toString()) != null) {
            return string;
        }
        if (mediaDevice != null) {
            return mediaDevice.getName();
        }
        return null;
    }
}
