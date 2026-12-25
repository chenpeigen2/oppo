package com.android.wm.shell.common;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Region;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Slog;
import android.util.SparseArray;
import android.view.DragEvent;
import android.view.IScrollCaptureResponseListener;
import android.view.IWindow;
import android.view.IWindowManager;
import android.view.IWindowSession;
import android.view.IWindowSessionCallback;
import android.view.InsetsSourceControl;
import android.view.InsetsState;
import android.view.ScrollCaptureResponse;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowRelayoutResult;
import android.view.WindowlessWindowManager;
import android.view.inputmethod.ImeTracker;
import android.window.InputTransferToken;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.internal.os.IResultReceiver;
import com.android.internal.view.WindowClientTransactionHandler;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.wm.shell.common.DisplayController;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class SystemWindows {
    private static final String TAG = "SystemWindows";
    private final DisplayController mDisplayController;
    private final DisplayController.OnDisplaysChangedListener mDisplayListener;
    private IWindowSession mSession;
    private final IWindowManager mWmService;
    private final SparseArray<PerDisplay> mPerDisplay = new SparseArray<>();
    private final HashMap<View, SurfaceControlViewHost> mViewRoots = new HashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    abstract class ContainerWindow extends WindowClientTransactionHandler {
        public void closeSystemDialogs(String str) {
        }

        public void dispatchAppVisibility(boolean z, int i) {
        }

        public void dispatchCachedSurfaceRemoved(int i) {
        }

        public void dispatchDragEvent(DragEvent dragEvent) {
        }

        public void dispatchFlexibleTaskFrameChange(Bundle bundle) {
        }

        public void dispatchGetNewSurface() {
        }

        public void dispatchScrollToTop(int i) {
        }

        public void dispatchTransitionReady(int i, int i2) {
        }

        public void dispatchWallpaperCommand(String str, int i, int i2, int i3, Bundle bundle) {
        }

        public void dispatchWallpaperOffsets(float f, float f2, float f3, float f4, float f5) {
        }

        public void dumpWindow(ParcelFileDescriptor parcelFileDescriptor) {
        }

        public void executeCommand(String str, String str2, ParcelFileDescriptor parcelFileDescriptor) {
        }

        public void hideInsets(int i, @Nullable ImeTracker.Token token) {
        }

        public void insetsControlChanged(InsetsState insetsState, InsetsSourceControl.Array array) {
        }

        public void moved(int i, int i2) {
        }

        public void requestAccessibilityEmbeddedConnection(IResultReceiver iResultReceiver) {
        }

        public void requestAppKeyboardShortcuts(IResultReceiver iResultReceiver, int i) {
        }

        public void requestHardwareRendererOutputDisabled(boolean z) {
        }

        public void requestScrollCapture(IScrollCaptureResponseListener iScrollCaptureResponseListener) {
            try {
                iScrollCaptureResponseListener.onScrollCaptureResponse(new ScrollCaptureResponse.Builder().setDescription("Not Implemented").build());
            } catch (RemoteException unused) {
            }
        }

        public void requestViewAnimationsDisabled(boolean z) {
        }

        public void resized(WindowRelayoutResult windowRelayoutResult, boolean z, boolean z2, int i, boolean z3, boolean z4) {
        }

        public void setSurfaceSaved(boolean z) {
        }

        public void showInsets(int i, @Nullable ImeTracker.Token token) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class OplusContainerWindow extends ContainerWindow {
        @Override // com.android.wm.shell.common.SystemWindows.ContainerWindow
        public void dispatchCachedSurfaceRemoved(int i) {
        }

        @Override // com.android.wm.shell.common.SystemWindows.ContainerWindow
        public void dispatchFlexibleTaskFrameChange(Bundle bundle) {
        }

        @Override // com.android.wm.shell.common.SystemWindows.ContainerWindow
        public void dispatchTransitionReady(int i, int i2) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class PerDisplay {
        final int mDisplayId;
        private final SparseArray<SysUiWindowManager> mWwms = new SparseArray<>();

        public PerDisplay(int i) {
            this.mDisplayId = i;
        }

        public SysUiWindowManager addRoot(int i) {
            SurfaceControl surfaceControlAddShellRoot;
            SysUiWindowManager sysUiWindowManager = this.mWwms.get(i);
            if (sysUiWindowManager != null) {
                return sysUiWindowManager;
            }
            OplusContainerWindow oplusContainerWindow = new OplusContainerWindow();
            try {
                surfaceControlAddShellRoot = SystemWindows.this.mWmService.addShellRoot(this.mDisplayId, oplusContainerWindow, i);
            } catch (RemoteException unused) {
                surfaceControlAddShellRoot = null;
            }
            if (surfaceControlAddShellRoot == null) {
                Slog.e(SystemWindows.TAG, "Unable to get root surfacecontrol for systemui");
                return null;
            }
            Context displayContext = SystemWindows.this.mDisplayController.getDisplayContext(this.mDisplayId);
            if (displayContext == null) {
                Slog.e(SystemWindows.TAG, "displayContext is null when addRoot");
                return null;
            }
            SysUiWindowManager sysUiWindowManager2 = new SysUiWindowManager(SystemWindows.this, this.mDisplayId, displayContext, surfaceControlAddShellRoot, oplusContainerWindow);
            this.mWwms.put(i, sysUiWindowManager2);
            return sysUiWindowManager2;
        }

        public void addView(View view, WindowManager.LayoutParams layoutParams, int i) {
            SysUiWindowManager sysUiWindowManagerAddRoot = addRoot(i);
            if (sysUiWindowManagerAddRoot == null) {
                Slog.e(SystemWindows.TAG, "Unable to create systemui root");
                return;
            }
            SurfaceControlViewHost surfaceControlViewHost = new SurfaceControlViewHost(view.getContext(), SystemWindows.this.mDisplayController.getDisplay(this.mDisplayId), sysUiWindowManagerAddRoot, SystemWindows.TAG);
            layoutParams.flags |= 16777216;
            surfaceControlViewHost.setView(view, layoutParams);
            SystemWindows.this.mViewRoots.put(view, surfaceControlViewHost);
            setShellRootAccessibilityWindow(i, view);
        }

        public IWindow getWindow(int i) {
            SysUiWindowManager sysUiWindowManager = this.mWwms.get(i);
            if (sysUiWindowManager == null) {
                return null;
            }
            return sysUiWindowManager.mContainerWindow;
        }

        public void setShellRootAccessibilityWindow(int i, View view) {
            if (this.mWwms.get(i) == null) {
                return;
            }
            try {
                SystemWindows.this.mWmService.setShellRootAccessibilityWindow(this.mDisplayId, i, view != null ? ((SurfaceControlViewHost) SystemWindows.this.mViewRoots.get(view)).getWindowToken() : null);
            } catch (RemoteException e) {
                Slog.e(SystemWindows.TAG, Fragment$5$$ExternalSyntheticOutline0.m(new StringBuilder("Error setting accessibility window for "), this.mDisplayId, i, UserA11yQsShortcutsRepository.SETTING_SEPARATOR), e);
            }
        }

        public void updateConfiguration(Configuration configuration) {
            for (int i = 0; i < this.mWwms.size(); i++) {
                this.mWwms.valueAt(i).updateConfiguration(configuration);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class SysUiWindowManager extends WindowlessWindowManager {
        ContainerWindow mContainerWindow;
        final int mDisplayId;
        final HashMap<IBinder, SurfaceControl> mLeashForWindow;

        public SysUiWindowManager(SystemWindows systemWindows, int i, Context context, SurfaceControl surfaceControl, ContainerWindow containerWindow) {
            super(context.getResources().getConfiguration(), surfaceControl, (InputTransferToken) null);
            this.mLeashForWindow = new HashMap<>();
            this.mContainerWindow = containerWindow;
            this.mDisplayId = i;
        }

        public SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setContainerLayer().setName("SystemWindowLeash").setHidden(false).setParent(((WindowlessWindowManager) this).mRootSurface).setCallsite("SysUiWIndowManager#attachToParentSurface").build();
            synchronized (this) {
                this.mLeashForWindow.put(iWindow.asBinder(), surfaceControlBuild);
            }
            return surfaceControlBuild;
        }

        public SurfaceControl getSurfaceControlForWindow(View view) {
            SurfaceControl surfaceControl;
            synchronized (this) {
                surfaceControl = this.mLeashForWindow.get(getWindowBinder(view));
            }
            return surfaceControl;
        }

        public void remove(IBinder iBinder) {
            super.remove(iBinder);
            synchronized (this) {
                new SurfaceControl.Transaction().remove(this.mLeashForWindow.get(iBinder)).apply();
                this.mLeashForWindow.remove(iBinder);
            }
        }

        public void setTouchableRegionForWindow(View view, Region region) {
            IBinder windowToken = view.getWindowToken();
            if (windowToken == null) {
                return;
            }
            setTouchRegion(windowToken, region);
        }

        public void updateConfiguration(Configuration configuration) {
            setConfiguration(configuration);
        }
    }

    public SystemWindows(DisplayController displayController, IWindowManager iWindowManager) {
        DisplayController.OnDisplaysChangedListener onDisplaysChangedListener = new DisplayController.OnDisplaysChangedListener() { // from class: com.android.wm.shell.common.SystemWindows.1
            @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
            public void onDisplayAdded(int i) {
            }

            @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
            public void onDisplayConfigurationChanged(int i, Configuration configuration) {
                PerDisplay perDisplay = (PerDisplay) SystemWindows.this.mPerDisplay.get(i);
                if (perDisplay == null) {
                    return;
                }
                perDisplay.updateConfiguration(configuration);
            }

            @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
            public void onDisplayRemoved(int i) {
            }
        };
        this.mDisplayListener = onDisplaysChangedListener;
        this.mWmService = iWindowManager;
        this.mDisplayController = displayController;
        displayController.addDisplayWindowListener(onDisplaysChangedListener);
        try {
            this.mSession = iWindowManager.openSession(new IWindowSessionCallback.Stub(this) { // from class: com.android.wm.shell.common.SystemWindows.2
                public void onAnimatorScaleChanged(float f) {
                }
            });
        } catch (RemoteException e) {
            Slog.e(TAG, "Unable to create layer", e);
        }
    }

    public void addView(View view, WindowManager.LayoutParams layoutParams, int i, int i2) {
        PerDisplay perDisplay = this.mPerDisplay.get(i);
        if (perDisplay == null) {
            perDisplay = new PerDisplay(i);
            this.mPerDisplay.put(i, perDisplay);
        }
        perDisplay.addView(view, layoutParams, i2);
    }

    public SurfaceControl getViewSurface(View view) {
        for (int i = 0; i < this.mPerDisplay.size(); i++) {
            for (int i2 = 0; i2 < this.mPerDisplay.valueAt(i).mWwms.size(); i2++) {
                SurfaceControl surfaceControlForWindow = ((SysUiWindowManager) this.mPerDisplay.valueAt(i).mWwms.valueAt(i2)).getSurfaceControlForWindow(view);
                if (surfaceControlForWindow != null) {
                    return surfaceControlForWindow;
                }
            }
        }
        return null;
    }

    public IWindow getWindow(int i, int i2) {
        PerDisplay perDisplay = this.mPerDisplay.get(i);
        if (perDisplay == null) {
            return null;
        }
        return perDisplay.getWindow(i2);
    }

    public void removeView(View view) {
        this.mViewRoots.remove(view).release();
    }

    public boolean requestInputFocus(View view, boolean z) {
        SurfaceControlViewHost surfaceControlViewHost = this.mViewRoots.get(view);
        if (surfaceControlViewHost != null) {
            return surfaceControlViewHost.requestInputFocus(z);
        }
        Slog.e(TAG, "Couldn't get focus grant token since view does not exist in SystemWindow:" + view);
        return false;
    }

    public void setShellRootAccessibilityWindow(int i, int i2, View view) {
        PerDisplay perDisplay = this.mPerDisplay.get(i);
        if (perDisplay == null) {
            return;
        }
        perDisplay.setShellRootAccessibilityWindow(i2, view);
    }

    public void setTouchableRegion(@NonNull View view, Region region) {
        SurfaceControlViewHost surfaceControlViewHost = this.mViewRoots.get(view);
        if (surfaceControlViewHost == null) {
            return;
        }
        WindowlessWindowManager windowlessWM = surfaceControlViewHost.getWindowlessWM();
        if (windowlessWM instanceof SysUiWindowManager) {
            ((SysUiWindowManager) windowlessWM).setTouchableRegionForWindow(view, region);
        }
    }

    public void updateViewLayout(@NonNull View view, ViewGroup.LayoutParams layoutParams) {
        SurfaceControlViewHost surfaceControlViewHost = this.mViewRoots.get(view);
        if (surfaceControlViewHost == null || !(layoutParams instanceof WindowManager.LayoutParams)) {
            return;
        }
        view.setLayoutParams(layoutParams);
        surfaceControlViewHost.relayout((WindowManager.LayoutParams) layoutParams);
    }
}
