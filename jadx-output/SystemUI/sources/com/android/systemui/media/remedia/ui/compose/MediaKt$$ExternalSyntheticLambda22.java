package com.android.systemui.media.remedia.ui.compose;

import com.android.systemui.media.remedia.ui.viewmodel.MediaCardGutsViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaSettingsButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda22 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((MediaCardGutsViewModel) obj).getSettingsButton().getOnClick().invoke();
                break;
            default:
                ((MediaSettingsButtonViewModel) obj).getOnClick().invoke();
                break;
        }
        return Unit.INSTANCE;
    }
}
