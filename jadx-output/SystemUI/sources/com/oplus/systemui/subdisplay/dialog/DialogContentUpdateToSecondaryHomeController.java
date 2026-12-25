package com.oplus.systemui.subdisplay.dialog;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.UserHandle;
import com.android.keyguard.KeyguardUpdateMonitor;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class DialogContentUpdateToSecondaryHomeController {
    public static final Companion Companion = new Companion();
    public static final Uri DIALOG_PROVIDER_URI = Uri.parse("content://com.oplus.secondaryhome.systemui.SubSysUiProvider");
    private static final String DIALOG_SHOWING = "dialog_showing";
    private static final String METHOD_UPDATE_DIALOG = "dialog_update";
    private static final String SYSUI_STATE_DIALOG_NAME = "sysui_state_dialog_name";
    private static final String TAG = "DialogContentUpdateToSecondaryHomeController";
    private final Handler bgHandler;
    private Context context;
    private CopyOnWriteArrayList<String> systemuiDialogSaved = new CopyOnWriteArrayList<>();
    private final DialogContentUpdateToSecondaryHomeController$updateMonitorCallback$1 updateMonitorCallback;
    private Context userContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DialogContentUpdateToSecondaryHomeController(Context context, KeyguardUpdateMonitor keyguardUpdateMonitor, Handler handler) {
        this.context = context;
        this.bgHandler = handler;
        DialogContentUpdateToSecondaryHomeController$updateMonitorCallback$1 dialogContentUpdateToSecondaryHomeController$updateMonitorCallback$1 = new DialogContentUpdateToSecondaryHomeController$updateMonitorCallback$1();
        dialogContentUpdateToSecondaryHomeController$updateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateMonitorCallback = dialogContentUpdateToSecondaryHomeController$updateMonitorCallback$1;
        Context context2 = this.context;
        this.userContext = context2.createContextAsUser(new UserHandle(context2.getUserId()), 0);
        keyguardUpdateMonitor.registerCallback(dialogContentUpdateToSecondaryHomeController$updateMonitorCallback$1);
    }

    public final void passDataToSecondaryHomeAfterConnected() {
        int size = this.systemuiDialogSaved.size();
        for (int i = 0; i < size; i++) {
            String str = this.systemuiDialogSaved.get(i);
            Handler handler = this.bgHandler;
            DialogContentUpdateToSecondaryHomeController$callForProvider$1 dialogContentUpdateToSecondaryHomeController$callForProvider$1 = new DialogContentUpdateToSecondaryHomeController$callForProvider$1();
            dialogContentUpdateToSecondaryHomeController$callForProvider$1.$name = str;
            dialogContentUpdateToSecondaryHomeController$callForProvider$1.$show = true;
            dialogContentUpdateToSecondaryHomeController$callForProvider$1.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(dialogContentUpdateToSecondaryHomeController$callForProvider$1);
        }
    }

    public void updateDialogContent(String str, boolean z) {
        Handler handler = this.bgHandler;
        DialogContentUpdateToSecondaryHomeController$callForProvider$1 dialogContentUpdateToSecondaryHomeController$callForProvider$1 = new DialogContentUpdateToSecondaryHomeController$callForProvider$1();
        dialogContentUpdateToSecondaryHomeController$callForProvider$1.$name = str;
        dialogContentUpdateToSecondaryHomeController$callForProvider$1.$show = z;
        dialogContentUpdateToSecondaryHomeController$callForProvider$1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(dialogContentUpdateToSecondaryHomeController$callForProvider$1);
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.systemuiDialogSaved;
        if (z) {
            if (copyOnWriteArrayList.contains(str)) {
                return;
            }
            this.systemuiDialogSaved.add(str);
        } else if (copyOnWriteArrayList.contains(str)) {
            this.systemuiDialogSaved.remove(str);
        }
    }
}
