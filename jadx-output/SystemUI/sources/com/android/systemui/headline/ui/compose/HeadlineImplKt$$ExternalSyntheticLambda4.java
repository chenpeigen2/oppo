package com.android.systemui.headline.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.headline.ui.viewmodel.HeadlineItem;
import com.android.systemui.headline.ui.viewmodel.HeadlineViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.HeadlineItemImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HeadlineImplKt$$ExternalSyntheticLambda4 implements Function3 {
    public /* synthetic */ HeadlineItemImpl f$0;
    public /* synthetic */ HeadlineItem f$1;
    public /* synthetic */ HeadlineItem f$2;
    public /* synthetic */ HeadlineViewModel f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HeadlineItemImpl headlineItemImpl = this.f$0;
        HeadlineItem headlineItem = this.f$1;
        HeadlineItem headlineItem2 = this.f$2;
        HeadlineViewModel headlineViewModel = this.f$3;
        ContentScope contentScope = (ContentScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(contentScope) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1416228269, iIntValue, -1, "com.android.systemui.headline.ui.compose.Headline.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HeadlineImpl.kt:123)");
            }
            boolean zChangedInstance = composer.changedInstance(headlineViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                HeadlineImplKt$Headline$1$2$1$1$1$1$1 headlineImplKt$Headline$1$2$1$1$1$1$1 = new HeadlineImplKt$Headline$1$2$1$1$1$1$1(1, headlineViewModel, HeadlineViewModel.class, "onItemClicked", "onItemClicked(Lcom/android/systemui/headline/ui/viewmodel/HeadlineItem;)V", 0);
                composer.updateRememberedValue(headlineImplKt$Headline$1$2$1$1$1$1$1);
                objRememberedValue = headlineImplKt$Headline$1$2$1$1$1$1$1;
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(headlineViewModel);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new HeadlineImplKt$Headline$1$2$1$1$1$2$1(1, headlineViewModel, HeadlineViewModel.class, "iconView", "iconView(Ljava/lang/String;)Landroid/widget/ImageView;", 0);
                composer.updateRememberedValue(objRememberedValue2);
            }
            HeadlineImplKt.HeadlineItemScene(contentScope, headlineItemImpl, headlineItem, headlineItem2, function1, (Function1) objRememberedValue2, null, composer, iIntValue & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
