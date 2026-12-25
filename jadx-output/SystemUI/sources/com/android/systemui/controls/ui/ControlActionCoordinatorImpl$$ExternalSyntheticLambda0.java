package com.android.systemui.controls.ui;

import android.service.controls.actions.BooleanAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ControlActionCoordinatorImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ControlViewHolder f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ControlViewHolder controlViewHolder = this.f$0;
        String str = this.f$1;
        boolean z = this.f$2;
        controlViewHolder.getLayout().performHapticFeedback(6);
        controlViewHolder.action(new BooleanAction(str, !z));
        return Unit.INSTANCE;
    }
}
