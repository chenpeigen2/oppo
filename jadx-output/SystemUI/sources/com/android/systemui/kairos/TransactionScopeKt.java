package com.android.systemui.kairos;

import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import com.android.systemui.kairos.util.These;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TransactionScopeKt {
    public static final <A, B, C> Events sample(Events events, NameData nameData, State state, Function3 function3) {
        TransactionScopeKt$$ExternalSyntheticLambda1 transactionScopeKt$$ExternalSyntheticLambda1 = new TransactionScopeKt$$ExternalSyntheticLambda1(1);
        transactionScopeKt$$ExternalSyntheticLambda1.f$0 = function3;
        transactionScopeKt$$ExternalSyntheticLambda1.f$1 = state;
        VarHandle.storeStoreFence();
        return EventsKt.map(events, nameData, transactionScopeKt$$ExternalSyntheticLambda1);
    }

    public static final <A, B, C> Events samplePromptly(Events events, NameData nameData, State state, Function3 function3) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        String[] strArr = {"makeThese"};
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
        final int i = 0;
        Events eventsSample = sample(events, fullNameTag, state, new Function3() { // from class: com.android.systemui.kairos.TransactionScopeKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i) {
                    case 0:
                        return These.Companion.first(TuplesKt.to(obj2, obj3));
                    default:
                        return These.Companion.both(((These.First) ((These) obj2)).getValue(), ((These.Second) ((These) obj3)).getValue());
                }
            }
        });
        String[] strArr2 = {"mergeWithSampleTarget"};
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
        String[] strArr3 = {"changes"};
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
        EventsInit eventsInitChanges = StateKt.changes(state, fullNameTag3);
        String[] strArr4 = {"makeTheseSecond"};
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
        final int i2 = 1;
        Events eventsMergeWith = MergeKt.mergeWith(eventsSample, fullNameTag2, EventsKt.map(eventsInitChanges, fullNameTag4, new TransactionScopeKt$$ExternalSyntheticLambda0(1)), new Function3() { // from class: com.android.systemui.kairos.TransactionScopeKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i2) {
                    case 0:
                        return These.Companion.first(TuplesKt.to(obj2, obj3));
                    default:
                        return These.Companion.both(((These.First) ((These) obj2)).getValue(), ((These.Second) ((These) obj3)).getValue());
                }
            }
        });
        TransactionScopeKt$$ExternalSyntheticLambda5 transactionScopeKt$$ExternalSyntheticLambda5 = new TransactionScopeKt$$ExternalSyntheticLambda5();
        transactionScopeKt$$ExternalSyntheticLambda5.f$0 = function3;
        VarHandle.storeStoreFence();
        return EventsKt.mapMaybe(eventsMergeWith, nameData, transactionScopeKt$$ExternalSyntheticLambda5);
    }

    public static final <A> Events sampleTransactionals(Events events) {
        return sampleTransactionals(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.sampleTransactionals"), "Events.sampleTransactionals"));
    }

    public static final <A> Events sampleTransactionals(Events events, NameData nameData) {
        return EventsKt.map(events, nameData, new TransactionScopeKt$$ExternalSyntheticLambda0(0));
    }

    public static final <A, B, C> Events sample(Events events, State state, Function3 function3) {
        return sample(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.sampleState"), "Events.sampleState"), state, function3);
    }

    public static final <A, B, C> Events sample(Events events, Transactional transactional, Function3 function3) {
        return sample(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.sampleTransactional"), "Events.sampleTransactional"), transactional, function3);
    }

    public static final <A, B, C> Events sample(Events events, NameData nameData, Transactional transactional, Function3 function3) {
        TransactionScopeKt$$ExternalSyntheticLambda1 transactionScopeKt$$ExternalSyntheticLambda1 = new TransactionScopeKt$$ExternalSyntheticLambda1(0);
        transactionScopeKt$$ExternalSyntheticLambda1.f$0 = function3;
        transactionScopeKt$$ExternalSyntheticLambda1.f$1 = transactional;
        VarHandle.storeStoreFence();
        return EventsKt.map(events, nameData, transactionScopeKt$$ExternalSyntheticLambda1);
    }

    public static final <A, B, C> Events samplePromptly(Events events, State state, Function3 function3) {
        return samplePromptly(events, TaggingKt.toNameData(TaggingKt.nameTag("Events.samplePromptly"), "Events.samplePromptly"), state, function3);
    }
}
