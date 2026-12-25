package com.oplusos.systemui.common.util.memory;

import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import android.util.Printer;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ThreadUtil extends BaseUtil {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.util.memory.ThreadUtil$1, reason: invalid class name */
    public final class AnonymousClass1 implements Printer {
        public String mString;
        public long mTime;

        @Override // android.util.Printer
        public final void println(String str) {
            if (str.contains("Dispatching to")) {
                this.mTime = SystemClock.elapsedRealtime();
                String strReplace = str.replace(">>>>> Dispatching to ", "");
                this.mString = strReplace;
                Trace.traceBegin(8L, strReplace);
                return;
            }
            Trace.traceEnd(8L);
            Log.d("SystemUIPerformance", this.mString + " costs " + (SystemClock.elapsedRealtime() - this.mTime) + "ms");
        }
    }

    public static void enableThreadTracing(PrintWriter printWriter, Looper looper) throws NoSuchFieldException {
        if (looper == null) {
            printWriter.println("Thread has no Looper");
            return;
        }
        try {
            Field declaredField = looper.getClass().getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            if (declaredField.get(looper) != null) {
                printWriter.println("Remove message logging for Thread:" + looper.getThread().getName());
                looper.setMessageLogging(null);
                return;
            }
        } catch (Exception unused) {
        }
        printWriter.println("Add message logging for Thread:" + looper.getThread().getName());
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.mTime = 0L;
        anonymousClass1.mString = null;
        looper.setMessageLogging(anonymousClass1);
    }

    public static String threadToString(Thread thread) {
        if (thread == null) {
            return null;
        }
        if (!(thread instanceof HandlerThread)) {
            return thread.toString() + "  " + thread.getClass().getCanonicalName();
        }
        HandlerThread handlerThread = (HandlerThread) thread;
        return "Thread[" + handlerThread.getName() + ", tid=" + handlerThread.getThreadId() + ", priority=" + handlerThread.getPriority() + ", state=" + handlerThread.getState() + ", group=" + handlerThread.getThreadGroup() + "]";
    }

    public final Thread getThreadByName(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList<Thread> threadsInGroup = getThreadsInGroup();
        int size = threadsInGroup.size();
        int i = 0;
        while (i < size) {
            Thread thread = threadsInGroup.get(i);
            i++;
            Thread thread2 = thread;
            String name = thread2.getName();
            if (!TextUtils.isEmpty(name) && name.equals(str)) {
                return thread2;
            }
        }
        return null;
    }
}
