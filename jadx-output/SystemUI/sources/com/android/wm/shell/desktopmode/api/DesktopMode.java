package com.android.wm.shell.desktopmode.api;

import android.annotation.NonNull;
import android.graphics.Region;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.shared.annotations.ExternalThread;
import com.android.wm.shell.shared.desktopmode.DesktopFirstListener;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.shared.desktopmode.DesktopScrimListener;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ExternalThread
/* loaded from: classes7.dex */
public interface DesktopMode {
    void addDeskChangeListener(DesktopRepository.DeskChangeListener deskChangeListener, Executor executor);

    default void addDesktopGestureExclusionRegionListener(Consumer<Region> consumer, Executor executor) {
    }

    void addDesktopScrimListener(DesktopScrimListener desktopScrimListener, Executor executor);

    void addVisibleTasksListener(DesktopRepository.VisibleTasksListener visibleTasksListener, Executor executor);

    boolean isDisplayInDesktopMode(int i);

    void moveFocusedTaskToDesktop(int i, DesktopModeTransitionSource desktopModeTransitionSource);

    void moveFocusedTaskToFullscreen(int i, DesktopModeTransitionSource desktopModeTransitionSource);

    void moveFocusedTaskToStageSplit(int i, boolean z);

    void registerDesktopFirstListener(@NonNull DesktopFirstListener desktopFirstListener);

    void removeDeskChangeListener(DesktopRepository.DeskChangeListener deskChangeListener);

    void removeDesktopScrimListener(DesktopScrimListener desktopScrimListener);

    void toggleFocusedTaskFullscreenState(int i, DesktopModeTransitionSource desktopModeTransitionSource);

    void togglePeek(int i);

    void unregisterDesktopFirstListener(@NonNull DesktopFirstListener desktopFirstListener);
}
