package com.android.systemui.controls.ui;

import android.service.controls.actions.FloatAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ControlActionCoordinatorImpl$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ ControlViewHolder f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ float f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.action(new FloatAction(this.f$1, this.f$2));
        return Unit.INSTANCE;
    }
}
