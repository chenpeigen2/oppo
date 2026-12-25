package com.android.wm.shell.pip;

import android.view.IPinnedTaskListener;
import android.view.WindowManagerGlobal;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class PinnedStackListenerForwarder {
    private final IPinnedTaskListener mListenerImpl = new PinnedTaskListenerImpl(this, 0);
    private final ArrayList<PinnedTaskListener> mListeners = new ArrayList<>();
    private final ShellExecutor mMainExecutor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class PinnedTaskListener {
        public void onImeVisibilityChanged(boolean z, int i) {
        }

        public void onMovementBoundsChanged(boolean z) {
        }
    }

    public PinnedStackListenerForwarder(ShellExecutor shellExecutor) {
        this.mMainExecutor = shellExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onImeVisibilityChanged(boolean z, int i) {
        ArrayList<PinnedTaskListener> arrayList = this.mListeners;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            PinnedTaskListener pinnedTaskListener = arrayList.get(i2);
            i2++;
            pinnedTaskListener.onImeVisibilityChanged(z, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMovementBoundsChanged(boolean z) {
        ArrayList<PinnedTaskListener> arrayList = this.mListeners;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            PinnedTaskListener pinnedTaskListener = arrayList.get(i);
            i++;
            pinnedTaskListener.onMovementBoundsChanged(z);
        }
    }

    public void addListener(PinnedTaskListener pinnedTaskListener) {
        this.mListeners.add(pinnedTaskListener);
    }

    public void register(int i) {
        WindowManagerGlobal.getWindowManagerService().registerPinnedTaskListener(i, this.mListenerImpl);
    }

    public void removeListener(PinnedTaskListener pinnedTaskListener) {
        this.mListeners.remove(pinnedTaskListener);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class PinnedTaskListenerImpl extends IPinnedTaskListener.Stub {
        private PinnedTaskListenerImpl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onImeVisibilityChanged$1(boolean z, int i) {
            PinnedStackListenerForwarder.this.onImeVisibilityChanged(z, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onMovementBoundsChanged$0(boolean z) {
            PinnedStackListenerForwarder.this.onMovementBoundsChanged(z);
        }

        public void onImeVisibilityChanged(boolean z, int i) {
            ShellExecutor shellExecutor = PinnedStackListenerForwarder.this.mMainExecutor;
            PinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda0 pinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda0 = new PinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda0();
            pinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda0.f$0 = this;
            pinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda0.f$1 = z;
            pinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            shellExecutor.execute(pinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda0);
        }

        public void onMovementBoundsChanged(boolean z) {
            ShellExecutor shellExecutor = PinnedStackListenerForwarder.this.mMainExecutor;
            PinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda1 pinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda1 = new PinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda1();
            pinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda1.f$0 = this;
            pinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda1.f$1 = z;
            VarHandle.storeStoreFence();
            shellExecutor.execute(pinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda1);
        }

        public /* synthetic */ PinnedTaskListenerImpl(PinnedStackListenerForwarder pinnedStackListenerForwarder, int i) {
            this();
        }
    }
}
