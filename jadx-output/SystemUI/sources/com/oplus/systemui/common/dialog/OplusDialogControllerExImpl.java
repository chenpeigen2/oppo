package com.oplus.systemui.common.dialog;

import android.app.Dialog;
import android.os.Handler;
import android.os.Looper;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.common.dialog.OplusDialogControllerEx;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusDialogControllerExImpl extends OplusDialogControllerEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusDialogControllerExImpl";
    private Dialog mDialog;
    private final OplusDialogControllerExImpl$mListener$1 mListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusDialogControllerExImpl() {
        OplusDialogControllerExImpl$mListener$1 oplusDialogControllerExImpl$mListener$1 = new OplusDialogControllerExImpl$mListener$1();
        oplusDialogControllerExImpl$mListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mListener = oplusDialogControllerExImpl$mListener$1;
    }

    @Override // com.android.systemui.common.dialog.OplusDialogControllerEx
    public final boolean dialogIsShowing() {
        Dialog dialog = this.mDialog;
        return dialog != null && dialog.isShowing();
    }

    public final void dismissDialog() {
        if (this.mDialog != null) {
            if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                Handler mainHandler = SystemUIThreadUtil.getMainHandler();
                OplusDialogControllerExImpl$dismissDialog$1$1 oplusDialogControllerExImpl$dismissDialog$1$1 = new OplusDialogControllerExImpl$dismissDialog$1$1();
                oplusDialogControllerExImpl$dismissDialog$1$1.this$0 = this;
                VarHandle.storeStoreFence();
                mainHandler.post(oplusDialogControllerExImpl$dismissDialog$1$1);
                return;
            }
            Dialog dialog = this.mDialog;
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "[dismissDialog] : isShowing=" + (dialog != null ? Boolean.valueOf(dialog.isShowing()) : null), null, 8);
            Dialog dialog2 = this.mDialog;
            if (dialog2 != null) {
                dialog2.dismiss();
            }
        }
    }

    @Override // com.android.systemui.common.dialog.OplusDialogControllerEx
    public final void resetDialog() {
        ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).removeCallback(this.mListener);
        this.mDialog = null;
    }

    @Override // com.android.systemui.common.dialog.OplusDialogControllerEx
    public void setDialog(Dialog dialog) {
        ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).registerCallback(this.mListener);
        this.mDialog = dialog;
    }
}
