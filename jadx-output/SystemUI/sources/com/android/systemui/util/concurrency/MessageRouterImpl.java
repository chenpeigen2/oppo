package com.android.systemui.util.concurrency;

import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MessageRouterImpl implements MessageRouter {
    public final DelayableExecutor mDelayableExecutor;
    public final Map mIdMessageCancelers = new HashMap();
    public final Map mDataMessageCancelers = new HashMap();
    public final Map mSimpleMessageListenerMap = new HashMap();
    public final Map mDataMessageListenerMap = new HashMap();

    public MessageRouterImpl(DelayableExecutor delayableExecutor) {
        this.mDelayableExecutor = delayableExecutor;
    }

    public final void cancelMessages(int i) {
        synchronized (this.mIdMessageCancelers) {
            try {
                if (this.mIdMessageCancelers.containsKey(Integer.valueOf(i))) {
                    Iterator it = ((List) this.mIdMessageCancelers.get(Integer.valueOf(i))).iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    this.mIdMessageCancelers.remove(Integer.valueOf(i));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void sendMessageDelayed(int i, long j) {
        DelayableExecutor delayableExecutor = this.mDelayableExecutor;
        MessageRouterImpl$$ExternalSyntheticLambda0 messageRouterImpl$$ExternalSyntheticLambda0 = new MessageRouterImpl$$ExternalSyntheticLambda0();
        messageRouterImpl$$ExternalSyntheticLambda0.f$0 = this;
        messageRouterImpl$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        ExecutorImpl.ExecutionToken executionTokenExecuteDelayed = delayableExecutor.executeDelayed(messageRouterImpl$$ExternalSyntheticLambda0, j);
        synchronized (this.mIdMessageCancelers) {
            ((HashMap) this.mIdMessageCancelers).putIfAbsent(Integer.valueOf(i), new ArrayList());
            ((List) this.mIdMessageCancelers.get(Integer.valueOf(i))).add(executionTokenExecuteDelayed);
        }
    }
}
