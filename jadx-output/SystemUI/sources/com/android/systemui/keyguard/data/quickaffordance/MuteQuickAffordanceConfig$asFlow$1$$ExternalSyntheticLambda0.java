package com.android.systemui.keyguard.data.quickaffordance;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MuteQuickAffordanceConfig$asFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ LiveData f$0;
    public /* synthetic */ Observer f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.removeObserver(this.f$1);
        return Unit.INSTANCE;
    }
}
