package com.android.systemui.shade.ui.composable;

import com.android.systemui.privacy.AbstractOngoingPrivacyChip;
import com.android.systemui.privacy.PrivacyItem;
import com.android.systemui.privacy.ui.view.ComposeOngoingPrivacyChip;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderKt$$ExternalSyntheticLambda26 implements Function1 {
    public /* synthetic */ List f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List<PrivacyItem> list = this.f$0;
        boolean z = this.f$1;
        AbstractOngoingPrivacyChip abstractOngoingPrivacyChip = (AbstractOngoingPrivacyChip) obj;
        abstractOngoingPrivacyChip.setPrivacyList(list);
        ((ComposeOngoingPrivacyChip) abstractOngoingPrivacyChip).setShowPrivacyText(z);
        return Unit.INSTANCE;
    }
}
