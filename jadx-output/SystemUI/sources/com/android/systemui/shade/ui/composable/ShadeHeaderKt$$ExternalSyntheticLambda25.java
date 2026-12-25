package com.android.systemui.shade.ui.composable;

import android.content.Context;
import com.android.systemui.privacy.PrivacyItem;
import com.android.systemui.privacy.ui.view.ComposeOngoingPrivacyChip;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderKt$$ExternalSyntheticLambda25 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ Function1 f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        List<PrivacyItem> list = this.f$1;
        Function1 function1 = this.f$2;
        ComposeOngoingPrivacyChip composeOngoingPrivacyChip = new ComposeOngoingPrivacyChip((Context) obj, null, 0, 14, 0);
        composeOngoingPrivacyChip.setShowPrivacyText(z);
        composeOngoingPrivacyChip.getLayoutParams().height = -1;
        composeOngoingPrivacyChip.setPrivacyList(list);
        ShadeHeaderKt$PrivacyChip$1$1$view$2$1 shadeHeaderKt$PrivacyChip$1$1$view$2$1 = new ShadeHeaderKt$PrivacyChip$1$1$view$2$1();
        shadeHeaderKt$PrivacyChip$1$1$view$2$1.$onClick = function1;
        shadeHeaderKt$PrivacyChip$1$1$view$2$1.$privacyChip = composeOngoingPrivacyChip;
        VarHandle.storeStoreFence();
        composeOngoingPrivacyChip.setOnClickListener(shadeHeaderKt$PrivacyChip$1$1$view$2$1);
        return composeOngoingPrivacyChip;
    }
}
