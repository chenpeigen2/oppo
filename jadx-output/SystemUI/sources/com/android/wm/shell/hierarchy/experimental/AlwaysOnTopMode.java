package com.android.wm.shell.hierarchy.experimental;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.view.View;
import android.widget.FrameLayout;
import android.window.TaskCreationParams;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.containers.Container;
import com.android.wm.shell.hierarchy.containers.ViewOverlayContainer;
import com.android.wm.shell.hierarchy.modes.Mode;
import com.android.wm.shell.hierarchy.modes.handheld.HandheldModeRequester;
import com.android.wm.shell.hierarchy.properties.ContainerProperties;
import com.android.wm.shell.hierarchy.properties.DisplayContainerProperties;
import com.android.wm.shell.hierarchy.properties.RootContainerProperties;
import com.android.wm.shell.hierarchy.updates.HierarchyUpdateRequester;
import com.android.wm.shell.hierarchy.utils.HierarchyUtils;
import java.io.PrintWriter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AlwaysOnTopMode implements Mode {
    private final Context appContext;
    private final ContainerHierarchy hierarchy;
    private final HandheldModeRequester modeRequester;
    private final Map<Integer, Container> rootsPerDisplay = new LinkedHashMap();
    private final Map<WindowContainerToken, ViewOverlayContainer> overlays = new LinkedHashMap();

    public AlwaysOnTopMode(Context context, ContainerHierarchy containerHierarchy, HandheldModeRequester handheldModeRequester) {
        this.appContext = context;
        this.hierarchy = containerHierarchy;
        this.modeRequester = handheldModeRequester;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View prepareForDisplay$lambda$0(Context context, ViewOverlayContainer viewOverlayContainer) {
        return new FrameLayout(context);
    }

    @Override // com.android.wm.shell.hierarchy.modes.Mode
    public void cleanupForDisplay(Mode.UpdateContext updateContext, Container container) {
        ContainerProperties props = container.getProps();
        if (props == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type com.android.wm.shell.hierarchy.properties.DisplayContainerProperties");
            return;
        }
        Container containerRemove = this.rootsPerDisplay.remove(Integer.valueOf(((DisplayContainerProperties) props).getDisplayId()));
        HierarchyUpdateRequester update = this.hierarchy.getUpdate();
        containerRemove.getClass();
        update.removeTask(containerRemove);
        ViewOverlayContainer viewOverlayContainerRemove = this.overlays.remove(containerRemove.getToken());
        if (viewOverlayContainerRemove != null) {
            SurfaceControl.Transaction preTransitionTx = updateContext.getPreTransitionTx();
            preTransitionTx.getClass();
            viewOverlayContainerRemove.release(preTransitionTx);
            viewOverlayContainerRemove.setParent(null);
        }
    }

    @Override // com.android.wm.shell.hierarchy.modes.Mode
    public void onShellCommand(int i, List<String> list, PrintWriter printWriter) {
        String str = (String) CollectionsKt__MutableCollectionsKt.removeFirst(list);
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (Intrinsics.areEqual(lowerCase, "launch_new_activity")) {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            Container container = this.rootsPerDisplay.get(Integer.valueOf(i));
            container.getClass();
            activityOptionsMakeBasic.setLaunchRootTask(container.getToken());
            Intent intentAddCategory = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.APP_BROWSER");
            intentAddCategory.setFlags(402653184);
            this.appContext.startActivity(intentAddCategory, activityOptionsMakeBasic.toBundle());
            return;
        }
        if (!Intrinsics.areEqual(lowerCase, "move_focused_task")) {
            printWriter.println("Unknown action: ".concat(str));
            return;
        }
        ContainerProperties props = this.hierarchy.getRoot().getProps();
        if (props == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type com.android.wm.shell.hierarchy.properties.RootContainerProperties");
            return;
        }
        int globallyFocusedTaskId = ((RootContainerProperties) props).getFocusState().getGloballyFocusedTaskId();
        Container task = this.hierarchy.getTask(globallyFocusedTaskId);
        if (task == null) {
            BiometricMessageDeferral$$ExternalSyntheticOutline0.m("No task with id=", globallyFocusedTaskId, printWriter);
            return;
        }
        if (!Intrinsics.areEqual(HierarchyUtils.Companion.getMode(task), this)) {
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            requestEnterMode(task, new Mode.EnterRequestContext(i), windowContainerTransaction);
            this.hierarchy.getUpdate().wm(KeyguardLogger$$ExternalSyntheticOutline0.m("Moving focused task ", globallyFocusedTaskId, " into ", getId()), 6, windowContainerTransaction);
        } else {
            printWriter.println("Task id=" + globallyFocusedTaskId + " is already associated with " + getId());
        }
    }

    @Override // com.android.wm.shell.hierarchy.modes.Mode
    public void prepareForDisplay(Mode.UpdateContext updateContext, Container container) {
        ContainerProperties props = container.getProps();
        if (props == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type com.android.wm.shell.hierarchy.properties.DisplayContainerProperties");
            return;
        }
        int displayId = ((DisplayContainerProperties) props).getDisplayId();
        Container containerCreateTask = this.hierarchy.getUpdate().createTask(new TaskCreationParams.Builder().setName("AlwaysOnTopMode_" + displayId).setDisplayId(displayId).setWindowingMode(6).build(), this);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(containerCreateTask.getToken(), new Rect(500, 500, 1000, 1000));
        windowContainerTransaction.setAlwaysOnTop(containerCreateTask.getToken(), true);
        this.hierarchy.getUpdate().wm("Setup AlwaysOnTopMode root", 6, windowContainerTransaction);
        this.rootsPerDisplay.put(Integer.valueOf(displayId), containerCreateTask);
        ViewOverlayContainer viewOverlayContainer = new ViewOverlayContainer(WindowContainerToken.createProxy(":always_on_top_mode_overlay"), new AlwaysOnTopMode$$ExternalSyntheticLambda0(), 200, 200);
        viewOverlayContainer.setParent(containerCreateTask);
        viewOverlayContainer.initialize(container.displayProps().createWindowContext(this.appContext));
        SurfaceControl.Transaction preTransitionTx = updateContext.getPreTransitionTx();
        preTransitionTx.getClass();
        viewOverlayContainer.getSurface().setLayer(preTransitionTx, Integer.MAX_VALUE).show(preTransitionTx);
        this.overlays.put(containerCreateTask.getToken(), viewOverlayContainer);
    }

    @Override // com.android.wm.shell.hierarchy.modes.Mode
    public boolean requestEnterMode(Container container, Mode.EnterRequestContext enterRequestContext, WindowContainerTransaction windowContainerTransaction) {
        Container container2 = this.rootsPerDisplay.get(Integer.valueOf(enterRequestContext.getDisplayId()));
        container2.getClass();
        windowContainerTransaction.reparent(container.getToken(), container2.getToken(), true);
        return true;
    }
}
