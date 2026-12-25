package com.oplus.systemui.statusbar.notification.keymagicservice;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class KeyBaseService extends Service {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyBaseService";
    private final KeyBaseController keyBaseController;
    private final Messenger messenger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public KeyBaseService(final Looper looper, KeyBaseController keyBaseController) {
        this.keyBaseController = keyBaseController;
        this.messenger = new Messenger(new Handler(looper) { // from class: com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseService$messenger$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) throws RemoteException {
                Message messageHandleActionButtonLongPress;
                LogUtil.i$default(LogUtil.TAG_COMMON, "KeyBaseService", ListPopupWindow$$ExternalSyntheticOutline0.m(message.what, "handleMessage: "), null, 8);
                int i = message.what;
                KeyBaseService keyBaseService = this;
                if (i == 1) {
                    Message messageHandleActionButtonClick = keyBaseService.handleActionButtonClick();
                    if (messageHandleActionButtonClick != null) {
                        message.replyTo.send(messageHandleActionButtonClick);
                    }
                } else if (i == 2 && (messageHandleActionButtonLongPress = keyBaseService.handleActionButtonLongPress()) != null) {
                    message.replyTo.send(messageHandleActionButtonLongPress);
                }
                super.handleMessage(message);
            }
        });
    }

    public final Messenger getMessenger() {
        return this.messenger;
    }

    public Message handleActionButtonClick() {
        return this.keyBaseController.handleActionButtonClick();
    }

    public Message handleActionButtonLongPress() {
        return this.keyBaseController.handleActionButtonLongPress();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "onBind", null, 8);
        this.keyBaseController.onCrate();
        return this.messenger.getBinder();
    }

    @Override // android.app.Service
    public final void onCreate() {
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "onCreate", null, 8);
        super.onCreate();
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "onUnbind", null, 8);
        this.keyBaseController.onDestroy();
        return super.onUnbind(intent);
    }
}
