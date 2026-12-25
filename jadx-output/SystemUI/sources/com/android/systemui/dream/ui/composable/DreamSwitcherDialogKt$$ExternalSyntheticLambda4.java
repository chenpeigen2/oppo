package com.android.systemui.dream.ui.composable;

import android.content.res.Resources;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamSwitcherDialogKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ List f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        List list = this.f$0;
        Function1 function1 = this.f$1;
        Function1 function12 = this.f$2;
        Function0 function0 = this.f$3;
        int i = this.f$4;
        ((Integer) obj2).intValue();
        DreamSwitcherDialogKt.DreamSelectionDialog(list, function1, function12, function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
