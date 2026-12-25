package com.android.systemui.screencapture.ui;

import android.graphics.Region;
import android.view.ViewTreeObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenCaptureOverlayUi$DialogContent$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Region f$0;
    public /* synthetic */ Region f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Region region = this.f$0;
        Region region2 = this.f$1;
        ViewTreeObserver.InternalInsetsInfo internalInsetsInfo = (ViewTreeObserver.InternalInsetsInfo) obj;
        internalInsetsInfo.setTouchableInsets(3);
        Region region3 = internalInsetsInfo.touchableRegion;
        Region.Op op = Region.Op.UNION;
        region3.op(region, op);
        internalInsetsInfo.touchableRegion.op(region2, op);
        return Unit.INSTANCE;
    }
}
