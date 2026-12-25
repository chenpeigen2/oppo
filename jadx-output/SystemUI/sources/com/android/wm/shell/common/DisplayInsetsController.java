package com.android.wm.shell.common;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.ComponentName;
import android.os.RemoteException;
import android.util.Slog;
import android.util.SparseArray;
import android.view.IDisplayWindowInsetsController;
import android.view.IWindowManager;
import android.view.InsetsSourceControl;
import android.view.InsetsState;
import android.view.inputmethod.ImeTracker;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.ShellInit;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class DisplayInsetsController implements DisplayController.OnDisplaysChangedListener {
    private static final String TAG = "DisplayInsetsController";
    private final DisplayController mDisplayController;
    private final ShellExecutor mMainExecutor;
    private final IWindowManager mWmService;
    private final SparseArray<PerDisplay> mInsetsPerDisplay = new SparseArray<>();
    private final SparseArray<CopyOnWriteArrayList<OnInsetsChangedListener>> mListeners = new SparseArray<>();
    private final CopyOnWriteArrayList<OnInsetsChangedListener> mGlobalListeners = new CopyOnWriteArrayList<>();

    public DisplayInsetsController(IWindowManager iWindowManager, ShellInit shellInit, DisplayController displayController, ShellExecutor shellExecutor) {
        this.mWmService = iWindowManager;
        this.mDisplayController = displayController;
        this.mMainExecutor = shellExecutor;
        DisplayInsetsController$$ExternalSyntheticLambda0 displayInsetsController$$ExternalSyntheticLambda0 = new DisplayInsetsController$$ExternalSyntheticLambda0();
        displayInsetsController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(displayInsetsController$$ExternalSyntheticLambda0, this);
    }

    public void addGlobalInsetsChangedListener(OnInsetsChangedListener onInsetsChangedListener) {
        if (this.mGlobalListeners.contains(onInsetsChangedListener)) {
            return;
        }
        this.mGlobalListeners.add(onInsetsChangedListener);
    }

    public void addInsetsChangedListener(int i, OnInsetsChangedListener onInsetsChangedListener) {
        CopyOnWriteArrayList<OnInsetsChangedListener> copyOnWriteArrayList = this.mListeners.get(i);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.mListeners.put(i, copyOnWriteArrayList);
        }
        if (copyOnWriteArrayList.contains(onInsetsChangedListener)) {
            return;
        }
        copyOnWriteArrayList.add(onInsetsChangedListener);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayAdded(int i) {
        PerDisplay perDisplay = new PerDisplay(i);
        perDisplay.register();
        this.mInsetsPerDisplay.put(i, perDisplay);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayRemoved(int i) {
        PerDisplay perDisplay = this.mInsetsPerDisplay.get(i);
        if (perDisplay == null) {
            return;
        }
        perDisplay.unregister();
        this.mInsetsPerDisplay.remove(i);
    }

    public void onInit() {
        this.mDisplayController.addDisplayWindowListener(this);
    }

    public void removeGlobalInsetsChangedListener(OnInsetsChangedListener onInsetsChangedListener) {
        this.mGlobalListeners.remove(onInsetsChangedListener);
    }

    public void removeInsetsChangedListener(int i, OnInsetsChangedListener onInsetsChangedListener) {
        CopyOnWriteArrayList<OnInsetsChangedListener> copyOnWriteArrayList = this.mListeners.get(i);
        if (copyOnWriteArrayList == null) {
            return;
        }
        copyOnWriteArrayList.remove(onInsetsChangedListener);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ShellMainThread
    public interface OnInsetsChangedListener {
        default void hideInsets(int i, @Nullable ImeTracker.Token token) {
        }

        default void insetsChanged(int i, InsetsState insetsState) {
            insetsChanged(insetsState);
        }

        default void insetsControlChanged(InsetsState insetsState, InsetsSourceControl[] insetsSourceControlArr) {
        }

        default void setImeInputTargetRequestedVisibility(boolean z, @NonNull ImeTracker.Token token) {
        }

        default void showInsets(int i, @Nullable ImeTracker.Token token) {
        }

        default void topFocusedWindowChanged(ComponentName componentName, int i) {
        }

        default void insetsChanged(InsetsState insetsState) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class PerDisplay {
        private final int mDisplayId;
        private final DisplayWindowInsetsControllerImpl mInsetsControllerImpl = new DisplayWindowInsetsControllerImpl(this, 0);

        public PerDisplay(int i) {
            this.mDisplayId = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void hideInsets(int i, @Nullable ImeTracker.Token token) {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) DisplayInsetsController.this.mListeners.get(this.mDisplayId);
            if (copyOnWriteArrayList == null) {
                ImeTracker.forLogging().onFailed(token, 25);
                return;
            }
            ImeTracker.forLogging().onProgress(token, 25);
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((OnInsetsChangedListener) it.next()).hideInsets(i, token);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void insetsChanged(InsetsState insetsState) {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) DisplayInsetsController.this.mListeners.get(this.mDisplayId);
            if (copyOnWriteArrayList == null && DisplayInsetsController.this.mGlobalListeners.isEmpty()) {
                return;
            }
            DisplayInsetsController.this.mDisplayController.updateDisplayInsets(this.mDisplayId, insetsState);
            Iterator it = DisplayInsetsController.this.mGlobalListeners.iterator();
            while (it.hasNext()) {
                ((OnInsetsChangedListener) it.next()).insetsChanged(this.mDisplayId, insetsState);
            }
            if (copyOnWriteArrayList != null) {
                Iterator it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    ((OnInsetsChangedListener) it2.next()).insetsChanged(this.mDisplayId, insetsState);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void insetsControlChanged(InsetsState insetsState, InsetsSourceControl[] insetsSourceControlArr) {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) DisplayInsetsController.this.mListeners.get(this.mDisplayId);
            if (copyOnWriteArrayList == null) {
                return;
            }
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((OnInsetsChangedListener) it.next()).insetsControlChanged(insetsState, insetsSourceControlArr);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setImeInputTargetRequestedVisibility(boolean z, @NonNull ImeTracker.Token token) {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) DisplayInsetsController.this.mListeners.get(this.mDisplayId);
            if (copyOnWriteArrayList == null) {
                return;
            }
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((OnInsetsChangedListener) it.next()).setImeInputTargetRequestedVisibility(z, token);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void showInsets(int i, @Nullable ImeTracker.Token token) {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) DisplayInsetsController.this.mListeners.get(this.mDisplayId);
            if (copyOnWriteArrayList == null) {
                ImeTracker.forLogging().onFailed(token, 25);
                return;
            }
            ImeTracker.forLogging().onProgress(token, 25);
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((OnInsetsChangedListener) it.next()).showInsets(i, token);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void topFocusedWindowChanged(ComponentName componentName, int i) {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) DisplayInsetsController.this.mListeners.get(this.mDisplayId);
            if (copyOnWriteArrayList == null) {
                return;
            }
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((OnInsetsChangedListener) it.next()).topFocusedWindowChanged(componentName, i);
            }
        }

        public void register() {
            try {
                DisplayInsetsController.this.mWmService.setDisplayWindowInsetsController(this.mDisplayId, this.mInsetsControllerImpl);
            } catch (RemoteException unused) {
                Slog.w(DisplayInsetsController.TAG, "Unable to set insets controller on display " + this.mDisplayId);
            }
        }

        public void unregister() {
            try {
                DisplayInsetsController.this.mWmService.setDisplayWindowInsetsController(this.mDisplayId, (IDisplayWindowInsetsController) null);
            } catch (RemoteException unused) {
                Slog.w(DisplayInsetsController.TAG, "Unable to remove insets controller on display " + this.mDisplayId);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class DisplayWindowInsetsControllerImpl extends IDisplayWindowInsetsController.Stub {
            private DisplayWindowInsetsControllerImpl() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$hideInsets$4(int i, ImeTracker.Token token) {
                PerDisplay.this.hideInsets(i, token);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$insetsChanged$1(InsetsState insetsState) {
                PerDisplay.this.insetsChanged(insetsState);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$insetsControlChanged$2(InsetsState insetsState, InsetsSourceControl[] insetsSourceControlArr) {
                PerDisplay.this.insetsControlChanged(insetsState, insetsSourceControlArr);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$setImeInputTargetRequestedVisibility$5(boolean z, ImeTracker.Token token) {
                PerDisplay.this.setImeInputTargetRequestedVisibility(z, token);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$showInsets$3(int i, ImeTracker.Token token) {
                PerDisplay.this.showInsets(i, token);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$topFocusedWindowChanged$0(ComponentName componentName, int i) {
                PerDisplay.this.topFocusedWindowChanged(componentName, i);
            }

            public void hideInsets(int i, @Nullable ImeTracker.Token token) {
                ShellExecutor shellExecutor = DisplayInsetsController.this.mMainExecutor;
                DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2 displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2 = new DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2(0);
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2.f$0 = this;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2.f$1 = i;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2.f$2 = token;
                VarHandle.storeStoreFence();
                shellExecutor.execute(displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2);
            }

            public void insetsChanged(InsetsState insetsState) {
                ShellExecutor shellExecutor = DisplayInsetsController.this.mMainExecutor;
                DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda4 displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda4 = new DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda4();
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda4.f$0 = this;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda4.f$1 = insetsState;
                VarHandle.storeStoreFence();
                shellExecutor.execute(displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda4);
            }

            public void insetsControlChanged(InsetsState insetsState, InsetsSourceControl[] insetsSourceControlArr) {
                ShellExecutor shellExecutor = DisplayInsetsController.this.mMainExecutor;
                DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda3 displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda3 = new DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda3();
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda3.f$0 = this;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda3.f$1 = insetsState;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda3.f$2 = insetsSourceControlArr;
                VarHandle.storeStoreFence();
                shellExecutor.execute(displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda3);
            }

            public void setImeInputTargetRequestedVisibility(boolean z, @NonNull ImeTracker.Token token) {
                ShellExecutor shellExecutor = DisplayInsetsController.this.mMainExecutor;
                DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda1 displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda1 = new DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda1();
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda1.f$1 = z;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda1.f$2 = token;
                VarHandle.storeStoreFence();
                shellExecutor.execute(displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda1);
            }

            public void showInsets(int i, @Nullable ImeTracker.Token token) {
                ShellExecutor shellExecutor = DisplayInsetsController.this.mMainExecutor;
                DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2 displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2 = new DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2(1);
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2.f$0 = this;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2.f$1 = i;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2.f$2 = token;
                VarHandle.storeStoreFence();
                shellExecutor.execute(displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2);
            }

            public void topFocusedWindowChanged(ComponentName componentName, int i) {
                ShellExecutor shellExecutor = DisplayInsetsController.this.mMainExecutor;
                DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2 displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2 = new DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2(2);
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2.f$0 = this;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2.f$2 = componentName;
                displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2.f$1 = i;
                VarHandle.storeStoreFence();
                shellExecutor.execute(displayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2);
            }

            public /* synthetic */ DisplayWindowInsetsControllerImpl(PerDisplay perDisplay, int i) {
                this();
            }
        }
    }
}
