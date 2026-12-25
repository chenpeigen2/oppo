package com.android.wm.shell.hierarchy.utils;

import com.android.wm.shell.hierarchy.containers.Container;
import com.android.wm.shell.hierarchy.utils.HierarchyUtils;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class HierarchyUtils$Companion$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;

    public /* synthetic */ HierarchyUtils$Companion$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean taskDisplayArea$lambda$5;
        int i = this.$r8$classId;
        int i2 = this.f$0;
        Container container = (Container) obj;
        switch (i) {
            case 0:
                taskDisplayArea$lambda$5 = HierarchyUtils.Companion.getTaskDisplayArea$lambda$5(i2, container);
                break;
            case 1:
                taskDisplayArea$lambda$5 = HierarchyUtils.Companion.getTask$lambda$7(i2, container);
                break;
            default:
                taskDisplayArea$lambda$5 = HierarchyUtils.Companion.getDisplay$lambda$3(i2, container);
                break;
        }
        return Boolean.valueOf(taskDisplayArea$lambda$5);
    }
}
