package com.android.wm.shell.bubbles.bar;

import android.app.PendingIntent;
import android.content.Context;
import android.content.pm.ShortcutInfo;
import android.os.UserHandle;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.draganddrop.DragAndDropController;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.bubbles.ContextUtils;
import com.android.wm.shell.shared.bubbles.DeviceConfig;
import com.android.wm.shell.shared.bubbles.DragToBubblesZoneChangeListener;
import com.android.wm.shell.shared.bubbles.DragZone;
import com.android.wm.shell.shared.bubbles.DragZoneFactory;
import com.android.wm.shell.shared.bubbles.DraggedObject;
import com.android.wm.shell.shared.bubbles.DropTargetManager;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.shared.bubbles.logging.EntryPoint;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DragToBubbleController implements DragAndDropController.DragAndDropListener {
    private final BubbleController bubbleController;
    private final FrameLayout containerView;
    private final Context context;
    private DragZoneFactory dragZoneFactory;
    private final DropTargetManager dropTargetManager;
    private boolean isDropHandled;
    private DragZone lastDragZone;

    public DragToBubbleController(Context context, BubbleController bubbleController) {
        this.context = context;
        this.bubbleController = bubbleController;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.containerView = frameLayout;
        this.dropTargetManager = new DropTargetManager(context, frameLayout, createDragZoneChangedListener());
        this.dragZoneFactory = createDragZoneFactory();
    }

    private final DragToBubblesZoneChangeListener createDragZoneChangedListener() {
        return new DragToBubblesZoneChangeListener(ContextUtils.isRtl(this.context), new DragToBubblesZoneChangeListener.Callback() { // from class: com.android.wm.shell.bubbles.bar.DragToBubbleController.createDragZoneChangedListener.1
            @Override // com.android.wm.shell.shared.bubbles.DragToBubblesZoneChangeListener.Callback
            public BubbleBarLocation getStartingBubbleBarLocation() {
                BubbleBarLocation bubbleBarLocation = DragToBubbleController.this.getBubbleController().getBubbleBarLocation();
                return bubbleBarLocation == null ? BubbleBarLocation.DEFAULT : bubbleBarLocation;
            }

            @Override // com.android.wm.shell.shared.bubbles.DragToBubblesZoneChangeListener.Callback
            public boolean hasBubbles() {
                return DragToBubbleController.this.getBubbleController().hasBubbles();
            }

            @Override // com.android.wm.shell.shared.bubbles.DragToBubblesZoneChangeListener.Callback
            public void onDragEnteredLocation(BubbleBarLocation bubbleBarLocation) {
                if (DragToBubbleController.this.isDropHandled()) {
                    return;
                }
                DragToBubbleController.this.getBubbleController().showBubbleBarDropTargetAt(bubbleBarLocation);
            }
        });
    }

    private final DragZoneFactory createDragZoneFactory() {
        DeviceConfig.Companion companion = DeviceConfig.Companion;
        Context context = this.context;
        Object systemService = context.getSystemService((Class<Object>) WindowManager.class);
        systemService.getClass();
        return new DragZoneFactory(this.context, companion.create(context, (WindowManager) systemService), new DragZoneFactory.SplitScreenModeChecker() { // from class: com.android.wm.shell.bubbles.bar.DragToBubbleController.createDragZoneFactory.1
            @Override // com.android.wm.shell.shared.bubbles.DragZoneFactory.SplitScreenModeChecker
            public final DragZoneFactory.SplitScreenModeChecker.SplitScreenMode getSplitScreenMode() {
                return DragZoneFactory.SplitScreenModeChecker.SplitScreenMode.UNSUPPORTED;
            }
        }, new DragZoneFactory.DesktopWindowModeChecker() { // from class: com.android.wm.shell.bubbles.bar.DragToBubbleController.createDragZoneFactory.2
            @Override // com.android.wm.shell.shared.bubbles.DragZoneFactory.DesktopWindowModeChecker
            public final boolean isSupported() {
                return false;
            }
        }, new DragZoneFactory.BubbleBarPropertiesProvider() { // from class: com.android.wm.shell.bubbles.bar.DragToBubbleController.createDragZoneFactory.3
            @Override // com.android.wm.shell.shared.bubbles.DragZoneFactory.BubbleBarPropertiesProvider
            public int getBubbleBarTopFromScreenBottom() {
                return DragToBubbleController.this.getBubbleController().getPositioner().getBubbleBarTopFromScreenBottom();
            }
        }, null, 32, null);
    }

    private final BubbleBarLocation getBubbleBarLocation(DragZone dragZone) {
        if (dragZone instanceof DragZone.Bubble.Left) {
            return BubbleBarLocation.LEFT;
        }
        if (dragZone instanceof DragZone.Bubble.Right) {
            return BubbleBarLocation.RIGHT;
        }
        return null;
    }

    public static /* synthetic */ void getDragZoneFactory$annotations() {
    }

    public static /* synthetic */ void getDropTargetManager$annotations() {
    }

    public static /* synthetic */ void isDropHandled$annotations() {
    }

    public final BubbleController getBubbleController() {
        return this.bubbleController;
    }

    public final Context getContext() {
        return this.context;
    }

    public final DragZoneFactory getDragZoneFactory() {
        return this.dragZoneFactory;
    }

    public final ViewGroup getDropTargetContainer() {
        return this.containerView;
    }

    public final DropTargetManager getDropTargetManager() {
        return this.dropTargetManager;
    }

    public final void hideDropTargets() {
        this.dropTargetManager.hideDropTargets();
    }

    public final boolean isDropHandled() {
        return this.isDropHandled;
    }

    @Override // com.android.wm.shell.draganddrop.DragAndDropController.DragAndDropListener
    public void onConfigurationChanged() {
        this.dragZoneFactory = createDragZoneFactory();
    }

    @Override // com.android.wm.shell.draganddrop.DragAndDropController.DragAndDropListener
    public void onDragEnded() {
        this.dropTargetManager.onDragEnded();
    }

    @Override // com.android.wm.shell.draganddrop.DragAndDropController.DragAndDropListener
    public void onDragStarted() {
        if (BubbleFlagHelper.enableCreateAnyBubble()) {
            this.isDropHandled = false;
            DraggedObject.LauncherIcon launcherIcon = new DraggedObject.LauncherIcon(false, false, 1, null);
            this.dropTargetManager.onDragStarted(launcherIcon, this.dragZoneFactory.createSortedDragZones(launcherIcon));
        }
    }

    public final boolean onDragUpdate(int i, int i2) {
        DragZone dragZoneOnDragUpdated = this.dropTargetManager.onDragUpdated(i, i2);
        this.lastDragZone = dragZoneOnDragUpdated;
        return dragZoneOnDragUpdated != null;
    }

    public final void onItemDropped(ShortcutInfo shortcutInfo) {
        BubbleBarLocation bubbleBarLocation;
        BubbleLog.d$default("DragToBubbleController.onItemDropped() DROP shortcut info=%s", new Object[]{shortcutInfo}, null, 4, null);
        DragZone dragZone = this.lastDragZone;
        if (dragZone == null || (bubbleBarLocation = getBubbleBarLocation(dragZone)) == null) {
            return;
        }
        this.isDropHandled = true;
        this.bubbleController.expandStackAndSelectBubble(shortcutInfo, EntryPoint.TASKBAR_ICON_DRAG, bubbleBarLocation);
    }

    public final void setDropHandled(boolean z) {
        this.isDropHandled = z;
    }

    public final void onItemDropped(PendingIntent pendingIntent, UserHandle userHandle) {
        BubbleBarLocation bubbleBarLocation;
        BubbleLog.d$default("DragToBubbleController.onItemDropped() DROP pendingIntent=%s", new Object[]{pendingIntent}, null, 4, null);
        DragZone dragZone = this.lastDragZone;
        if (dragZone == null || (bubbleBarLocation = getBubbleBarLocation(dragZone)) == null) {
            return;
        }
        this.isDropHandled = true;
        this.bubbleController.expandStackAndSelectBubble(pendingIntent, userHandle, EntryPoint.TASKBAR_ICON_DRAG, bubbleBarLocation);
    }
}
