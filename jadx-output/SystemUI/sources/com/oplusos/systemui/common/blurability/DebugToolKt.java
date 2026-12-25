package com.oplusos.systemui.common.blurability;

import android.view.View;
import com.oplusos.systemui.common.util.ReflectionUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class DebugToolKt {
    public static final String getName(View view, boolean z) {
        if (!DebugTool.INSTANCE.getOpenDebug() && !z) {
            return view.getClass().getSimpleName() + '@' + Integer.toHexString(System.identityHashCode(view));
        }
        StringBuilder sb = new StringBuilder();
        ReflectionUtils.methodInvoke(view, View.class, "appendId", new Class[]{StringBuilder.class}, sb);
        return ((Object) sb) + '@' + Integer.toHexString(System.identityHashCode(view));
    }
}
