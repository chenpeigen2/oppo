package com.android.personalcontext.ace.visualizer.templates.call;

import android.util.Log;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CallGeneralCardsContainerKt$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                SemanticsPropertiesKt.m4091setRolekuIjeqM((SemanticsPropertyReceiver) obj, Role.Companion.m4074getButtono7Vup1c());
                break;
            default:
                Log.e("CallGeneralCardsContainer", "[CallEmbedded] #CallGeneralCardContainer Failed to report InsightEvent: 1", (Exception) obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
