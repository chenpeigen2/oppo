package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.EventsLoop;
import com.android.systemui.kairos.internal.MuxDeferredKt;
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
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class StateScopeImplKt {
    public static final Events nextOnlyUnsafe(Events events, NameData nameData) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        if (events == EventsKt.getEmptyEvents()) {
            return events;
        }
        EventsLoop eventsLoop = new EventsLoop();
        String[] strArr = {"switchOff"};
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
        Events eventsMapCheap = EventsKt.mapCheap(eventsLoop, fullNameTag, new StateScopeImplKt$$ExternalSyntheticLambda1());
        String[] strArr2 = {"patches"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        StateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1 stateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1 = new StateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1(1);
        stateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1.$nameData$inlined = fullNameTag2;
        stateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1.$turnOn$inlined = eventsMapCheap;
        VarHandle.storeStoreFence();
        StateScopeImplKt$nextOnlyUnsafe$lambda$3$$inlined$switchDeferredImplSingle$2 stateScopeImplKt$nextOnlyUnsafe$lambda$3$$inlined$switchDeferredImplSingle$2 = new StateScopeImplKt$nextOnlyUnsafe$lambda$3$$inlined$switchDeferredImplSingle$2();
        stateScopeImplKt$nextOnlyUnsafe$lambda$3$$inlined$switchDeferredImplSingle$2.$this_nextOnlyUnsafe$inlined = events;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(nameData, stateScopeImplKt$nextOnlyUnsafe$lambda$3$$inlined$switchDeferredImplSingle$2, new MuxDeferredKt.AnonymousClass7(stateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1), SingletonMapK.Factory.INSTANCE, MuxDeferredKt.AnonymousClass9.INSTANCE$2);
        String[] strArr3 = {"getResult"};
        if (!z) {
            fullNameTag3 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag3 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        eventsLoop.setLoopback(new EventsInit(new Init(nameData, new InitKt$constInit$1(new MuxDeferredKt$switchDeferredImplSingle$$inlined$mapImpl$1(eventsImplSwitchDeferredImpl, fullNameTag3)))));
        return eventsLoop;
    }

    public static final <A> Events skipNextUnsafe(Events events, NameData nameData) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        if (Intrinsics.areEqual(events, EventsKt.getEmptyEvents())) {
            return events;
        }
        String[] strArr = {"onlyOne"};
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
        Events eventsNextOnlyUnsafe = nextOnlyUnsafe(events, fullNameTag);
        String[] strArr2 = {"turnOn"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        StateScopeImplKt$$ExternalSyntheticLambda0 stateScopeImplKt$$ExternalSyntheticLambda0 = new StateScopeImplKt$$ExternalSyntheticLambda0();
        stateScopeImplKt$$ExternalSyntheticLambda0.f$0 = events;
        VarHandle.storeStoreFence();
        StateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1 stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1 = new StateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1(0);
        stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1.$nameData$inlined = fullNameTag2;
        stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1.$transform$inlined = stateScopeImplKt$$ExternalSyntheticLambda0;
        stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1.$onlyOne$inlined = eventsNextOnlyUnsafe;
        VarHandle.storeStoreFence();
        String[] strArr3 = {"patches"};
        if (!z) {
            fullNameTag3 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag3 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        StateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1 stateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1 = new StateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1(0);
        stateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1.$nameData$inlined = fullNameTag3;
        stateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1.$turnOn$inlined = stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(nameData, new StateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$2(), new MuxDeferredKt.AnonymousClass7(stateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1), SingletonMapK.Factory.INSTANCE, MuxDeferredKt.AnonymousClass9.INSTANCE$2);
        String[] strArr4 = {"getResult"};
        if (!z) {
            fullNameTag4 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag4 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr4, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(new MuxDeferredKt$switchDeferredImplSingle$$inlined$mapImpl$1(eventsImplSwitchDeferredImpl, fullNameTag4))));
    }
}
