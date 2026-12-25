package com.android.systemui.personalcontext.attribution;

import android.content.Context;
import android.service.personalcontext.insight.interaction.AttributionDetails;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AttributionDialogComposableKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                SemanticsPropertiesKt.setContentDescription((SemanticsPropertyReceiver) obj, ((Context) obj2).getString(R.string.ace_attribution_settings_button_accessibility_description));
                break;
            case 1:
                SemanticsPropertiesKt.setContentDescription((SemanticsPropertyReceiver) obj, ((Context) obj2).getString(R.string.ace_attribution_thumbs_up_button_accessibility_description));
                break;
            case 2:
                SemanticsPropertiesKt.setContentDescription((SemanticsPropertyReceiver) obj, ((Context) obj2).getString(R.string.ace_attribution_thumbs_down_button_accessibility_description));
                break;
            default:
                SemanticsPropertiesKt.setContentDescription((SemanticsPropertyReceiver) obj, String.valueOf(((AttributionDetails.AttributionLine) obj2).getContentDescription()));
                break;
        }
        return Unit.INSTANCE;
    }
}
