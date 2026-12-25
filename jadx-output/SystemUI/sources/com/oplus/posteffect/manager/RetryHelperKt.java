package com.oplus.posteffect.manager;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class RetryHelperKt {
    private static final String TAG = "RetryHelper";

    public static final Function2 newRatioRetryDelayProvider(final long j, final int i, final long j2) {
        return new Function2() { // from class: com.oplus.posteffect.manager.RetryHelperKt.newRatioRetryDelayProvider.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final Long invoke(long j3, int i2) {
                return Long.valueOf(i2 == 0 ? j : Math.min(j3 * i, j2));
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Number) obj).longValue(), ((Number) obj2).intValue());
            }
        };
    }
}
