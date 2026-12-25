package com.android.personalcontext.ace.visualizer.templates.call;

import android.app.RemoteAction;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.PainterResources_androidKt;
import com.android.systemui.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CallDetailedCardContainerKt$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ CallDetailedCardContainerKt$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                CallDetailedCardContainerKt.CardRow((CallVisualizerRow) obj3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            case 1:
                String str = (String) obj3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(251421165, iIntValue, -1, "com.android.personalcontext.ace.visualizer.templates.call.SourceNavigationButton.<anonymous> (CallDetailedCardContainer.kt:181)");
                    }
                    IconKt.m1371Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.gs_open_in_new_vd_theme_24, composer, 0), str, SizeKt.m504size3ABfNKs(Modifier.Companion, CallWidgetConstants.INSTANCE.m5305getIconSizeLargeD9Ej5fM()), MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1185getSecondary0d7_KjU(), composer, 392, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                CallDetailedCardContainerKt.SourceNavigationButton((RemoteAction) obj3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
        }
        return Unit.INSTANCE;
    }
}
