package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.communal.shared.model.CommunalBackgroundType;
import com.android.systemui.communal.ui.compose.extensions.ModifierExtKt;
import com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.systemui.communal.util.CommunalColors;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalContainerKt$$ExternalSyntheticLambda12 implements Function3 {
    public /* synthetic */ CommunalViewModel f$0;
    public /* synthetic */ CommunalColors f$1;
    public /* synthetic */ CommunalContent f$2;
    public /* synthetic */ AmbientStatusBarSection f$3;
    public /* synthetic */ State f$4;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CommunalViewModel communalViewModel = this.f$0;
        CommunalColors communalColors = this.f$1;
        CommunalContent communalContent = this.f$2;
        AmbientStatusBarSection ambientStatusBarSection = this.f$3;
        State state = this.f$4;
        ContentScope contentScope = (ContentScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(contentScope) ? 4 : 2;
        }
        int i = iIntValue;
        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-755561403, i, -1, "com.android.systemui.communal.ui.compose.CommunalContainer.<anonymous>.<anonymous>.<anonymous> (CommunalContainer.kt:312)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(communalViewModel.getTouchesAllowed(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            CommunalContainerKt.CommunalScene(contentScope, (CommunalBackgroundType) state.getValue(), communalColors, communalContent, ambientStatusBarSection, communalViewModel, null, composer, i & 14, 32);
            BoxKt.Box(ModifierExtKt.allowGestures(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), ((Boolean) stateCollectAsStateWithLifecycle.getValue()).booleanValue()), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
