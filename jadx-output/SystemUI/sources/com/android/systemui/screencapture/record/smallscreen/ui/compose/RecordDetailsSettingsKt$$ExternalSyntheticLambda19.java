package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RecordDetailsSettingsKt$$ExternalSyntheticLambda19 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function3 f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = this.f$0;
        Modifier modifier = this.f$1;
        Function3 function3 = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).getClass();
        RecordDetailsSettingsKt.SettingsRow(z, modifier, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
