package com.android.systemui.navigationbar.gestural;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.Looper;
import android.os.Trace;
import android.util.Log;
import android.view.Choreographer;
import android.view.ISystemGestureExclusionListener;
import android.view.IWindowManager;
import android.view.MotionEvent;
import android.view.WindowManager;
import com.android.systemui.R;
import com.android.systemui.navigationbar.NavigationBarGestureEx;
import com.android.systemui.navigationbar.gestural.BackPanelController;
import com.android.systemui.plugins.NavigationEdgeBackPlugin;
import com.android.systemui.shared.system.InputChannelCompat$InputEventReceiver;
import com.android.systemui.shared.system.InputMonitorCompat;
import com.android.systemui.statusbar.phone.ConfigurationControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.concurrency.UiThreadContext;
import com.oplusos.systemui.common.util.CommonUtils;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DisplayBackGestureHandlerImpl implements DisplayBackGestureHandler {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DisplayBackGestureHandler";
    private final BackPanelController.Factory backPanelControllerFactory;
    private final ConfigurationControllerImpl configurationController;
    private final DisplayBackGestureHandlerImpl$configurationListener$1 configurationListener;
    private final Context context;
    public final int displayId;
    private final Point displaySize;
    private final BackPanelController edgeBackPlugin;
    private final Region excludeRegion;
    private final ISystemGestureExclusionListener gestureExclusionListener;
    private final InputChannelCompat$InputEventReceiver inputEventReceiver;
    private final InputMonitorCompat inputMonitorCompat;
    private final NavigationBarGestureEx navigationBarGestureEx;
    private final Function1 onInputEvent;
    private final UiThreadContext uiThreadContext;
    private final WindowManager windowManager;
    private final IWindowManager windowManagerService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        DisplayBackGestureHandlerImpl create(Context context, WindowManager windowManager, NavigationEdgeBackPlugin.BackCallback backCallback, Function1 function1);
    }

    public DisplayBackGestureHandlerImpl(Context context, WindowManager windowManager, Function1 function1, NavigationEdgeBackPlugin.BackCallback backCallback, NavigationBarGestureEx navigationBarGestureEx, BackPanelController.Factory factory, ConfigurationControllerImpl.Factory factory2, IWindowManager iWindowManager) {
        this.context = context;
        this.windowManager = windowManager;
        this.onInputEvent = function1;
        this.navigationBarGestureEx = navigationBarGestureEx;
        this.backPanelControllerFactory = factory;
        this.windowManagerService = iWindowManager;
        Handler gestureUIHandler = navigationBarGestureEx.getGestureUIHandler();
        UiThreadContext uiThreadContext = new UiThreadContext(gestureUIHandler.getLooper(), gestureUIHandler, new HandlerExecutor(gestureUIHandler), Choreographer.getInstance());
        this.uiThreadContext = uiThreadContext;
        int displayId = context.getDisplayId();
        this.displayId = displayId;
        ConfigurationControllerImpl configurationControllerImplCreate = factory2.create(context);
        this.configurationController = configurationControllerImplCreate;
        Point point = new Point();
        Rect bounds = windowManager.getMaximumWindowMetrics().getBounds();
        point.set(bounds.width(), bounds.height());
        this.displaySize = point;
        BackPanelController backPanelControllerCreate = factory.create(context, windowManager, uiThreadContext.getHandler());
        backPanelControllerCreate.init();
        try {
            Trace.beginSection("setEdgeBackPlugin");
            backPanelControllerCreate.setBackCallback(backCallback);
            backPanelControllerCreate.setLayoutParams(createLayoutParams());
            backPanelControllerCreate.setDisplaySize(point);
            Trace.endSection();
            this.edgeBackPlugin = backPanelControllerCreate;
            this.excludeRegion = new Region();
            InputMonitorCompat inputMonitorCompat = new InputMonitorCompat("edge-swipe", displayId);
            this.inputMonitorCompat = inputMonitorCompat;
            Looper looper = uiThreadContext.getLooper();
            Choreographer choreographer = uiThreadContext.getChoreographer();
            DisplayBackGestureHandlerImpl$inputEventReceiver$1 displayBackGestureHandlerImpl$inputEventReceiver$1 = new DisplayBackGestureHandlerImpl$inputEventReceiver$1();
            displayBackGestureHandlerImpl$inputEventReceiver$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.inputEventReceiver = inputMonitorCompat.getInputReceiver(looper, choreographer, displayBackGestureHandlerImpl$inputEventReceiver$1);
            DisplayBackGestureHandlerImpl$configurationListener$1 displayBackGestureHandlerImpl$configurationListener$1 = new DisplayBackGestureHandlerImpl$configurationListener$1();
            displayBackGestureHandlerImpl$configurationListener$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.configurationListener = displayBackGestureHandlerImpl$configurationListener$1;
            ISystemGestureExclusionListener.Stub stub = new ISystemGestureExclusionListener.Stub() { // from class: com.android.systemui.navigationbar.gestural.DisplayBackGestureHandlerImpl$gestureExclusionListener$1
                public void onSystemGestureExclusionChanged(int i, Region region, Region region2) {
                    DisplayBackGestureHandlerImpl displayBackGestureHandlerImpl = this.this$0;
                    if (i != displayBackGestureHandlerImpl.displayId) {
                        return;
                    }
                    Executor executor = displayBackGestureHandlerImpl.uiThreadContext.getExecutor();
                    DisplayBackGestureHandlerImpl displayBackGestureHandlerImpl2 = this.this$0;
                    DisplayBackGestureHandlerImpl$gestureExclusionListener$1$onSystemGestureExclusionChanged$1 displayBackGestureHandlerImpl$gestureExclusionListener$1$onSystemGestureExclusionChanged$1 = new DisplayBackGestureHandlerImpl$gestureExclusionListener$1$onSystemGestureExclusionChanged$1();
                    displayBackGestureHandlerImpl$gestureExclusionListener$1$onSystemGestureExclusionChanged$1.this$0 = displayBackGestureHandlerImpl2;
                    displayBackGestureHandlerImpl$gestureExclusionListener$1$onSystemGestureExclusionChanged$1.$systemGestureExclusion = region;
                    VarHandle.storeStoreFence();
                    executor.execute(displayBackGestureHandlerImpl$gestureExclusionListener$1$onSystemGestureExclusionChanged$1);
                }
            };
            this.gestureExclusionListener = stub;
            configurationControllerImplCreate.addCallback((ConfigurationController.ConfigurationListener) displayBackGestureHandlerImpl$configurationListener$1);
            try {
                iWindowManager.registerSystemGestureExclusionListener(stub, displayId);
            } catch (Exception e) {
                Log.e(TAG, "Failed to register window manager callbacks", e);
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final WindowManager.LayoutParams createLayoutParams() {
        Resources resources = this.context.getResources();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(resources.getDimensionPixelSize(R.dimen.navigation_edge_panel_width), resources.getDimensionPixelSize(R.dimen.navigation_edge_panel_height), 2024, 280, -3);
        layoutParams.accessibilityTitle = this.context.getString(R.string.nav_bar_edge_panel);
        layoutParams.windowAnimations = 0;
        layoutParams.privateFlags |= 2097168;
        layoutParams.setTitle("DisplayBackGestureHandler " + this.displayId);
        layoutParams.setFitInsetsTypes(0);
        layoutParams.setTrustedOverlay();
        return layoutParams;
    }

    public final void dispose() {
        this.inputEventReceiver.dispose();
        this.inputMonitorCompat.dispose();
        this.edgeBackPlugin.onDestroy();
        this.configurationController.removeCallback((ConfigurationController.ConfigurationListener) this.configurationListener);
        try {
            this.windowManagerService.unregisterSystemGestureExclusionListener(this.gestureExclusionListener, this.displayId);
        } catch (Exception e) {
            Log.e(TAG, "Failed to unregister window manager callbacks", e);
        }
    }

    @Override // com.android.systemui.navigationbar.gestural.DisplayBackGestureHandler
    public void dump(String str, PrintWriter printWriter) {
        printWriter.println(str + "DisplayBackGestureHandler (displayId=" + this.displayId + ")");
        printWriter.println(str + "  displaySize=" + this.displaySize);
        printWriter.println(str + "  edgeBackPlugin=" + this.edgeBackPlugin);
        printWriter.println(str + "  excludeRegion=" + CommonUtils.safeRegionToString(this.excludeRegion));
        this.edgeBackPlugin.dump(str + "  ", printWriter);
    }

    @Override // com.android.systemui.navigationbar.gestural.DisplayBackGestureHandler
    public Region getExcludeRegion() {
        return this.excludeRegion;
    }

    @Override // com.android.systemui.navigationbar.gestural.DisplayBackGestureHandler
    public void onMotionEvent(MotionEvent motionEvent) {
        this.edgeBackPlugin.onMotionEvent(motionEvent);
    }

    @Override // com.android.systemui.navigationbar.gestural.DisplayBackGestureHandler
    public void setBatchingEnabled(boolean z) {
        this.inputEventReceiver.setBatchingEnabled(z);
    }

    @Override // com.android.systemui.navigationbar.gestural.DisplayBackGestureHandler
    public void setIsLeftPanel(boolean z) {
        this.edgeBackPlugin.setIsLeftPanel(z);
    }
}
