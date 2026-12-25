package com.coui.appcompat.uiutil;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class COUIWorkHandler {
    public static COUIAudioWorkHandler sAudioInstance;
    public static COUIAudioWorkHandler sDefaultInstance;
    public Handler mHandler;
    public final HandlerThread mHandlerThread;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class COUIAudioWorkHandler extends COUIWorkHandler {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ COUIAudioWorkHandler(int i) {
            this.$r8$classId = i;
        }

        @Override // com.coui.appcompat.uiutil.COUIWorkHandler
        public final HandlerThread newHandlerInstance() {
            switch (this.$r8$classId) {
                case 0:
                    return new HandlerThread("COUIAudioWorkHandler", -16);
                default:
                    return new HandlerThread("COUIDefaultWorkHandler", 0);
            }
        }
    }

    public COUIWorkHandler() {
        HandlerThread handlerThreadNewHandlerInstance = newHandlerInstance();
        this.mHandlerThread = handlerThreadNewHandlerInstance;
        handlerThreadNewHandlerInstance.start();
    }

    public static COUIWorkHandler getInstance(int i) {
        if (1 == i) {
            if (sAudioInstance == null) {
                sAudioInstance = new COUIAudioWorkHandler(0);
            }
            return sAudioInstance;
        }
        if (sDefaultInstance == null) {
            sDefaultInstance = new COUIAudioWorkHandler(1);
        }
        return sDefaultInstance;
    }

    public Handler getHandler() {
        return this.mHandler;
    }

    public HandlerThread getHandlerThread() {
        return this.mHandlerThread;
    }

    public abstract HandlerThread newHandlerInstance();

    public void setHandler(Handler handler) {
        this.mHandler = handler;
    }

    public final void start(Runnable runnable) {
        if (Looper.myLooper() != null && Looper.myLooper() != Looper.getMainLooper()) {
            a$$ExternalSyntheticBUOutline0.m("Current thread is not origin thread!");
            return;
        }
        if (getHandler() == null && getHandlerThread().getLooper() != null) {
            setHandler(new Handler(getHandlerThread().getLooper()));
        }
        getHandler().post(runnable);
    }

    public static COUIWorkHandler getInstance() {
        return getInstance(0);
    }
}
