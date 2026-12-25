package com.android.wm.shell.common;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayManager;
import android.hardware.display.DisplayTopology;
import android.os.RemoteException;
import android.util.ArraySet;
import android.util.Log;
import android.util.Size;
import android.util.Slog;
import android.util.SparseArray;
import android.view.Display;
import android.view.IDisplayWindowListener;
import android.view.IWindowManager;
import android.view.InsetsState;
import android.window.DesktopExperienceFlags;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class DisplayController {
    private static final String TAG = "DisplayController";
    private final DisplayChangeController mChangeController;
    private final Context mContext;
    private final DesktopState mDesktopState;
    private final DisplayManager mDisplayManager;
    private DisplayTopology mDisplayTopology;
    private final ShellExecutor mMainExecutor;
    private final IWindowManager mWmService;
    private final SparseArray<DisplayRecord> mDisplays = new SparseArray<>();
    private final ArrayList<OnDisplaysChangedListener> mDisplayChangedListeners = new ArrayList<>();
    private final IDisplayWindowListener mDisplayContainerListener = new DisplayWindowListenerImpl(this, 0);

    public DisplayController(Context context, IWindowManager iWindowManager, ShellInit shellInit, ShellExecutor shellExecutor, DisplayManager displayManager, DesktopState desktopState) {
        this.mMainExecutor = shellExecutor;
        this.mContext = context;
        this.mWmService = iWindowManager;
        this.mDisplayManager = displayManager;
        this.mDesktopState = desktopState;
        this.mChangeController = new DisplayChangeController(this, iWindowManager, shellInit, shellExecutor);
        DisplayController$$ExternalSyntheticLambda0 displayController$$ExternalSyntheticLambda0 = new DisplayController$$ExternalSyntheticLambda0();
        displayController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(displayController$$ExternalSyntheticLambda0, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAnimationsDisabled(int i, boolean z) {
        synchronized (this.mDisplays) {
            try {
                DisplayRecord displayRecord = this.mDisplays.get(i);
                if (displayRecord != null) {
                    displayRecord.mAnimationsDisabled = z;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDesktopModeEligibleChanged(int i) {
        synchronized (this.mDisplays) {
            try {
                DisplayRecord displayRecord = this.mDisplays.get(i);
                Display display = getDisplay(i);
                if (displayRecord != null && display != null) {
                    if (DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT.isTrue()) {
                        displayRecord.updateHasStatusAndNavBars(display, this.mDesktopState.isDesktopModeSupportedOnDisplay(display));
                    }
                    for (int size = this.mDisplayChangedListeners.size() - 1; size >= 0; size--) {
                        this.mDisplayChangedListeners.get(size).onDesktopModeEligibleChanged(i);
                    }
                    return;
                }
                Slog.w(TAG, "Skipping onDesktopModeEligibleChanged on unknown display, displayId=" + i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDisplayAdded(int i) {
        synchronized (this.mDisplays) {
            try {
                if (this.mDisplays.get(i) != null) {
                    return;
                }
                Display display = getDisplay(i);
                if (display == null) {
                    return;
                }
                Context contextCreateDisplayContext = this.mContext;
                if (i != 0) {
                    contextCreateDisplayContext = contextCreateDisplayContext.createDisplayContext(display);
                }
                int i2 = 0;
                DisplayRecord displayRecord = new DisplayRecord(this, i, DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT.isTrue() ? this.mDesktopState.isDesktopModeSupportedOnDisplay(i) : false, i2);
                displayRecord.setDisplayLayout(contextCreateDisplayContext, displayRecord.createLayout(contextCreateDisplayContext, display));
                String uniqueId = display.getUniqueId();
                if (uniqueId != null) {
                    displayRecord.setUniqueId(uniqueId);
                }
                this.mDisplays.put(i, displayRecord);
                while (i2 < this.mDisplayChangedListeners.size()) {
                    this.mDisplayChangedListeners.get(i2).onDisplayAdded(i);
                    i2++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDisplayConfigurationChanged(int i, Configuration configuration) {
        synchronized (this.mDisplays) {
            try {
                DisplayRecord displayRecord = this.mDisplays.get(i);
                if (displayRecord == null) {
                    Slog.w(TAG, "Skipping Display Configuration change on non-added display.");
                    return;
                }
                Display display = getDisplay(i);
                if (display == null) {
                    Slog.w(TAG, "Skipping Display Configuration change on invalid display. It may have been removed.");
                    return;
                }
                Context contextCreateDisplayContext = this.mContext;
                if (i != 0) {
                    contextCreateDisplayContext = contextCreateDisplayContext.createDisplayContext(display);
                }
                DisplayLayout displayLayout = displayRecord.mDisplayLayout;
                Context contextCreateConfigurationContext = contextCreateDisplayContext.createConfigurationContext(configuration);
                displayRecord.setDisplayLayout(contextCreateConfigurationContext, displayRecord.createLayout(contextCreateConfigurationContext, display));
                for (int i2 = 0; i2 < this.mDisplayChangedListeners.size(); i2++) {
                    this.mDisplayChangedListeners.get(i2).onDisplayConfigurationChanged(i, configuration, displayLayout);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDisplayRemoved(int i) {
        synchronized (this.mDisplays) {
            try {
                if (this.mDisplays.get(i) == null) {
                    return;
                }
                for (int size = this.mDisplayChangedListeners.size() - 1; size >= 0; size--) {
                    this.mDisplayChangedListeners.get(size).onDisplayRemoved(i);
                }
                this.mDisplays.remove(i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDisplayTopologyChanged(DisplayTopology displayTopology) {
        if (displayTopology == null) {
            return;
        }
        this.mDisplayTopology = displayTopology;
        SparseArray absoluteBounds = displayTopology.getAbsoluteBounds();
        for (int i = 0; i < absoluteBounds.size(); i++) {
            DisplayLayout displayLayout = getDisplayLayout(absoluteBounds.keyAt(i));
            if (displayLayout != null) {
                displayLayout.setGlobalBoundsDp((RectF) absoluteBounds.valueAt(i));
            }
        }
        for (int i2 = 0; i2 < this.mDisplayChangedListeners.size(); i2++) {
            this.mDisplayChangedListeners.get(i2).onTopologyChanged(displayTopology);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFixedRotationFinished(int i) {
        synchronized (this.mDisplays) {
            try {
                if (this.mDisplays.get(i) != null && getDisplay(i) != null) {
                    for (int size = this.mDisplayChangedListeners.size() - 1; size >= 0; size--) {
                        this.mDisplayChangedListeners.get(size).onFixedRotationFinished(i);
                    }
                    return;
                }
                Slog.w(TAG, "Skipping onFixedRotationFinished on unknown display, displayId=" + i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFixedRotationStarted(int i, int i2) {
        synchronized (this.mDisplays) {
            try {
                if (this.mDisplays.get(i) != null && getDisplay(i) != null) {
                    for (int size = this.mDisplayChangedListeners.size() - 1; size >= 0; size--) {
                        this.mDisplayChangedListeners.get(size).onFixedRotationStarted(i, i2);
                    }
                    return;
                }
                Slog.w(TAG, "Skipping onFixedRotationStarted on unknown display, displayId=" + i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onKeepClearAreasChanged(int i, Set<Rect> set, Set<Rect> set2) {
        synchronized (this.mDisplays) {
            try {
                if (this.mDisplays.get(i) != null && getDisplay(i) != null) {
                    for (int size = this.mDisplayChangedListeners.size() - 1; size >= 0; size--) {
                        this.mDisplayChangedListeners.get(size).onKeepClearAreasChanged(i, set, set2);
                    }
                    return;
                }
                Slog.w(TAG, "Skipping onKeepClearAreasChanged on unknown display, displayId=" + i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void addDisplayChangingController(DisplayChangeController.OnDisplayChangingListener onDisplayChangingListener) {
        this.mChangeController.addDisplayChangeListener(onDisplayChangingListener);
    }

    public void addDisplayWindowListener(OnDisplaysChangedListener onDisplaysChangedListener) {
        synchronized (this.mDisplays) {
            try {
                if (this.mDisplayChangedListeners.contains(onDisplaysChangedListener)) {
                    return;
                }
                this.mDisplayChangedListeners.add(onDisplaysChangedListener);
                for (int i = 0; i < this.mDisplays.size(); i++) {
                    onDisplaysChangedListener.onDisplayAdded(this.mDisplays.keyAt(i));
                }
                onDisplaysChangedListener.onTopologyChanged(this.mDisplayTopology);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public PointF convertDpVectorToPxVector(int i, PointF pointF) {
        Context displayContext = getDisplayContext(i);
        float f = displayContext != null ? displayContext.getResources().getDisplayMetrics().density : 1.0f;
        return new PointF(pointF.x * f, pointF.y * f);
    }

    @Nullable
    public Map<String, Integer> getAllDisplaysByUniqueId() {
        HashMap map = new HashMap();
        for (int i = 0; i < this.mDisplays.size(); i++) {
            String str = this.mDisplays.valueAt(i).mUniqueId;
            if (str != null) {
                map.put(str, Integer.valueOf(this.mDisplays.keyAt(i)));
            }
        }
        return map;
    }

    public Display getDisplay(int i) {
        return this.mDisplayManager.getDisplay(i);
    }

    @Nullable
    public Context getDisplayContext(int i) {
        DisplayRecord displayRecord = this.mDisplays.get(i);
        if (displayRecord != null) {
            return displayRecord.mContext;
        }
        return null;
    }

    public int getDisplayIdByUniqueIdBlocking(String str) {
        for (Display display : this.mDisplayManager.getDisplays()) {
            if (str.equals(display.getUniqueId())) {
                return display.getDisplayId();
            }
        }
        return -1;
    }

    @Nullable
    public DisplayLayout getDisplayLayout(int i) {
        DisplayRecord displayRecord = this.mDisplays.get(i);
        if (displayRecord != null) {
            return displayRecord.mDisplayLayout;
        }
        return null;
    }

    @Nullable
    public String getDisplayUniqueId(int i) {
        DisplayRecord displayRecord = this.mDisplays.get(i);
        if (displayRecord != null) {
            return displayRecord.mUniqueId;
        }
        return null;
    }

    public InsetsState getInsetsState(int i) {
        DisplayRecord displayRecord = this.mDisplays.get(i);
        if (displayRecord != null) {
            return displayRecord.mInsetsState;
        }
        return null;
    }

    public PointF getRelativeDisplayDirection(int i, int i2, @Nullable Rect rect, @Nullable Rect rect2) {
        DisplayTopology displayTopology = this.mDisplayTopology;
        return displayTopology == null ? new PointF(0.0f, 0.0f) : displayTopology.calculateRelativeDirection(i, i2, rect, rect2);
    }

    public PointF getRelativeTranslationDp(int i, int i2, @Nullable Rect rect, @Nullable Rect rect2, float f) {
        PointF pointF;
        try {
            pointF = getRelativeDisplayDirection(i, i2, rect, rect2);
        } catch (IllegalArgumentException e) {
            Log.e(TAG, "Couldn't calculate the relative direction. Using (0,0) instead.", e);
            pointF = new PointF(0.0f, 0.0f);
        }
        pointF.y = 0.0f;
        if (Math.abs(pointF.x) > 1.0E-6d) {
            return new PointF(Math.signum(pointF.x) * f, 0.0f);
        }
        pointF.set(i <= i2 ? 1.0f : -1.0f, 0.0f);
        return new PointF(pointF.x * f, 0.0f);
    }

    public boolean isAnimationsDisabled(int i) {
        DisplayRecord displayRecord = this.mDisplays.get(i);
        return displayRecord != null && displayRecord.mAnimationsDisabled;
    }

    public boolean isDisplayInTopology(int i) {
        DisplayTopology displayTopology = this.mDisplayTopology;
        return (displayTopology == null || DisplayTopology.findDisplay(i, displayTopology.getRoot()) == null) ? false : true;
    }

    public void onDisplayChangeRequested(WindowContainerTransaction windowContainerTransaction, int i, Rect rect, Rect rect2, int i2, int i3, @Nullable InsetsState insetsState, @Nullable DisplayAreaInfo displayAreaInfo) {
        synchronized (this.mDisplays) {
            try {
                DisplayRecord displayRecord = this.mDisplays.get(i);
                if (displayRecord == null) {
                    Slog.w(TAG, "Skipping Display rotate on non-added display.");
                    return;
                }
                if (insetsState != null) {
                    displayRecord.setInsets(insetsState);
                }
                updateDisplayLayout(i, rect, rect2, i2, i3);
                this.mChangeController.dispatchOnDisplayChange(windowContainerTransaction, i, i2, i3, displayAreaInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onInit() {
        try {
            for (int i : this.mWmService.registerDisplayWindowListener(this.mDisplayContainerListener)) {
                onDisplayAdded(i);
            }
            if (!this.mDesktopState.canEnterDesktopMode() && !FlexibleWindowManager.getInstance().isConnectedDisplaySupported()) {
                return;
            }
            DisplayManager displayManager = this.mDisplayManager;
            ShellExecutor shellExecutor = this.mMainExecutor;
            DisplayController$$ExternalSyntheticLambda1 displayController$$ExternalSyntheticLambda1 = new DisplayController$$ExternalSyntheticLambda1();
            displayController$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            displayManager.registerTopologyListener(shellExecutor, displayController$$ExternalSyntheticLambda1);
            onDisplayTopologyChanged(this.mDisplayManager.getDisplayTopology());
        } catch (RemoteException unused) {
            a$$ExternalSyntheticBUOutline0.m("Unable to register display controller");
        }
    }

    public void removeDisplayChangingController(DisplayChangeController.OnDisplayChangingListener onDisplayChangingListener) {
        this.mChangeController.removeDisplayChangeListener(onDisplayChangingListener);
    }

    public void removeDisplayWindowListener(OnDisplaysChangedListener onDisplaysChangedListener) {
        synchronized (this.mDisplays) {
            this.mDisplayChangedListeners.remove(onDisplaysChangedListener);
        }
    }

    public void updateDisplayInsets(int i, InsetsState insetsState) {
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        DisplayLayout displayLayout = getDisplayLayout(i);
        if (displayLayout != null) {
            displayLayout.getStableBounds(rect);
        }
        DisplayRecord displayRecord = this.mDisplays.get(i);
        if (displayRecord != null) {
            displayRecord.setInsets(insetsState);
        }
        DisplayLayout displayLayout2 = getDisplayLayout(i);
        if (displayLayout2 != null) {
            displayLayout2.getStableBounds(rect2);
        }
        if (rect.equals(rect2)) {
            return;
        }
        for (int i2 = 0; i2 < this.mDisplayChangedListeners.size(); i2++) {
            this.mDisplayChangedListeners.get(i2).onStableInsetsChanging(i, displayLayout);
        }
    }

    public void updateDisplayLayout(int i, @NonNull Rect rect, @Nullable Rect rect2, int i2, int i3) {
        DisplayLayout displayLayout = getDisplayLayout(i);
        Context displayContext = getDisplayContext(i);
        if (displayLayout == null || displayContext == null) {
            return;
        }
        boolean z = (i2 == i3 || i3 == -1) ? false : true;
        Size size = rect2 != null ? new Size(rect2.width(), rect2.height()) : null;
        if (z && size != null) {
            displayLayout.rotateAndResizeTo(displayContext.getResources(), i3, size);
        } else if (z) {
            displayLayout.rotateTo(displayContext.getResources(), i3);
        } else if (rect2 != null) {
            displayLayout.resizeTo(displayContext.getResources(), size);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ShellMainThread
    public interface OnDisplaysChangedListener {
        default void onDesktopModeEligibleChanged(int i) {
        }

        default void onDisplayAdded(int i) {
        }

        default void onDisplayConfigurationChanged(int i, Configuration configuration, DisplayLayout displayLayout) {
            onDisplayConfigurationChanged(i, configuration);
        }

        default void onDisplayRemoved(int i) {
        }

        default void onFixedRotationFinished(int i) {
        }

        default void onFixedRotationStarted(int i, int i2) {
        }

        default void onKeepClearAreasChanged(int i, Set<Rect> set, Set<Rect> set2) {
        }

        default void onStableInsetsChanging(int i, DisplayLayout displayLayout) {
        }

        default void onTopologyChanged(DisplayTopology displayTopology) {
        }

        default void onDisplayConfigurationChanged(int i, Configuration configuration) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class DisplayWindowListenerImpl extends IDisplayWindowListener.Stub {
        private DisplayWindowListenerImpl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDesktopModeEligibleChanged$6(int i) {
            DisplayController.this.onDesktopModeEligibleChanged(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDisplayAdded$0(int i) {
            DisplayController.this.onDisplayAdded(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDisplayAnimationsDisabledChanged$7(int i, boolean z) {
            DisplayController.this.onAnimationsDisabled(i, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDisplayConfigurationChanged$1(int i, Configuration configuration) {
            DisplayController.this.onDisplayConfigurationChanged(i, configuration);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDisplayRemoved$2(int i) {
            DisplayController.this.onDisplayRemoved(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFixedRotationFinished$4(int i) {
            DisplayController.this.onFixedRotationFinished(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFixedRotationStarted$3(int i, int i2) {
            DisplayController.this.onFixedRotationStarted(i, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onKeepClearAreasChanged$5(int i, List list, List list2) {
            DisplayController.this.onKeepClearAreasChanged(i, new ArraySet(list), new ArraySet(list2));
        }

        public void onDesktopModeEligibleChanged(int i) {
            ShellExecutor shellExecutor = DisplayController.this.mMainExecutor;
            DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1 displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1 = new DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1(3);
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1.f$0 = this;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            shellExecutor.execute(displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1);
        }

        public void onDisplayAddSystemDecorations(int i) {
        }

        public void onDisplayAdded(int i) {
            ShellExecutor shellExecutor = DisplayController.this.mMainExecutor;
            DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1 displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1 = new DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1(0);
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1.f$0 = this;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            shellExecutor.execute(displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1);
        }

        public void onDisplayAnimationsDisabledChanged(int i, boolean z) {
            ShellExecutor shellExecutor = DisplayController.this.mMainExecutor;
            DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda0 displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda0 = new DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda0();
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda0.f$0 = this;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda0.f$1 = i;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda0.f$2 = z;
            VarHandle.storeStoreFence();
            shellExecutor.execute(displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda0);
        }

        public void onDisplayConfigurationChanged(int i, Configuration configuration) {
            ShellExecutor shellExecutor = DisplayController.this.mMainExecutor;
            DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda7 displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda7 = new DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda7();
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda7.f$0 = this;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda7.f$1 = i;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda7.f$2 = configuration;
            VarHandle.storeStoreFence();
            shellExecutor.execute(displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda7);
        }

        public void onDisplayRemoveSystemDecorations(int i) {
        }

        public void onDisplayRemoved(int i) {
            ShellExecutor shellExecutor = DisplayController.this.mMainExecutor;
            DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1 displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1 = new DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1(1);
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1.f$0 = this;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            shellExecutor.execute(displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1);
        }

        public void onFixedRotationFinished(int i) {
            ShellExecutor shellExecutor = DisplayController.this.mMainExecutor;
            DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1 displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1 = new DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1(2);
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1.f$0 = this;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            shellExecutor.execute(displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1);
        }

        public void onFixedRotationStarted(int i, int i2) {
            ShellExecutor shellExecutor = DisplayController.this.mMainExecutor;
            DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda3 displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda3 = new DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda3();
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda3.f$0 = this;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda3.f$1 = i;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda3.f$2 = i2;
            VarHandle.storeStoreFence();
            shellExecutor.execute(displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda3);
        }

        public void onKeepClearAreasChanged(int i, List<Rect> list, List<Rect> list2) {
            ShellExecutor shellExecutor = DisplayController.this.mMainExecutor;
            DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda4 displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda4 = new DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda4();
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda4.f$0 = this;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda4.f$1 = i;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda4.f$2 = list;
            displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda4.f$3 = list2;
            VarHandle.storeStoreFence();
            shellExecutor.execute(displayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda4);
        }

        public /* synthetic */ DisplayWindowListenerImpl(DisplayController displayController, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class DisplayRecord {
        private boolean mAnimationsDisabled;
        private Context mContext;
        private final int mDisplayId;
        private DisplayLayout mDisplayLayout;
        private boolean mHasStatusAndNavBars;
        private InsetsState mInsetsState;
        private String mUniqueId;

        private DisplayRecord(int i, boolean z) {
            this.mInsetsState = new InsetsState();
            this.mDisplayId = i;
            this.mHasStatusAndNavBars = z;
            this.mAnimationsDisabled = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DisplayLayout createLayout(Context context, Display display) {
            RectF rectF;
            DisplayLayout displayLayout = (this.mDisplayId == 0 || !this.mHasStatusAndNavBars) ? new DisplayLayout(context, display) : new DisplayLayout(context, display, true, true);
            if (DisplayController.this.mDisplayTopology != null && (rectF = (RectF) DisplayController.this.mDisplayTopology.getAbsoluteBounds().get(this.mDisplayId)) != null) {
                displayLayout.setGlobalBoundsDp(rectF);
            }
            return displayLayout;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDisplayLayout(Context context, DisplayLayout displayLayout) {
            this.mContext = context;
            this.mDisplayLayout = displayLayout;
            displayLayout.setInsets(context.getResources(), this.mInsetsState);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInsets(InsetsState insetsState) {
            this.mInsetsState = insetsState;
            this.mDisplayLayout.setInsets(this.mContext.getResources(), insetsState);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUniqueId(String str) {
            this.mUniqueId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateHasStatusAndNavBars(Display display, boolean z) {
            if (this.mHasStatusAndNavBars == z) {
                return;
            }
            this.mHasStatusAndNavBars = z;
            if (this.mDisplayId != 0) {
                Context context = this.mContext;
                setDisplayLayout(context, createLayout(context, display));
            }
        }

        public /* synthetic */ DisplayRecord(DisplayController displayController, int i, boolean z, int i2) {
            this(i, z);
        }
    }
}
