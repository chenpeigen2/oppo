package com.android.systemui.usb;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.util.Log;
import android.widget.CheckBox;
import com.heytap.accessory.constant.AFConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class UsbPermissionActivity extends UsbDialogActivity {
    boolean mPermissionGranted = false;
    public final UsbAudioWarningDialogMessage mUsbPermissionMessageHandler;

    public UsbPermissionActivity(UsbAudioWarningDialogMessage usbAudioWarningDialogMessage) {
        this.mUsbPermissionMessageHandler = usbAudioWarningDialogMessage;
    }

    @Override // com.android.systemui.usb.UsbDialogActivity
    public final void onConfirm() {
        this.mDialogHelper.grantUidAccessPermission();
        CheckBox checkBox = this.mAlwaysUse;
        if (checkBox != null ? checkBox.isChecked() : this.mOplusAlwaysUseChecked) {
            this.mDialogHelper.setDefaultPackage();
        }
        this.mPermissionGranted = true;
        finish();
    }

    @Override // com.android.systemui.usb.UsbDialogActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UsbAudioWarningDialogMessage usbAudioWarningDialogMessage = this.mUsbPermissionMessageHandler;
        UsbDialogHelper usbDialogHelper = this.mDialogHelper;
        usbAudioWarningDialogMessage.mDialogType = 0;
        usbAudioWarningDialogMessage.mDialogHelper = usbDialogHelper;
    }

    @Override // com.android.systemui.usb.UsbDialogActivity
    public final void onPause() throws PendingIntent.CanceledException {
        if (isFinishing()) {
            UsbDialogHelper usbDialogHelper = this.mDialogHelper;
            boolean z = this.mPermissionGranted;
            if (!usbDialogHelper.mResponseSent) {
                Intent intent = new Intent();
                if (usbDialogHelper.mIsUsbDevice) {
                    intent.putExtra("device", usbDialogHelper.mDevice);
                } else {
                    intent.putExtra(AFConstants.EXTRA_ACCESSORY, usbDialogHelper.mAccessory);
                }
                intent.putExtra("permission", z);
                try {
                    usbDialogHelper.mPendingIntent.send(usbDialogHelper.mContext, 0, intent);
                    usbDialogHelper.mResponseSent = true;
                } catch (PendingIntent.CanceledException unused) {
                    Log.w("UsbDialogHelper", "PendingIntent was cancelled");
                }
            }
        }
        super.onPause();
    }

    @Override // com.android.systemui.usb.UsbDialogActivity
    public final void onResume() {
        super.onResume();
        Spanned spannedFromHtml = Html.fromHtml(getString(this.mUsbPermissionMessageHandler.getPromptTitleId(), new Object[]{this.mDialogHelper.getAppName(), this.mDialogHelper.getDeviceDescription()}), 0);
        int messageId = this.mUsbPermissionMessageHandler.getMessageId();
        showDialog(spannedFromHtml, messageId != 0 ? getString(messageId, new Object[]{this.mDialogHelper.getAppName(), this.mDialogHelper.getDeviceDescription()}) : null, this.mDialogHelper.mCanBeDefault);
    }
}
