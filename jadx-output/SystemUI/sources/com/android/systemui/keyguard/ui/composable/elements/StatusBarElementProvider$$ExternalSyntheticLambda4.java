package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.common.ui.compose.windowinsets.DisplayCutout;
import com.android.systemui.statusbar.phone.KeyguardStatusBarViewController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StatusBarElementProvider$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ KeyguardStatusBarViewController f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.setDisplayCutout(((DisplayCutout) this.f$1.invoke()).getViewDisplayCutoutKeyguardStatusBarView());
        return Unit.INSTANCE;
    }
}
