package com.android.systemui.accessibility.data.repository;

import android.content.Context;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.SharedFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AccessibilityQsShortcutsRepository {
    SharedFlow a11yQsShortcutTargets(int i);

    Object notifyAccessibilityManagerTilesChanged(Context context, List<? extends TileSpec> list, Continuation continuation);
}
