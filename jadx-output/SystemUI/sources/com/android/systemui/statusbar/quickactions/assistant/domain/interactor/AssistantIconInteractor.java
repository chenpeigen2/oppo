package com.android.systemui.statusbar.quickactions.assistant.domain.interactor;

import android.content.Context;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface AssistantIconInteractor {
    StateFlow getAssistantIconSharedModel();

    void startAssistant(Context context);
}
