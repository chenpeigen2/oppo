package com.oplus.systemui.media.model;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx;
import com.oplus.media.OplusMediaEvent;
import com.oplus.media.OplusMediaEventObserver;
import com.oplus.media.OplusMediaPlayerInfoCollection;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaEventObserverImpl extends OplusMediaEventObserver {
    public static final Companion Companion = new Companion();
    private static final int MEDIA_PLAYER_INFO_CHANGED = 16384;
    private static final String TAG = "MediaEventObserverImpl";
    private final OplusMediaDataManagerEx.OplusMediaDataCallBack callBack;
    private final Handler handler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.model.MediaEventObserverImpl$onEvent$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Callable {
        public /* synthetic */ OplusMediaEvent $mediaEvent;

        @Override // java.util.concurrent.Callable
        public final Object call() {
            return ListPopupWindow$$ExternalSyntheticOutline0.m(this.$mediaEvent.getEventType(), "debug: onEvent: EventType: ");
        }
    }

    public MediaEventObserverImpl(OplusMediaDataManagerEx.OplusMediaDataCallBack oplusMediaDataCallBack) {
        this.callBack = oplusMediaDataCallBack;
        Looper mainLooper = Looper.getMainLooper();
        MediaEventObserverImpl$handler$1 mediaEventObserverImpl$handler$1 = new MediaEventObserverImpl$handler$1();
        mediaEventObserverImpl$handler$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.handler = new Handler(mainLooper, mediaEventObserverImpl$handler$1);
    }

    private final void dealHandlerMsg(Message message, OplusMediaDataManagerEx.OplusMediaDataCallBack oplusMediaDataCallBack) {
        if (message.what == 16384) {
            Object obj = message.obj;
            if (obj instanceof OplusMediaPlayerInfoCollection) {
                oplusMediaDataCallBack.onPlayerInfoChange(((OplusMediaPlayerInfoCollection) obj).getMediaPlayerInfos());
            }
        }
    }

    public void onEvent(OplusMediaEvent oplusMediaEvent) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$mediaEvent = oplusMediaEvent;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaPanelDebug(TAG, anonymousClass1);
        if (oplusMediaEvent.getEventType() == 6) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 16384;
            messageObtain.obj = oplusMediaEvent.getData();
            this.handler.sendMessage(messageObtain);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean dealHandlerMsg(Message message) {
        dealHandlerMsg(message, this.callBack);
        return true;
    }
}
