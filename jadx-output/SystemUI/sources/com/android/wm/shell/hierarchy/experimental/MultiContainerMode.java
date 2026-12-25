package com.android.wm.shell.hierarchy.experimental;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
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
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MultiContainerMode implements Mode {
    private final Context appContext;
    private final ContainerHierarchy hierarchy;
    private final HandheldModeRequester modeRequester;
    private final Map<Integer, Container> rootsPerDisplay = new LinkedHashMap();
    private final Map<Container, List<Container>> rootChildren = new LinkedHashMap();
    private final Map<WindowContainerToken, ViewOverlayContainer> overlays = new LinkedHashMap();

    public MultiContainerMode(Context context, ContainerHierarchy containerHierarchy, HandheldModeRequester handheldModeRequester) {
        this.appContext = context;
        this.hierarchy = containerHierarchy;
        this.modeRequester = handheldModeRequester;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WindowContainerToken addContainer(int i) {
        Container container = (Container) MapsKt__MapsKt.getValue(this.rootsPerDisplay, Integer.valueOf(i));
        Container containerCreateTask$default = HierarchyUpdateRequester.createTask$default(this.hierarchy.getUpdate(), new TaskCreationParams.Builder().setName("MultiContainerMode_Child_" + i).setDisplayId(i).setWindowingMode(6).build(), null, 2, null);
        List<? extends Container> list = (List) MapsKt__MapsKt.getValue(this.rootChildren, container);
        list.add(containerCreateTask$default);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.reparent(containerCreateTask$default.getToken(), container.getToken(), true);
        layoutChildren(container.getProps().getBounds(), list, windowContainerTransaction);
        this.hierarchy.getUpdate().wm("add child container", 6, windowContainerTransaction);
        return containerCreateTask$default.getToken();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchExampleAppIntoContainer(WindowContainerToken windowContainerToken) {
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setLaunchRootTask(windowContainerToken);
        Intent intentAddCategory = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.APP_BROWSER");
        intentAddCategory.setFlags(402653184);
        this.appContext.startActivity(intentAddCategory, activityOptionsMakeBasic.toBundle());
    }

    private final void layoutChildren(RectF rectF, List<? extends Container> list, WindowContainerTransaction windowContainerTransaction) {
        System.out.println((Object) (list + " " + list.size()));
        System.out.println((Object) String.valueOf(rectF));
        int size = list.size();
        Rect[] rectArr = new Rect[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            rectArr[i2] = new Rect();
        }
        Rect rect = new Rect();
        rectF.roundOut(rect);
        rect.splitVertically((Rect[]) Arrays.copyOf(rectArr, size));
        for (Container container : list) {
            System.out.println((Object) ("Child bounds: " + rectArr[i]));
            windowContainerTransaction.setBounds(container.getToken(), rectArr[i]);
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View prepareForDisplay$lambda$1(final MultiContainerMode multiContainerMode, final int i, Context context, ViewOverlayContainer viewOverlayContainer) {
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(100, -1));
        frameLayout2.setBackgroundColor(Color.argb(128, 0, 255, 0));
        frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.android.wm.shell.hierarchy.experimental.MultiContainerMode$prepareForDisplay$overlay$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiContainerMode multiContainerMode2 = this.this$0;
                multiContainerMode2.launchExampleAppIntoContainer(multiContainerMode2.addContainer(i));
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.setBackgroundColor(Color.argb(128, 255, 0, 0));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(100, -1);
        layoutParams.leftMargin = 100;
        frameLayout3.setLayoutParams(layoutParams);
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.android.wm.shell.hierarchy.experimental.MultiContainerMode$prepareForDisplay$overlay$1$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.this$0.removeLastContainer(i);
            }
        });
        frameLayout.addView(frameLayout2);
        frameLayout.addView(frameLayout3);
        return frameLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeLastContainer(int i) {
        Container container = (Container) MapsKt__MapsKt.getValue(this.rootsPerDisplay, Integer.valueOf(i));
        List<? extends Container> list = (List) MapsKt__MapsKt.getValue(this.rootChildren, container);
        if (list.isEmpty()) {
            System.out.println((Object) "No roots to remove");
            return;
        }
        this.hierarchy.getUpdate().removeTask((Container) CollectionsKt__MutableCollectionsKt.removeLast(list));
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (list.isEmpty()) {
            windowContainerTransaction.reorder(container.getToken(), false, true).getClass();
        } else {
            layoutChildren(container.getProps().getBounds(), list, windowContainerTransaction);
        }
        this.hierarchy.getUpdate().wm("remove child container", 6, windowContainerTransaction);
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
            launchExampleAppIntoContainer(addContainer(i));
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
        Container containerCreateTask = this.hierarchy.getUpdate().createTask(new TaskCreationParams.Builder().setName("MultiContainerMode_" + displayId).setDisplayId(displayId).setWindowingMode(1).build(), this);
        this.rootsPerDisplay.put(Integer.valueOf(displayId), containerCreateTask);
        this.rootChildren.put(containerCreateTask, new ArrayList());
        WindowContainerToken windowContainerTokenCreateProxy = WindowContainerToken.createProxy(":multi_container_mode_overlay");
        MultiContainerMode$$ExternalSyntheticLambda0 multiContainerMode$$ExternalSyntheticLambda0 = new MultiContainerMode$$ExternalSyntheticLambda0();
        multiContainerMode$$ExternalSyntheticLambda0.f$0 = this;
        multiContainerMode$$ExternalSyntheticLambda0.f$1 = displayId;
        VarHandle.storeStoreFence();
        ViewOverlayContainer viewOverlayContainer = new ViewOverlayContainer(windowContainerTokenCreateProxy, multiContainerMode$$ExternalSyntheticLambda0, 400, 200);
        viewOverlayContainer.setParent(containerCreateTask);
        viewOverlayContainer.initialize(container.displayProps().createWindowContext(this.appContext));
        RectF rectF = new RectF(viewOverlayContainer.getProps().getBounds());
        rectF.offset(100.0f, 100.0f);
        SurfaceControl.Transaction preTransitionTx = updateContext.getPreTransitionTx();
        preTransitionTx.getClass();
        viewOverlayContainer.getSurface().setBounds(preTransitionTx, rectF).setLayer(preTransitionTx, Integer.MAX_VALUE).show(preTransitionTx);
        this.overlays.put(containerCreateTask.getToken(), viewOverlayContainer);
    }

    @Override // com.android.wm.shell.hierarchy.modes.Mode
    public boolean requestEnterMode(Container container, Mode.EnterRequestContext enterRequestContext, WindowContainerTransaction windowContainerTransaction) {
        WindowContainerToken windowContainerTokenAddContainer = addContainer(enterRequestContext.getDisplayId());
        windowContainerTransaction.reparent(container.getToken(), windowContainerTokenAddContainer, true);
        windowContainerTransaction.reorder(windowContainerTokenAddContainer, true, true);
        return true;
    }

    @Override // com.android.wm.shell.hierarchy.modes.Mode
    public void requestUpdateForDisplayChange(Container container, DisplayContainerProperties displayContainerProperties, DisplayContainerProperties displayContainerProperties2, WindowContainerTransaction windowContainerTransaction) {
        List<? extends Container> list = (List) MapsKt__MapsKt.getValue(this.rootChildren, (Container) MapsKt__MapsKt.getValue(this.rootsPerDisplay, Integer.valueOf(displayContainerProperties.getDisplayId())));
        if (list.isEmpty()) {
            System.out.println((Object) "No roots to remove");
        } else {
            layoutChildren(displayContainerProperties2.getBounds(), list, windowContainerTransaction);
        }
    }
}
