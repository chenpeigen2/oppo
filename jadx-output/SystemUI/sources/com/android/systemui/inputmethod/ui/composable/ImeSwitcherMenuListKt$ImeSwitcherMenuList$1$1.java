package com.android.systemui.inputmethod.ui.composable;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ImeSwitcherMenuListKt$ImeSwitcherMenuList$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<ImeSwitcherMenuViewModel.MenuItem> $items;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ ImeSwitcherMenuViewModel $viewModel;
    int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImeSwitcherMenuListKt$ImeSwitcherMenuList$1$1(ImeSwitcherMenuViewModel imeSwitcherMenuViewModel, List list, LazyListState lazyListState, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = imeSwitcherMenuViewModel;
        this.$items = list;
        this.$listState = lazyListState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ImeSwitcherMenuListKt$ImeSwitcherMenuList$1$1(this.$viewModel, this.$items, this.$listState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImeSwitcherMenuListKt$ImeSwitcherMenuList$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int intValue = ((SnapshotMutableIntStateImpl) this.$viewModel.getSelectedIndex()).getIntValue();
            if (intValue != -1 && intValue < this.$items.size()) {
                LazyListState lazyListState = this.$listState;
                this.I$0 = intValue;
                this.label = 1;
                LazyListState.Companion companion = LazyListState.Companion;
                if (lazyListState.scrollToItem(intValue, 0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
