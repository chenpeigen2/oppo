package com.android.systemui.util.concurrency;

import android.os.Handler;
import android.os.Message;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.wm.shell.pip.PipTransitionState$$ExternalSyntheticBUOutline0;
import com.oplus.wrapper.os.Trace;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ExecutorImpl$$ExternalSyntheticLambda0 implements Handler.Callback {
    public /* synthetic */ ExecutorImpl f$0;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            PipTransitionState$$ExternalSyntheticBUOutline0.m(message.what, "Unrecognized message: ");
            return false;
        }
        ExecutorImpl.ExecutionToken executionToken = (ExecutorImpl.ExecutionToken) message.obj;
        try {
            long j = Trace.TRACE_TAG_VIEW;
            Trace.traceBegin(j, "exec: ".concat(executionToken.runnable.getClass().getName()));
            executionToken.runnable.run();
            Trace.traceEnd(j);
            return true;
        } catch (Throwable th) {
            Trace.traceEnd(Trace.TRACE_TAG_VIEW);
            throw th;
        }
    }
}
