package com.oplus.systemui.notification.lockscreen.statemanager;

import android.view.View;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationDisplayRectCallbackWrapper {
    public static final Companion Companion = new Companion();
    private static final Pair<Float, Float> INVALID_DISPLAY_RECT_PAIR;
    private static final String TAG = "NotificationDisplayRectCallbackWrapper";
    private final Runnable dispatchRunnable;
    private final Function0 postHost;
    private final CopyOnWriteArraySet<NotificationDisplayRectCallback> callbacks = new CopyOnWriteArraySet<>();
    public volatile float lastTop = -1.0f;
    public volatile float lastBottom = -1.0f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final Pair<Float, Float> getINVALID_DISPLAY_RECT_PAIR() {
            return NotificationDisplayRectCallbackWrapper.INVALID_DISPLAY_RECT_PAIR;
        }
    }

    static {
        Float fValueOf = Float.valueOf(-1.0f);
        INVALID_DISPLAY_RECT_PAIR = TuplesKt.to(fValueOf, fValueOf);
    }

    public NotificationDisplayRectCallbackWrapper(Function0 function0) {
        this.postHost = function0;
        NotificationDisplayRectCallbackWrapper$dispatchRunnable$1 notificationDisplayRectCallbackWrapper$dispatchRunnable$1 = new NotificationDisplayRectCallbackWrapper$dispatchRunnable$1();
        notificationDisplayRectCallbackWrapper$dispatchRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.dispatchRunnable = notificationDisplayRectCallbackWrapper$dispatchRunnable$1;
    }

    public static final void access$notifyCallbacks(NotificationDisplayRectCallbackWrapper notificationDisplayRectCallbackWrapper, NotificationDisplayRectCallbackWrapper$dispatchRunnable$1$$ExternalSyntheticLambda0 notificationDisplayRectCallbackWrapper$dispatchRunnable$1$$ExternalSyntheticLambda0) {
        Object objM10817constructorimpl;
        for (NotificationDisplayRectCallback notificationDisplayRectCallback : CollectionsKt___CollectionsKt.toList(notificationDisplayRectCallbackWrapper.callbacks)) {
            try {
                notificationDisplayRectCallback.getClass();
                notificationDisplayRectCallbackWrapper$dispatchRunnable$1$$ExternalSyntheticLambda0.invoke(notificationDisplayRectCallback);
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                LogUtil.e(LogUtil.TAG_NOTIFICATION, TAG, "[notifyCallbacks] callback failed: " + notificationDisplayRectCallback, thM10818exceptionOrNullimpl);
            }
        }
    }

    public final void addNotificationDisplayRectCallback(NotificationDisplayRectCallback notificationDisplayRectCallback, boolean z) {
        this.callbacks.add(notificationDisplayRectCallback);
        if (z) {
            notificationDisplayRectCallback.onNotificationDisplayRectChanged(this.lastTop, this.lastBottom);
        }
    }

    public final void dispatchDisplayRectChanged(float f, float f2) {
        if (f == this.lastTop && f2 == this.lastBottom) {
            return;
        }
        this.lastTop = f;
        this.lastBottom = f2;
        View view = (View) this.postHost.invoke();
        view.removeCallbacks(this.dispatchRunnable);
        view.post(this.dispatchRunnable);
    }

    public final void removeNotificationDisplayRectCallback(NotificationDisplayRectCallback notificationDisplayRectCallback) {
        this.callbacks.remove(notificationDisplayRectCallback);
    }
}
