package androidx.compose.material3;

import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidMenu_androidKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ MutableTransitionState f$1;
    public /* synthetic */ MutableState f$2;
    public /* synthetic */ ScrollState f$3;
    public /* synthetic */ Shape f$4;
    public /* synthetic */ long f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ BorderStroke f$8;
    public /* synthetic */ Function3 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        MutableTransitionState mutableTransitionState = this.f$1;
        MutableState mutableState = this.f$2;
        ScrollState scrollState = this.f$3;
        Shape shape = this.f$4;
        long j = this.f$5;
        float f = this.f$6;
        float f2 = this.f$7;
        BorderStroke borderStroke = this.f$8;
        Function3 function3 = this.f$9;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-917492520, iIntValue, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:86)");
            }
            MenuKt.m1504DropdownMenuContentQj0Zi0g(modifier, mutableTransitionState, mutableState, scrollState, shape, j, f, f2, borderStroke, function3, composer, 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
