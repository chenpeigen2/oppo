package com.android.systemui.common.ui.domain.interactor;

import android.content.res.Configuration;
import android.graphics.Rect;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.common.ui.data.repository.ConfigurationRepositoryImpl;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ConfigurationInteractorImpl implements ConfigurationInteractor {
    private final Flow configurationValues;
    private final Flow displayRotation;
    private final Flow layoutDirection;
    private final Flow maxBounds;
    private final Flow naturalMaxBounds;
    private final Flow onAnyConfigurationChange;
    private final ConfigurationRepository repository;
    private final StateFlow scaleForResolution;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl$dimensionPixelSize$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $resourceId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation continuation) {
            super(2, continuation);
            this.$resourceId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ConfigurationInteractorImpl.this.new AnonymousClass1(this.$resourceId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxInt(((ConfigurationRepositoryImpl) ConfigurationInteractorImpl.this.repository).getDimensionPixelSize(this.$resourceId));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl$dimensionPixelSize$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Set<Integer> $resourceIds;
        int label;
        final /* synthetic */ ConfigurationInteractorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Set set, ConfigurationInteractorImpl configurationInteractorImpl, Continuation continuation) {
            super(2, continuation);
            this.$resourceIds = set;
            this.this$0 = configurationInteractorImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$resourceIds, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Set<Integer> set = this.$resourceIds;
            ConfigurationInteractorImpl configurationInteractorImpl = this.this$0;
            int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
            if (iMapCapacity < 16) {
                iMapCapacity = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
            for (Object obj2 : set) {
                linkedHashMap.put(obj2, Boxing.boxInt(((ConfigurationRepositoryImpl) configurationInteractorImpl.repository).getDimensionPixelSize(((Number) obj2).intValue())));
            }
            return linkedHashMap;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl$directionalDimensionPixelSize$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C12581 extends SuspendLambda implements Function3 {
        final /* synthetic */ int $originLayoutDirection;
        /* synthetic */ int I$0;
        /* synthetic */ int I$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12581(int i, Continuation continuation) {
            super(3, continuation);
            this.$originLayoutDirection = i;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            int iIntValue = ((Number) obj).intValue();
            int iIntValue2 = ((Number) obj2).intValue();
            C12581 c12581 = new C12581(this.$originLayoutDirection, (Continuation) obj3);
            c12581.I$0 = iIntValue;
            c12581.I$1 = iIntValue2;
            return c12581.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            int i2 = this.I$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (this.$originLayoutDirection != i2) {
                i = -i;
            }
            return Boxing.boxInt(i);
        }
    }

    public ConfigurationInteractorImpl(ConfigurationRepository configurationRepository) {
        this.repository = configurationRepository;
        Flow configurationValues = configurationRepository.getConfigurationValues();
        ConfigurationInteractorImpl$special$$inlined$map$1 configurationInteractorImpl$special$$inlined$map$1 = new ConfigurationInteractorImpl$special$$inlined$map$1(0);
        configurationInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = configurationValues;
        VarHandle.storeStoreFence();
        this.maxBounds = FlowKt.distinctUntilChanged(configurationInteractorImpl$special$$inlined$map$1);
        Flow configurationValues2 = configurationRepository.getConfigurationValues();
        ConfigurationInteractorImpl$special$$inlined$map$2 configurationInteractorImpl$special$$inlined$map$2 = new ConfigurationInteractorImpl$special$$inlined$map$2();
        configurationInteractorImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = configurationValues2;
        configurationInteractorImpl$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.naturalMaxBounds = FlowKt.distinctUntilChanged(configurationInteractorImpl$special$$inlined$map$2);
        Flow configurationValues3 = configurationRepository.getConfigurationValues();
        ConfigurationInteractorImpl$special$$inlined$map$1 configurationInteractorImpl$special$$inlined$map$12 = new ConfigurationInteractorImpl$special$$inlined$map$1(1);
        configurationInteractorImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = configurationValues3;
        VarHandle.storeStoreFence();
        this.layoutDirection = FlowKt.distinctUntilChanged(configurationInteractorImpl$special$$inlined$map$12);
        Flow configurationValues4 = configurationRepository.getConfigurationValues();
        ConfigurationInteractorImpl$special$$inlined$map$1 configurationInteractorImpl$special$$inlined$map$13 = new ConfigurationInteractorImpl$special$$inlined$map$1(2);
        configurationInteractorImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = configurationValues4;
        VarHandle.storeStoreFence();
        this.displayRotation = FlowKt.distinctUntilChanged(configurationInteractorImpl$special$$inlined$map$13);
        this.onAnyConfigurationChange = FlowKt.onStart(configurationRepository.getOnAnyConfigurationChange(), new ConfigurationInteractorImpl$onAnyConfigurationChange$1(2, null));
        this.configurationValues = configurationRepository.getConfigurationValues();
        this.scaleForResolution = configurationRepository.getScaleForResolution();
    }

    @Override // com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor
    public Flow dimensionPixelSize(int i) {
        return FlowKt.mapLatest(getOnAnyConfigurationChange(), new AnonymousClass1(i, null));
    }

    @Override // com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor
    public Flow directionalDimensionPixelSize(int i, int i2) {
        return FlowKt.flowCombine(dimensionPixelSize(i2), getLayoutDirection(), new C12581(i, null));
    }

    @Override // com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor
    public Flow getConfigurationValues() {
        return this.configurationValues;
    }

    @Override // com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor
    public Flow getDisplayRotation() {
        return this.displayRotation;
    }

    @Override // com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor
    public Flow getLayoutDirection() {
        return this.layoutDirection;
    }

    @Override // com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor
    public Flow getMaxBounds() {
        return this.maxBounds;
    }

    @Override // com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor
    public Flow getNaturalMaxBounds() {
        return this.naturalMaxBounds;
    }

    @Override // com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor
    public Rect getNaturalScreenBounds(Configuration configuration) {
        int displayRotation = configuration.windowConfiguration.getDisplayRotation();
        Rect maxBounds = configuration.windowConfiguration.getMaxBounds();
        return (displayRotation == 0 || displayRotation == 2) ? new Rect(0, 0, maxBounds.width(), maxBounds.height()) : new Rect(0, 0, maxBounds.height(), maxBounds.width());
    }

    @Override // com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor
    public Flow getOnAnyConfigurationChange() {
        return this.onAnyConfigurationChange;
    }

    @Override // com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor
    public float getScaleForResolution() {
        return this.repository.getResolutionScale();
    }

    @Override // com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor
    /* renamed from: getScaleForResolution */
    public StateFlow mo5564getScaleForResolution() {
        return this.scaleForResolution;
    }

    @Override // com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor
    public Flow dimensionPixelSize(Set<Integer> set) {
        return FlowKt.mapLatest(getOnAnyConfigurationChange(), new AnonymousClass2(set, this, null));
    }
}
