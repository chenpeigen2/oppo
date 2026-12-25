package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.MuxLifecycleState;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.internal.store.SingletonMapK;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class MuxPromptKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.MuxPromptKt$switchPromptImplSingle$2, reason: invalid class name */
    public final class AnonymousClass2 implements Function3 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2(0);
        public static final AnonymousClass2 INSTANCE$1 = new AnonymousClass2(1);
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            switch (this.$r8$classId) {
                case 0:
                    return ((PullNode) obj2).getPushEvent(((Number) obj3).intValue(), (EvalScope) obj);
                default:
                    ((Number) obj3).intValue();
                    return new SingletonMapK((EventsImpl) obj2);
            }
        }
    }

    public static final <W, K, V, R> EventsImpl switchPromptImpl(NameData nameData, Function1 function1, Function1 function12, MutableMapK.Factory factory, Function2 function2) {
        return new MuxLifecycle(new MuxLifecycleState.Inactive(new MuxPromptActivator(nameData, function1, factory, function12, function2)));
    }

    public static final <A> EventsImpl switchPromptImplSingle(NameData nameData, Function1 function1, Function1 function12) {
        NameData fullNameTag;
        String[] strArr = {"patches"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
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
        PullNodesKt$cached$$inlined$EventsImplCheap$1 pullNodesKt$cached$$inlined$EventsImplCheap$1 = new PullNodesKt$cached$$inlined$EventsImplCheap$1(function12, fullNameTag, AnonymousClass2.INSTANCE$1);
        MuxPromptKt$switchPromptImplSingle$switchPromptImpl$1 muxPromptKt$switchPromptImplSingle$switchPromptImpl$1 = new MuxPromptKt$switchPromptImplSingle$switchPromptImpl$1();
        muxPromptKt$switchPromptImplSingle$switchPromptImpl$1.$getStorage = function1;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchPromptImpl = switchPromptImpl(nameData, muxPromptKt$switchPromptImplSingle$switchPromptImpl$1, new MuxPromptKt$switchPromptImplSingle$switchPromptImpl$1(pullNodesKt$cached$$inlined$EventsImplCheap$1), SingletonMapK.Factory.INSTANCE, MuxPromptKt$switchPromptImplSingle$switchPromptImpl$3.INSTANCE);
        String[] strArr2 = {"getResult"};
        if (!z) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return new MuxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1(eventsImplSwitchPromptImpl, nameData);
    }
}
