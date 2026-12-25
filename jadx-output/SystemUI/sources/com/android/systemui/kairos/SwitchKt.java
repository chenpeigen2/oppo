package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.InitKt$constInit$1;
import com.android.systemui.kairos.internal.MuxDeferredKt;
import com.android.systemui.kairos.internal.MuxDeferredKt$switchDeferredImplSingle$$inlined$mapImpl$1;
import com.android.systemui.kairos.internal.MuxPromptKt;
import com.android.systemui.kairos.internal.MuxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1;
import com.android.systemui.kairos.internal.MuxPromptKt$switchPromptImplSingle$switchPromptImpl$1;
import com.android.systemui.kairos.internal.MuxPromptKt$switchPromptImplSingle$switchPromptImpl$3;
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

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SwitchKt {
    public static final <A> Events switchEvents(State state, NameData nameData) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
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
        int i = 0;
        SwitchKt$$ExternalSyntheticLambda0 switchKt$$ExternalSyntheticLambda0 = new SwitchKt$$ExternalSyntheticLambda0(i);
        SwitchKt$switchEvents$$inlined$mapImpl$1 switchKt$switchEvents$$inlined$mapImpl$1 = new SwitchKt$switchEvents$$inlined$mapImpl$1(i);
        switchKt$switchEvents$$inlined$mapImpl$1.$nameData$inlined = fullNameTag;
        switchKt$switchEvents$$inlined$mapImpl$1.$transform$inlined = switchKt$$ExternalSyntheticLambda0;
        switchKt$switchEvents$$inlined$mapImpl$1.$this_switchEvents$inlined = state;
        VarHandle.storeStoreFence();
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
        SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$1 switchKt$switchEvents$$inlined$switchDeferredImplSingle$1 = new SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$1(i);
        switchKt$switchEvents$$inlined$switchDeferredImplSingle$1.$nameData$inlined = fullNameTag2;
        switchKt$switchEvents$$inlined$switchDeferredImplSingle$1.$patches$inlined = switchKt$switchEvents$$inlined$mapImpl$1;
        VarHandle.storeStoreFence();
        SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$2 switchKt$switchEvents$$inlined$switchDeferredImplSingle$2 = new SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$2(i);
        switchKt$switchEvents$$inlined$switchDeferredImplSingle$2.$this_switchEvents$inlined = state;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(nameData, switchKt$switchEvents$$inlined$switchDeferredImplSingle$2, new MuxDeferredKt.AnonymousClass7(switchKt$switchEvents$$inlined$switchDeferredImplSingle$1), SingletonMapK.Factory.INSTANCE, MuxDeferredKt.AnonymousClass9.INSTANCE$2);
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
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(new MuxDeferredKt$switchDeferredImplSingle$$inlined$mapImpl$1(eventsImplSwitchDeferredImpl, fullNameTag3))));
    }

    public static final <A> Events switchEventsPromptly(State state, NameData nameData) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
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
        int i = 1;
        SwitchKt$$ExternalSyntheticLambda0 switchKt$$ExternalSyntheticLambda0 = new SwitchKt$$ExternalSyntheticLambda0(i);
        SwitchKt$switchEvents$$inlined$mapImpl$1 switchKt$switchEvents$$inlined$mapImpl$1 = new SwitchKt$switchEvents$$inlined$mapImpl$1(i);
        switchKt$switchEvents$$inlined$mapImpl$1.$nameData$inlined = fullNameTag;
        switchKt$switchEvents$$inlined$mapImpl$1.$transform$inlined = switchKt$$ExternalSyntheticLambda0;
        switchKt$switchEvents$$inlined$mapImpl$1.$this_switchEvents$inlined = state;
        VarHandle.storeStoreFence();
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
        SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$1 switchKt$switchEvents$$inlined$switchDeferredImplSingle$1 = new SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$1(i);
        switchKt$switchEvents$$inlined$switchDeferredImplSingle$1.$nameData$inlined = fullNameTag2;
        switchKt$switchEvents$$inlined$switchDeferredImplSingle$1.$patches$inlined = switchKt$switchEvents$$inlined$mapImpl$1;
        VarHandle.storeStoreFence();
        SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$2 switchKt$switchEvents$$inlined$switchDeferredImplSingle$2 = new SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$2(i);
        switchKt$switchEvents$$inlined$switchDeferredImplSingle$2.$this_switchEvents$inlined = state;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchPromptImpl = MuxPromptKt.switchPromptImpl(nameData, switchKt$switchEvents$$inlined$switchDeferredImplSingle$2, new MuxPromptKt$switchPromptImplSingle$switchPromptImpl$1(switchKt$switchEvents$$inlined$switchDeferredImplSingle$1), SingletonMapK.Factory.INSTANCE, MuxPromptKt$switchPromptImplSingle$switchPromptImpl$3.INSTANCE);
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
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(new MuxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1(eventsImplSwitchPromptImpl, fullNameTag3))));
    }

    public static final <K, V> Incremental switchIncremental(State state, NameData nameData) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        String[] strArr = {"transitions"};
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
        Events eventsTransitions = StateKt.transitions(state, fullNameTag);
        String[] strArr2 = {"makePatchFromDiff"};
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
        Events eventsMapNotNull = EventsKt.mapNotNull(eventsTransitions, fullNameTag2, new SwitchKt$$ExternalSyntheticLambda1());
        String[] strArr3 = {"innerChangesPatch"};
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
        SwitchKt$$ExternalSyntheticLambda2 switchKt$$ExternalSyntheticLambda2 = new SwitchKt$$ExternalSyntheticLambda2();
        switchKt$$ExternalSyntheticLambda2.f$0 = eventsMapNotNull;
        switchKt$$ExternalSyntheticLambda2.f$1 = nameData;
        VarHandle.storeStoreFence();
        State map = StateKt.map(state, fullNameTag3, switchKt$$ExternalSyntheticLambda2);
        String[] strArr4 = {"innerChanges"};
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
        Events eventsSwitchEventsPromptly = switchEventsPromptly(map, fullNameTag4);
        State stateFlatten = StateKt.flatten(state, nameData);
        SwitchKt$$ExternalSyntheticLambda3 switchKt$$ExternalSyntheticLambda3 = new SwitchKt$$ExternalSyntheticLambda3();
        switchKt$$ExternalSyntheticLambda3.f$0 = stateFlatten;
        switchKt$$ExternalSyntheticLambda3.f$1 = nameData;
        switchKt$$ExternalSyntheticLambda3.f$2 = eventsSwitchEventsPromptly;
        VarHandle.storeStoreFence();
        return new IncrementalInit(new Init(nameData, switchKt$$ExternalSyntheticLambda3));
    }

    public static final <A> Events switchEvents(State state) {
        return switchEvents(state, TaggingKt.toNameData(TaggingKt.nameTag("State.switchEvents"), "State.switchEvents"));
    }

    public static final <A> Events switchEventsPromptly(State state) {
        return switchEventsPromptly(state, TaggingKt.toNameData(TaggingKt.nameTag("State.switchEventsPromptly"), "State.switchEventsPromptly"));
    }

    public static final <K, V> Incremental switchIncremental(State state) {
        return switchIncremental(state, TaggingKt.toNameData(TaggingKt.nameTag("State.switchIncremental"), "State.switchIncremental"));
    }
}
