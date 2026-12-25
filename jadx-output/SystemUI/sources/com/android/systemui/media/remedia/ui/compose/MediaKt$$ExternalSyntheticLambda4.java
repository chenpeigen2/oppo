package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaViewModel$cards$2$1$1 f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$1 = this.f$0;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        switch (i) {
            case 0:
                SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, mediaViewModel$cards$2$1$1.getContentDescription());
                break;
            default:
                SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, mediaViewModel$cards$2$1$1.getContentDescription());
                break;
        }
        return Unit.INSTANCE;
    }
}
