package com.android.systemui.statusbar.notification.collection.render;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NodeSpecBuilderLogger {
    private final LogBuffer buffer;
    private final Lazy devLoggingEnabled$delegate = LazyKt__LazyJVMKt.lazy(new NodeSpecBuilderLogger$$ExternalSyntheticLambda0());

    public NodeSpecBuilderLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    private final boolean getDevLoggingEnabled() {
        return ((Boolean) this.devLoggingEnabled$delegate.getValue()).booleanValue();
    }

    public final void logBuildNodeSpec(Set<NotifSection> set, Map<NotifSection, ? extends NodeController> map, Map<NotifSection, Integer> map2, List<NotifSection> list) {
    }
}
