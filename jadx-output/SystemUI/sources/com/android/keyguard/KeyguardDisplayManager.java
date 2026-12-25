package com.android.keyguard;

import android.app.Presentation;
import android.content.Context;
import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;
import android.hardware.display.DisplayManager;
import android.media.MediaRouter;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.DisplayInfo;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.navigationbar.NavigationBarController;
import com.android.systemui.navigationbar.NavigationBarControllerImpl;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepository;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class KeyguardDisplayManager {
    public final ConnectedDisplayKeyguardPresentationFactory mConnectedDisplayKeyguardPresentationFactory;
    public final Context mContext;
    public final DeviceStateHelper mDeviceStateHelper;
    public final DisplayTracker.Callback mDisplayCallback;
    public final DisplayRepository mDisplayRepository;
    public final DisplayManager mDisplayService;
    public final DisplayTracker mDisplayTracker;
    public final Boolean mIsCentralizedWallpaperPresentationEnabled;
    public final KeyguardStateController mKeyguardStateController;
    public final Handler mMainHandler;
    public final AnonymousClass2 mMediaRouterCallback;
    public final Lazy mNavigationBarControllerLazy;
    public final Lazy mOplusKeyguardDisplayManagerExLazy;
    public final Provider mShadePositionRepositoryProvider;
    public boolean mShowing;
    public MediaRouter mMediaRouter = null;
    public final MutableStateFlow mRequestEarlyKeyguardPresentation = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    public final DisplayInfo mTmpDisplayInfo = new DisplayInfo();
    public final SparseArray mPresentations = new SparseArray();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardDisplayManager$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements DisplayTracker.Callback {
        public /* synthetic */ KeyguardDisplayManager this$0;

        @Override // com.android.systemui.settings.DisplayTracker.Callback
        public final void onDisplayAdded(int i) {
            Trace.beginSection("KeyguardDisplayManager#onDisplayAdded(displayId=" + i + ")");
            KeyguardDisplayManager keyguardDisplayManager = this.this$0;
            Display display = keyguardDisplayManager.mDisplayService.getDisplay(i);
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onDisplayAdded displayId=", ", mShowing=");
            sbM.append(keyguardDisplayManager.mShowing);
            Log.i("KeyguardDisplayManager", sbM.toString());
            if (keyguardDisplayManager.mShowing) {
                keyguardDisplayManager.updateNavigationBarVisibility(i, false);
                keyguardDisplayManager.showPresentation(display);
            }
            Trace.endSection();
        }

        @Override // com.android.systemui.settings.DisplayTracker.Callback
        public final void onDisplayChanged(int i) {
            Log.i("KeyguardDisplayManager", "onDisplayChanged displayId: " + i);
            ((OplusKeyguardDisplayManagerEx) this.this$0.mOplusKeyguardDisplayManagerExLazy.get()).handleDisplayChange(i);
        }

        @Override // com.android.systemui.settings.DisplayTracker.Callback
        public final void onDisplayRemoved(int i) {
            Trace.beginSection("KeyguardDisplayManager#onDisplayRemoved(displayId=" + i + ")");
            StringBuilder sb = new StringBuilder("onDisplayRemoved: displayId=");
            sb.append(i);
            Log.i("KeyguardDisplayManager", sb.toString());
            this.this$0.hidePresentation(i);
            Trace.endSection();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class DeviceStateHelper implements DeviceStateManager.DeviceStateCallback {
        public DeviceState mDeviceState;

        public DeviceStateHelper(DeviceStateManager deviceStateManager, Executor executor) {
            deviceStateManager.registerCallback(executor, this);
        }

        public final void onDeviceStateChanged(DeviceState deviceState) {
            this.mDeviceState = deviceState;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.android.keyguard.KeyguardDisplayManager$2] */
    public KeyguardDisplayManager(Context context, Lazy lazy, DisplayTracker displayTracker, Executor executor, Executor executor2, DeviceStateHelper deviceStateHelper, KeyguardStateController keyguardStateController, Lazy lazy2, ConnectedDisplayKeyguardPresentationFactory connectedDisplayKeyguardPresentationFactory, Provider provider, CoroutineScope coroutineScope, Boolean bool, DisplayRepository displayRepository) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplayCallback = anonymousClass1;
        this.mMediaRouterCallback = new MediaRouter.SimpleCallback() { // from class: com.android.keyguard.KeyguardDisplayManager.2
            @Override // android.media.MediaRouter.Callback
            public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
                Log.d("KeyguardDisplayManager", "onRoutePresentationDisplayChanged: info=" + routeInfo);
                KeyguardDisplayManager keyguardDisplayManager = KeyguardDisplayManager.this;
                keyguardDisplayManager.updateDisplays(keyguardDisplayManager.mShowing);
            }

            @Override // android.media.MediaRouter.SimpleCallback, android.media.MediaRouter.Callback
            public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
                Log.d("KeyguardDisplayManager", "onRouteSelected: type=" + i + ", info=" + routeInfo);
                KeyguardDisplayManager keyguardDisplayManager = KeyguardDisplayManager.this;
                keyguardDisplayManager.updateDisplays(keyguardDisplayManager.mShowing);
            }

            @Override // android.media.MediaRouter.SimpleCallback, android.media.MediaRouter.Callback
            public final void onRouteUnselected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
                Log.d("KeyguardDisplayManager", "onRouteUnselected: type=" + i + ", info=" + routeInfo);
                KeyguardDisplayManager keyguardDisplayManager = KeyguardDisplayManager.this;
                keyguardDisplayManager.updateDisplays(keyguardDisplayManager.mShowing);
            }
        };
        this.mContext = context;
        this.mNavigationBarControllerLazy = lazy;
        this.mShadePositionRepositoryProvider = provider;
        KeyguardDisplayManager$$ExternalSyntheticLambda0 keyguardDisplayManager$$ExternalSyntheticLambda0 = new KeyguardDisplayManager$$ExternalSyntheticLambda0(0);
        keyguardDisplayManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor2.execute(keyguardDisplayManager$$ExternalSyntheticLambda0);
        this.mDisplayService = (DisplayManager) context.getSystemService(DisplayManager.class);
        this.mDisplayTracker = displayTracker;
        displayTracker.addDisplayChangeCallback(anonymousClass1, executor);
        this.mDeviceStateHelper = deviceStateHelper;
        this.mKeyguardStateController = keyguardStateController;
        this.mConnectedDisplayKeyguardPresentationFactory = connectedDisplayKeyguardPresentationFactory;
        this.mIsCentralizedWallpaperPresentationEnabled = bool;
        this.mMainHandler = new Handler(Looper.getMainLooper());
        this.mOplusKeyguardDisplayManagerExLazy = lazy2;
        this.mDisplayRepository = displayRepository;
        StateFlow pendingDisplayId = ((ShadeDisplaysRepository) provider.get()).getPendingDisplayId();
        KeyguardDisplayManager$$ExternalSyntheticLambda1 keyguardDisplayManager$$ExternalSyntheticLambda1 = new KeyguardDisplayManager$$ExternalSyntheticLambda1();
        keyguardDisplayManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(coroutineScope, pendingDisplayId, keyguardDisplayManager$$ExternalSyntheticLambda1);
    }

    private int getShadeDisplayId() {
        return ((Integer) ((ShadeDisplaysRepository) this.mShadePositionRepositoryProvider.get()).getPendingDisplayId().getValue()).intValue();
    }

    public StateFlow getRequestEarlyKeyguardPresentation() {
        return this.mRequestEarlyKeyguardPresentation;
    }

    public final void hidePresentation(int i) {
        Presentation presentation;
        Log.i("KeyguardDisplayManager", "hidePresentation displayId: " + i);
        if (this.mIsCentralizedWallpaperPresentationEnabled.booleanValue() || (presentation = (Presentation) this.mPresentations.get(i)) == null) {
            return;
        }
        presentation.dismiss();
        this.mPresentations.remove(i);
        Log.i("KeyguardDisplayManager", "presentation is dismiss");
    }

    public final boolean isKeyguardShowable(Display display, int i) {
        DeviceState deviceState;
        if (display == null) {
            Log.i("KeyguardDisplayManager", "Cannot show Keyguard on null display");
            return false;
        }
        if (display.getDisplayId() == i) {
            Log.i("KeyguardDisplayManager", "Secondary Keyguard presentation not shown on display " + display.getDisplayId() + " because shade window is on it (with the primary keyguard)");
            return false;
        }
        display.getDisplayInfo(this.mTmpDisplayInfo);
        int i2 = this.mTmpDisplayInfo.flags;
        if ((i2 & 4) != 0) {
            Log.i("KeyguardDisplayManager", "Do not show KeyguardPresentation on a private display");
            return false;
        }
        if ((i2 & 512) != 0) {
            Log.i("KeyguardDisplayManager", "Do not show KeyguardPresentation on an unlocked display");
            return false;
        }
        DeviceStateHelper deviceStateHelper = this.mDeviceStateHelper;
        DeviceState deviceState2 = deviceStateHelper.mDeviceState;
        boolean z = ((deviceState2 == null || !deviceState2.hasProperty(17) || (display.getFlags() & 8192) == 0) && ((deviceState = deviceStateHelper.mDeviceState) == null || !deviceState.hasProperty(1001) || (display.getFlags() & 8192) == 0)) ? false : true;
        if (!((KeyguardStateControllerImpl) this.mKeyguardStateController).mOccluded || !z) {
            return ((OplusKeyguardDisplayManagerEx) this.mOplusKeyguardDisplayManagerExLazy.get()).isKeyguardShowable(display);
        }
        Log.i("KeyguardDisplayManager", "Do not show KeyguardPresentation when occluded and concurrent or rear display is active");
        return false;
    }

    public final void show() {
        if (!this.mShowing) {
            MediaRouter mediaRouter = this.mMediaRouter;
            if (mediaRouter != null) {
                mediaRouter.addCallback(4, this.mMediaRouterCallback, 8);
            } else {
                Log.w("KeyguardDisplayManager", "MediaRouter not yet initialized");
            }
            updateDisplays(true);
        }
        this.mShowing = true;
    }

    public final boolean showPresentation(Display display) {
        if (this.mIsCentralizedWallpaperPresentationEnabled.booleanValue() || !isKeyguardShowable(display, getShadeDisplayId())) {
            return false;
        }
        Log.i("KeyguardDisplayManager", "Keyguard enabled on display: " + display);
        int displayId = display.getDisplayId();
        if (((Presentation) this.mPresentations.get(displayId)) == null) {
            Presentation presentationCreatePresentation = ((OplusKeyguardDisplayManagerEx) this.mOplusKeyguardDisplayManagerExLazy.get()).createPresentation(display, this);
            KeyguardDisplayManager$$ExternalSyntheticLambda3 keyguardDisplayManager$$ExternalSyntheticLambda3 = new KeyguardDisplayManager$$ExternalSyntheticLambda3();
            keyguardDisplayManager$$ExternalSyntheticLambda3.f$0 = this;
            keyguardDisplayManager$$ExternalSyntheticLambda3.f$1 = presentationCreatePresentation;
            keyguardDisplayManager$$ExternalSyntheticLambda3.f$2 = displayId;
            VarHandle.storeStoreFence();
            presentationCreatePresentation.setOnDismissListener(keyguardDisplayManager$$ExternalSyntheticLambda3);
            try {
                Window window = presentationCreatePresentation.getWindow();
                if (window != null) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.screenOrientation = 1;
                    window.setAttributes(attributes);
                }
                presentationCreatePresentation.show();
                Log.i("KeyguardDisplayManager", "presentation is show");
            } catch (WindowManager.InvalidDisplayException e) {
                Log.w("KeyguardDisplayManager", "Invalid display:", e);
                KeyguardDisplayManager$$ExternalSyntheticLambda0 keyguardDisplayManager$$ExternalSyntheticLambda0 = new KeyguardDisplayManager$$ExternalSyntheticLambda0(2);
                keyguardDisplayManager$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                KeyguardThreadUtil.runOnWorkThread(keyguardDisplayManager$$ExternalSyntheticLambda0);
                presentationCreatePresentation = null;
            }
            if (presentationCreatePresentation != null) {
                this.mPresentations.append(displayId, presentationCreatePresentation);
                return true;
            }
        }
        return false;
    }

    public final void updateDisplays(boolean z) {
        if (z) {
            for (Display display : this.mDisplayTracker.getAllDisplays()) {
                updateNavigationBarVisibility(display.getDisplayId(), false);
                showPresentation(display);
            }
            return;
        }
        if (this.mIsCentralizedWallpaperPresentationEnabled.booleanValue()) {
            Iterator it = ((Set) this.mDisplayRepository.getDisplayIds().getValue()).iterator();
            while (it.hasNext()) {
                updateNavigationBarVisibility(((Integer) it.next()).intValue(), true);
            }
            return;
        }
        this.mPresentations.size();
        int size = this.mPresentations.size() - 1;
        while (true) {
            SparseArray sparseArray = this.mPresentations;
            if (size < 0) {
                sparseArray.clear();
                return;
            } else {
                updateNavigationBarVisibility(sparseArray.keyAt(size), true);
                ((Presentation) this.mPresentations.valueAt(size)).dismiss();
                size--;
            }
        }
    }

    public final void updateNavigationBarVisibility(int i, boolean z) {
        NavigationBarView navigationBarView;
        if (i == this.mDisplayTracker.getDefaultDisplayId() || (navigationBarView = ((NavigationBarControllerImpl) ((NavigationBarController) this.mNavigationBarControllerLazy.get())).getNavigationBarView(i)) == null) {
            return;
        }
        if (z) {
            navigationBarView.getRootView().setVisibility(0);
        } else {
            navigationBarView.getRootView().setVisibility(8);
        }
    }
}
