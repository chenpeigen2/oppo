package com.oplus.channel.client.utils;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WorkHandler {
    public static final Companion Companion = new Companion(null);
    private static final String NAME = "ClientChannel";
    private static final String TAG = "WorkHandler";
    private static volatile WorkHandler instance;
    private ConcurrentHashMap<Runnable, Long> delayMap;
    private volatile Handler handler;
    private final HandlerThread handlerThread;

    private WorkHandler() {
        this.delayMap = new ConcurrentHashMap<>();
        HandlerThread handlerThread = new HandlerThread() { // from class: com.oplus.channel.client.utils.WorkHandler$handlerThread$1
            {
                super("ClientChannel");
            }

            @Override // android.os.HandlerThread
            public void onLooperPrepared() {
                Object objM10817constructorimpl;
                super.onLooperPrepared();
                WorkHandler workHandler = this.this$0;
                try {
                    synchronized (WorkHandler.class) {
                        try {
                            LogUtil.d("WorkHandler", "onLooperPrepared.");
                            workHandler.handler = new Handler(getLooper());
                            for (Map.Entry entry : workHandler.delayMap.entrySet()) {
                                Handler handler = workHandler.handler;
                                if (handler != null) {
                                    handler.postDelayed((Runnable) entry.getKey(), ((Number) entry.getValue()).longValue());
                                }
                            }
                            workHandler.delayMap.clear();
                        } finally {
                        }
                    }
                    objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    LogUtil.e("WorkHandler", Intrinsics.stringPlus(thM10818exceptionOrNullimpl.getMessage(), "onLooperPrepared, error: "));
                }
            }
        };
        handlerThread.start();
        this.handlerThread = handlerThread;
    }

    public final Handler getHandler() {
        LogUtil.d(TAG, Intrinsics.stringPlus(this.handler, "getHandler, handler: "));
        return this.handler;
    }

    public final void post(Runnable runnable) {
        Handler handler = this.handler;
        Boolean boolValueOf = null;
        if ((handler == null ? null : Boolean.valueOf(handler.post(runnable))) == null) {
            synchronized (WorkHandler.class) {
                Handler handler2 = this.handler;
                if (handler2 != null) {
                    boolValueOf = Boolean.valueOf(handler2.post(runnable));
                }
                if (boolValueOf == null) {
                    LogUtil.d(TAG, "post handler is null, add to map.");
                    this.delayMap.put(runnable, 0L);
                }
            }
        }
    }

    public final void postDelayed(Runnable runnable, long j) {
        Handler handler = this.handler;
        Boolean boolValueOf = null;
        if ((handler == null ? null : Boolean.valueOf(handler.postDelayed(runnable, j))) == null) {
            synchronized (WorkHandler.class) {
                Handler handler2 = this.handler;
                if (handler2 != null) {
                    boolValueOf = Boolean.valueOf(handler2.postDelayed(runnable, j));
                }
                if (boolValueOf == null) {
                    LogUtil.d(TAG, "postDelayed handler is null, add to map.");
                    this.delayMap.put(runnable, Long.valueOf(j));
                }
            }
        }
    }

    public final void quitSafely() {
        synchronized (WorkHandler.class) {
            LogUtil.d(TAG, "quitSafely.");
            instance = null;
            this.handlerThread.quitSafely();
            this.handler = null;
            this.delayMap.clear();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WorkHandler getInstance() {
            WorkHandler workHandler;
            WorkHandler workHandler2 = WorkHandler.instance;
            if (workHandler2 != null) {
                return workHandler2;
            }
            synchronized (this) {
                workHandler = WorkHandler.instance;
                if (workHandler == null) {
                    workHandler = new WorkHandler(null);
                    WorkHandler.instance = workHandler;
                    LogUtil.i(WorkHandler.TAG, Intrinsics.stringPlus(WorkHandler.instance, "getInstance, instance "));
                }
            }
            return workHandler;
        }

        private Companion() {
        }
    }

    public /* synthetic */ WorkHandler(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
