package com.oplus.systemui.plugins.qs.customize.view.animation.deform;

import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.COUISpringDragHelper;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DragResizeHelper$springDragHelper$2$1 implements COUISpringDragHelper.SpringChangeObserver {
    public /* synthetic */ DragResizeHelper this$0;

    @Override // com.coui.appcompat.animation.COUISpringDragHelper.SpringChangeObserver
    public final void onSizeChange(float f, float f2) {
        DragResizeHelper.access$onSizeChange(this.this$0, MathKt.roundToInt(f), MathKt.roundToInt(f2));
    }

    @Override // com.coui.appcompat.animation.COUISpringDragHelper.SpringChangeObserver
    public final void onStateChange(int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(i, "COUISpringDragHelper ---> onStateChange ", ",", "DragResizeHelper-->", "SystemUi--QuickSettings");
        }
        if (i == 0) {
            DragResizeHelper.access$onEnd(this.this$0);
        }
    }
}
