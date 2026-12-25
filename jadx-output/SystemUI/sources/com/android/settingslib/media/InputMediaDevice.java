package com.android.settingslib.media;

import android.graphics.drawable.Drawable;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InputMediaDevice extends MediaDevice {
    public String mAddress;
    public int mAudioDeviceInfoType;
    public int mCurrentVolume;
    public String mId;
    public boolean mIsSelected;
    public boolean mIsVolumeFixed;
    public int mMaxVolume;
    public String mProductName;

    public static boolean isSupportedInputDevice(int i) {
        return i == 3 || i == 7 || i == 15 || i == 22 || i == 26 || i == 11 || i == 12;
    }

    public String getAddress() {
        return this.mAddress;
    }

    public int getAudioDeviceInfoType() {
        return this.mAudioDeviceInfoType;
    }

    @Override // com.android.settingslib.media.MediaDevice
    public int getCurrentVolume() {
        return this.mCurrentVolume;
    }

    public int getDrawableResId() {
        return R.drawable.ic_media_microphone;
    }

    @Override // com.android.settingslib.media.MediaDevice
    public Drawable getIcon() {
        return getIconWithoutBackground();
    }

    @Override // com.android.settingslib.media.MediaDevice
    public Drawable getIconWithoutBackground() {
        return this.mContext.getDrawable(getDrawableResId());
    }

    @Override // com.android.settingslib.media.MediaDevice
    public String getId() {
        return this.mId;
    }

    @Override // com.android.settingslib.media.MediaDevice
    public int getMaxVolume() {
        return this.mMaxVolume;
    }

    @Override // com.android.settingslib.media.MediaDevice
    public String getName() {
        int i = this.mAudioDeviceInfoType;
        if (i == 3) {
            return this.mContext.getString(R.string.media_transfer_wired_device_mic_name);
        }
        if (i != 7) {
            if (i != 22) {
                if (i != 26) {
                    if (i != 11 && i != 12) {
                        return this.mContext.getString(R.string.media_transfer_this_device_name_desktop);
                    }
                }
            }
            String str = this.mProductName;
            return str != null ? str : this.mContext.getString(R.string.media_transfer_usb_device_mic_name);
        }
        String str2 = this.mProductName;
        return str2 != null ? str2 : this.mContext.getString(R.string.media_transfer_bt_device_mic_name);
    }

    public String getProductName() {
        return this.mProductName;
    }

    @Override // com.android.settingslib.media.MediaDevice
    public int getSelectionBehavior() {
        return 1;
    }

    @Override // com.android.settingslib.media.MediaDevice
    public String getSummary() {
        return "";
    }

    @Override // com.android.settingslib.media.MediaDevice
    public final boolean isConnected() {
        return true;
    }

    @Override // com.android.settingslib.media.MediaDevice
    public final boolean isSelected() {
        return this.mIsSelected;
    }

    @Override // com.android.settingslib.media.MediaDevice
    public final boolean isVolumeFixed() {
        return this.mIsVolumeFixed;
    }
}
