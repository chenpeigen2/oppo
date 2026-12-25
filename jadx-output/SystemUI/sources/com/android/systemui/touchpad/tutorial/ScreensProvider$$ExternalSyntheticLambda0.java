package com.android.systemui.touchpad.tutorial;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ScreensProvider$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreensProvider f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ScreensProvider screensProvider = this.f$0;
                Function0 function0 = this.f$1;
                Function0 function02 = this.f$2;
                Function1 function1 = this.f$3;
                int i = this.f$4;
                ((Integer) obj2).getClass();
                screensProvider.HomeGesture(function0, function02, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                ScreensProvider screensProvider2 = this.f$0;
                Function0 function03 = this.f$1;
                Function0 function04 = this.f$2;
                Function1 function12 = this.f$3;
                int i2 = this.f$4;
                ((Integer) obj2).getClass();
                screensProvider2.BackGesture(function03, function04, function12, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
