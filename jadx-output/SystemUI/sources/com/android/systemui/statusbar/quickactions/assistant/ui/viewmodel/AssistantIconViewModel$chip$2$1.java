package com.android.systemui.statusbar.quickactions.assistant.ui.viewmodel;

import android.content.Context;
import com.android.systemui.statusbar.quickactions.assistant.domain.interactor.AssistantIconInteractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AssistantIconViewModel$chip$2$1 implements Function1 {
    public /* synthetic */ AssistantIconInteractor $assistantIconInteractor;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = (Context) obj;
        if (context != null) {
            this.$assistantIconInteractor.startAssistant(context);
        }
        return Unit.INSTANCE;
    }
}
