package com.oplus.systemui.plugins.qs.customize.view.animation.drag.data;

import com.oplusos.systemui.common.util.LogUtil;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CrossDragDataDelegate$special$$inlined$observable$1 extends ObservableProperty {
    @Override // kotlin.properties.ObservableProperty
    public final void afterChange(KProperty kProperty, Object obj, Object obj2) {
        LogUtil.i$default(LogUtil.TAG_QS, "CrossDragDataDelegate", "update dragData: " + ((CrossRegionDragData) obj2), null, 8);
    }
}
