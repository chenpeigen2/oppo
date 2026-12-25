package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.SingletonMapK;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MuxPromptKt$switchPromptImplSingle$switchPromptImpl$1 implements Function1 {
    public /* synthetic */ Object $getStorage;
    public final /* synthetic */ int $r8$classId = 0;

    public MuxPromptKt$switchPromptImplSingle$switchPromptImpl$1(EventsImpl eventsImpl) {
        this.$getStorage = eventsImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return new SingletonMapK(((Function1) this.$getStorage).invoke((EvalScope) obj));
            default:
                return (EventsImpl) this.$getStorage;
        }
    }

    public /* synthetic */ MuxPromptKt$switchPromptImplSingle$switchPromptImpl$1() {
    }
}
