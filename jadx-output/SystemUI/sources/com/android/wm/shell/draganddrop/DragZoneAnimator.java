package com.android.wm.shell.draganddrop;

import android.view.View;
import com.android.wm.shell.draganddrop.SplitDragPolicy;
import java.util.List;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface DragZoneAnimator {
    void animateDragTargets(List<? extends BiConsumer<SplitDragPolicy.Target, View>> list);
}
