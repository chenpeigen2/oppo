package com.android.wm.shell.windowdecor.common;

import android.content.Context;
import com.android.launcher3.icons.BaseIconFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WindowDecorTaskResourceLoaderImplKt {
    public static final BaseIconFactory createIconFactory(Context context, int i) {
        return new BaseIconFactory(context, context.getResources().getDisplayMetrics().densityDpi, context.getResources().getDimensionPixelSize(i), false, null, 24);
    }
}
