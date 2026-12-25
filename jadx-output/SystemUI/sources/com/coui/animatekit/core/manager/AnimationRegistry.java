package com.coui.animatekit.core.manager;

import android.util.Log;
import com.coui.animatekit.core.ViewAnimationAliasRegistrar$$ExternalSyntheticLambda0;
import com.coui.animatekit.core.context.AnimationContext;
import com.coui.animatekit.core.engine.OplusAnimator;
import com.coui.animatekit.core.listener.OnEndListener;
import com.coui.animatekit.core.log.AnimateKitLog;
import com.coui.animatekit.core.log.AnimationLogFormatterKt;
import com.coui.animatekit.core.property.IAnimatedProperty;
import com.coui.animatekit.core.property.IProperty;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AnimationRegistry {
    public static final Companion Companion = new Companion();
    private static final Lazy DEFAULT$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.animatekit.core.manager.AnimationRegistry$Companion$DEFAULT$2
        @Override // kotlin.jvm.functions.Function0
        public final AnimationRegistry invoke() {
            return new AnimationRegistry();
        }
    });
    private final OnEndListener endListener;
    private final Object lock = new Object();
    private final Map<Integer, OplusAnimator> running = new LinkedHashMap();
    private final Map<Integer, OplusAnimator> runningByAlias = new LinkedHashMap();
    private final CopyOnWriteArrayList<AnimationAliasResolver> aliasResolvers = new CopyOnWriteArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public final AnimationRegistry getDEFAULT() {
            return (AnimationRegistry) AnimationRegistry.DEFAULT$delegate.getValue();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.animatekit.core.manager.AnimationRegistry$register$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 implements OnEndListener {
        public /* synthetic */ AnimationContext $context;
        public /* synthetic */ AnimationRegistry this$0;

        @Override // com.coui.animatekit.core.listener.OnEndListener
        public void onCancel(OplusAnimator oplusAnimator, int i) {
            OnEndListener.DefaultImpls.onCancel(this, oplusAnimator, i);
        }

        @Override // com.coui.animatekit.core.listener.OnEndListener
        public final void onEnd(final OplusAnimator oplusAnimator, final boolean z) {
            AnimationContext animationContext = this.$context;
            final AnimationRegistry animationRegistry = this.this$0;
            animationContext.runOnContext(new Function0() { // from class: com.coui.animatekit.core.manager.AnimationRegistry.register.2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    animationRegistry.endListener.onEnd(oplusAnimator, z);
                    return Unit.INSTANCE;
                }
            });
        }

        @Override // com.coui.animatekit.core.listener.OnEndListener
        public void onLogicEnd(OplusAnimator oplusAnimator) {
            OnEndListener.DefaultImpls.onLogicEnd(this, oplusAnimator);
        }
    }

    public AnimationRegistry() {
        AnimationRegistry$endListener$1 animationRegistry$endListener$1 = new AnimationRegistry$endListener$1();
        animationRegistry$endListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.endListener = animationRegistry$endListener$1;
    }

    public final AnimationRegistry addAliasResolver(AnimationAliasResolver animationAliasResolver) {
        this.aliasResolvers.addIfAbsent(animationAliasResolver);
        return this;
    }

    public final Integer aliasKeyOf(final Object obj, IProperty iProperty) {
        Object next;
        Iterator<Object> it = SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence(this.aliasResolvers), new Function1() { // from class: com.coui.animatekit.core.manager.AnimationRegistry$resolveAlias$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final String invoke(AnimationAliasResolver animationAliasResolver) {
                return ((ViewAnimationAliasRegistrar$$ExternalSyntheticLambda0) animationAliasResolver).resolveAlias(obj);
            }
        }).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!StringsKt__StringsKt.isBlank((String) next)) {
                break;
            }
        }
        String str = (String) next;
        if (str == null) {
            return null;
        }
        Companion companion = Companion;
        int iHashCode = str.hashCode();
        int key = iProperty.getKey();
        companion.getClass();
        return Integer.valueOf((iHashCode * 31) + key);
    }

    public final int cancelByTarget(final Object obj, int i) {
        List<OplusAnimator> list;
        synchronized (this.lock) {
            list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.distinctBy(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.running.values()), new Function1() { // from class: com.coui.animatekit.core.manager.AnimationRegistry$cancelByTarget$toCancel$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(OplusAnimator oplusAnimator) {
                    return Boolean.valueOf(oplusAnimator.getAnimatedProperty().getTarget() == obj);
                }
            }), new Function1() { // from class: com.coui.animatekit.core.manager.AnimationRegistry$cancelByTarget$toCancel$1$2
                @Override // kotlin.jvm.functions.Function1
                public final Integer invoke(OplusAnimator oplusAnimator) {
                    return Integer.valueOf(System.identityHashCode(oplusAnimator));
                }
            }));
            for (OplusAnimator oplusAnimator : list) {
                oplusAnimator.setBlocked(true);
                removeAnimatorLocked(oplusAnimator);
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((OplusAnimator) it.next()).cancel(i);
        }
        return list.size();
    }

    public final boolean hasRunningForTarget(Object obj) {
        boolean z;
        synchronized (this.lock) {
            try {
                Collection<OplusAnimator> collectionValues = this.running.values();
                z = false;
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    Iterator<T> it = collectionValues.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (((OplusAnimator) it.next()).getAnimatedProperty().getTarget() == obj) {
                            z = true;
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final OplusAnimator register(OplusAnimator oplusAnimator, Object obj) {
        Integer numValueOf;
        OplusAnimator oplusAnimator2 = null;
        oplusAnimator.setDebugContinuationKind(null);
        IProperty baseProperty = oplusAnimator.getAnimatedProperty().getBaseProperty();
        IAnimatedProperty animatedProperty = oplusAnimator.getAnimatedProperty();
        Object target = animatedProperty.getTarget();
        IProperty baseProperty2 = animatedProperty.getBaseProperty();
        Companion companion = Companion;
        int iHashCode = target.hashCode();
        int key = baseProperty2.getKey();
        companion.getClass();
        int i = (iHashCode * 31) + key;
        IAnimatedProperty animatedProperty2 = oplusAnimator.getAnimatedProperty();
        Integer numAliasKeyOf = aliasKeyOf(animatedProperty2.getTarget(), animatedProperty2.getBaseProperty());
        if (obj != null) {
            int iHashCode2 = obj.hashCode();
            int key2 = baseProperty.getKey();
            companion.getClass();
            numValueOf = Integer.valueOf((iHashCode2 * 31) + key2);
        } else {
            numValueOf = null;
        }
        Integer numAliasKeyOf2 = obj != null ? aliasKeyOf(obj, baseProperty) : null;
        synchronized (this.lock) {
            try {
                OplusAnimator oplusAnimator3 = this.running.get(Integer.valueOf(i));
                OplusAnimator oplusAnimator4 = oplusAnimator3 == null ? numAliasKeyOf != null ? this.runningByAlias.get(Integer.valueOf(numAliasKeyOf.intValue())) : null : oplusAnimator3;
                if (oplusAnimator4 != null) {
                    oplusAnimator4.setBlocked(true);
                    oplusAnimator.setPreviousAnimator(oplusAnimator4);
                    String str = oplusAnimator3 != null ? "SameKey" : "AnimationKeyTag";
                    oplusAnimator.setDebugContinuationKind(str);
                    if (AnimateKitLog.INSTANCE.isDebug("AnimationRegistry")) {
                        Log.d("AnimationRegistry", AnimationLogFormatterKt.buildStructuredEvent("registerReplacedBySameKey", TuplesKt.to("animatorClass", oplusAnimator.getClass().getSimpleName()), TuplesKt.to("animatorId", Integer.valueOf(oplusAnimator.hashCode())), TuplesKt.to("previousAnimatorClass", oplusAnimator4.getClass().getSimpleName()), TuplesKt.to("previousAnimatorId", Integer.valueOf(oplusAnimator4.hashCode())), TuplesKt.to("property", baseProperty.getPropertyName()), TuplesKt.to("continuationKind", str)));
                    }
                } else if (numValueOf != null) {
                    OplusAnimator oplusAnimator5 = this.running.get(numValueOf);
                    if (oplusAnimator5 != null) {
                        oplusAnimator2 = oplusAnimator5;
                    } else if (numAliasKeyOf2 != null) {
                        oplusAnimator2 = this.runningByAlias.get(Integer.valueOf(numAliasKeyOf2.intValue()));
                    }
                    if (oplusAnimator2 != null) {
                        oplusAnimator2.setBlocked(true);
                        if (oplusAnimator.getClass().equals(oplusAnimator2.getClass())) {
                            oplusAnimator.setPreviousAnimator(oplusAnimator2);
                            oplusAnimator.setDebugContinuationKind("ContinueFrom");
                            removeAnimatorLocked(oplusAnimator2);
                            if (AnimateKitLog.INSTANCE.isDebug("AnimationRegistry")) {
                                Log.d("AnimationRegistry", AnimationLogFormatterKt.buildStructuredEvent("continueFromSuccess", TuplesKt.to("animatorClass", oplusAnimator.getClass().getSimpleName()), TuplesKt.to("animatorId", Integer.valueOf(oplusAnimator.hashCode())), TuplesKt.to("previousAnimatorClass", oplusAnimator2.getClass().getSimpleName()), TuplesKt.to("previousAnimatorId", Integer.valueOf(oplusAnimator2.hashCode())), TuplesKt.to("targetHash", Integer.valueOf(oplusAnimator.getAnimatedProperty().getTarget().hashCode())), TuplesKt.to("property", baseProperty.getPropertyName()), TuplesKt.to("continuationKind", "ContinueFrom")));
                            }
                        } else if (AnimateKitLog.INSTANCE.isDebug("AnimationRegistry")) {
                            Log.d("AnimationRegistry", AnimationLogFormatterKt.buildStructuredEvent("continueFromTypeMismatch", TuplesKt.to("animatorClass", oplusAnimator.getClass().getSimpleName()), TuplesKt.to("animatorId", Integer.valueOf(oplusAnimator.hashCode())), TuplesKt.to("previousAnimatorClass", oplusAnimator2.getClass().getSimpleName()), TuplesKt.to("previousAnimatorId", Integer.valueOf(oplusAnimator2.hashCode())), TuplesKt.to("targetHash", Integer.valueOf(oplusAnimator.getAnimatedProperty().getTarget().hashCode())), TuplesKt.to("property", baseProperty.getPropertyName())));
                        }
                    }
                }
                this.running.put(Integer.valueOf(i), oplusAnimator);
                if (numAliasKeyOf != null) {
                    this.runningByAlias.put(numAliasKeyOf, oplusAnimator);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AnimationContext animationContextCurrentThread = AnimationContext.Companion.currentThread();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$context = animationContextCurrentThread;
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        oplusAnimator.addEndListener(anonymousClass2);
        return oplusAnimator;
    }

    public final AnimationRegistry removeAliasResolver(AnimationAliasResolver animationAliasResolver) {
        this.aliasResolvers.remove(animationAliasResolver);
        return this;
    }

    public final void removeAnimatorLocked(OplusAnimator oplusAnimator) {
        IAnimatedProperty animatedProperty = oplusAnimator.getAnimatedProperty();
        Object target = animatedProperty.getTarget();
        IProperty baseProperty = animatedProperty.getBaseProperty();
        Companion companion = Companion;
        int iHashCode = target.hashCode();
        int key = baseProperty.getKey();
        companion.getClass();
        int i = (iHashCode * 31) + key;
        if (this.running.get(Integer.valueOf(i)) == oplusAnimator) {
            this.running.remove(Integer.valueOf(i));
        }
        IAnimatedProperty animatedProperty2 = oplusAnimator.getAnimatedProperty();
        Integer numAliasKeyOf = aliasKeyOf(animatedProperty2.getTarget(), animatedProperty2.getBaseProperty());
        if (numAliasKeyOf == null || this.runningByAlias.get(numAliasKeyOf) != oplusAnimator) {
            return;
        }
        this.runningByAlias.remove(numAliasKeyOf);
    }

    public final int skipToEndByTarget(final Object obj, final IProperty iProperty) {
        List<OplusAnimator> list;
        synchronized (this.lock) {
            list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.distinctBy(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.running.values()), new Function1() { // from class: com.coui.animatekit.core.manager.AnimationRegistry$skipToEndByTarget$toSkip$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(OplusAnimator oplusAnimator) {
                    IAnimatedProperty animatedProperty = oplusAnimator.getAnimatedProperty();
                    return Boolean.valueOf(animatedProperty.getTarget() == obj && animatedProperty.getBaseProperty() == iProperty);
                }
            }), new Function1() { // from class: com.coui.animatekit.core.manager.AnimationRegistry$skipToEndByTarget$toSkip$1$2
                @Override // kotlin.jvm.functions.Function1
                public final Integer invoke(OplusAnimator oplusAnimator) {
                    return Integer.valueOf(System.identityHashCode(oplusAnimator));
                }
            }));
            for (OplusAnimator oplusAnimator : list) {
                oplusAnimator.setBlocked(true);
                removeAnimatorLocked(oplusAnimator);
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((OplusAnimator) it.next()).skipToEnd();
        }
        return list.size();
    }
}
