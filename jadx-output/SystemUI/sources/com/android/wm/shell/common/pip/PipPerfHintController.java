package com.android.wm.shell.common.pip;

import android.window.SystemPerformanceHinter;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class PipPerfHintController {
    private static final int SESSION_POOL_SIZE = 20;
    private static final int SESSION_TIMEOUT_DELAY = 20000;
    private static final String TAG = "PipPerfHintController";
    private final ShellExecutor mMainExecutor;
    private final PipDisplayLayoutState mPipDisplayLayoutState;
    private final SystemPerformanceHinter mSystemPerformanceHinter;

    public PipPerfHintController(PipDisplayLayoutState pipDisplayLayoutState, @ShellMainThread ShellExecutor shellExecutor, SystemPerformanceHinter systemPerformanceHinter) {
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        this.mMainExecutor = shellExecutor;
        this.mSystemPerformanceHinter = systemPerformanceHinter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startSession$0(PipHighPerfSession pipHighPerfSession, Consumer consumer) {
        if (PipHighPerfSession.hasClosedOrFinalized(pipHighPerfSession)) {
            return;
        }
        pipHighPerfSession.close();
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3814674303351573385L, 0L, String.valueOf(TAG), String.valueOf(pipHighPerfSession.toString()));
        }
        consumer.accept(pipHighPerfSession);
    }

    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(str);
        sbM.append(TAG);
        printWriter.println(sbM.toString());
        printWriter.println(strM + "activeSessionCount=" + PipHighPerfSession.getActiveSessionsCount());
    }

    public PipHighPerfSession startSession(Consumer<PipHighPerfSession> consumer, String str) {
        if (PipHighPerfSession.getActiveSessionsCount() == 20) {
            return null;
        }
        PipHighPerfSession pipHighPerfSession = new PipHighPerfSession(this, this.mSystemPerformanceHinter.startSession(3, this.mPipDisplayLayoutState.getDisplayId(), "pip-high-perf-session"), str, 0);
        if (consumer != null) {
            ShellExecutor shellExecutor = this.mMainExecutor;
            PipPerfHintController$$ExternalSyntheticLambda0 pipPerfHintController$$ExternalSyntheticLambda0 = new PipPerfHintController$$ExternalSyntheticLambda0();
            pipPerfHintController$$ExternalSyntheticLambda0.f$0 = pipHighPerfSession;
            pipPerfHintController$$ExternalSyntheticLambda0.f$1 = consumer;
            VarHandle.storeStoreFence();
            shellExecutor.executeDelayed(pipPerfHintController$$ExternalSyntheticLambda0, 20000L);
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2113210064412554747L, 0L, String.valueOf(TAG), String.valueOf(pipHighPerfSession.toString()));
        }
        return pipHighPerfSession;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class PipHighPerfSession implements AutoCloseable {
        private static Map<PipHighPerfSession, Boolean> sActiveSessions = new WeakHashMap();
        private final String mReason;
        private final SystemPerformanceHinter.HighPerfSession mSession;

        private PipHighPerfSession(PipPerfHintController pipPerfHintController, SystemPerformanceHinter.HighPerfSession highPerfSession, String str) {
            this.mSession = highPerfSession;
            this.mReason = str;
            sActiveSessions.put(this, Boolean.TRUE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int getActiveSessionsCount() {
            return sActiveSessions.size();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean hasClosedOrFinalized(PipHighPerfSession pipHighPerfSession) {
            return !sActiveSessions.containsKey(pipHighPerfSession);
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            sActiveSessions.remove(this);
            this.mSession.close();
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 7222560070951514468L, 0L, String.valueOf(PipPerfHintController.TAG), String.valueOf(toString()));
            }
        }

        public void finalize() {
            this.mSession.close();
        }

        public String toString() {
            return "[" + super.toString() + "] initially started due to: " + this.mReason;
        }

        public /* synthetic */ PipHighPerfSession(PipPerfHintController pipPerfHintController, SystemPerformanceHinter.HighPerfSession highPerfSession, String str, int i) {
            this(pipPerfHintController, highPerfSession, str);
        }
    }
}
