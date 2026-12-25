package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.MuxLifecycleState;
import com.android.systemui.kairos.internal.store.ArrayMapK;
import com.android.systemui.kairos.internal.store.FastIterable;
import com.android.systemui.kairos.internal.store.MapK;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.internal.store.NoValue;
import com.android.systemui.kairos.internal.store.SingletonMapK;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import com.android.systemui.kairos.util.These;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class MuxDeferredKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.MuxDeferredKt$asIterableWithIndex$1, reason: invalid class name */
    public final class AnonymousClass1 implements FastIterable {
        public /* synthetic */ Iterable $this_asIterableWithIndex;

        @Override // com.android.systemui.kairos.internal.store.FastIterable
        public final void forEach(Function2 function2) {
            int i = 0;
            for (Object obj : this.$this_asIterableWithIndex) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                function2.invoke(Integer.valueOf(i), obj);
                i = i2;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.MuxDeferredKt$mergeFoldNodes$3, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass3 implements Function2 {
        public /* synthetic */ Object $initialValue;
        public /* synthetic */ Function3 $reduce;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            EvalScope evalScope = (EvalScope) obj;
            Object objInvoke = this.$initialValue;
            Object[] objArrM5846unboximpl = ((ArrayMapK) ((MapK) obj2)).m5846unboximpl();
            Function3 function3 = this.$reduce;
            for (Object obj3 : objArrM5846unboximpl) {
                if (obj3 != NoValue.INSTANCE) {
                    objInvoke = function3.invoke(evalScope, ((PullNode) obj3).getPushEvent(0, evalScope), objInvoke);
                }
            }
            return objInvoke;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.MuxDeferredKt$mergeNodes$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class C13611 implements Function1 {
        public /* synthetic */ Function1 $getOther;
        public /* synthetic */ Function1 $getPulse;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            EvalScope evalScope = (EvalScope) obj;
            return MuxDeferredKt.asIterableWithIndex(CollectionsKt__CollectionsKt.listOf((Object[]) new EventsImpl[]{this.$getPulse.invoke(evalScope), this.$getOther.invoke(evalScope)}));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.MuxDeferredKt$mergeNodes$2, reason: invalid class name */
    public final class AnonymousClass2 implements Function1 {
        public final /* synthetic */ int $r8$classId;
        public static final AnonymousClass2 INSTANCE$1 = new AnonymousClass2(1);
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2(0);
        public static final AnonymousClass2 INSTANCE$2 = new AnonymousClass2(2);
        public static final AnonymousClass2 INSTANCE$3 = new AnonymousClass2(3);
        public static final AnonymousClass2 INSTANCE$4 = new AnonymousClass2(4);

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    break;
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                default:
                    break;
            }
            return PullNodesKt.getNeverImpl();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.MuxDeferredKt$mergeNodes$3, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class C13623 implements Function2 {
        public /* synthetic */ Function3 $mergeBoth;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ C13623(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            switch (this.$r8$classId) {
                case 0:
                    EvalScope evalScope = (EvalScope) obj;
                    Object[] objArrM5846unboximpl = ((ArrayMapK) ((MapK) obj2)).m5846unboximpl();
                    PullNode pullNode = (PullNode) ArrayMapK.m5839getimpl(objArrM5846unboximpl, 0);
                    PullNode pullNode2 = (PullNode) ArrayMapK.m5839getimpl(objArrM5846unboximpl, 1);
                    if (pullNode == null) {
                        if (pullNode2 != null) {
                            return pullNode2.getPushEvent(0, evalScope);
                        }
                        Path$$ExternalSyntheticBUOutline0.m$1("unexpected missing merge result");
                        return null;
                    }
                    Object pushEvent = pullNode.getPushEvent(0, evalScope);
                    if (pullNode2 == null) {
                        return pushEvent;
                    }
                    return this.$mergeBoth.invoke(evalScope, pushEvent, pullNode2.getPushEvent(0, evalScope));
                default:
                    EvalScope evalScope2 = (EvalScope) obj;
                    Object obj3 = NoValue.INSTANCE;
                    Object[] objArrM5846unboximpl2 = ((ArrayMapK) ((MapK) obj2)).m5846unboximpl();
                    Function3 function3 = this.$mergeBoth;
                    for (Object obj4 : objArrM5846unboximpl2) {
                        Object obj5 = NoValue.INSTANCE;
                        if (obj4 != obj5) {
                            Object pushEvent2 = ((PullNode) obj4).getPushEvent(0, evalScope2);
                            Object objInvoke = pushEvent2;
                            if (obj3 != obj5) {
                                objInvoke = function3.invoke(evalScope2, obj3, pushEvent2);
                            }
                            obj3 = objInvoke;
                        }
                    }
                    return obj3;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.MuxDeferredKt$mergeNodes$9, reason: invalid class name */
    public final class AnonymousClass9 implements Function2 {
        public static final AnonymousClass9 INSTANCE = new AnonymousClass9(0);
        public static final AnonymousClass9 INSTANCE$1 = new AnonymousClass9(1);
        public static final AnonymousClass9 INSTANCE$2 = new AnonymousClass9(2);
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass9(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            switch (this.$r8$classId) {
                case 0:
                    EvalScope evalScope = (EvalScope) obj;
                    List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
                    for (Object obj3 : ((ArrayMapK) ((MapK) obj2)).m5846unboximpl()) {
                        if (obj3 != NoValue.INSTANCE) {
                            listCreateListBuilder.add(((PullNode) obj3).getPushEvent(0, evalScope));
                        }
                    }
                    return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
                case 1:
                    EvalScope evalScope2 = (EvalScope) obj;
                    for (Object obj4 : ((ArrayMapK) ((MapK) obj2)).m5846unboximpl()) {
                        if (obj4 != NoValue.INSTANCE) {
                            return ((PullNode) obj4).getPushEvent(0, evalScope2);
                        }
                    }
                    Path$$ExternalSyntheticBUOutline0.m$1("unexpected missing merge result");
                    return null;
                case 2:
                    return (PullNode) ((SingletonMapK) ((MapK) obj2)).getValue();
                default:
                    EvalScope evalScope3 = (EvalScope) obj;
                    Object[] objArrM5846unboximpl = ((ArrayMapK) ((MapK) obj2)).m5846unboximpl();
                    PullNode pullNode = (PullNode) ArrayMapK.m5839getimpl(objArrM5846unboximpl, 0);
                    PullNode pullNode2 = (PullNode) ArrayMapK.m5839getimpl(objArrM5846unboximpl, 1);
                    if (pullNode == null) {
                        if (pullNode2 != null) {
                            return pullNode2.getPushEvent(0, evalScope3);
                        }
                        Path$$ExternalSyntheticBUOutline0.m$1("unexpected missing merge result");
                        return null;
                    }
                    Object pushEvent = pullNode.getPushEvent(0, evalScope3);
                    if (pullNode2 == null) {
                        return pushEvent;
                    }
                    return These.Companion.both(((These.First) ((These) pushEvent)).getValue(), ((These.Second) ((These) pullNode2.getPushEvent(0, evalScope3))).getValue());
            }
        }
    }

    public static final <T> FastIterable asIterableWithIndex(Iterable<? extends T> iterable) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$this_asIterableWithIndex = iterable;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static final <A, B> EventsImpl mergeFoldNodes(NameData nameData, B b, Function1 function1, Function3 function3) {
        AnonymousClass7 anonymousClass7 = new AnonymousClass7(1);
        anonymousClass7.$getPulses = function1;
        VarHandle.storeStoreFence();
        AnonymousClass2 anonymousClass2 = AnonymousClass2.INSTANCE$1;
        ArrayMapK.Factory factory = ArrayMapK.Factory.INSTANCE;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$initialValue = b;
        anonymousClass3.$reduce = function3;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = switchDeferredImpl(nameData, anonymousClass7, anonymousClass2, factory, anonymousClass3);
        String[] strArr = {"cached"};
        if (!TaggingKt.TaggingEnabled) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return PullNodesKt.cached(eventsImplSwitchDeferredImpl, nameData);
    }

    public static final <A> EventsImpl mergeNodes(NameData nameData, Function1 function1, Function1 function12, Function3 function3) {
        C13611 c13611 = new C13611();
        c13611.$getPulse = function1;
        c13611.$getOther = function12;
        VarHandle.storeStoreFence();
        AnonymousClass2 anonymousClass2 = AnonymousClass2.INSTANCE;
        ArrayMapK.Factory factory = ArrayMapK.Factory.INSTANCE;
        C13623 c13623 = new C13623(0);
        c13623.$mergeBoth = function3;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = switchDeferredImpl(nameData, c13611, anonymousClass2, factory, c13623);
        String[] strArr = {"cached"};
        if (!TaggingKt.TaggingEnabled) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return PullNodesKt.cached(eventsImplSwitchDeferredImpl, nameData);
    }

    public static final <A> EventsImpl mergeNodesLeft(NameData nameData, Function1 function1) {
        AnonymousClass7 anonymousClass7 = new AnonymousClass7(2);
        anonymousClass7.$getPulses = function1;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = switchDeferredImpl(nameData, anonymousClass7, AnonymousClass2.INSTANCE$3, ArrayMapK.Factory.INSTANCE, AnonymousClass9.INSTANCE$1);
        String[] strArr = {"cached"};
        if (!TaggingKt.TaggingEnabled) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return PullNodesKt.cached(eventsImplSwitchDeferredImpl, nameData);
    }

    public static final <A, B extends A> EventsImpl mergeReduceNodes(NameData nameData, Function1 function1, Function3 function3) {
        AnonymousClass7 anonymousClass7 = new AnonymousClass7(3);
        anonymousClass7.$getPulses = function1;
        VarHandle.storeStoreFence();
        AnonymousClass2 anonymousClass2 = AnonymousClass2.INSTANCE$4;
        ArrayMapK.Factory factory = ArrayMapK.Factory.INSTANCE;
        C13623 c13623 = new C13623(1);
        c13623.$mergeBoth = function3;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = switchDeferredImpl(nameData, anonymousClass7, anonymousClass2, factory, c13623);
        String[] strArr = {"cached"};
        if (!TaggingKt.TaggingEnabled) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return PullNodesKt.cached(eventsImplSwitchDeferredImpl, nameData);
    }

    public static final <W, K, V, R> EventsImpl switchDeferredImpl(NameData nameData, Function1 function1, Function1 function12, MutableMapK.Factory factory, Function2 function2) {
        return new MuxLifecycle(new MuxLifecycleState.Inactive(new MuxDeferredActivator(nameData, function1, factory, function12, function2)));
    }

    public static final <A> EventsImpl switchDeferredImplSingle(NameData nameData, Function1 function1, Function1 function12) {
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
        PullNodesKt$cached$$inlined$EventsImplCheap$1 pullNodesKt$cached$$inlined$EventsImplCheap$1 = new PullNodesKt$cached$$inlined$EventsImplCheap$1(function12, fullNameTag, MuxDeferredKt$mergeNodes$4$1.INSTANCE$3);
        AnonymousClass7 anonymousClass7 = new AnonymousClass7(4);
        anonymousClass7.$getPulses = function1;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = switchDeferredImpl(nameData, anonymousClass7, new AnonymousClass7(pullNodesKt$cached$$inlined$EventsImplCheap$1), SingletonMapK.Factory.INSTANCE, AnonymousClass9.INSTANCE$2);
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
        return new MuxDeferredKt$switchDeferredImplSingle$$inlined$mapImpl$1(eventsImplSwitchDeferredImpl, nameData);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.MuxDeferredKt$mergeNodes$7, reason: invalid class name */
    public final class AnonymousClass7 implements Function1 {
        public /* synthetic */ Object $getPulses;
        public final /* synthetic */ int $r8$classId;

        public AnonymousClass7(EventsImpl eventsImpl) {
            this.$r8$classId = 5;
            this.$getPulses = eventsImpl;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    return MuxDeferredKt.asIterableWithIndex((Iterable) ((Function1) this.$getPulses).invoke((EvalScope) obj));
                case 1:
                    return MuxDeferredKt.asIterableWithIndex((Iterable) ((Function1) this.$getPulses).invoke((EvalScope) obj));
                case 2:
                    return MuxDeferredKt.asIterableWithIndex((Iterable) ((Function1) this.$getPulses).invoke((EvalScope) obj));
                case 3:
                    return MuxDeferredKt.asIterableWithIndex((Iterable) ((Function1) this.$getPulses).invoke((EvalScope) obj));
                case 4:
                    return new SingletonMapK(((Function1) this.$getPulses).invoke((EvalScope) obj));
                default:
                    return (EventsImpl) this.$getPulses;
            }
        }

        public /* synthetic */ AnonymousClass7(int i) {
            this.$r8$classId = i;
        }
    }

    public static final <A> EventsImpl mergeNodes(NameData nameData, Function1 function1) {
        AnonymousClass7 anonymousClass7 = new AnonymousClass7(0);
        anonymousClass7.$getPulses = function1;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = switchDeferredImpl(nameData, anonymousClass7, AnonymousClass2.INSTANCE$2, ArrayMapK.Factory.INSTANCE, AnonymousClass9.INSTANCE);
        String[] strArr = {"cached"};
        if (!TaggingKt.TaggingEnabled) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (nameData instanceof FullNameTag) {
                nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
        }
        return PullNodesKt.cached(eventsImplSwitchDeferredImpl, nameData);
    }

    public static final <A, B> EventsImpl mergeNodes(NameData nameData, Function1 function1, Function1 function12) {
        MuxDeferredKt$mergeNodes$$inlined$mergeNodes$1 muxDeferredKt$mergeNodes$$inlined$mergeNodes$1 = new MuxDeferredKt$mergeNodes$$inlined$mergeNodes$1();
        muxDeferredKt$mergeNodes$$inlined$mergeNodes$1.$getPulse$inlined = function1;
        muxDeferredKt$mergeNodes$$inlined$mergeNodes$1.$nameData$inlined = nameData;
        muxDeferredKt$mergeNodes$$inlined$mergeNodes$1.$getOther$inlined = function12;
        muxDeferredKt$mergeNodes$$inlined$mergeNodes$1.$nameData$inlined$1 = nameData;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = switchDeferredImpl(nameData, muxDeferredKt$mergeNodes$$inlined$mergeNodes$1, AnonymousClass2.INSTANCE, ArrayMapK.Factory.INSTANCE, new AnonymousClass9(3));
        String[] strArr = {"cached"};
        if (!TaggingKt.TaggingEnabled) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (nameData instanceof FullNameTag) {
                nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
        }
        return PullNodesKt.cached(eventsImplSwitchDeferredImpl, nameData);
    }
}
