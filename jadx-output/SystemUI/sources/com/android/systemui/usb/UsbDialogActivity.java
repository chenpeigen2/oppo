package com.android.systemui.usb;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.android.internal.app.AlertActivity;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.oplus.transition.OplusAnimationController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class UsbDialogActivity extends AlertActivity implements DialogInterface.OnClickListener, CompoundButton.OnCheckedChangeListener {
    public CheckBox mAlwaysUse;
    public TextView mClearDefaultHint;
    public UsbDialogHelper mDialogHelper;
    public boolean mOplusAlwaysUseChecked;
    public OplusUsbEx mOplusUsbEx;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.usb.UsbDialogActivity$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements OplusUsbDialogCallback {
        public /* synthetic */ UsbDialogActivity this$0;
    }

    private CharSequence getAlwaysUseCheckBoxText() {
        UsbDialogHelper usbDialogHelper = this.mDialogHelper;
        return !usbDialogHelper.mIsUsbDevice ? getString(R.string.always_use_accessory, new Object[]{usbDialogHelper.getAppName(), this.mDialogHelper.getDeviceDescription()}) : getString(R.string.always_use_device, new Object[]{usbDialogHelper.getAppName(), this.mDialogHelper.getDeviceDescription()});
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        TextView textView = this.mClearDefaultHint;
        if (textView == null) {
            return;
        }
        if (z) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (i == -1) {
            onConfirm();
        } else {
            finish();
        }
    }

    public abstract void onConfirm();

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mOplusUsbEx = (OplusUsbEx) DependencyEx.sDependency.createNewInstance(OplusUsbEx.class);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_USB_DIALOG, "UsbDialogActivity", "mOplusUsbEx:" + this.mOplusUsbEx);
        }
        this.mOplusUsbEx.setupActivityWindow(this);
        getWindow().addSystemFlags(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
        try {
            this.mDialogHelper = new UsbDialogHelper(getApplicationContext(), getIntent());
        } catch (IllegalStateException e) {
            Log.e("UsbDialogActivity", "unable to initialize", e);
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPause() {
        UsbDisconnectedReceiver usbDisconnectedReceiver;
        UsbDialogHelper usbDialogHelper = this.mDialogHelper;
        if (usbDialogHelper != null && (usbDisconnectedReceiver = usbDialogHelper.mDisconnectedReceiver) != null) {
            try {
                unregisterReceiver(usbDisconnectedReceiver);
            } catch (Exception unused) {
            }
            usbDialogHelper.mDisconnectedReceiver = null;
        }
        super.onPause();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        super.onResume();
        UsbDialogHelper usbDialogHelper = this.mDialogHelper;
        if (usbDialogHelper.mIsUsbDevice) {
            usbDialogHelper.mDisconnectedReceiver = new UsbDisconnectedReceiver((Activity) this, usbDialogHelper.mDevice);
        } else {
            usbDialogHelper.mDisconnectedReceiver = new UsbDisconnectedReceiver((Activity) this, usbDialogHelper.mAccessory);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showDialog(java.lang.CharSequence r12, java.lang.CharSequence r13, boolean r14) {
        /*
            r11 = this;
            com.android.systemui.usb.UsbDialogHelper r0 = r11.mDialogHelper
            boolean r1 = r0.mIsUsbDevice
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L22
            boolean r0 = r0.deviceHasAudioCapture()
            if (r0 == 0) goto L22
            com.android.systemui.usb.UsbDialogHelper r0 = r11.mDialogHelper
            android.content.Context r1 = r0.mContext
            int r4 = r0.mUid
            java.lang.String r0 = r0.mPackageName
            java.lang.String r5 = "android.permission.RECORD_AUDIO"
            r6 = -1
            int r0 = android.content.PermissionChecker.checkPermissionForPreflight(r1, r5, r6, r4, r0)
            if (r0 != 0) goto L20
            goto L22
        L20:
            r0 = r3
            goto L23
        L22:
            r0 = r2
        L23:
            if (r14 == 0) goto L29
            if (r0 != 0) goto L29
            r8 = r3
            goto L2a
        L29:
            r8 = r2
        L2a:
            java.lang.String r14 = "UsbDialogActivity"
            java.lang.String r0 = "Show old UsbDialogActivity"
            android.util.Log.d(r14, r0)
            com.android.systemui.usb.OplusUsbEx r14 = r11.mOplusUsbEx
            r0 = 0
            if (r14 == 0) goto L50
            if (r8 == 0) goto L3c
            java.lang.CharSequence r0 = r11.getAlwaysUseCheckBoxText()
        L3c:
            r9 = r0
            com.android.systemui.usb.OplusUsbEx r4 = r11.mOplusUsbEx
            com.android.systemui.usb.UsbDialogActivity$1 r10 = new com.android.systemui.usb.UsbDialogActivity$1
            r10.<init>()
            r10.this$0 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r5 = r11
            r6 = r12
            r7 = r13
            r4.showDialog(r5, r6, r7, r8, r9, r10)
            return
        L50:
            r5 = r11
            r6 = r12
            r7 = r13
            com.android.internal.app.AlertController$AlertParams r11 = r5.mAlertParams
            r11.mTitle = r6
            r11.mMessage = r7
            r12 = 17039370(0x104000a, float:2.42446E-38)
            java.lang.String r12 = r5.getString(r12)
            r11.mPositiveButtonText = r12
            r12 = 17039360(0x1040000, float:2.424457E-38)
            java.lang.String r12 = r5.getString(r12)
            r11.mNegativeButtonText = r12
            r11.mPositiveButtonListener = r5
            r11.mNegativeButtonListener = r5
            if (r8 == 0) goto Ld6
            com.android.internal.app.AlertController$AlertParams r11 = r5.mAlertParams
            android.view.LayoutInflater r12 = android.view.LayoutInflater.from(r5)
            r13 = 17367099(0x109003b, float:2.516309E-38)
            android.view.View r12 = r12.inflate(r13, r0)
            r13 = 16908836(0x1020224, float:2.3878765E-38)
            android.view.View r13 = r12.findViewById(r13)
            android.widget.CheckBox r13 = (android.widget.CheckBox) r13
            r5.mAlwaysUse = r13
            com.android.systemui.usb.UsbDialogHelper r14 = r5.mDialogHelper
            boolean r0 = r14.mIsUsbDevice
            if (r0 != 0) goto La7
            java.lang.CharSequence r14 = r14.getAppName()
            com.android.systemui.usb.UsbDialogHelper r0 = r5.mDialogHelper
            java.lang.String r0 = r0.getDeviceDescription()
            java.lang.Object[] r14 = new java.lang.Object[]{r14, r0}
            r0 = 2131952113(0x7f1301f1, float:1.954066E38)
            java.lang.String r14 = r5.getString(r0, r14)
            r13.setText(r14)
            goto Lbf
        La7:
            java.lang.CharSequence r14 = r14.getAppName()
            com.android.systemui.usb.UsbDialogHelper r0 = r5.mDialogHelper
            java.lang.String r0 = r0.getDeviceDescription()
            java.lang.Object[] r14 = new java.lang.Object[]{r14, r0}
            r0 = 2131952114(0x7f1301f2, float:1.9540662E38)
            java.lang.String r14 = r5.getString(r0, r14)
            r13.setText(r14)
        Lbf:
            android.widget.CheckBox r13 = r5.mAlwaysUse
            r13.setOnCheckedChangeListener(r5)
            r13 = 16908975(0x10202af, float:2.3879154E-38)
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r5.mClearDefaultHint = r13
            r14 = 8
            r13.setVisibility(r14)
            r11.mView = r12
        Ld6:
            r5.setupAlert()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.usb.UsbDialogActivity.showDialog(java.lang.CharSequence, java.lang.CharSequence, boolean):void");
    }
}
