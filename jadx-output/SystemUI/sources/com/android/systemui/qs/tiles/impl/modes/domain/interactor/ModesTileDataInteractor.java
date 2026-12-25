package com.android.systemui.qs.tiles.impl.modes.domain.interactor;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.keyguard.shared.model.StatusBarState;
import com.android.systemui.qs.tiles.ModesTile;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ModesTileDataInteractor implements QSTileDataInteractor {
    private final CoroutineDispatcher bgDispatcher;
    private final CoroutineScope bgScope;
    private final Context context;
    private final KeyguardRepository keyguardRepository;
    private final MutableStateFlow recentlyDeactivatedModeIds = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
    private final ShadeInteractor shadeInteractor;
    private Job waitingToRemoveQuickModeOverride;
    private final ZenModeInteractor zenModeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor$buildTileData$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModesTileDataInteractor.this.buildTileData(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor$setQuickModeOverride$1, reason: invalid class name and case insensitive filesystem */
    final class C15241 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor$setQuickModeOverride$1$1, reason: invalid class name and collision with other inner class name */
        final class C03751 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ boolean Z$0;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C03751 c03751 = new C03751(3, (Continuation) obj3);
                c03751.Z$0 = zBooleanValue;
                c03751.L$0 = (StatusBarState) obj2;
                return c03751.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                StatusBarState statusBarState = (StatusBarState) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(!z || statusBarState == StatusBarState.KEYGUARD);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor$setQuickModeOverride$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            /* synthetic */ boolean Z$0;
            int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
                anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(z);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        public C15241(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ModesTileDataInteractor.this.new C15241(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15241) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(ModesTileDataInteractor.this.shadeInteractor.isAnyExpanded(), ModesTileDataInteractor.this.keyguardRepository.getStatusBarState(), new C03751(3, null)));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, null);
                this.label = 1;
                if (FlowKt.first(flowDistinctUntilChanged, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            ModesTileDataInteractor.this.recentlyDeactivatedModeIds.setValue(CollectionsKt__CollectionsKt.emptyList());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor$tileData$1, reason: invalid class name and case insensitive filesystem */
    final class C15251 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C15251(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C15251 c15251 = ModesTileDataInteractor.this.new C15251((Continuation) obj3);
            c15251.L$0 = (List) obj;
            c15251.L$1 = (List) obj2;
            return c15251.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list = (List) this.L$0;
            List list2 = (List) this.L$1;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ModesTileDataInteractor modesTileDataInteractor = ModesTileDataInteractor.this;
            this.L$0 = SpillingKt.nullOutSpilledVariable(list);
            this.L$1 = SpillingKt.nullOutSpilledVariable(list2);
            this.label = 1;
            Object objBuildTileData = modesTileDataInteractor.buildTileData(list, list2, this);
            return objBuildTileData == coroutine_suspended ? coroutine_suspended : objBuildTileData;
        }
    }

    public ModesTileDataInteractor(Context context, ZenModeInteractor zenModeInteractor, ShadeInteractor shadeInteractor, KeyguardRepository keyguardRepository, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope) {
        this.context = context;
        this.zenModeInteractor = zenModeInteractor;
        this.shadeInteractor = shadeInteractor;
        this.keyguardRepository = keyguardRepository;
        this.bgDispatcher = coroutineDispatcher;
        this.bgScope = coroutineScope;
    }

    private final Icon.Loaded getDefaultTileIcon() {
        Context context = this.context;
        ModesTile.Companion companion = ModesTile.Companion;
        Drawable drawable = context.getDrawable(companion.getICON_RES_ID());
        drawable.getClass();
        return new Icon.Loaded(drawable, (ContentDescription) null, Integer.valueOf(companion.getICON_RES_ID()), 8);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f7 A[LOOP:0: B:82:0x01f1->B:84:0x01f7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object buildTileData(java.util.List r18, java.util.List r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor.buildTileData(java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final CoroutineDispatcher getBgDispatcher() {
        return this.bgDispatcher;
    }

    public final CoroutineScope getBgScope() {
        return this.bgScope;
    }

    public final Context getContext() {
        return this.context;
    }

    public final Object getCurrentTileModel(Continuation continuation) {
        return buildTileData((List) this.zenModeInteractor.getModes().getValue(), (List) this.recentlyDeactivatedModeIds.getValue(), continuation);
    }

    public final ZenModeInteractor getZenModeInteractor() {
        return this.zenModeInteractor;
    }

    public final void setQuickModeOverride(List<String> list) {
        Job job = this.waitingToRemoveQuickModeOverride;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.waitingToRemoveQuickModeOverride = null;
        this.recentlyDeactivatedModeIds.setValue(list);
        if (list.isEmpty()) {
            return;
        }
        this.waitingToRemoveQuickModeOverride = BuildersKt.launch$default(this.bgScope, null, null, new C15241(null), 3);
    }

    public final Flow tileData() {
        return FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowExtKt.flowName(FlowKt.combine(this.zenModeInteractor.getModes(), this.recentlyDeactivatedModeIds, new C15251(null)), "tileData"), this.bgDispatcher));
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        return tileData();
    }
}
