package com.android.systemui.inputmethod.ui.composable;

import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ImeSwitcherMenuListKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ List f$0;
    public /* synthetic */ ImeSwitcherMenuViewModel f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ LayoutSpecs f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = this.f$0;
        ImeSwitcherMenuViewModel imeSwitcherMenuViewModel = this.f$1;
        Function0 function0 = this.f$2;
        LayoutSpecs layoutSpecs = this.f$3;
        ImeSwitcherMenuListKt$$ExternalSyntheticLambda2 imeSwitcherMenuListKt$$ExternalSyntheticLambda2 = new ImeSwitcherMenuListKt$$ExternalSyntheticLambda2();
        int size = list.size();
        ImeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$1 imeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$1 = new ImeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$1();
        imeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$1.$key = imeSwitcherMenuListKt$$ExternalSyntheticLambda2;
        imeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$1.$items = list;
        VarHandle.storeStoreFence();
        ImeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$2 imeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$2 = new ImeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$2();
        imeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$2.$items = list;
        VarHandle.storeStoreFence();
        ImeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$3 imeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$3 = new ImeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$3();
        imeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$3.$items = list;
        imeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$3.$viewModel$inlined = imeSwitcherMenuViewModel;
        imeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$3.$dismissAction$inlined = function0;
        imeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$3.$specs$inlined = layoutSpecs;
        VarHandle.storeStoreFence();
        ((LazyListScope) obj).items(size, imeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$1, imeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$2, ComposableLambdaKt.composableLambdaInstance(2039820996, true, imeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$3));
        return Unit.INSTANCE;
    }
}
