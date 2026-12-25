package com.android.systemui.statusbar.quickactions.av.ui.compose;

import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AvControlsPanelContentKt$$ExternalSyntheticLambda21 implements Function1 {
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ ButtonViewModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CoroutineScope coroutineScope = this.f$0;
        ButtonViewModel buttonViewModel = this.f$1;
        ((Boolean) obj).getClass();
        BuildersKt.launch$default(coroutineScope, null, null, new AvControlsPanelContentKt$SimpleButton$1$1$1$1(buttonViewModel, null), 3);
        return Unit.INSTANCE;
    }
}
