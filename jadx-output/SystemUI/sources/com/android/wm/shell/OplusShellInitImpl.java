package com.android.wm.shell;

import android.util.Slog;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.annotations.ExternalThread;
import com.oplus.zoom.ZoomController;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class OplusShellInitImpl {
    private static final String TAG = "OplusShellInitImpl";
    private final OplusInitImpl mImpl = new OplusInitImpl(this, 0);
    private final ShellExecutor mMainExecutor;
    private final ShellTaskOrganizer mShellTaskOrganizer;
    private final Optional<ZoomController> mZoomController;

    public OplusShellInitImpl(ShellTaskOrganizer shellTaskOrganizer, Optional<ZoomController> optional, ShellExecutor shellExecutor) {
        this.mShellTaskOrganizer = shellTaskOrganizer;
        this.mZoomController = optional;
        this.mMainExecutor = shellExecutor;
        Slog.d(TAG, "OplusShellInitImpl is create");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void init() {
        Slog.d(TAG, "OplusShellInitImpl is init");
        this.mZoomController.ifPresent(new OplusShellInitImpl$$ExternalSyntheticLambda0());
    }

    public OplusShellInit asShellInit() {
        return this.mImpl;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ExternalThread
    class OplusInitImpl implements OplusShellInit {
        private OplusInitImpl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$init$0() {
            OplusShellInitImpl.this.init();
        }

        @Override // com.android.wm.shell.OplusShellInit
        public void init() {
            try {
                ShellExecutor shellExecutor = OplusShellInitImpl.this.mMainExecutor;
                OplusShellInitImpl$OplusInitImpl$$ExternalSyntheticLambda0 oplusShellInitImpl$OplusInitImpl$$ExternalSyntheticLambda0 = new OplusShellInitImpl$OplusInitImpl$$ExternalSyntheticLambda0();
                oplusShellInitImpl$OplusInitImpl$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                shellExecutor.executeBlocking(oplusShellInitImpl$OplusInitImpl$$ExternalSyntheticLambda0);
            } catch (InterruptedException e) {
                Status$$ExternalSyntheticBUOutline0.m("Failed to initialize the Shell in 2s", e);
            }
        }

        public /* synthetic */ OplusInitImpl(OplusShellInitImpl oplusShellInitImpl, int i) {
            this();
        }
    }
}
