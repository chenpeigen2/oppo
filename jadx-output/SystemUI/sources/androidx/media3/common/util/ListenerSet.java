package androidx.media3.common.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import androidx.media3.common.util.SystemHandlerWrapper;
import androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda11;
import com.google.common.base.Preconditions;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ListenerSet {
    public final ArrayDeque flushingEvents;
    public final MediaControllerImplBase$$ExternalSyntheticLambda11 iterationFinishedEvent;
    public final SystemHandlerWrapper iterationFinishedHandler;
    public final CopyOnWriteArraySet listeners;
    public final ArrayDeque queuedEvents;
    public final Object releasedLock;
    public final Thread thread;
    public boolean throwsWhenUsingWrongThread;

    public ListenerSet(Looper looper, MediaControllerImplBase$$ExternalSyntheticLambda11 mediaControllerImplBase$$ExternalSyntheticLambda11) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.thread = looper.getThread();
        this.listeners = copyOnWriteArraySet;
        this.iterationFinishedEvent = mediaControllerImplBase$$ExternalSyntheticLambda11;
        this.releasedLock = new Object();
        this.flushingEvents = new ArrayDeque();
        this.queuedEvents = new ArrayDeque();
        ListenerSet$$ExternalSyntheticLambda0 listenerSet$$ExternalSyntheticLambda0 = new ListenerSet$$ExternalSyntheticLambda0();
        listenerSet$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Handler handler = new Handler(looper, listenerSet$$ExternalSyntheticLambda0);
        SystemHandlerWrapper systemHandlerWrapper = new SystemHandlerWrapper();
        systemHandlerWrapper.handler = handler;
        VarHandle.storeStoreFence();
        this.iterationFinishedHandler = systemHandlerWrapper;
        this.throwsWhenUsingWrongThread = true;
    }

    public final void flushEvents() {
        SystemHandlerWrapper.SystemMessage systemMessage;
        verifyCurrentThread();
        if (this.queuedEvents.isEmpty()) {
            return;
        }
        if (this.iterationFinishedEvent != null) {
            SystemHandlerWrapper systemHandlerWrapper = this.iterationFinishedHandler;
            systemHandlerWrapper.getClass();
            if (!systemHandlerWrapper.handler.hasMessages(1)) {
                SystemHandlerWrapper systemHandlerWrapper2 = this.iterationFinishedHandler;
                systemHandlerWrapper2.getClass();
                List list = SystemHandlerWrapper.messagePool;
                synchronized (list) {
                    try {
                        systemMessage = list.isEmpty() ? new SystemHandlerWrapper.SystemMessage() : (SystemHandlerWrapper.SystemMessage) list.remove(((ArrayList) list).size() - 1);
                    } finally {
                    }
                }
                systemMessage.message = systemHandlerWrapper2.handler.obtainMessage(1);
                systemMessage.handler = systemHandlerWrapper2;
                systemHandlerWrapper2.getClass();
                Handler handler = systemHandlerWrapper2.handler;
                Message message = systemMessage.message;
                message.getClass();
                handler.sendMessageAtFrontOfQueue(message);
                systemMessage.message = null;
                systemMessage.handler = null;
                synchronized (list) {
                    try {
                        if (((ArrayList) list).size() < 50) {
                            list.add(systemMessage);
                        }
                    } finally {
                    }
                }
            }
        }
        boolean zIsEmpty = this.flushingEvents.isEmpty();
        this.flushingEvents.addAll(this.queuedEvents);
        this.queuedEvents.clear();
        if (zIsEmpty) {
            while (!this.flushingEvents.isEmpty()) {
                ((Runnable) this.flushingEvents.peekFirst()).run();
                this.flushingEvents.removeFirst();
            }
        }
    }

    public final void queueEvent(int i, MediaControllerImplBase$$ExternalSyntheticLambda11 mediaControllerImplBase$$ExternalSyntheticLambda11) {
        verifyCurrentThread();
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.listeners);
        ArrayDeque arrayDeque = this.queuedEvents;
        ListenerSet$$ExternalSyntheticLambda1 listenerSet$$ExternalSyntheticLambda1 = new ListenerSet$$ExternalSyntheticLambda1();
        listenerSet$$ExternalSyntheticLambda1.f$0 = copyOnWriteArraySet;
        VarHandle.storeStoreFence();
        arrayDeque.add(listenerSet$$ExternalSyntheticLambda1);
    }

    public final void release() {
        verifyCurrentThread();
        synchronized (this.releasedLock) {
        }
        Iterator it = this.listeners.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        this.listeners.clear();
    }

    @Deprecated
    public void setThrowsWhenUsingWrongThread(boolean z) {
        this.throwsWhenUsingWrongThread = z;
    }

    public final void verifyCurrentThread() {
        if (this.throwsWhenUsingWrongThread) {
            Preconditions.checkState(Thread.currentThread() == this.thread);
        }
    }
}
