package com.android.systemui.screencapture.sharescreen.largescreen.ui.compose;

import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShareContentListKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ State f$0;
    public /* synthetic */ TargetsViewModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        State state = this.f$0;
        TargetsViewModel targetsViewModel = this.f$1;
        LazyListScope lazyListScope = (LazyListScope) obj;
        List list = (List) state.getValue();
        if (list != null) {
            int size = list.size();
            ShareContentListKt$ShareContentList$lambda$8$lambda$7$lambda$6$lambda$5$$inlined$items$default$3 shareContentListKt$ShareContentList$lambda$8$lambda$7$lambda$6$lambda$5$$inlined$items$default$3 = new ShareContentListKt$ShareContentList$lambda$8$lambda$7$lambda$6$lambda$5$$inlined$items$default$3();
            shareContentListKt$ShareContentList$lambda$8$lambda$7$lambda$6$lambda$5$$inlined$items$default$3.$items = list;
            VarHandle.storeStoreFence();
            ShareContentListKt$ShareContentList$lambda$8$lambda$7$lambda$6$lambda$5$$inlined$items$default$4 shareContentListKt$ShareContentList$lambda$8$lambda$7$lambda$6$lambda$5$$inlined$items$default$4 = new ShareContentListKt$ShareContentList$lambda$8$lambda$7$lambda$6$lambda$5$$inlined$items$default$4();
            shareContentListKt$ShareContentList$lambda$8$lambda$7$lambda$6$lambda$5$$inlined$items$default$4.$items = list;
            shareContentListKt$ShareContentList$lambda$8$lambda$7$lambda$6$lambda$5$$inlined$items$default$4.$viewModel$inlined = targetsViewModel;
            VarHandle.storeStoreFence();
            lazyListScope.items(size, null, shareContentListKt$ShareContentList$lambda$8$lambda$7$lambda$6$lambda$5$$inlined$items$default$3, ComposableLambdaKt.composableLambdaInstance(802480018, true, shareContentListKt$ShareContentList$lambda$8$lambda$7$lambda$6$lambda$5$$inlined$items$default$4));
        }
        return Unit.INSTANCE;
    }
}
