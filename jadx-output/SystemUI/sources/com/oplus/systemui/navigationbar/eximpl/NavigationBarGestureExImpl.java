package com.oplus.systemui.navigationbar.eximpl;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Display;
import android.view.ViewConfiguration;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.model.SysUiState;
import com.android.systemui.navigationbar.NavigationBarGestureEx;
import com.android.systemui.navigationbar.SideGestureConfigurationEx;
import com.android.systemui.navigationbar.SideGestureDetectorEx;
import com.android.systemui.navigationbar.SideGestureViewManagerEx;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.phone.LightBarController;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;
import com.oplus.systemui.navigationbar.gesture.manager.GestureUIThreadManager;
import com.oplus.systemui.navigationbar.gesture.sidegesture.SideGestureConfiguration;
import com.oplus.systemui.navigationbar.gesture.sidegesture.SideGestureDetector;
import com.oplus.systemui.navigationbar.gesture.sidegesture.SideGestureManager;
import com.oplus.systemui.navigationbar.gesture.sidegesture.view.SideGestureViewManager;
import com.oplus.systemui.navigationbar.observer.OplusGameModeObserver;
import com.oplus.systemui.navigationbar.observer.SwipeSideGestureMistouchPreventionObserver;
import com.oplus.systemui.navigationbar.utils.NavBarScreenSizeHelper;
import com.oplus.systemui.navigationbar.utils.NavBarUtils;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NavigationBarGestureExImpl extends NavigationBarGestureEx {
    public static final Companion Companion = new Companion();
    public static final String TAG = "NavigationBarGestureExImpl";
    public boolean oplusFlagAllowBackGestureIgnoreVisibility;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.eximpl.NavigationBarGestureExImpl$refreshNavBarIcons$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ int $oplusFlags;

        @Override // java.lang.Runnable
        public final void run() {
            NavBarUtils.setNavColorReversalEnable((this.$oplusFlags & 32768) != 0);
            LightBarController lightBarController = (LightBarController) Dependency.sDependency.getDependencyInner(LightBarController.class);
            if (lightBarController != null) {
                ((LightBarControllerImpl) lightBarController).refreshNavBarIcons(this.$oplusFlags);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.eximpl.NavigationBarGestureExImpl$updateOplusFlagAllowBackGestureIgnoreVisibility$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class RunnableC21011 implements Runnable {
        public /* synthetic */ NavigationBarGestureExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ((SysUiState) Dependency.sDependency.getDependencyInner(SysUiState.class)).setFlag(131072L, this.this$0.oplusFlagAllowBackGestureIgnoreVisibility).commitUpdate();
        }
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureEx
    public SideGestureConfigurationEx createSideGestureConfiguration(Context context, Rect rect, int i) {
        return new SideGestureConfiguration(context, rect, i);
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureEx
    public SideGestureDetectorEx createSideGestureDetector(Context context, Display display, List<ComponentName> list, Executor executor, LauncherProxyService launcherProxyService, FalsingManager falsingManager, Handler handler, ViewConfiguration viewConfiguration, SideGestureConfigurationEx sideGestureConfigurationEx) {
        return new SideGestureDetector(context, display, list, executor, falsingManager, handler, sideGestureConfigurationEx);
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureEx
    public SideGestureViewManagerEx createSideGestureViewManager(Context context, Display display, SideGestureConfigurationEx sideGestureConfigurationEx) {
        return new SideGestureViewManager(context, display, sideGestureConfigurationEx);
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureEx
    public Handler getGestureUIHandler() {
        return GestureUIThreadManager.INSTANCE.getGestureUIHandler();
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureEx
    public HandlerThread getGestureUiThread() {
        return GestureUIThreadManager.INSTANCE.getGestureUiThread();
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureEx
    public Rect getScreenRect(Context context) {
        Rect screenRect;
        NavBarScreenSizeHelper companion = NavBarScreenSizeHelper.Companion.getInstance(context);
        return (companion == null || (screenRect = companion.getScreenRect(context)) == null) ? new Rect() : screenRect;
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureEx
    public void initSideGestureManager(Context context) {
        if (SideGestureManager.sInstance == null) {
            synchronized (SideGestureManager.class) {
                try {
                    if (SideGestureManager.sInstance == null) {
                        SideGestureManager.sInstance = new SideGestureManager(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureEx
    public boolean isTablet(Context context) {
        NavBarScreenSizeHelper companion = NavBarScreenSizeHelper.Companion.getInstance(context);
        if (companion != null) {
            return companion.isTablet(context);
        }
        return false;
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureEx
    public final boolean oplusAllowSystemGestureIgnoringBarVisibility() {
        SwipeSideGestureMistouchPreventionObserver.INSTANCE.getClass();
        boolean z = SwipeSideGestureMistouchPreventionObserver.mSwipeSideGestureMistouchPrevention == 0 || (OplusGameModeObserver.INSTANCE.isInGameMode && SwipeSideGestureMistouchPreventionObserver.mSwipeSideGestureMistouchPrevention == 1);
        LogUtil.i$default(LogUtil.TAG_NAVBAR, TAG, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("oplusAllowSystemGestureIgnoringBarVisibility isOplusFlagAllowBackGestureIgnoreVisibilityState = ", " isGestureMisTouchPreventionEnable = ", this.oplusFlagAllowBackGestureIgnoreVisibility, z), null, 8);
        return this.oplusFlagAllowBackGestureIgnoreVisibility || !z;
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureEx
    public final void refreshNavBarIcons(int i) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$oplusFlags = i;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass1);
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureEx
    public void registerGameModeListener(IObserverListener iObserverListener) {
        OplusGameModeObserver.INSTANCE.addListener(iObserverListener);
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureEx
    public void unRegisterGameModeListener(IObserverListener iObserverListener) {
        OplusGameModeObserver.INSTANCE.removeListener(iObserverListener);
    }

    @Override // com.android.systemui.navigationbar.NavigationBarGestureEx
    public final void updateOplusFlagAllowBackGestureIgnoreVisibility(int i) {
        boolean z = (i & 4096) != 0;
        if (z != this.oplusFlagAllowBackGestureIgnoreVisibility) {
            this.oplusFlagAllowBackGestureIgnoreVisibility = z;
            RunnableC21011 runnableC21011 = new RunnableC21011();
            runnableC21011.this$0 = this;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThread(runnableC21011);
        }
    }
}
