package com.android.systemui.usb;

import android.content.PermissionChecker;
import android.hardware.usb.UsbDevice;
import android.util.Log;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class UsbAudioWarningDialogMessage {
    public UsbDialogHelper mDialogHelper;
    public int mDialogType;

    public int getMessageId() {
        UsbDevice usbDevice;
        UsbDialogHelper usbDialogHelper = this.mDialogHelper;
        if (usbDialogHelper.mIsUsbDevice && (usbDialogHelper.deviceHasAudioCapture() || ((usbDevice = this.mDialogHelper.mDevice) != null && usbDevice.getHasAudioPlayback()))) {
            UsbDialogHelper usbDialogHelper2 = this.mDialogHelper;
            if (PermissionChecker.checkPermissionForPreflight(usbDialogHelper2.mContext, "android.permission.RECORD_AUDIO", -1, usbDialogHelper2.mUid, usbDialogHelper2.mPackageName) == 0) {
                return R.string.usb_audio_device_prompt;
            }
            UsbDevice usbDevice2 = this.mDialogHelper.mDevice;
            if (usbDevice2 != null && usbDevice2.getHasAudioPlayback() && !this.mDialogHelper.deviceHasAudioCapture()) {
                return R.string.usb_audio_device_prompt;
            }
            if (this.mDialogHelper.deviceHasAudioCapture()) {
                return R.string.usb_audio_device_prompt_warn;
            }
        }
        Log.i("UsbAudioWarningDialogMessage", "Only shows title with empty content description!");
        return 0;
    }

    public int getPromptTitleId() {
        return this.mDialogType == 0 ? R.string.usb_audio_device_permission_prompt_title : R.string.usb_audio_device_confirm_prompt_title;
    }
}
