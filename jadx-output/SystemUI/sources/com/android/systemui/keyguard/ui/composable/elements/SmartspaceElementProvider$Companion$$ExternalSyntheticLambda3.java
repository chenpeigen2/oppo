package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmartspaceElementProvider$Companion$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ SmartspaceElementProvider.Companion f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SmartspaceElementProvider.Companion companion = this.f$0;
        Function1 function1 = this.f$1;
        Modifier modifier = this.f$2;
        Function1 function12 = this.f$4;
        Function1 function13 = this.f$5;
        int i = this.f$7;
        ((Integer) obj2).getClass();
        companion.LookaheadAndroidView(function1, modifier, function12, function13, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(196609), i);
        return Unit.INSTANCE;
    }
}
