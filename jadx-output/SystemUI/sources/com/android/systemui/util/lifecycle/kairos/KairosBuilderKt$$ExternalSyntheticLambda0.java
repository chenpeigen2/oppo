package com.android.systemui.util.lifecycle.kairos;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.EffectScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class KairosBuilderKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CompletableDeferred f$0;

    public /* synthetic */ KairosBuilderKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        CompletableDeferred completableDeferred = this.f$0;
        switch (i) {
            case 0:
                KairosBuilderKt$$ExternalSyntheticLambda0 kairosBuilderKt$$ExternalSyntheticLambda0 = new KairosBuilderKt$$ExternalSyntheticLambda0(4);
                kairosBuilderKt$$ExternalSyntheticLambda0.f$0 = completableDeferred;
                VarHandle.storeStoreFence();
                BuildScopeKt.effect$default((BuildScope) obj, null, kairosBuilderKt$$ExternalSyntheticLambda0, 3);
                break;
            case 1:
                KairosBuilderKt$$ExternalSyntheticLambda0 kairosBuilderKt$$ExternalSyntheticLambda02 = new KairosBuilderKt$$ExternalSyntheticLambda0(6);
                kairosBuilderKt$$ExternalSyntheticLambda02.f$0 = completableDeferred;
                VarHandle.storeStoreFence();
                BuildScopeKt.effect$default((BuildScope) obj, null, kairosBuilderKt$$ExternalSyntheticLambda02, 3);
                break;
            case 2:
                KairosBuilderKt$$ExternalSyntheticLambda0 kairosBuilderKt$$ExternalSyntheticLambda03 = new KairosBuilderKt$$ExternalSyntheticLambda0(5);
                kairosBuilderKt$$ExternalSyntheticLambda03.f$0 = completableDeferred;
                VarHandle.storeStoreFence();
                BuildScopeKt.effect$default((BuildScope) obj, null, kairosBuilderKt$$ExternalSyntheticLambda03, 3);
                break;
            case 3:
                KairosBuilderKt$$ExternalSyntheticLambda0 kairosBuilderKt$$ExternalSyntheticLambda04 = new KairosBuilderKt$$ExternalSyntheticLambda0(7);
                kairosBuilderKt$$ExternalSyntheticLambda04.f$0 = completableDeferred;
                VarHandle.storeStoreFence();
                BuildScopeKt.effect$default((BuildScope) obj, null, kairosBuilderKt$$ExternalSyntheticLambda04, 3);
                break;
            case 4:
                ((CompletableDeferredImpl) completableDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(((EffectScope) obj).getKairosNetwork());
                break;
            case 5:
                ((CompletableDeferredImpl) completableDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(((EffectScope) obj).getKairosNetwork());
                break;
            case 6:
                ((CompletableDeferredImpl) completableDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(((EffectScope) obj).getKairosNetwork());
                break;
            default:
                ((CompletableDeferredImpl) completableDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(((EffectScope) obj).getKairosNetwork());
                break;
        }
        return Unit.INSTANCE;
    }
}
