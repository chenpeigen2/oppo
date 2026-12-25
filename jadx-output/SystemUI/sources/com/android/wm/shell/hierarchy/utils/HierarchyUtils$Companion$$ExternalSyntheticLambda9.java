package com.android.wm.shell.hierarchy.utils;

import android.window.WindowContainerToken;
import com.android.wm.shell.hierarchy.containers.Container;
import com.android.wm.shell.hierarchy.utils.HierarchyUtils;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class HierarchyUtils$Companion$$ExternalSyntheticLambda9 implements Function1 {
    public /* synthetic */ WindowContainerToken f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(HierarchyUtils.Companion.getContainer$lambda$1(this.f$0, (Container) obj));
    }
}
