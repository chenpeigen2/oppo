package com.android.wm.shell.draganddrop;

import android.graphics.Insets;
import android.window.WindowContainerToken;
import com.android.internal.logging.InstanceId;
import com.android.wm.shell.draganddrop.SplitDragPolicy;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface DropTarget {
    int getNumTargets();

    SplitDragPolicy.Target getTargetAtLocation(int i, int i2);

    List<SplitDragPolicy.Target> getTargets(Insets insets);

    void onDropped(SplitDragPolicy.Target target, WindowContainerToken windowContainerToken);

    default void onHoveringOver(SplitDragPolicy.Target target) {
    }

    void start(DragSession dragSession, InstanceId instanceId);
}
