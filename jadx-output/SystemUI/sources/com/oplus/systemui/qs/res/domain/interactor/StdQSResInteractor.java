package com.oplus.systemui.qs.res.domain.interactor;

import android.content.Context;
import com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.res.data.repository.QSConfigurationRepository;
import com.oplus.systemui.qs.res.data.repository.QSPersonalityRepository;
import com.oplus.systemui.qs.res.data.repository.QSThemeConfigRepository;
import com.oplus.systemui.separate.data.repository.OplusPanelModeRepository;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StdQSResInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "StdQSResInteractor";
    private final SharedFlow configuration;
    private final Context context;
    private final AtomicBoolean initialized = new AtomicBoolean(false);
    private final StateFlow isGlobalThemeApplied;
    private final StateFlow isHighlightDefaultShape;
    private final StateFlow isLowGaussianLevel;
    private final StateFlow isNightMode;
    private final Flow isSupportFluidGlass;
    private final Flow isSupportSpotLight;
    private final StateFlow isSupportStrokeCorner;
    private final Flow mediaTileShapeConfig;
    private final StateFlow mirrorScaleValue;
    private final OplusPanelModeRepository panelModeRepository;
    private final QSPersonalityRepository personalityRepository;
    private final CoroutineScope scope;
    private final StateFlow superPowerSaveMode;
    private final SharedFlow themeChangeEvent;
    private final Flow themeChangeFlow;
    private final Flow tileShapeConfig;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.res.domain.interactor.StdQSResInteractor$init$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StdQSResInteractor.this.new AnonymousClass1(continuation);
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
                Flow flowTransformLatest = FlowKt.transformLatest(StdQSResInteractor.this.panelModeRepository.getEnableSeparateNotificationAndQS(), new StdQSResInteractor$init$1$invokeSuspend$$inlined$flatMapLatest$1(StdQSResInteractor.this, null));
                this.label = 1;
                if (FlowKt.collect(flowTransformLatest, this) == coroutine_suspended) {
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

    public StdQSResInteractor(CoroutineScope coroutineScope, Context context, QSPersonalityRepository qSPersonalityRepository, OplusPanelModeRepository oplusPanelModeRepository, QSConfigurationRepository qSConfigurationRepository, QSThemeConfigRepository qSThemeConfigRepository, SuperPowerSaveRepository superPowerSaveRepository) {
        this.scope = coroutineScope;
        this.context = context;
        this.personalityRepository = qSPersonalityRepository;
        this.panelModeRepository = oplusPanelModeRepository;
        this.configuration = qSConfigurationRepository.getConfiguration();
        this.isNightMode = qSConfigurationRepository.isNightMode();
        this.isGlobalThemeApplied = qSThemeConfigRepository.isGlobalThemeApplied();
        SharedFlow themeChangeEvent = qSThemeConfigRepository.getThemeChangeEvent();
        this.themeChangeEvent = themeChangeEvent;
        this.isLowGaussianLevel = qSThemeConfigRepository.isLowGaussianLevel();
        this.tileShapeConfig = qSPersonalityRepository.getStdTileShapeConfig();
        this.mediaTileShapeConfig = qSPersonalityRepository.getStdMediaTileShapeConfig();
        this.isHighlightDefaultShape = qSPersonalityRepository.isHighlightDefaultShape();
        this.superPowerSaveMode = superPowerSaveRepository.getSuperPowerSaveMode();
        this.isSupportStrokeCorner = qSPersonalityRepository.getStdSupportStrokeCorner();
        this.isSupportSpotLight = qSPersonalityRepository.getStdSupportSpotLight();
        this.mirrorScaleValue = BaseQSResPool.INSTANCE.getMirrorScaleValue();
        this.isSupportFluidGlass = qSPersonalityRepository.getStdSupportFluidGlass();
        StdQSResInteractor$special$$inlined$map$1 stdQSResInteractor$special$$inlined$map$1 = new StdQSResInteractor$special$$inlined$map$1();
        stdQSResInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = themeChangeEvent;
        VarHandle.storeStoreFence();
        this.themeChangeFlow = FlowKt.onStart(stdQSResInteractor$special$$inlined$map$1, new StdQSResInteractor$themeChangeFlow$2(2, null));
    }

    public static final Object access$startDetailPanelBackgroundCollection(StdQSResInteractor stdQSResInteractor, Continuation continuation) {
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.transformLatest(FlowKt.combine(stdQSResInteractor.isGlobalThemeApplied, stdQSResInteractor.isLowGaussianLevel, stdQSResInteractor.superPowerSaveMode, stdQSResInteractor.isSupportFluidGlass, new StdQSResInteractor$startDetailPanelBackgroundCollection$2(stdQSResInteractor, null)), new StdQSResInteractor$startDetailPanelBackgroundCollection$$inlined$flatMapLatest$1(3, null)), new StdQSResInteractor$startDetailPanelBackgroundCollection$4(2, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final Object access$startFluidGlassEnableCollection(StdQSResInteractor stdQSResInteractor, Continuation continuation) {
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.distinctUntilChanged(FlowKt.combine(stdQSResInteractor.isSupportFluidGlass, stdQSResInteractor.superPowerSaveMode, stdQSResInteractor.isGlobalThemeApplied, new StdQSResInteractor$startFluidGlassEnableCollection$2(4, null))), new StdQSResInteractor$startFluidGlassEnableCollection$3(2, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final Object access$startHighlightDefaultShapeCollection(StdQSResInteractor stdQSResInteractor, Continuation continuation) {
        Object objCollectLatest = FlowKt.collectLatest(stdQSResInteractor.isHighlightDefaultShape, new StdQSResInteractor$startHighlightDefaultShapeCollection$2(2, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final Object access$startMediaPanelBackgroundCollection(StdQSResInteractor stdQSResInteractor, Continuation continuation) {
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.distinctUntilChanged(FlowKt.transformLatest(FlowKt.combine(stdQSResInteractor.isLowGaussianLevel, stdQSResInteractor.superPowerSaveMode, stdQSResInteractor.isGlobalThemeApplied, stdQSResInteractor.isSupportFluidGlass, new StdQSResInteractor$startMediaPanelBackgroundCollection$2(stdQSResInteractor, null)), new StdQSResInteractor$startMediaPanelBackgroundCollection$$inlined$flatMapLatest$1(3, null))), new StdQSResInteractor$startMediaPanelBackgroundCollection$4(2, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final Object access$startMediaPanelOutlineCollection(StdQSResInteractor stdQSResInteractor, Continuation continuation) {
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.distinctUntilChanged(FlowKt.combine(stdQSResInteractor.configuration, FlowKt.distinctUntilChanged(FlowKt.transformLatest(stdQSResInteractor.isGlobalThemeApplied, new StdQSResInteractor$startMediaPanelOutlineCollection$getCornerRadiusRes$$inlined$flatMapLatest$1(null, FlowKt.flowOf(Boxing.boxInt(stdQSResInteractor.personalityRepository.getDefaultMediaConfig().getRadiusRes())), stdQSResInteractor))), new StdQSResInteractor$startMediaPanelOutlineCollection$2(stdQSResInteractor, null))), new StdQSResInteractor$startMediaPanelOutlineCollection$3(2, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final Object access$startSpotLightEnableCollection(StdQSResInteractor stdQSResInteractor, Continuation continuation) {
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.distinctUntilChanged(FlowKt.combine(stdQSResInteractor.isSupportSpotLight, stdQSResInteractor.isGlobalThemeApplied, new StdQSResInteractor$startSpotLightEnableCollection$2(3, null))), new StdQSResInteractor$startSpotLightEnableCollection$3(2, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final Object access$startStrokeEnableCollection(StdQSResInteractor stdQSResInteractor, Continuation continuation) {
        Object objCollectLatest = FlowKt.collectLatest(stdQSResInteractor.isSupportStrokeCorner, new StdQSResInteractor$startStrokeEnableCollection$2(2, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$startThemeChangeCollection(com.oplus.systemui.qs.res.domain.interactor.StdQSResInteractor r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof com.oplus.systemui.qs.res.domain.interactor.StdQSResInteractor$startThemeChangeCollection$1
            if (r0 == 0) goto L16
            r0 = r6
            com.oplus.systemui.qs.res.domain.interactor.StdQSResInteractor$startThemeChangeCollection$1 r0 = (com.oplus.systemui.qs.res.domain.interactor.StdQSResInteractor$startThemeChangeCollection$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.qs.res.domain.interactor.StdQSResInteractor$startThemeChangeCollection$1 r0 = new com.oplus.systemui.qs.res.domain.interactor.StdQSResInteractor$startThemeChangeCollection$1
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 == r4) goto L2f
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.SharedFlow r6 = r5.themeChangeEvent
            com.oplus.systemui.qs.res.domain.interactor.StdQSResInteractor$startThemeChangeCollection$2 r2 = new com.oplus.systemui.qs.res.domain.interactor.StdQSResInteractor$startThemeChangeCollection$2
            r2.<init>()
            r2.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.label = r4
            java.lang.Object r5 = r6.collect(r2, r0)
            if (r5 != r1) goto L4b
            return r1
        L4b:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.res.domain.interactor.StdQSResInteractor.access$startThemeChangeCollection(com.oplus.systemui.qs.res.domain.interactor.StdQSResInteractor, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final Object access$startTileShapeConfigCollection(StdQSResInteractor stdQSResInteractor, Continuation continuation) {
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.distinctUntilChanged(FlowKt.transformLatest(stdQSResInteractor.isGlobalThemeApplied, new StdQSResInteractor$startTileShapeConfigCollection$$inlined$flatMapLatest$1(null, FlowKt.flowOf(stdQSResInteractor.personalityRepository.getDefaultConfig()), stdQSResInteractor))), new StdQSResInteractor$startTileShapeConfigCollection$2(2, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public final void init() {
        if (this.initialized.compareAndSet(false, true)) {
            BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3);
        }
    }
}
