package com.android.systemui.bouncer.ui.composable;

import android.content.Context;
import com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PasswordBouncerKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ PasswordBouncerViewModel f$0;
    public /* synthetic */ Context f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.onImeSwitcherButtonClicked(this.f$1.getDisplayId());
        return Unit.INSTANCE;
    }
}
