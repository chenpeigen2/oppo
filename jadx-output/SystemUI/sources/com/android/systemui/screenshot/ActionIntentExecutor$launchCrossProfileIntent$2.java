package com.android.systemui.screenshot;

import android.content.Intent;
import android.os.Bundle;
import com.android.internal.infra.ServiceConnector;
import kotlin.Unit;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ActionIntentExecutor$launchCrossProfileIntent$2 implements ServiceConnector.VoidJob {
    public /* synthetic */ Bundle $bundle;
    public /* synthetic */ CompletableDeferred $completion;
    public /* synthetic */ Intent $intent;

    public final void runNoResult(Object obj) {
        this.$intent.collectExtraIntentKeys();
        ((ICrossProfileService) obj).launchIntent(this.$intent, this.$bundle);
        ((CompletableDeferredImpl) this.$completion).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Unit.INSTANCE);
    }
}
