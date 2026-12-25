package com.android.systemui.communal.ui.compose;

import android.widget.RemoteViews;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda10 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ BaseCommunalViewModel f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ CommunalAppWidgetSection f$2;
    public /* synthetic */ RemoteViews.InteractionHandler f$3;
    public /* synthetic */ SystemUIDialogFactory f$4;
    public /* synthetic */ WidgetConfigurator f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ Function0 f$7;
    public /* synthetic */ ContentScope f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        BaseCommunalViewModel baseCommunalViewModel = this.f$1;
        CommunalAppWidgetSection communalAppWidgetSection = this.f$2;
        RemoteViews.InteractionHandler interactionHandler = this.f$3;
        SystemUIDialogFactory systemUIDialogFactory = this.f$4;
        WidgetConfigurator widgetConfigurator = this.f$5;
        Function0 function0 = this.f$6;
        Function0 function02 = this.f$7;
        ContentScope contentScope = this.f$8;
        int i = this.f$9;
        int i2 = this.f$10;
        ((Integer) obj2).intValue();
        CommunalHubKt.CommunalHub(modifier, baseCommunalViewModel, communalAppWidgetSection, interactionHandler, systemUIDialogFactory, widgetConfigurator, function0, function02, contentScope, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
