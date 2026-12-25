package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RecordDetailsSettingsKt$$ExternalSyntheticLambda15 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        String str = this.f$1;
        String str2 = this.f$2;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        if (z) {
            SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, str);
        } else {
            str2.getClass();
            SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, str + ". " + str2);
            SemanticsPropertiesKt.disabled(semanticsPropertyReceiver);
        }
        return Unit.INSTANCE;
    }
}
