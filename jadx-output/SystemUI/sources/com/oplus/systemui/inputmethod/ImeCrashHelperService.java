package com.oplus.systemui.inputmethod;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.view.ContextThemeWrapper;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ImeCrashHelperService extends Service {
    public static final /* synthetic */ int $r8$clinit = 0;
    public AnonymousClass1 mConfigChangeReceiver;
    public AlertDialog mDialog;
    public COUIAlertDialogBuilder mDialogBuilder;
    public ReceiveHandler mHandler;
    public int mHideDialogType;
    public Messenger mReceiveMessenger;
    public volatile Messenger mSendMessenger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ReceiveHandler extends Handler {
        public WeakReference mServiceRef;

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            ImeCrashHelperService imeCrashHelperService = (ImeCrashHelperService) this.mServiceRef.get();
            if (imeCrashHelperService != null && message.what == 1) {
                removeMessages(1);
                int i = ImeCrashHelperService.$r8$clinit;
                imeCrashHelperService.showDialog();
            }
        }
    }

    public ImeCrashHelperService() {
        ReceiveHandler receiveHandler = new ReceiveHandler(Looper.getMainLooper());
        receiveHandler.mServiceRef = new WeakReference(this);
        VarHandle.storeStoreFence();
        this.mHandler = receiveHandler;
        this.mHideDialogType = 2;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d("ImeCrashHelperService", "onBind, intent=" + intent);
        }
        this.mSendMessenger = (Messenger) intent.getParcelableExtra("messenger");
        if (this.mReceiveMessenger == null) {
            this.mReceiveMessenger = new Messenger(this.mHandler);
        }
        ReceiveHandler receiveHandler = this.mHandler;
        if (receiveHandler != null) {
            ImeCrashHelperService$$ExternalSyntheticLambda0 imeCrashHelperService$$ExternalSyntheticLambda0 = new ImeCrashHelperService$$ExternalSyntheticLambda0();
            imeCrashHelperService$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            receiveHandler.post(imeCrashHelperService$$ExternalSyntheticLambda0);
        }
        return this.mReceiveMessenger.getBinder();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.systemui.inputmethod.ImeCrashHelperService$1] */
    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        OplusDarkModeUtil.isNightMode(this);
        this.mConfigChangeReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.inputmethod.ImeCrashHelperService.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                ImeCrashHelperService imeCrashHelperService = ImeCrashHelperService.this;
                int i = ImeCrashHelperService.$r8$clinit;
                AlertDialog alertDialog = imeCrashHelperService.mDialog;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                    imeCrashHelperService.mDialog = null;
                }
                imeCrashHelperService.mDialogBuilder = null;
            }
        };
        registerReceiver(this.mConfigChangeReceiver, new IntentFilter("android.intent.action.CONFIGURATION_CHANGED"), 4);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        AnonymousClass1 anonymousClass1 = this.mConfigChangeReceiver;
        if (anonymousClass1 != null) {
            try {
                unregisterReceiver(anonymousClass1);
            } catch (Exception e) {
                LogUtil.d("ImeCrashHelperService", "onDestroy unregisterReceiver error: " + e.getMessage());
            }
            this.mConfigChangeReceiver = null;
        }
        ReceiveHandler receiveHandler = this.mHandler;
        if (receiveHandler != null) {
            receiveHandler.removeCallbacksAndMessages(null);
        }
        AlertDialog alertDialog = this.mDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.mDialog = null;
        }
        this.mDialogBuilder = null;
        this.mSendMessenger = null;
        this.mReceiveMessenger = null;
        this.mHandler = null;
        if (LogUtil.getNormalDebug()) {
            LogUtil.d("ImeCrashHelperService", "onDestroy");
        }
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d("ImeCrashHelperService", "onUnbind, intent=" + intent);
        }
        ReceiveHandler receiveHandler = this.mHandler;
        if (receiveHandler != null) {
            receiveHandler.removeCallbacksAndMessages(null);
        }
        AlertDialog alertDialog = this.mDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.mDialog = null;
        }
        this.mDialogBuilder = null;
        this.mSendMessenger = null;
        this.mReceiveMessenger = null;
        return super.onUnbind(intent);
    }

    public final void replyMessage(int i, Bundle bundle) {
        if (this.mSendMessenger != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            if (bundle != null) {
                messageObtain.setData(bundle);
            }
            try {
                this.mSendMessenger.send(messageObtain);
            } catch (RemoteException e) {
                if (LogUtil.getNormalDebug()) {
                    StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "replyMessage, what=", ", RemoteException");
                    sbM.append(e.getMessage());
                    LogUtil.d("ImeCrashHelperService", sbM.toString());
                }
            }
        }
    }

    public final void showDialog() {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d("ImeCrashHelperService", "showDialog");
        }
        AlertDialog alertDialog = this.mDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.mDialog.dismiss();
        }
        if (this.mDialogBuilder == null) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(new ContextThemeWrapper(this, OplusDarkModeUtil.isNightMode(this) ? R.style.Theme_COUI_Main_Dark : R.style.Theme_COUI_Main), R.style.COUIAlertDialog_BottomAssignment);
            COUIThemeOverlay.getInstance().applyThemeOverlays(contextThemeWrapper);
            COUIAlertDialogBuilder message = new COUIAlertDialogBuilder(contextThemeWrapper, R.style.COUIAlertDialog_BottomAssignment).setTitle(R.string.ime_crash_helper_dialog_title).setMessage(R.string.ime_crash_helper_dialog_message);
            ImeCrashHelperService$$ExternalSyntheticLambda1 imeCrashHelperService$$ExternalSyntheticLambda1 = new ImeCrashHelperService$$ExternalSyntheticLambda1(0);
            imeCrashHelperService$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            message.m8901setPositiveButton(R.string.ime_crash_helper_dialog_confirm, (DialogInterface.OnClickListener) imeCrashHelperService$$ExternalSyntheticLambda1);
            ImeCrashHelperService$$ExternalSyntheticLambda1 imeCrashHelperService$$ExternalSyntheticLambda12 = new ImeCrashHelperService$$ExternalSyntheticLambda1(1);
            imeCrashHelperService$$ExternalSyntheticLambda12.f$0 = this;
            VarHandle.storeStoreFence();
            message.m8897setNegativeButton(R.string.oplus_cancel, (DialogInterface.OnClickListener) imeCrashHelperService$$ExternalSyntheticLambda12);
            this.mDialogBuilder = message;
            AlertDialog alertDialogCreate = message.create();
            this.mDialog = alertDialogCreate;
            ImeCrashHelperService$$ExternalSyntheticLambda3 imeCrashHelperService$$ExternalSyntheticLambda3 = new ImeCrashHelperService$$ExternalSyntheticLambda3();
            imeCrashHelperService$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            alertDialogCreate.setOnDismissListener(imeCrashHelperService$$ExternalSyntheticLambda3);
            AlertDialog alertDialog2 = this.mDialog;
            ImeCrashHelperService$$ExternalSyntheticLambda4 imeCrashHelperService$$ExternalSyntheticLambda4 = new ImeCrashHelperService$$ExternalSyntheticLambda4();
            imeCrashHelperService$$ExternalSyntheticLambda4.f$0 = this;
            VarHandle.storeStoreFence();
            alertDialog2.setOnShowListener(imeCrashHelperService$$ExternalSyntheticLambda4);
            AlertDialog alertDialog3 = this.mDialog;
            if (alertDialog3.getWindow() != null) {
                Window window = alertDialog3.getWindow();
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.token = alertDialog3.getContext().getWindowContextToken();
                attributes.privateFlags |= 16;
                attributes.type = FlexibleUtils.FLEXIBLE_TASK_MENU_DISMISS_EVENT;
                attributes.setFitInsetsTypes(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
                window.setAttributes(attributes);
                window.setGravity(81);
                window.setHideOverlayWindows(true);
                window.addFlags(131072);
            }
            alertDialog3.setCanceledOnTouchOutside(true);
            this.mHideDialogType = 2;
        }
        AlertDialog alertDialog4 = this.mDialog;
        if (alertDialog4 != null) {
            alertDialog4.show();
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = this.mDialogBuilder;
        if (cOUIAlertDialogBuilder != null) {
            cOUIAlertDialogBuilder.updateViewAfterShown();
        }
    }
}
