package com.android.wm.shell.desktopmode.api.impl;

import android.graphics.Region;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopScrimController;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.api.DesktopMode;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstListenerManager;
import com.android.wm.shell.desktopmode.homescreenpeeking.DesktopHomeScreenPeekController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ExternalThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopFirstListener;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.shared.desktopmode.DesktopScrimListener;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Supplier;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.optionals.OptionalsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ExternalThread
/* loaded from: classes7.dex */
public final class DesktopModeImpl implements DesktopMode {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DesktopModeImpl";
    private final Optional<DesktopFirstListenerManager> desktopFirstListenerManager;
    private final DesktopHomeScreenPeekController desktopHomeScreenPeekController;
    private final Optional<DesktopTasksController> desktopTasksController;
    private final ShellExecutor mainExecutor;

    public DesktopModeImpl(Optional<DesktopTasksController> optional, Optional<DesktopFirstListenerManager> optional2, DesktopHomeScreenPeekController desktopHomeScreenPeekController, @ShellMainThread ShellExecutor shellExecutor) {
        this.desktopTasksController = optional;
        this.desktopFirstListenerManager = optional2;
        this.desktopHomeScreenPeekController = desktopHomeScreenPeekController;
        this.mainExecutor = shellExecutor;
    }

    @Override // com.android.wm.shell.desktopmode.api.DesktopMode
    public void addDeskChangeListener(final DesktopRepository.DeskChangeListener deskChangeListener, final Executor executor) {
        this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.api.impl.DesktopModeImpl.addDeskChangeListener.1
            @Override // java.lang.Runnable
            public final void run() {
                DesktopTasksController desktopTasksController = (DesktopTasksController) OptionalsKt.getOrNull(DesktopModeImpl.this.desktopTasksController);
                if (desktopTasksController != null) {
                    desktopTasksController.addDeskChangeListener(deskChangeListener, executor);
                }
            }
        });
    }

    @Override // com.android.wm.shell.desktopmode.api.DesktopMode
    public void addDesktopGestureExclusionRegionListener(final Consumer<Region> consumer, final Executor executor) {
        this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.api.impl.DesktopModeImpl.addDesktopGestureExclusionRegionListener.1
            @Override // java.lang.Runnable
            public final void run() {
                DesktopTasksController desktopTasksController = (DesktopTasksController) OptionalsKt.getOrNull(DesktopModeImpl.this.desktopTasksController);
                if (desktopTasksController != null) {
                    desktopTasksController.setTaskRegionListener(consumer, executor);
                }
            }
        });
    }

    @Override // com.android.wm.shell.desktopmode.api.DesktopMode
    public void addDesktopScrimListener(final DesktopScrimListener desktopScrimListener, final Executor executor) {
        this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.api.impl.DesktopModeImpl.addDesktopScrimListener.1
            @Override // java.lang.Runnable
            public final void run() {
                DesktopScrimController desktopScrimController;
                DesktopTasksController desktopTasksController = (DesktopTasksController) OptionalsKt.getOrNull(DesktopModeImpl.this.desktopTasksController);
                if (desktopTasksController == null || (desktopScrimController = desktopTasksController.getDesktopScrimController()) == null) {
                    return;
                }
                desktopScrimController.addDesktopScrimListener(desktopScrimListener, executor);
            }
        });
    }

    @Override // com.android.wm.shell.desktopmode.api.DesktopMode
    public void addVisibleTasksListener(final DesktopRepository.VisibleTasksListener visibleTasksListener, final Executor executor) {
        this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.api.impl.DesktopModeImpl.addVisibleTasksListener.1
            @Override // java.lang.Runnable
            public final void run() {
                DesktopTasksController desktopTasksController = (DesktopTasksController) OptionalsKt.getOrNull(DesktopModeImpl.this.desktopTasksController);
                if (desktopTasksController != null) {
                    desktopTasksController.addVisibleTasksListener(visibleTasksListener, executor);
                }
            }
        });
    }

    @Override // com.android.wm.shell.desktopmode.api.DesktopMode
    public boolean isDisplayInDesktopMode(final int i) {
        Boolean bool = (Boolean) this.mainExecutor.executeBlockingForResult(new Supplier() { // from class: com.android.wm.shell.desktopmode.api.impl.DesktopModeImpl.isDisplayInDesktopMode.1
            @Override // java.util.function.Supplier
            public final Boolean get() {
                DesktopTasksController desktopTasksController = (DesktopTasksController) OptionalsKt.getOrNull(DesktopModeImpl.this.desktopTasksController);
                return Boolean.valueOf(desktopTasksController != null ? desktopTasksController.isDisplayInDesktopMode(i) : false);
            }
        }, Boolean.class);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.android.wm.shell.desktopmode.api.DesktopMode
    public void moveFocusedTaskToDesktop(final int i, final DesktopModeTransitionSource desktopModeTransitionSource) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeImpl: moveFocusedTaskToDesktop", new Object[0]);
        this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.api.impl.DesktopModeImpl.moveFocusedTaskToDesktop.1
            @Override // java.lang.Runnable
            public final void run() {
                DesktopTasksController desktopTasksController = (DesktopTasksController) OptionalsKt.getOrNull(DesktopModeImpl.this.desktopTasksController);
                if (desktopTasksController != null) {
                    DesktopTasksController.moveFocusedTaskToDesktop$default(desktopTasksController, i, 0, desktopModeTransitionSource, 2, null);
                }
            }
        });
    }

    @Override // com.android.wm.shell.desktopmode.api.DesktopMode
    public void moveFocusedTaskToFullscreen(final int i, final DesktopModeTransitionSource desktopModeTransitionSource) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeImpl: moveFocusedTaskToFullscreen", new Object[0]);
        this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.api.impl.DesktopModeImpl.moveFocusedTaskToFullscreen.1
            @Override // java.lang.Runnable
            public final void run() {
                DesktopTasksController desktopTasksController = (DesktopTasksController) OptionalsKt.getOrNull(DesktopModeImpl.this.desktopTasksController);
                if (desktopTasksController != null) {
                    DesktopTasksController.enterFullscreen$default(desktopTasksController, i, 0, desktopModeTransitionSource, 2, null);
                }
            }
        });
    }

    @Override // com.android.wm.shell.desktopmode.api.DesktopMode
    public void moveFocusedTaskToStageSplit(final int i, final boolean z) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeImpl: moveFocusedTaskToStageSplit", new Object[0]);
        this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.api.impl.DesktopModeImpl.moveFocusedTaskToStageSplit.1
            @Override // java.lang.Runnable
            public final void run() {
                DesktopTasksController desktopTasksController = (DesktopTasksController) OptionalsKt.getOrNull(DesktopModeImpl.this.desktopTasksController);
                if (desktopTasksController != null) {
                    DesktopTasksController.enterSplit$default(desktopTasksController, i, 0, z, 2, null);
                }
            }
        });
    }

    @Override // com.android.wm.shell.desktopmode.api.DesktopMode
    public void registerDesktopFirstListener(final DesktopFirstListener desktopFirstListener) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeImpl: registerDesktopFirstListener", new Object[0]);
        if (this.desktopFirstListenerManager.isEmpty()) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("DesktopFirstListenerManager is not available on this device");
        } else {
            this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.api.impl.DesktopModeImpl.registerDesktopFirstListener.1
                @Override // java.lang.Runnable
                public final void run() {
                    ((DesktopFirstListenerManager) DesktopModeImpl.this.desktopFirstListenerManager.get()).registerListener(desktopFirstListener);
                }
            });
        }
    }

    @Override // com.android.wm.shell.desktopmode.api.DesktopMode
    public void removeDeskChangeListener(final DesktopRepository.DeskChangeListener deskChangeListener) {
        this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.api.impl.DesktopModeImpl.removeDeskChangeListener.1
            @Override // java.lang.Runnable
            public final void run() {
                DesktopTasksController desktopTasksController = (DesktopTasksController) OptionalsKt.getOrNull(DesktopModeImpl.this.desktopTasksController);
                if (desktopTasksController != null) {
                    desktopTasksController.removeDeskChangeListener(deskChangeListener);
                }
            }
        });
    }

    @Override // com.android.wm.shell.desktopmode.api.DesktopMode
    public void removeDesktopScrimListener(final DesktopScrimListener desktopScrimListener) {
        this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.api.impl.DesktopModeImpl.removeDesktopScrimListener.1
            @Override // java.lang.Runnable
            public final void run() {
                DesktopScrimController desktopScrimController;
                DesktopTasksController desktopTasksController = (DesktopTasksController) OptionalsKt.getOrNull(DesktopModeImpl.this.desktopTasksController);
                if (desktopTasksController == null || (desktopScrimController = desktopTasksController.getDesktopScrimController()) == null) {
                    return;
                }
                desktopScrimController.removeDesktopScrimListener(desktopScrimListener);
            }
        });
    }

    @Override // com.android.wm.shell.desktopmode.api.DesktopMode
    public void toggleFocusedTaskFullscreenState(final int i, final DesktopModeTransitionSource desktopModeTransitionSource) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeImpl: toggleFocusedTaskFullscreenState", new Object[0]);
        this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.api.impl.DesktopModeImpl.toggleFocusedTaskFullscreenState.1
            @Override // java.lang.Runnable
            public final void run() {
                DesktopTasksController desktopTasksController = (DesktopTasksController) OptionalsKt.getOrNull(DesktopModeImpl.this.desktopTasksController);
                if (desktopTasksController != null) {
                    DesktopTasksController.toggleFocusedTaskFullscreenState$default(desktopTasksController, i, 0, desktopModeTransitionSource, 2, null);
                }
            }
        });
    }

    @Override // com.android.wm.shell.desktopmode.api.DesktopMode
    public void togglePeek(int i) {
        if (i != 0) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeImpl: togglePeek currently only supported on default display", new Object[0]);
        } else {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeImpl: togglePeek", new Object[0]);
            this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.api.impl.DesktopModeImpl.togglePeek.1
                @Override // java.lang.Runnable
                public final void run() {
                    boolean zIsPeeking = DesktopModeImpl.this.desktopHomeScreenPeekController.isPeeking();
                    DesktopModeImpl desktopModeImpl = DesktopModeImpl.this;
                    if (zIsPeeking) {
                        desktopModeImpl.desktopHomeScreenPeekController.unpeek();
                    } else {
                        desktopModeImpl.desktopHomeScreenPeekController.peek();
                    }
                }
            });
        }
    }

    @Override // com.android.wm.shell.desktopmode.api.DesktopMode
    public void unregisterDesktopFirstListener(final DesktopFirstListener desktopFirstListener) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeImpl: unregisterDesktopFirstListener", new Object[0]);
        if (this.desktopFirstListenerManager.isEmpty()) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("DesktopFirstListenerManager is not available on this device");
        } else {
            this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.api.impl.DesktopModeImpl.unregisterDesktopFirstListener.1
                @Override // java.lang.Runnable
                public final void run() {
                    ((DesktopFirstListenerManager) DesktopModeImpl.this.desktopFirstListenerManager.get()).unregisterListener(desktopFirstListener);
                }
            });
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
