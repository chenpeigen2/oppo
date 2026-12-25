package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.DemuxLifecycleState;
import com.android.systemui.kairos.internal.store.HashMapK;
import com.android.systemui.kairos.internal.store.MapHolderK;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class DemuxKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.DemuxKt$demuxImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function3 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            ((Number) obj3).intValue();
            return new MapHolderK(MapHolderK.m5858constructorimpl((Map) obj2));
        }
    }

    public static final <K, A> DemuxImpl demuxImpl(NameData nameData, Function1 function1, Integer num) {
        NameData fullNameTag;
        String[] strArr = {"toMapHolder"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return new DemuxImpl(nameData, new DemuxLifecycle(nameData, new DemuxLifecycleState.Inactive(new DemuxActivator(nameData, num, new PullNodesKt$cached$$inlined$EventsImplCheap$1(function1, fullNameTag, AnonymousClass1.INSTANCE), new HashMapK.Factory()))));
    }
}
