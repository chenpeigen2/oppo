package com.android.systemui.communal.ui.compose;

import android.content.Context;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.R;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalTouchableSurfaceKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ CommunalViewModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = this.f$0;
        CommunalViewModel communalViewModel = this.f$1;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, context.getString(R.string.accessibility_content_description_for_communal_hub));
        String string = context.getString(R.string.accessibility_action_label_close_communal_hub);
        CommunalTouchableSurfaceKt$$ExternalSyntheticLambda3 communalTouchableSurfaceKt$$ExternalSyntheticLambda3 = new CommunalTouchableSurfaceKt$$ExternalSyntheticLambda3(0);
        communalTouchableSurfaceKt$$ExternalSyntheticLambda3.f$0 = communalViewModel;
        VarHandle.storeStoreFence();
        CustomAccessibilityAction customAccessibilityAction = new CustomAccessibilityAction(string, communalTouchableSurfaceKt$$ExternalSyntheticLambda3);
        String string2 = context.getString(R.string.accessibility_action_label_edit_widgets);
        CommunalTouchableSurfaceKt$$ExternalSyntheticLambda3 communalTouchableSurfaceKt$$ExternalSyntheticLambda32 = new CommunalTouchableSurfaceKt$$ExternalSyntheticLambda3(1);
        communalTouchableSurfaceKt$$ExternalSyntheticLambda32.f$0 = communalViewModel;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.setCustomActions(semanticsPropertyReceiver, CollectionsKt__CollectionsKt.listOf((Object[]) new CustomAccessibilityAction[]{customAccessibilityAction, new CustomAccessibilityAction(string2, communalTouchableSurfaceKt$$ExternalSyntheticLambda32)}));
        return Unit.INSTANCE;
    }
}
