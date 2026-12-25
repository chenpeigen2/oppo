package com.android.wm.shell.hierarchy.utils;

import com.android.wm.shell.hierarchy.containers.Container;
import com.android.wm.shell.hierarchy.utils.HierarchyUtils;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class HierarchyUtils$Companion$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ HierarchyUtils$Companion$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Container container = (Container) obj;
        switch (this.$r8$classId) {
            case 0:
                return HierarchyUtils.Companion.getTaskDisplayArea$lambda$4(container);
            case 1:
                return HierarchyUtils.Companion.toContainersList$lambda$8(container);
            case 2:
                return Boolean.valueOf(HierarchyUtils.Companion.toContainersList$lambda$9(container));
            case 3:
                return HierarchyUtils.Companion.getTask$lambda$6(container);
            case 4:
                return HierarchyUtils.Companion.getDisplay$lambda$2(container);
            default:
                return HierarchyUtils.Companion.getContainer$lambda$0(container);
        }
    }
}
