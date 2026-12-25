package com.android.systemui.notetask;

import com.android.systemui.R;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class LockscreenNoteTakingAvailability$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ LockscreenNoteTakingAvailability f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(this.f$0.context.getResources().getBoolean(R.bool.config_supportLegacyUnconsentedLockScreenNoteTaking));
    }
}
