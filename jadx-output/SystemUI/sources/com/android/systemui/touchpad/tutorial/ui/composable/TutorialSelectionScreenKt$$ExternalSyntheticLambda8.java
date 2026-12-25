package com.android.systemui.touchpad.tutorial.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TutorialSelectionScreenKt$$ExternalSyntheticLambda8 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ ImageVector f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ Modifier f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f$0;
        ImageVector imageVector = this.f$1;
        long j = this.f$2;
        Function0 function0 = this.f$3;
        long j2 = this.f$4;
        Modifier modifier = this.f$5;
        int i = this.f$6;
        ((Integer) obj2).getClass();
        TutorialSelectionScreenKt.m6884TutorialButtonD_bmR2Q(str, imageVector, j, function0, j2, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
