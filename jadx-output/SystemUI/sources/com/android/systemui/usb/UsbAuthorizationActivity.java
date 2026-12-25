package com.android.systemui.usb;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.android.internal.app.AlertActivity;
import com.android.systemui.R;
import com.android.systemui.usb.UsbAuthorizationHelper;
import com.oplus.transition.OplusAnimationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class UsbAuthorizationActivity extends AlertActivity implements DialogInterface.OnClickListener, AlertUpdater {
    public static final Companion Companion = new Companion();
    private final UsbAuthorizationHelper.Factory factory;
    private UsbAuthorizationHelper helper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    public UsbAuthorizationActivity(UsbAuthorizationHelper.Factory factory) {
        this.factory = factory;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        int i2 = i == -1 ? 1 : 0;
        UsbAuthorizationHelper usbAuthorizationHelper = this.helper;
        if (usbAuthorizationHelper != null) {
            usbAuthorizationHelper.sendResponse(i2);
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        setTheme(R.style.Theme_SystemUI_Dialog);
        super.onCreate(bundle);
        getWindow().addSystemFlags(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
        setShowWhenLocked(true);
        setFinishOnTouchOutside(false);
        try {
            UsbAuthorizationHelper usbAuthorizationHelperCreate = this.factory.create(this, this);
            this.helper = usbAuthorizationHelperCreate;
            if (usbAuthorizationHelperCreate != null) {
                usbAuthorizationHelperCreate.newDeviceIntent(getIntent());
            }
            updateAlert();
        } catch (IllegalStateException e) {
            Log.e("UsbAuthorizationActivity", "Failed to create activity with intent: ", e);
            this.helper = null;
            finish();
        }
    }

    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        try {
            UsbAuthorizationHelper usbAuthorizationHelper = this.helper;
            if (usbAuthorizationHelper != null) {
                usbAuthorizationHelper.newDeviceIntent(intent);
            }
            updateAlert();
        } catch (IllegalStateException e) {
            Log.e("UsbAuthorizationActivity", "Failed to process new intent: ", e);
            finish();
        }
    }

    public final void onResume() {
        super.onResume();
        updateAlert();
    }

    public final void onStop() {
        UsbAuthorizationHelper usbAuthorizationHelper;
        if (isFinishing() && (usbAuthorizationHelper = this.helper) != null) {
            usbAuthorizationHelper.complete();
        }
        super.onStop();
    }

    public final void updateAlert() {
        UsbAuthorizationHelper usbAuthorizationHelper = this.helper;
        if (usbAuthorizationHelper != null) {
            usbAuthorizationHelper.setAlertParams(((AlertActivity) this).mAlertParams, this);
        }
        setupAlert();
    }
}
