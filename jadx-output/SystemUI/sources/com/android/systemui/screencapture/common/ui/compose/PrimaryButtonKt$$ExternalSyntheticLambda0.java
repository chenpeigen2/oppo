package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PrimaryButtonKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        String str2 = this.f$1;
        String str3 = this.f$2;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        if (str == null) {
            str = str2;
        }
        SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, str);
        if (str3 != null) {
            SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver, str3);
        }
        return Unit.INSTANCE;
    }
}
