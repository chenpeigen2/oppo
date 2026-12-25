package com.android.systemui.controls.ui;

import android.service.controls.Control;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ControlActionCoordinatorImpl$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ ControlViewHolder f$0;
    public /* synthetic */ ControlActionCoordinatorImpl f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ControlViewHolder controlViewHolder = this.f$0;
        ControlActionCoordinatorImpl controlActionCoordinatorImpl = this.f$1;
        Control control = controlViewHolder.getCws().getControl();
        if (control != null) {
            controlViewHolder.getLayout().performHapticFeedback(0);
            controlActionCoordinatorImpl.showDetail(controlViewHolder, control.getAppIntent());
        }
        return Unit.INSTANCE;
    }
}
