package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.layout.LayoutCoordinates;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SearchBarState {
    public static final Companion Companion = new Companion();
    private final Animatable animatable;
    private final AnimationSpec animationSpecForCollapse;
    private final AnimationSpec animationSpecForContentFadeIn;
    private final AnimationSpec animationSpecForContentFadeOut;
    private final AnimationSpec animationSpecForExpand;
    private final MutableState collapsedCoords$delegate;
    private final Animatable contentAnimatable;
    private final State currentValue$delegate;
    private final MutableState expandsToFullScreen$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.SearchBarState$animateToCollapsed$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.material3.SearchBarState$animateToCollapsed$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SearchBarState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SearchBarState searchBarState, Continuation continuation) {
                super(2, continuation);
                this.this$0 = searchBarState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Animatable animatable = this.this$0.contentAnimatable;
                    Float fBoxFloat = Boxing.boxFloat(0.0f);
                    AnimationSpec animationSpec = this.this$0.animationSpecForContentFadeOut;
                    this.label = 1;
                    if (Animatable.animateTo$default(animatable, fBoxFloat, animationSpec, null, null, this, 12) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.material3.SearchBarState$animateToCollapsed$2$2, reason: invalid class name and collision with other inner class name */
        final class C00282 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SearchBarState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00282(SearchBarState searchBarState, Continuation continuation) {
                super(2, continuation);
                this.this$0 = searchBarState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00282(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00282) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Animatable animatable$material3 = this.this$0.getAnimatable$material3();
                    Float fBoxFloat = Boxing.boxFloat(0.0f);
                    AnimationSpec animationSpecForCollapse$material3 = this.this$0.getAnimationSpecForCollapse$material3();
                    this.label = 1;
                    if (Animatable.animateTo$default(animatable$material3, fBoxFloat, animationSpecForCollapse$material3, null, null, this, 12) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = SearchBarState.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(SearchBarState.this, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new C00282(SearchBarState.this, null), 3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.SearchBarState$animateToExpanded$2, reason: invalid class name and case insensitive filesystem */
    final class C10942 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.material3.SearchBarState$animateToExpanded$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SearchBarState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SearchBarState searchBarState, Continuation continuation) {
                super(2, continuation);
                this.this$0 = searchBarState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Animatable animatable$material3 = this.this$0.getAnimatable$material3();
                    Float fBoxFloat = Boxing.boxFloat(1.0f);
                    AnimationSpec animationSpecForExpand$material3 = this.this$0.getAnimationSpecForExpand$material3();
                    this.label = 1;
                    if (Animatable.animateTo$default(animatable$material3, fBoxFloat, animationSpecForExpand$material3, null, null, this, 12) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.material3.SearchBarState$animateToExpanded$2$2, reason: invalid class name and collision with other inner class name */
        final class C00292 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SearchBarState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00292(SearchBarState searchBarState, Continuation continuation) {
                super(2, continuation);
                this.this$0 = searchBarState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00292(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00292) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Animatable animatable = this.this$0.contentAnimatable;
                    Float fBoxFloat = Boxing.boxFloat(1.0f);
                    AnimationSpec animationSpec = this.this$0.animationSpecForContentFadeIn;
                    this.label = 1;
                    if (Animatable.animateTo$default(animatable, fBoxFloat, animationSpec, null, null, this, 12) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public C10942(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C10942 c10942 = SearchBarState.this.new C10942(continuation);
            c10942.L$0 = obj;
            return c10942;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C10942) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(SearchBarState.this, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new C00292(SearchBarState.this, null), 3);
        }
    }

    public static SearchBarValue $r8$lambda$ijZs2tfRazQ_T82rPG3vKJ20Cic(SearchBarState searchBarState) {
        return ((Number) searchBarState.animatable.getValue()).floatValue() <= 0.02f ? SearchBarValue.Collapsed : SearchBarValue.Expanded;
    }

    public SearchBarState(Animatable animatable, Animatable animatable2, AnimationSpec animationSpec, AnimationSpec animationSpec2, AnimationSpec animationSpec3, AnimationSpec animationSpec4) {
        this.animatable = animatable;
        this.contentAnimatable = animatable2;
        this.animationSpecForExpand = animationSpec;
        this.animationSpecForCollapse = animationSpec2;
        this.animationSpecForContentFadeIn = animationSpec3;
        this.animationSpecForContentFadeOut = animationSpec4;
        this.expandsToFullScreen$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
        this.collapsedCoords$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        SearchBarState$$ExternalSyntheticLambda0 searchBarState$$ExternalSyntheticLambda0 = new SearchBarState$$ExternalSyntheticLambda0();
        searchBarState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.currentValue$delegate = SnapshotStateKt.derivedStateOf(searchBarState$$ExternalSyntheticLambda0);
    }

    public final Object animateToCollapsed(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final Object animateToExpanded(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new C10942(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final Animatable getAnimatable$material3() {
        return this.animatable;
    }

    public final AnimationSpec getAnimationSpecForCollapse$material3() {
        return this.animationSpecForCollapse;
    }

    public final AnimationSpec getAnimationSpecForExpand$material3() {
        return this.animationSpecForExpand;
    }

    public final LayoutCoordinates getCollapsedCoords() {
        return (LayoutCoordinates) this.collapsedCoords$delegate.getValue();
    }

    public final float getContentProgress$material3() {
        return RangesKt___RangesKt.coerceIn(((Number) this.contentAnimatable.getValue()).floatValue(), 0.0f, 1.0f);
    }

    public final SearchBarValue getCurrentValue() {
        return (SearchBarValue) this.currentValue$delegate.getValue();
    }

    public final boolean getExpandsToFullScreen$material3() {
        return ((Boolean) this.expandsToFullScreen$delegate.getValue()).booleanValue();
    }

    public final float getProgress() {
        return RangesKt___RangesKt.coerceIn(((Number) this.animatable.getValue()).floatValue(), 0.0f, 1.0f);
    }

    public final SearchBarValue getTargetValue() {
        return ((Number) this.animatable.getTargetValue()).floatValue() == 1.0f ? SearchBarValue.Expanded : SearchBarValue.Collapsed;
    }

    public final void setCollapsedCoords(LayoutCoordinates layoutCoordinates) {
        this.collapsedCoords$delegate.setValue(layoutCoordinates);
    }

    public final void setExpandsToFullScreen$material3(boolean z) {
        this.expandsToFullScreen$delegate.setValue(Boolean.valueOf(z));
    }

    public final Object snapTo(float f, Continuation continuation) {
        Object objSnapTo = this.animatable.snapTo(Boxing.boxFloat(f), continuation);
        return objSnapTo == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSnapTo : Unit.INSTANCE;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Saver Saver(AnimationSpec animationSpec, AnimationSpec animationSpec2, AnimationSpec animationSpec3, AnimationSpec animationSpec4) {
            SearchBarState$Companion$$ExternalSyntheticLambda0 searchBarState$Companion$$ExternalSyntheticLambda0 = new SearchBarState$Companion$$ExternalSyntheticLambda0(1);
            SearchBarState$Companion$$ExternalSyntheticLambda3 searchBarState$Companion$$ExternalSyntheticLambda3 = new SearchBarState$Companion$$ExternalSyntheticLambda3();
            searchBarState$Companion$$ExternalSyntheticLambda3.f$0 = animationSpec;
            searchBarState$Companion$$ExternalSyntheticLambda3.f$1 = animationSpec2;
            searchBarState$Companion$$ExternalSyntheticLambda3.f$2 = animationSpec3;
            searchBarState$Companion$$ExternalSyntheticLambda3.f$3 = animationSpec4;
            VarHandle.storeStoreFence();
            return ListSaverKt.listSaver(searchBarState$Companion$$ExternalSyntheticLambda0, searchBarState$Companion$$ExternalSyntheticLambda3);
        }

        public final Saver Saver(AnimationSpec animationSpec, AnimationSpec animationSpec2) {
            SearchBarState$Companion$$ExternalSyntheticLambda0 searchBarState$Companion$$ExternalSyntheticLambda0 = new SearchBarState$Companion$$ExternalSyntheticLambda0(0);
            SearchBarState$Companion$$ExternalSyntheticLambda1 searchBarState$Companion$$ExternalSyntheticLambda1 = new SearchBarState$Companion$$ExternalSyntheticLambda1();
            searchBarState$Companion$$ExternalSyntheticLambda1.f$0 = animationSpec;
            searchBarState$Companion$$ExternalSyntheticLambda1.f$1 = animationSpec2;
            VarHandle.storeStoreFence();
            return ListSaverKt.listSaver(searchBarState$Companion$$ExternalSyntheticLambda0, searchBarState$Companion$$ExternalSyntheticLambda1);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchBarState(SearchBarValue searchBarValue, AnimationSpec animationSpec, AnimationSpec animationSpec2) {
        SearchBarValue searchBarValue2 = SearchBarValue.Expanded;
        this(AnimatableKt.Animatable(searchBarValue == searchBarValue2 ? 1.0f : 0.0f, 0.01f), AnimatableKt.Animatable(searchBarValue != searchBarValue2 ? 0.0f : 1.0f, 0.01f), animationSpec, animationSpec2, AnimationSpecKt.snap(0), AnimationSpecKt.snap(0));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchBarState(SearchBarValue searchBarValue, AnimationSpec animationSpec, AnimationSpec animationSpec2, AnimationSpec animationSpec3, AnimationSpec animationSpec4) {
        SearchBarValue searchBarValue2 = SearchBarValue.Expanded;
        this(AnimatableKt.Animatable(searchBarValue == searchBarValue2 ? 1.0f : 0.0f, 0.01f), AnimatableKt.Animatable(searchBarValue != searchBarValue2 ? 0.0f : 1.0f, 0.01f), animationSpec, animationSpec2, animationSpec3, animationSpec4);
    }
}
