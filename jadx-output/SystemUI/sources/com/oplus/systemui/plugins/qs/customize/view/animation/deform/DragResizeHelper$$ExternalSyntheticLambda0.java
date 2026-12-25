package com.oplus.systemui.plugins.qs.customize.view.animation.deform;

import com.coui.appcompat.animation.COUISpringDragHelper;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DragResizeHelper$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DragResizeHelper f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DragResizeHelper dragResizeHelper = this.f$0;
        DragResizeHelper$springDragHelper$2$1 dragResizeHelper$springDragHelper$2$1 = new DragResizeHelper$springDragHelper$2$1();
        dragResizeHelper$springDragHelper$2$1.this$0 = dragResizeHelper;
        VarHandle.storeStoreFence();
        COUISpringDragHelper cOUISpringDragHelper = new COUISpringDragHelper(dragResizeHelper$springDragHelper$2$1, new ArrayList(), 0.15f, 0.15f, 0.4f, 0.2f, 20.0f, 20.0f, 2000.0f, 8.0f);
        cOUISpringDragHelper.setCurveRatio(0.55f);
        return cOUISpringDragHelper;
    }
}
