package com.android.systemui.media.remedia.ui.compose;

import com.android.systemui.animation.Expandable;
import com.android.systemui.media.remedia.ui.viewmodel.MediaDeviceChipViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda44 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MediaKt$$ExternalSyntheticLambda44(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ((MediaDeviceChipViewModel) this.f$0).getOnClick().invoke((Expandable) this.f$1);
                return Unit.INSTANCE;
            default:
                return Integer.valueOf(((MediaUiBehavior) this.f$0).isCarouselScrollingEnabled ? ((MediaViewModel) this.f$1).getCards().size() : 1);
        }
    }
}
