package com.android.wm.shell.draganddrop.anim;

import android.content.res.Resources;
import android.graphics.Insets;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.draganddrop.SplitDragPolicy;
import java.util.List;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface DropTargetAnimSupplier {
    Pair<List<SplitDragPolicy.Target>, List<List<HoverAnimProps>>> getTargets(DisplayLayout displayLayout, Insets insets, boolean z, Resources resources);
}
