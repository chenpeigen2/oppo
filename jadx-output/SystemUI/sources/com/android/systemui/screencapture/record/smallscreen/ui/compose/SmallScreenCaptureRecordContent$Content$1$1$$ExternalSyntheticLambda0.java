package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import android.graphics.Region;
import android.view.ViewTreeObserver;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmallScreenCaptureRecordContent$Content$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SmallScreenCaptureRecordViewModel f$0;
    public /* synthetic */ Region f$1;
    public /* synthetic */ Region f$2;
    public /* synthetic */ Region f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel = this.f$0;
        Region region = this.f$1;
        Region region2 = this.f$2;
        Region region3 = this.f$3;
        ViewTreeObserver.InternalInsetsInfo internalInsetsInfo = (ViewTreeObserver.InternalInsetsInfo) obj;
        if (smallScreenCaptureRecordViewModel.getShouldShowDim()) {
            internalInsetsInfo.touchableRegion.op(region, Region.Op.UNION);
        } else {
            internalInsetsInfo.setTouchableInsets(3);
            Region region4 = internalInsetsInfo.touchableRegion;
            Region.Op op = Region.Op.UNION;
            region4.op(region2, op);
            internalInsetsInfo.touchableRegion.op(region3, op);
        }
        return Unit.INSTANCE;
    }
}
