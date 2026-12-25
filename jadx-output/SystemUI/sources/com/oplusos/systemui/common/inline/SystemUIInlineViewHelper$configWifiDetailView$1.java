package com.oplusos.systemui.common.inline;

import android.content.ComponentName;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SystemUIInlineViewHelper$configWifiDetailView$1 implements Supplier {
    public static final SystemUIInlineViewHelper$configWifiDetailView$1 INSTANCE = new SystemUIInlineViewHelper$configWifiDetailView$1();

    @Override // java.util.function.Supplier
    public final ComponentName get() {
        return SystemUIInlineViewHelper.COMPONENT_WIFI_DETAIL;
    }
}
