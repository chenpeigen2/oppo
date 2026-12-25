package com.oplus.systemui.qs.res.domain.interactor;

import com.oplus.systemui.qs.base.res.StdQSResPool;
import com.oplus.systemui.qs.base.res.drawable.GradientTileDrawable;
import com.oplus.systemui.qs.base.res.model.QSDrawableConfig;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class StdQSTileResInteractor$startTileBackgroundCollection$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ StdQSTileResInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.res.domain.interactor.StdQSTileResInteractor$startTileBackgroundCollection$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function5 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        /* synthetic */ boolean Z$3;
        int label;
        final /* synthetic */ StdQSTileResInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(StdQSTileResInteractor stdQSTileResInteractor, Continuation continuation) {
            super(5, continuation);
            this.this$0 = stdQSTileResInteractor;
        }

        @Override // kotlin.jvm.functions.Function5
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, (Continuation) obj5);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            anonymousClass1.Z$2 = zBooleanValue3;
            anonymousClass1.Z$3 = zBooleanValue4;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            boolean z4 = this.Z$3;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (z3) {
                StdQSTileResInteractor stdQSTileResInteractor = this.this$0;
                return FlowKt.mapLatest(stdQSTileResInteractor.themeChangeFlow, new StdQSTileResInteractor$startTileBackgroundCollection$getGlobalThemeBackground$1(stdQSTileResInteractor, null));
            }
            if (z2) {
                StdQSTileResInteractor stdQSTileResInteractor2 = this.this$0;
                return FlowKt.combine(stdQSTileResInteractor2.activeColorFlow, stdQSTileResInteractor2.isLowGaussianLevel, stdQSTileResInteractor2.isNightMode, new StdQSTileResInteractor$startTileBackgroundCollection$getSuperPowerBackground$1(stdQSTileResInteractor2, null));
            }
            if (!z) {
                return FlowKt.flowOf(new GradientTileDrawable.TileTypeConfig(QsColorUtil.QS_TILE_PREVIEW_BG_COLOR, 0, 0, 0, 0, 62, 0));
            }
            StdQSTileResInteractor stdQSTileResInteractor3 = this.this$0;
            return z4 ? FlowKt.mapLatest(stdQSTileResInteractor3.activeColorFlow, new StdQSTileResInteractor$startTileBackgroundCollection$getFluidGlassBackground$1(2, null)) : FlowKt.combine(stdQSTileResInteractor3.isNightMode, stdQSTileResInteractor3.activeColorFlow, new StdQSTileResInteractor$startTileBackgroundCollection$getLightOSBackground$1(3, null));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.res.domain.interactor.StdQSTileResInteractor$startTileBackgroundCollection$2$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(2, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((QSDrawableConfig) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            QSDrawableConfig qSDrawableConfig = (QSDrawableConfig) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            StdQSResPool.updateBottomEditTileViewDrawable(qSDrawableConfig.getStdTileTypeBuilder());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StdQSTileResInteractor$startTileBackgroundCollection$2(StdQSTileResInteractor stdQSTileResInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = stdQSTileResInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new StdQSTileResInteractor$startTileBackgroundCollection$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StdQSTileResInteractor$startTileBackgroundCollection$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.transformLatest(FlowKt.combine(this.this$0.isLowGaussianLevel, this.this$0.superPowerSaveMode, this.this$0.isGlobalThemeApplied, this.this$0.isSupportFluidGlass, new AnonymousClass1(this.this$0, null)), new StdQSTileResInteractor$startTileBackgroundCollection$2$invokeSuspend$$inlined$flatMapLatest$1(3, null)));
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(2, null);
            this.label = 1;
            if (FlowKt.collectLatest(flowDistinctUntilChanged, anonymousClass3, this) == coroutine_suspended) {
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
