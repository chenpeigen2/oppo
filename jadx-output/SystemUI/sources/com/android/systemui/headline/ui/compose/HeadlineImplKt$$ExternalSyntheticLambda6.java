package com.android.systemui.headline.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.statusbar.pipeline.shared.ui.model.HeadlineItemImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HeadlineImplKt$$ExternalSyntheticLambda6 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ HeadlineImplKt$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.$r8$classId) {
            case 0:
                HeadlineItemImpl headlineItemImpl = (HeadlineItemImpl) this.f$0;
                ContentScope contentScope = (ContentScope) this.f$1;
                Function1 function1 = (Function1) this.f$2;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-579159523, iIntValue, -1, "com.android.systemui.headline.ui.compose.HeadlineItemScene.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HeadlineImpl.kt:192)");
                    }
                    HeadlineImplKt.HeadlineItemContents(contentScope, HeadlineTransitionsKt.m5792toStartContentElementKey83vuf1w(headlineItemImpl.mo5799getKeyZHqxNPE()), headlineItemImpl.getStartContents(), function1, null, false, composer, 0, 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                HeadlineItemImpl headlineItemImpl2 = (HeadlineItemImpl) this.f$0;
                ContentScope contentScope2 = (ContentScope) this.f$1;
                Function1 function12 = (Function1) this.f$2;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1053738206, iIntValue2, -1, "com.android.systemui.headline.ui.compose.HeadlineItemScene.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HeadlineImpl.kt:199)");
                    }
                    HeadlineImplKt.HeadlineItemContents(contentScope2, HeadlineTransitionsKt.m5790toEndContentElementKey83vuf1w(headlineItemImpl2.mo5799getKeyZHqxNPE()), headlineItemImpl2.getEndContents(), function12, null, true, composer2, 196608, 8);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
            default:
                Function2 function2 = (Function2) this.f$0;
                Function2 function22 = (Function2) this.f$1;
                Modifier modifier = (Modifier) this.f$2;
                ((Integer) obj2).getClass();
                HeadlineImplKt.HeadlinePill(RecomposeScopeImplKt.updateChangedFlags(55), (Composer) obj, modifier, function2, function22);
                break;
        }
        return Unit.INSTANCE;
    }
}
