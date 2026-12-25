package com.android.systemui.dream.ui.composable;

import androidx.compose.foundation.lazy.LazyListState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamSwitcherDialogKt$$ExternalSyntheticLambda14 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ LazyListState f$1;
    public /* synthetic */ float f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                BuildersKt.launch$default(this.f$0, null, null, new DreamSwitcherDialogKt$DreamCarousel$1$4$1$1$1(this.f$1, this.f$2, null), 3);
                break;
            default:
                BuildersKt.launch$default(this.f$0, null, null, new DreamSwitcherDialogKt$DreamCarousel$1$3$1$1$1(this.f$1, this.f$2, null), 3);
                break;
        }
        return Unit.INSTANCE;
    }
}
