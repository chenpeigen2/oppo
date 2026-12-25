package com.android.systemui.communal.ui.compose;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.RemoteViews;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.widgets.SmartspaceAppWidgetHostView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ CommunalHubKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                BaseCommunalViewModel baseCommunalViewModel = (BaseCommunalViewModel) obj2;
                baseCommunalViewModel.getMediaHost().getHostView().setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                return baseCommunalViewModel.getMediaHost().getHostView();
            case 1:
                ((ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj)).setAlpha(((Number) ((State) obj2).getValue()).floatValue());
                return Unit.INSTANCE;
            case 2:
                ((Function1) obj2).invoke((LayoutCoordinates) obj);
                return Unit.INSTANCE;
            case 3:
                RemoteViews.InteractionHandler interactionHandler = (RemoteViews.InteractionHandler) obj2;
                SmartspaceAppWidgetHostView smartspaceAppWidgetHostView = new SmartspaceAppWidgetHostView((Context) obj);
                if (interactionHandler != null) {
                    smartspaceAppWidgetHostView.setInteractionHandler(interactionHandler);
                }
                return smartspaceAppWidgetHostView;
            default:
                ((SmartspaceAppWidgetHostView) obj).updateAppWidget(((CommunalContentModel.Smartspace) obj2).getRemoteViews());
                return Unit.INSTANCE;
        }
    }
}
