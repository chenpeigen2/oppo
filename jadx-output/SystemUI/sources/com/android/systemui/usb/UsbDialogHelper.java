package com.android.systemui.usb;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.hardware.usb.IUsbManager;
import android.hardware.usb.UsbAccessory;
import android.hardware.usb.UsbDevice;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.UserHandle;
import android.util.Log;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.tingle.ipc.SlaveBinder$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UsbDialogHelper {
    public final UsbAccessory mAccessory;
    public final CharSequence mAppName;
    public final boolean mCanBeDefault;
    public final Context mContext;
    public final UsbDevice mDevice;
    public UsbDisconnectedReceiver mDisconnectedReceiver;
    public final boolean mIsUsbDevice;
    public final String mPackageName;
    public final PendingIntent mPendingIntent;
    public final ResolveInfo mResolveInfo;
    public boolean mResponseSent;
    public final int mUid;
    public final IUsbManager mUsbService;

    public UsbDialogHelper(Context context, Intent intent) {
        this.mContext = context;
        UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra("device");
        this.mDevice = usbDevice;
        UsbAccessory usbAccessory = (UsbAccessory) intent.getParcelableExtra(AFConstants.EXTRA_ACCESSORY);
        this.mAccessory = usbAccessory;
        this.mCanBeDefault = intent.getBooleanExtra("android.hardware.usb.extra.CAN_BE_DEFAULT", false);
        if (usbDevice == null && usbAccessory == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Device and accessory are both null.");
            throw null;
        }
        if (usbDevice != null) {
            this.mIsUsbDevice = true;
        }
        ResolveInfo resolveInfo = (ResolveInfo) intent.getParcelableExtra("rinfo");
        this.mResolveInfo = resolveInfo;
        PackageManager packageManager = context.getPackageManager();
        if (resolveInfo != null) {
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            this.mUid = activityInfo.applicationInfo.uid;
            this.mPackageName = activityInfo.packageName;
            this.mPendingIntent = null;
        } else {
            this.mUid = intent.getIntExtra("android.intent.extra.UID", -1);
            this.mPackageName = intent.getStringExtra("android.hardware.usb.extra.PACKAGE");
            this.mPendingIntent = (PendingIntent) intent.getParcelableExtra("android.intent.extra.INTENT");
        }
        try {
            this.mAppName = packageManager.getApplicationInfo(this.mPackageName, 0).loadSafeLabel(packageManager, 1000.0f, 5);
            this.mUsbService = IUsbManager.Stub.asInterface(ServiceManager.getService("usb"));
        } catch (PackageManager.NameNotFoundException e) {
            SlaveBinder$$ExternalSyntheticBUOutline0.m("unable to look up package name", e);
            throw null;
        }
    }

    public final void clearDefaultPackage() {
        int iMyUserId = UserHandle.myUserId();
        try {
            boolean z = this.mIsUsbDevice;
            IUsbManager iUsbManager = this.mUsbService;
            if (z) {
                iUsbManager.setDevicePackage(this.mDevice, (String) null, iMyUserId);
            } else {
                iUsbManager.setAccessoryPackage(this.mAccessory, (String) null, iMyUserId);
            }
        } catch (RemoteException e) {
            Log.e("UsbDialogHelper", "IUsbService connection failed", e);
        }
    }

    public final boolean deviceHasAudioCapture() {
        UsbDevice usbDevice = this.mDevice;
        return usbDevice != null && usbDevice.getHasAudioCapture();
    }

    public CharSequence getAppName() {
        return this.mAppName;
    }

    public String getDeviceDescription() {
        if (this.mIsUsbDevice) {
            String productName = this.mDevice.getProductName();
            return productName == null ? this.mDevice.getDeviceName() : productName;
        }
        String description = this.mAccessory.getDescription();
        return description == null ? CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(this.mAccessory.getManufacturer(), " ", this.mAccessory.getModel()) : description;
    }

    public final void grantUidAccessPermission() {
        try {
            boolean z = this.mIsUsbDevice;
            IUsbManager iUsbManager = this.mUsbService;
            int i = this.mUid;
            String str = this.mPackageName;
            if (z) {
                iUsbManager.grantDevicePermission(this.mDevice, str, i, false);
            } else {
                iUsbManager.grantAccessoryPermission(this.mAccessory, str, i);
            }
        } catch (RemoteException e) {
            Log.e("UsbDialogHelper", "IUsbService connection failed", e);
        }
    }

    public final void setDefaultPackage() {
        int iMyUserId = UserHandle.myUserId();
        try {
            boolean z = this.mIsUsbDevice;
            IUsbManager iUsbManager = this.mUsbService;
            String str = this.mPackageName;
            if (z) {
                iUsbManager.setDevicePackage(this.mDevice, str, iMyUserId);
            } else {
                iUsbManager.setAccessoryPackage(this.mAccessory, str, iMyUserId);
            }
        } catch (RemoteException e) {
            Log.e("UsbDialogHelper", "IUsbService connection failed", e);
        }
    }
}
