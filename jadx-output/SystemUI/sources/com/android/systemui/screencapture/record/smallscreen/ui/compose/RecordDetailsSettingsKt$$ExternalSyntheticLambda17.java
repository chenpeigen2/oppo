package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RecordDetailsSettingsKt$$ExternalSyntheticLambda17 implements Function2 {
    public /* synthetic */ State f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ Modifier f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        State state = this.f$0;
        String str = this.f$1;
        boolean z = this.f$2;
        boolean z2 = this.f$3;
        Function1 function1 = this.f$4;
        Modifier modifier = this.f$5;
        boolean z3 = this.f$6;
        int i = this.f$7;
        int i2 = this.f$8;
        int i3 = this.f$9;
        ((Integer) obj2).getClass();
        RecordDetailsSettingsKt.RichSwitch(state, str, z, z2, function1, modifier, z3, i, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
