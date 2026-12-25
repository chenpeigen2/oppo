package com.oplus.systemui.usb;

import android.app.Activity;
import android.util.Log;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.usb.OplusUsbDialogCallback;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusUsbExImpl$scheduleShow$showRunnable$1 implements Runnable {
    public /* synthetic */ Activity $activity;
    public /* synthetic */ COUIAlertDialogBuilder $builder;
    public /* synthetic */ OplusUsbDialogCallback $callback;
    public /* synthetic */ AlertDialog $dialog;
    public /* synthetic */ OplusUsbExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Object objM10817constructorimpl;
        Unit unit;
        this.this$0.mShowRunnable = null;
        this.this$0.mPendingShowDecorView = null;
        if (this.$activity.isFinishing() || this.$activity.isDestroyed()) {
            Activity activity = this.$activity;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_USB_DIALOG)) {
                Log.d("SystemUi--UsbDialog", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("skip show: finishing=", ", destroyed=", "OplusUsbExImpl-->", activity.isFinishing(), activity.isDestroyed()));
                return;
            }
            return;
        }
        AlertDialog alertDialog = this.$dialog;
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = this.$builder;
        try {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_USB_DIALOG)) {
                Log.d("SystemUi--UsbDialog", "OplusUsbExImpl-->".concat("dialog.show dialog=" + alertDialog));
            }
            alertDialog.show();
            if (cOUIAlertDialogBuilder != null) {
                cOUIAlertDialogBuilder.updateViewAfterShown();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(unit);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        OplusUsbExImpl oplusUsbExImpl = this.this$0;
        OplusUsbDialogCallback oplusUsbDialogCallback = this.$callback;
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e(LogUtil.TAG_USB_DIALOG, "OplusUsbExImpl", "show dialog failed", thM10818exceptionOrNullimpl);
            oplusUsbExImpl.dismissDialog();
            oplusUsbExImpl.onCancel(oplusUsbDialogCallback);
        }
    }
}
