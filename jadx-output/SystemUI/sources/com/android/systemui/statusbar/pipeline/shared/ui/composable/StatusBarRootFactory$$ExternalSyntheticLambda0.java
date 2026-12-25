package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class StatusBarRootFactory$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ViewGroup f$0;
    public /* synthetic */ StatusBarRootFactory f$1;
    public /* synthetic */ Function1 f$2;

    public /* synthetic */ StatusBarRootFactory$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ViewGroup viewGroup = this.f$0;
                StatusBarRootFactory statusBarRootFactory = this.f$1;
                Function1 function1 = this.f$2;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = 1;
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2143652422, iIntValue, -1, "com.android.systemui.statusbar.pipeline.shared.ui.composable.StatusBarRootFactory.create.<anonymous>.<anonymous> (StatusBarRoot.kt:166)");
                    }
                    StatusBarRootFactory$$ExternalSyntheticLambda0 statusBarRootFactory$$ExternalSyntheticLambda0 = new StatusBarRootFactory$$ExternalSyntheticLambda0(i);
                    statusBarRootFactory$$ExternalSyntheticLambda0.f$0 = viewGroup;
                    statusBarRootFactory$$ExternalSyntheticLambda0.f$1 = statusBarRootFactory;
                    statusBarRootFactory$$ExternalSyntheticLambda0.f$2 = function1;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(674910212, true, statusBarRootFactory$$ExternalSyntheticLambda0, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                return StatusBarRootFactory.$r8$lambda$z1WiOS5vwT_BaHDZyXahRmpuXR0(this.f$0, this.f$1, this.f$2, (Composer) obj, ((Integer) obj2).intValue());
        }
    }
}
