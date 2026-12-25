package com.android.systemui.dream.ui.composable;

import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamSwitcherDialogKt$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ List f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = this.f$0;
        Function1 function1 = this.f$1;
        Function0 function0 = this.f$2;
        LazyListScope lazyListScope = (LazyListScope) obj;
        DreamSwitcherDialogKt$$ExternalSyntheticLambda1 dreamSwitcherDialogKt$$ExternalSyntheticLambda1 = new DreamSwitcherDialogKt$$ExternalSyntheticLambda1(1);
        int size = list.size();
        DreamSwitcherDialogKt$DreamCarousel$lambda$42$lambda$27$lambda$26$$inlined$items$default$2 dreamSwitcherDialogKt$DreamCarousel$lambda$42$lambda$27$lambda$26$$inlined$items$default$2 = new DreamSwitcherDialogKt$DreamCarousel$lambda$42$lambda$27$lambda$26$$inlined$items$default$2();
        dreamSwitcherDialogKt$DreamCarousel$lambda$42$lambda$27$lambda$26$$inlined$items$default$2.$key = dreamSwitcherDialogKt$$ExternalSyntheticLambda1;
        dreamSwitcherDialogKt$DreamCarousel$lambda$42$lambda$27$lambda$26$$inlined$items$default$2.$items = list;
        VarHandle.storeStoreFence();
        DreamSwitcherDialogKt$DreamCarousel$lambda$42$lambda$27$lambda$26$$inlined$items$default$3 dreamSwitcherDialogKt$DreamCarousel$lambda$42$lambda$27$lambda$26$$inlined$items$default$3 = new DreamSwitcherDialogKt$DreamCarousel$lambda$42$lambda$27$lambda$26$$inlined$items$default$3();
        dreamSwitcherDialogKt$DreamCarousel$lambda$42$lambda$27$lambda$26$$inlined$items$default$3.$items = list;
        VarHandle.storeStoreFence();
        DreamSwitcherDialogKt$DreamCarousel$lambda$42$lambda$27$lambda$26$$inlined$items$default$4 dreamSwitcherDialogKt$DreamCarousel$lambda$42$lambda$27$lambda$26$$inlined$items$default$4 = new DreamSwitcherDialogKt$DreamCarousel$lambda$42$lambda$27$lambda$26$$inlined$items$default$4();
        dreamSwitcherDialogKt$DreamCarousel$lambda$42$lambda$27$lambda$26$$inlined$items$default$4.$items = list;
        dreamSwitcherDialogKt$DreamCarousel$lambda$42$lambda$27$lambda$26$$inlined$items$default$4.$onDreamSelected$inlined = function1;
        VarHandle.storeStoreFence();
        lazyListScope.items(size, dreamSwitcherDialogKt$DreamCarousel$lambda$42$lambda$27$lambda$26$$inlined$items$default$2, dreamSwitcherDialogKt$DreamCarousel$lambda$42$lambda$27$lambda$26$$inlined$items$default$3, ComposableLambdaKt.composableLambdaInstance(802480018, true, dreamSwitcherDialogKt$DreamCarousel$lambda$42$lambda$27$lambda$26$$inlined$items$default$4));
        DreamSwitcherDialogKt$$ExternalSyntheticLambda16 dreamSwitcherDialogKt$$ExternalSyntheticLambda16 = new DreamSwitcherDialogKt$$ExternalSyntheticLambda16();
        dreamSwitcherDialogKt$$ExternalSyntheticLambda16.f$0 = function0;
        VarHandle.storeStoreFence();
        LazyListScope.item$default(lazyListScope, "open_settings", ComposableLambdaKt.composableLambdaInstance(-1763196364, true, dreamSwitcherDialogKt$$ExternalSyntheticLambda16), 2);
        return Unit.INSTANCE;
    }
}
