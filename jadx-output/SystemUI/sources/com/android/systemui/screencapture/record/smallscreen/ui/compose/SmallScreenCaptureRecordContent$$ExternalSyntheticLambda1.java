package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmallScreenCaptureRecordContent$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SmallScreenCaptureRecordContent$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((SmallScreenCaptureRecordViewModel) obj).dismiss();
                return Unit.INSTANCE;
            case 1:
                ((SmallScreenCaptureRecordViewModel) obj).dismiss();
                return Unit.INSTANCE;
            case 2:
                ((SmallScreenCaptureRecordViewModel) obj).showAppSelector();
                return Unit.INSTANCE;
            case 3:
                ((SmallScreenCaptureRecordViewModel) obj).showSettings();
                return Unit.INSTANCE;
            default:
                return ((SmallScreenCaptureRecordContent) obj).viewModelFactory.create();
        }
    }
}
