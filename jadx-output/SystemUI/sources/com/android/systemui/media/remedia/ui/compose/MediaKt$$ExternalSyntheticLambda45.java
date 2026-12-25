package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.media.remedia.ui.viewmodel.MediaCardGutsViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaDeviceChipViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda45 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MediaKt$$ExternalSyntheticLambda45(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String defaultDescription;
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                MediaDeviceChipViewModel mediaDeviceChipViewModel = (MediaDeviceChipViewModel) obj2;
                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                CharSequence text = mediaDeviceChipViewModel.getText();
                if (text == null || (defaultDescription = text.toString()) == null) {
                    defaultDescription = mediaDeviceChipViewModel.getDefaultDescription();
                }
                SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, defaultDescription);
                break;
            case 1:
                SemanticsPropertiesKt.setStateDescription((SemanticsPropertyReceiver) obj, ((MediaNavigationViewModel.Showing) ((MediaNavigationViewModel) obj2)).getContentDescription());
                break;
            case 2:
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
                reusableGraphicsLayerScope.setShape((RoundedCornerShape) obj2);
                reusableGraphicsLayerScope.setClip(true);
                break;
            default:
                ((MediaCardGutsViewModel) obj2).getOnLongClick().invoke();
                break;
        }
        return Unit.INSTANCE;
    }
}
