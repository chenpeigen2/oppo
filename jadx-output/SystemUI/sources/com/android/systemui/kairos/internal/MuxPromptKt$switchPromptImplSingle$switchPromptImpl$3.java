package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.MapK;
import com.android.systemui.kairos.internal.store.SingletonMapK;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MuxPromptKt$switchPromptImplSingle$switchPromptImpl$3 implements Function2 {
    public static final MuxPromptKt$switchPromptImplSingle$switchPromptImpl$3 INSTANCE = new MuxPromptKt$switchPromptImplSingle$switchPromptImpl$3();

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return (PullNode) ((SingletonMapK) ((MapK) obj2)).getValue(Unit.INSTANCE);
    }
}
