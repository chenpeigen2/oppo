package com.android.systemui.qs.tiles.impl.custom.domain.interactor;

import android.os.UserHandle;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger;
import com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileDefaultsRepository;
import com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTilePackageUpdatesRepository;
import com.android.systemui.user.data.repository.UserRepository;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTileDataInteractor implements QSTileDataInteractor {
    private final SharedFlow bindingFlow;
    private final CustomTileInteractor customTileInteractor;
    private final CustomTileDefaultsRepository defaultsRepository;
    private final MutableStateFlow mutableUserFlow;
    private final CustomTilePackageUpdatesRepository packageUpdatesRepository;
    private final CustomTileServiceInteractor serviceInteractor;
    private final CoroutineScope tileScope;
    private final TileSpec.CustomTileSpec tileSpec;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomTileDataInteractor.this.new AnonymousClass1(continuation);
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
                SharedFlow sharedFlow = CustomTileDataInteractor.this.bindingFlow;
                this.label = 1;
                if (FlowKt.first(sharedFlow, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor$tileData$1, reason: invalid class name and case insensitive filesystem */
    final class C15191 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserHandle $user;
        int label;
        final /* synthetic */ CustomTileDataInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15191(UserHandle userHandle, CustomTileDataInteractor customTileDataInteractor, Continuation continuation) {
            super(2, continuation);
            this.this$0 = customTileDataInteractor;
            this.$user = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C15191(this.$user, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15191) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = this.this$0.mutableUserFlow;
                UserHandle userHandle = this.$user;
                this.label = 1;
                if (mutableStateFlow.emit(userHandle, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileDataInteractor$tileData$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new AnonymousClass2(3, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public CustomTileDataInteractor(TileSpec.CustomTileSpec customTileSpec, CustomTileDefaultsRepository customTileDefaultsRepository, CustomTileServiceInteractor customTileServiceInteractor, CustomTileInteractor customTileInteractor, CustomTilePackageUpdatesRepository customTilePackageUpdatesRepository, UserRepository userRepository, CoroutineScope coroutineScope, QSTileLogger qSTileLogger) {
        this.tileSpec = customTileSpec;
        this.defaultsRepository = customTileDefaultsRepository;
        this.serviceInteractor = customTileServiceInteractor;
        this.customTileInteractor = customTileInteractor;
        this.packageUpdatesRepository = customTilePackageUpdatesRepository;
        this.tileScope = coroutineScope;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(userRepository.getSelectedUserInfo().getUserHandle());
        this.mutableUserFlow = MutableStateFlow;
        this.bindingFlow = FlowKt.shareIn(FlowKt.transformLatest(MutableStateFlow, new CustomTileDataInteractor$special$$inlined$flatMapLatest$1(null, this, qSTileLogger)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), 0);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(null), 7);
    }

    public static final Flow access$dataFlow(CustomTileDataInteractor customTileDataInteractor, UserHandle userHandle) {
        Flow flowOnStart = FlowKt.onStart(customTileDataInteractor.serviceInteractor.getRefreshEvents(), new CustomTileDataInteractor$dataFlow$1(2, null));
        Flow callingAppIds = customTileDataInteractor.serviceInteractor.getCallingAppIds();
        Flow tiles = customTileDataInteractor.customTileInteractor.getTiles(userHandle);
        Flow flowDefaults = customTileDataInteractor.defaultsRepository.defaults(userHandle);
        CustomTileDataInteractor$dataFlow$$inlined$mapNotNull$1 customTileDataInteractor$dataFlow$$inlined$mapNotNull$1 = new CustomTileDataInteractor$dataFlow$$inlined$mapNotNull$1(0);
        customTileDataInteractor$dataFlow$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = flowDefaults;
        VarHandle.storeStoreFence();
        return FlowKt.combine(flowOnStart, callingAppIds, tiles, customTileDataInteractor$dataFlow$$inlined$mapNotNull$1, new CustomTileDataInteractor$dataFlow$3(userHandle, customTileDataInteractor, null));
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        CustomTileDefaultsRepository customTileDefaultsRepository = this.defaultsRepository;
        customTileDefaultsRepository.requestNewDefaults(userHandle, this.tileSpec.getComponentName(), false);
        Flow flowDefaults = customTileDefaultsRepository.defaults(userHandle);
        CustomTileDataInteractor$dataFlow$$inlined$mapNotNull$1 customTileDataInteractor$dataFlow$$inlined$mapNotNull$1 = new CustomTileDataInteractor$dataFlow$$inlined$mapNotNull$1(1);
        customTileDataInteractor$dataFlow$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = flowDefaults;
        VarHandle.storeStoreFence();
        return customTileDataInteractor$dataFlow$$inlined$mapNotNull$1;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        CoroutineTracingKt.launchTraced$default(this.tileScope, null, null, null, new C15191(userHandle, this, null), 7);
        return FlowKt.transformLatest(FlowKt.flowCombine(this.bindingFlow, flow, new AnonymousClass2(3, null)), new CustomTileDataInteractor$tileData$$inlined$flatMapLatest$1(userHandle, this, null));
    }
}
