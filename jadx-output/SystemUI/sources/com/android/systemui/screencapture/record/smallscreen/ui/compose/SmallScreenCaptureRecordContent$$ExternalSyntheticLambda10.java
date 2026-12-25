package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmallScreenCaptureRecordContent$$ExternalSyntheticLambda10 implements Function2 {
    public /* synthetic */ SmallScreenCaptureRecordContent f$0;
    public /* synthetic */ Integer f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SmallScreenCaptureRecordContent smallScreenCaptureRecordContent = this.f$0;
        Integer num = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).getClass();
        smallScreenCaptureRecordContent.SetupWindow(num, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
