package com.android.systemui.controls.ui;

import android.service.controls.Control;
import android.service.controls.actions.CommandAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ControlActionCoordinatorImpl$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ ControlViewHolder f$0;
    public /* synthetic */ ControlActionCoordinatorImpl f$1;
    public /* synthetic */ Control f$2;
    public /* synthetic */ String f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ControlViewHolder controlViewHolder = this.f$0;
        ControlActionCoordinatorImpl controlActionCoordinatorImpl = this.f$1;
        Control control = this.f$2;
        String str = this.f$3;
        controlViewHolder.getLayout().performHapticFeedback(6);
        if (controlViewHolder.usePanel()) {
            controlActionCoordinatorImpl.showDetail(controlViewHolder, control.getAppIntent());
        } else {
            controlViewHolder.action(new CommandAction(str));
        }
        return Unit.INSTANCE;
    }
}
