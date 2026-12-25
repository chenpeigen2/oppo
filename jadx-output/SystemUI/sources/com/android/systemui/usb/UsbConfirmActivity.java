package com.android.systemui.usb;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.UserHandle;
import android.text.Html;
import android.text.Spanned;
import android.util.Log;
import android.widget.CheckBox;
import com.android.settingslib.oplus.IntentUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.usb.UsbConfirmActivityEx;
import com.heytap.accessory.constant.AFConstants;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class UsbConfirmActivity extends UsbDialogActivity {
    public UsbConfirmActivityEx mUsbConfirmEx;
    public final UsbAudioWarningDialogMessage mUsbConfirmMessageHandler;

    public UsbConfirmActivity(UsbAudioWarningDialogMessage usbAudioWarningDialogMessage) {
        this.mUsbConfirmMessageHandler = usbAudioWarningDialogMessage;
    }

    @Override // com.android.systemui.usb.UsbDialogActivity
    public final void onConfirm() {
        Intent intent;
        this.mDialogHelper.grantUidAccessPermission();
        CheckBox checkBox = this.mAlwaysUse;
        boolean zIsChecked = checkBox != null ? checkBox.isChecked() : this.mOplusAlwaysUseChecked;
        UsbDialogHelper usbDialogHelper = this.mDialogHelper;
        if (zIsChecked) {
            usbDialogHelper.setDefaultPackage();
        } else {
            usbDialogHelper.clearDefaultPackage();
        }
        UsbDialogHelper usbDialogHelper2 = this.mDialogHelper;
        usbDialogHelper2.getClass();
        int iMyUserId = UserHandle.myUserId();
        if (usbDialogHelper2.mIsUsbDevice) {
            intent = new Intent("android.hardware.usb.action.USB_DEVICE_ATTACHED");
            intent.putExtra("device", usbDialogHelper2.mDevice);
        } else {
            intent = new Intent("android.hardware.usb.action.USB_ACCESSORY_ATTACHED");
            intent.putExtra(AFConstants.EXTRA_ACCESSORY, usbDialogHelper2.mAccessory);
        }
        intent.addFlags(268435456);
        ActivityInfo activityInfo = usbDialogHelper2.mResolveInfo.activityInfo;
        intent.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
        try {
            usbDialogHelper2.mContext.startActivityAsUser(intent, new UserHandle(iMyUserId));
        } catch (Exception e) {
            Log.e("UsbDialogHelper", "Unable to start activity", e);
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.usb.UsbDialogActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mUsbConfirmEx = (UsbConfirmActivityEx) DependencyEx.sDependency.createNewInstance(UsbConfirmActivityEx.class);
        Intent intent = getIntent();
        ResolveInfo resolveInfo = (ResolveInfo) IntentUtils.getParcelableExtra(intent, "rinfo");
        if (resolveInfo != null) {
            if (this.mUsbConfirmEx.shouldSkipAOADialog(resolveInfo.getComponentInfo().packageName)) {
                this.mUsbConfirmEx.startActivity(this, intent, resolveInfo, this.mDialogHelper);
                finish();
                return;
            }
        }
        if (this.mUsbConfirmEx.shouldBlockDialog(getApplicationContext())) {
            LogUtil.i(LogUtil.TAG_COMMON, "UsbConfirmActivity", "ignore show usb dialog for shouldBlockDialog");
            finish();
        } else {
            UsbAudioWarningDialogMessage usbAudioWarningDialogMessage = this.mUsbConfirmMessageHandler;
            UsbDialogHelper usbDialogHelper = this.mDialogHelper;
            usbAudioWarningDialogMessage.mDialogType = 1;
            usbAudioWarningDialogMessage.mDialogHelper = usbDialogHelper;
        }
    }

    @Override // com.android.systemui.usb.UsbDialogActivity
    public final void onResume() {
        super.onResume();
        Spanned spannedFromHtml = Html.fromHtml(getString(this.mUsbConfirmMessageHandler.getPromptTitleId(), new Object[]{this.mDialogHelper.getAppName(), this.mDialogHelper.getDeviceDescription()}), 0);
        int messageId = this.mUsbConfirmMessageHandler.getMessageId();
        showDialog(spannedFromHtml, messageId != 0 ? getString(messageId, new Object[]{this.mDialogHelper.getAppName(), this.mDialogHelper.getDeviceDescription()}) : null, true);
    }
}
