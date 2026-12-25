package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RecordDetailsAppSelectorKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ String f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        int i2 = this.f$1;
        String str = this.f$2;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        SemanticsPropertiesKt.setFocused(semanticsPropertyReceiver, i == i2);
        SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, str);
        return Unit.INSTANCE;
    }
}
