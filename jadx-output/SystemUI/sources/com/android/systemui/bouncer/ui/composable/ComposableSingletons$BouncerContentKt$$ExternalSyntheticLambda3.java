package com.android.systemui.bouncer.ui.composable;

import androidx.compose.ui.semantics.LiveRegionMode;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComposableSingletons$BouncerContentKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ String f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        SemanticsPropertiesKt.m4090setLiveRegionhR3wRGc(semanticsPropertyReceiver, LiveRegionMode.Companion.m4071getPolite0phEisY());
        if (str == null || str.length() == 0) {
            SemanticsPropertiesKt.hideFromAccessibility(semanticsPropertyReceiver);
        }
        return Unit.INSTANCE;
    }
}
