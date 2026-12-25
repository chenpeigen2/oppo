package com.android.systemui.education.ui.view;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.android.systemui.education.ui.viewmodel.ContextualEduToastViewModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ContextualEduUiCoordinator$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ AccessibilityManager f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new ContextualEduDialog(this.f$0, (ContextualEduToastViewModel) obj, this.f$1);
    }
}
