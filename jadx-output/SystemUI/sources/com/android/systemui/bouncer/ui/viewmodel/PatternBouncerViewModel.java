package com.android.systemui.bouncer.ui.viewmodel;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractor;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PatternBouncerViewModel extends AuthMethodBouncerViewModel {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    private final MutableStateFlow _currentDot;
    private final MutableStateFlow _dots;
    private final MutableStateFlow _readyToTryAuthenticate;
    private final Context applicationContext;
    private final AuthenticationMethodModel.Pattern authenticationMethod;
    public final int columnCount;
    private final StateFlow currentDot;
    private final StateFlow dots;
    private final Lazy hitFactor$delegate;
    private final MutableState inputPosition$delegate;
    private final StateFlow isPatternVisible;
    private final ReadOnlyProperty isTouchExplorationEnabled$delegate;
    public final int lockoutMessageId;
    private final Function0 onIntentionalUserInput;
    private final MutableState patternAreaContentDescription$delegate;
    public final int rowCount;
    private final MutableStateFlow selectedDotList;
    private final MutableStateFlow selectedDotSet;
    private final StateFlow selectedDots;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        PatternBouncerViewModel create(BouncerHapticPlayer bouncerHapticPlayer, StateFlow stateFlow, Function0 function0);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel$onActivated$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PatternBouncerViewModel.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PatternBouncerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PatternBouncerViewModel patternBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = patternBouncerViewModel;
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
                    PatternBouncerViewModel patternBouncerViewModel = this.this$0;
                    this.label = 1;
                    if (PatternBouncerViewModel.super.onActivated(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C01532 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PatternBouncerViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel$onActivated$2$2$2, reason: invalid class name and collision with other inner class name */
            public final class C01542 implements FlowCollector {
                public /* synthetic */ PatternBouncerViewModel this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    List list = (List) obj;
                    PatternBouncerViewModel patternBouncerViewModel = this.this$0;
                    patternBouncerViewModel.get_readyToTryAuthenticate().setValue(Boxing.boxBoolean(list.size() > 1));
                    patternBouncerViewModel.selectedDotList.setValue(CollectionsKt___CollectionsKt.toList(list));
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01532(PatternBouncerViewModel patternBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = patternBouncerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01532(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01532) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow mutableStateFlow = this.this$0.selectedDotSet;
                    PatternBouncerViewModel patternBouncerViewModel = this.this$0;
                    C01542 c01542 = new C01542();
                    c01542.this$0 = patternBouncerViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    PatternBouncerViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2 patternBouncerViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2 = new PatternBouncerViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2();
                    patternBouncerViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2.$this_unsafeFlow = c01542;
                    VarHandle.storeStoreFence();
                    Object objCollect = mutableStateFlow.collect(patternBouncerViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2, this);
                    if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objCollect = Unit.INSTANCE;
                    }
                    if (objCollect == coroutine_suspended) {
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
            AnonymousClass2 anonymousClass2 = PatternBouncerViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(PatternBouncerViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C01532(PatternBouncerViewModel.this, null), 7);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    public static float $r8$lambda$JvsxcqbpRjwuGXD1wdXnlG5SauE(PatternBouncerViewModel patternBouncerViewModel) throws Resources.NotFoundException {
        TypedValue typedValue = new TypedValue();
        patternBouncerViewModel.applicationContext.getResources().getValue(R.dimen.notification_header_icon_size_ambient, typedValue, true);
        return Math.max(Math.min(typedValue.getFloat(), 1.0f), 0.2f);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PatternBouncerViewModel.class, "isTouchExplorationEnabled", "isTouchExplorationEnabled()Z", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Companion();
    }

    public PatternBouncerViewModel(Context context, BouncerInteractor bouncerInteractor, BouncerHapticPlayer bouncerHapticPlayer, StateFlow stateFlow, Function0 function0, AccessibilityInteractor accessibilityInteractor) {
        super(bouncerInteractor, stateFlow, "PatternBouncerViewModel", bouncerHapticPlayer);
        this.applicationContext = context;
        this.onIntentionalUserInput = function0;
        this.columnCount = 3;
        this.rowCount = 3;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(new LinkedHashSet());
        this.selectedDotSet = MutableStateFlow;
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(CollectionsKt___CollectionsKt.toList((Iterable) MutableStateFlow.getValue()));
        this.selectedDotList = MutableStateFlow2;
        this.selectedDots = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this._currentDot = MutableStateFlow3;
        this.currentDot = FlowKt.asStateFlow(MutableStateFlow3);
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(defaultDots());
        this._dots = MutableStateFlow4;
        Flow flowIsTouchExplorationEnabled = accessibilityInteractor.isTouchExplorationEnabled();
        Boolean bool = Boolean.FALSE;
        this.isTouchExplorationEnabled$delegate = hydratedStateOf(flowIsTouchExplorationEnabled, (Flow) bool).provideDelegate(this, $$delegatedProperties[0]);
        this.inputPosition$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.patternAreaContentDescription$delegate = SnapshotStateKt.mutableStateOf("", SnapshotStateKt.structuralEqualityPolicy());
        this.dots = FlowKt.asStateFlow(MutableStateFlow4);
        this.isPatternVisible = bouncerInteractor.isPatternVisible();
        this._readyToTryAuthenticate = StateFlowKt.MutableStateFlow(bool);
        this.authenticationMethod = AuthenticationMethodModel.Pattern.INSTANCE;
        this.lockoutMessageId = com.android.systemui.R.string.kg_too_many_failed_pattern_attempts_dialog_message;
        PatternBouncerViewModel$$ExternalSyntheticLambda0 patternBouncerViewModel$$ExternalSyntheticLambda0 = new PatternBouncerViewModel$$ExternalSyntheticLambda0();
        patternBouncerViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.hitFactor$delegate = LazyKt__LazyJVMKt.lazy(patternBouncerViewModel$$ExternalSyntheticLambda0);
    }

    private final float getHitFactor() {
        return ((Number) this.hitFactor$delegate.getValue()).floatValue();
    }

    /* renamed from: setInputPosition-_kEHs6E, reason: not valid java name */
    private final void m5521setInputPosition_kEHs6E(Offset offset) {
        this.inputPosition$delegate.setValue(offset);
    }

    private final void setPatternAreaContentDescription(String str) {
        this.patternAreaContentDescription$delegate.setValue(str);
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    public final void clearInput() {
        this._dots.setValue(defaultDots());
        this._currentDot.setValue(null);
        this.selectedDotSet.setValue(new LinkedHashSet());
    }

    public final List defaultDots() {
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        IntIterator it = RangesKt___RangesKt.until(0, this.columnCount).iterator();
        while (it.hasNext()) {
            int iNextInt = it.nextInt();
            IntIterator it2 = RangesKt___RangesKt.until(0, this.rowCount).iterator();
            while (it2.hasNext()) {
                listCreateListBuilder.add(new PatternDotViewModel(iNextInt, it2.nextInt()));
            }
        }
        return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
    }

    public final int getColumnCount() {
        return this.columnCount;
    }

    public final StateFlow getCurrentDot() {
        return this.currentDot;
    }

    public final StateFlow getDots() {
        return this.dots;
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    public List<Object> getInput() {
        Iterable iterable = (Iterable) this.selectedDotSet.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((PatternDotViewModel) it.next()).toCoordinate());
        }
        return arrayList;
    }

    /* renamed from: getInputPosition-_m7T9-E, reason: not valid java name */
    public final Offset m5522getInputPosition_m7T9E() {
        return (Offset) this.inputPosition$delegate.getValue();
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    public int getLockoutMessageId() {
        return this.lockoutMessageId;
    }

    public final String getPatternAreaContentDescription() {
        return (String) this.patternAreaContentDescription$delegate.getValue();
    }

    public final int getRowCount() {
        return this.rowCount;
    }

    public final StateFlow getSelectedDots() {
        return this.selectedDots;
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    public MutableStateFlow get_readyToTryAuthenticate() {
        return this._readyToTryAuthenticate;
    }

    public final StateFlow isPatternVisible() {
        return this.isPatternVisible;
    }

    public final boolean isTouchExplorationEnabled$1() {
        return ((Boolean) this.isTouchExplorationEnabled$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel, com.android.systemui.lifecycle.HydratedActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel$onActivated$1 r0 = (com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel$onActivated$1 r0 = new com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel$onActivated$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L41
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel$onActivated$2 r6 = new com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel$onActivated$2
            r6.<init>(r3)
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r6, r0)
            if (r5 != r1) goto L41
            return r1
        L41:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDrag(float r12, float r13, int r14) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel.onDrag(float, float, int):void");
    }

    public final void onDragEnd() {
        m5521setInputPosition_kEHs6E(null);
        List<Object> input = getInput();
        if (input.size() == 1) {
            getInteractor().onFalseUserInput();
        }
        clearInput();
        AuthMethodBouncerViewModel.tryAuthenticate$default(this, input, false, 2);
    }

    /* renamed from: onDragStart-k-4lQ0M, reason: not valid java name */
    public final void m5523onDragStartk4lQ0M(long j) {
        onDown();
        this.onIntentionalUserInput.invoke();
        m5521setInputPosition_kEHs6E(Offset.m2828boximpl(j));
        setPatternAreaContentDescription(this.applicationContext.getText(R.string.mmcc_imsi_unknown_in_hlr_msim_template).toString());
    }

    @Override // com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel
    public AuthenticationMethodModel.Pattern getAuthenticationMethod() {
        return this.authenticationMethod;
    }
}
