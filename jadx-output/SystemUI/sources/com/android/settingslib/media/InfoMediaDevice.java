package com.android.settingslib.media;

import android.graphics.drawable.Drawable;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InfoMediaDevice extends MediaDevice {
    public int getDrawableResIdByType() {
        int type = this.mRouteInfo.getType();
        if (type == 1001) {
            return R.drawable.ic_media_display_device;
        }
        if (type == 2000) {
            return R.drawable.ic_media_group_device;
        }
        switch (type) {
            case 1004:
                return R.drawable.ic_media_tablet;
            case 1005:
                return R.drawable.ic_dock_device;
            case 1006:
                return R.drawable.ic_media_computer;
            case 1007:
                return R.drawable.ic_media_game_console;
            case 1008:
                return R.drawable.ic_media_car;
            case 1009:
                return R.drawable.ic_media_smartwatch;
            case 1010:
                return R.drawable.ic_smartphone;
            default:
                return R.drawable.ic_media_speaker_device;
        }
    }

    @Override // com.android.settingslib.media.MediaDevice
    public Drawable getIcon() {
        return getIconWithoutBackground();
    }

    @Override // com.android.settingslib.media.MediaDevice
    public Drawable getIconWithoutBackground() {
        return this.mContext.getDrawable(getDrawableResIdByType());
    }

    @Override // com.android.settingslib.media.MediaDevice
    public String getId() {
        return this.mRouteInfo.getId();
    }

    @Override // com.android.settingslib.media.MediaDevice
    public String getName() {
        return this.mRouteInfo.getName().toString();
    }

    @Override // com.android.settingslib.media.MediaDevice
    public String getSummary() {
        if (this.mRouteInfo.getClientPackageName() != null) {
            return this.mContext.getString(R.string.bluetooth_active_no_battery_level);
        }
        return null;
    }

    @Override // com.android.settingslib.media.MediaDevice
    public final boolean isConnected() {
        return true;
    }
}
