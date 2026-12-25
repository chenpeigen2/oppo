package com.android.systemui.statusbar.quickactions.av.ui.compose;

import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.AvControlsPanelContentViewModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonViewModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AvControlsPanelContentKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ((AvControlsPanelContentViewModel.Factory) this.f$0).create((Function1) this.f$1);
            case 1:
                BuildersKt.launch$default((CoroutineScope) this.f$0, null, null, new AvControlsPanelContentKt$SectionButton$1$1$1((ButtonViewModel) this.f$1, null), 3);
                return Unit.INSTANCE;
            default:
                return ((SensorActivityViewModel.Factory) this.f$0).create((Function1) this.f$1);
        }
    }
}
