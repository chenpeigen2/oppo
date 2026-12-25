package com.android.wm.shell.common;

import android.annotation.Nullable;
import android.graphics.Rect;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Slog;
import android.view.IDisplayChangeWindowCallback;
import android.view.IDisplayChangeWindowController;
import android.view.IWindowManager;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.ShellInit;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class DisplayChangeController {
    private static final String HANDLE_DISPLAY_CHANGE_TRACE_TAG = "HandleRemoteDisplayChange";
    private static final String TAG = "DisplayChangeController";
    private final DisplayController mDisplayController;
    private final ShellExecutor mMainExecutor;
    private final IWindowManager mWmService;
    private final CopyOnWriteArrayList<OnDisplayChangingListener> mDisplayChangeListener = new CopyOnWriteArrayList<>();
    private final IDisplayChangeWindowController mControllerImpl = new DisplayChangeWindowControllerImpl(this, 0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ShellMainThread
    public interface OnDisplayChangingListener {
        void onDisplayChange(int i, int i2, int i3, @Nullable DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction);
    }

    public DisplayChangeController(DisplayController displayController, IWindowManager iWindowManager, ShellInit shellInit, ShellExecutor shellExecutor) {
        this.mDisplayController = displayController;
        this.mMainExecutor = shellExecutor;
        this.mWmService = iWindowManager;
        DisplayChangeController$$ExternalSyntheticLambda0 displayChangeController$$ExternalSyntheticLambda0 = new DisplayChangeController$$ExternalSyntheticLambda0();
        displayChangeController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(displayChangeController$$ExternalSyntheticLambda0, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        try {
            this.mWmService.setDisplayChangeWindowController(this.mControllerImpl);
        } catch (RemoteException unused) {
            a$$ExternalSyntheticBUOutline0.m("Unable to register rotation controller");
        }
    }

    public void addDisplayChangeListener(OnDisplayChangingListener onDisplayChangingListener) {
        this.mDisplayChangeListener.add(onDisplayChangingListener);
    }

    public void dispatchOnDisplayChange(WindowContainerTransaction windowContainerTransaction, int i, int i2, int i3, DisplayAreaInfo displayAreaInfo) {
        if (Trace.isTagEnabled(32L)) {
            Trace.beginSection("dispatchOnDisplayChange");
        }
        Iterator<OnDisplayChangingListener> it = this.mDisplayChangeListener.iterator();
        while (it.hasNext()) {
            it.next().onDisplayChange(i, i2, i3, displayAreaInfo, windowContainerTransaction);
        }
        if (Trace.isTagEnabled(32L)) {
            Trace.endSection();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @VisibleForTesting
    public void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, IDisplayChangeWindowCallback iDisplayChangeWindowCallback) {
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(i);
        if (displayLayout != null) {
            this.mDisplayController.updateDisplayLayout(i, new Rect(0, 0, displayLayout.width(), displayLayout.height()), displayAreaInfo != null ? displayAreaInfo.configuration.windowConfiguration.getBounds() : null, i2, i3);
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        dispatchOnDisplayChange(windowContainerTransaction, i, i2, i3, displayAreaInfo);
        long j = 32;
        j = 32;
        try {
            try {
                iDisplayChangeWindowCallback.continueDisplayChange(windowContainerTransaction);
                boolean zIsTagEnabled = Trace.isTagEnabled(32L);
                j = zIsTagEnabled;
                if (zIsTagEnabled != 0) {
                    Trace.endAsyncSection(HANDLE_DISPLAY_CHANGE_TRACE_TAG, iDisplayChangeWindowCallback.hashCode());
                }
            } catch (RemoteException e) {
                Slog.e(TAG, "Failed to continue handling display change", e);
                boolean zIsTagEnabled2 = Trace.isTagEnabled(32L);
                j = zIsTagEnabled2;
                if (zIsTagEnabled2 != 0) {
                    int iHashCode = iDisplayChangeWindowCallback.hashCode();
                    Trace.endAsyncSection(HANDLE_DISPLAY_CHANGE_TRACE_TAG, iHashCode);
                    j = iHashCode;
                }
            }
        } catch (Throwable th) {
            if (Trace.isTagEnabled(j)) {
                Trace.endAsyncSection(HANDLE_DISPLAY_CHANGE_TRACE_TAG, iDisplayChangeWindowCallback.hashCode());
            }
            throw th;
        }
    }

    public void removeDisplayChangeListener(OnDisplayChangingListener onDisplayChangingListener) {
        this.mDisplayChangeListener.remove(onDisplayChangingListener);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class DisplayChangeWindowControllerImpl extends IDisplayChangeWindowController.Stub {
        private DisplayChangeWindowControllerImpl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDisplayChange$0(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, IDisplayChangeWindowCallback iDisplayChangeWindowCallback) {
            DisplayChangeController.this.onDisplayChange(i, i2, i3, displayAreaInfo, iDisplayChangeWindowCallback);
        }

        public void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, IDisplayChangeWindowCallback iDisplayChangeWindowCallback) {
            if (Trace.isTagEnabled(32L)) {
                Trace.beginAsyncSection(DisplayChangeController.HANDLE_DISPLAY_CHANGE_TRACE_TAG, iDisplayChangeWindowCallback.hashCode());
            }
            ShellExecutor shellExecutor = DisplayChangeController.this.mMainExecutor;
            DisplayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0 displayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0 = new DisplayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0();
            displayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
            displayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0.f$1 = i;
            displayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0.f$2 = i2;
            displayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0.f$3 = i3;
            displayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0.f$4 = displayAreaInfo;
            displayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0.f$5 = iDisplayChangeWindowCallback;
            VarHandle.storeStoreFence();
            shellExecutor.execute(displayChangeController$DisplayChangeWindowControllerImpl$$ExternalSyntheticLambda0);
        }

        public /* synthetic */ DisplayChangeWindowControllerImpl(DisplayChangeController displayChangeController, int i) {
            this();
        }
    }
}
