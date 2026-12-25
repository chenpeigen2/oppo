package com.android.compose.animation.scene.content;

import androidx.lifecycle.Lifecycle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class Content$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ RestrictedLifecycleOwner f$0;
    public /* synthetic */ Lifecycle.State f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.setMaxLifecycleState(this.f$1);
        return Unit.INSTANCE;
    }
}
