package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ResizeableItemFrameKt$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        Function0 function0 = this.f$1;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        SemanticsPropertiesKt.m4091setRolekuIjeqM(semanticsPropertyReceiver, Role.Companion.m4074getButtono7Vup1c());
        ResizeableItemFrameKt$$ExternalSyntheticLambda12 resizeableItemFrameKt$$ExternalSyntheticLambda12 = new ResizeableItemFrameKt$$ExternalSyntheticLambda12(0);
        resizeableItemFrameKt$$ExternalSyntheticLambda12.f$0 = function0;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onClick(semanticsPropertyReceiver, str, resizeableItemFrameKt$$ExternalSyntheticLambda12);
        return Unit.INSTANCE;
    }
}
