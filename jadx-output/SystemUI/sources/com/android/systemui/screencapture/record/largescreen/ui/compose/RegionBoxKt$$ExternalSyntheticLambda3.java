package com.android.systemui.screencapture.record.largescreen.ui.compose;

import android.graphics.Rect;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.common.shared.model.Icon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RegionBoxKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ Rect f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Icon f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Rect rect = this.f$0;
        String str = this.f$1;
        Icon icon = this.f$2;
        Function1 function1 = this.f$3;
        Function0 function0 = this.f$4;
        Function1 function12 = this.f$5;
        Modifier modifier = this.f$6;
        int i = this.f$7;
        int i2 = this.f$8;
        ((Integer) obj2).intValue();
        RegionBoxKt.RegionBox(rect, str, icon, function1, function0, function12, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
