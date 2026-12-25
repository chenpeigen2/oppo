package com.android.systemui.communal.ui.viewmodel;

import android.content.res.Resources;
import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.UserAction;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.R;
import com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.shared.model.TransitionKeys;
import com.android.systemui.scene.ui.viewmodel.UserActionsViewModel;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.systemui.shade.ui.viewmodel.ShadeUserActionsKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalUserActionsViewModel extends UserActionsViewModel {
    private final DeviceUnlockedInteractor deviceUnlockedInteractor;
    private final Resources resources;
    private final ShadeInteractor shadeInteractor;
    private final ShadeModeInteractor shadeModeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        CommunalUserActionsViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.viewmodel.CommunalUserActionsViewModel$hydrateActions$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $twoFingerSwipeEnabled;
        /* synthetic */ boolean Z$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.communal.ui.viewmodel.CommunalUserActionsViewModel$hydrateActions$2$2, reason: invalid class name and collision with other inner class name */
        final class C01632 extends SuspendLambda implements Function3 {
            final /* synthetic */ boolean $twoFingerSwipeEnabled;
            /* synthetic */ Object L$0;
            /* synthetic */ boolean Z$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01632(boolean z, Continuation continuation) {
                super(3, continuation);
                this.$twoFingerSwipeEnabled = z;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C01632 c01632 = new C01632(this.$twoFingerSwipeEnabled, (Continuation) obj3);
                c01632.Z$0 = zBooleanValue;
                c01632.L$0 = (ShadeMode) obj2;
                return c01632.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Pair<UserAction, UserActionResult>[] pairArrDualShadeActions;
                boolean z = this.Z$0;
                ShadeMode shadeMode = (ShadeMode) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                boolean z2 = this.$twoFingerSwipeEnabled;
                List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
                if (z) {
                    listCreateListBuilder.add(TuplesKt.to(Swipe.Companion.getUp(), UserActionResult.Companion.invoke$default(UserActionResult.Companion, Scenes.Gone, TransitionKeys.INSTANCE.getSwipeUpToGone(), 4)));
                } else {
                    listCreateListBuilder.add(Swipe.Companion.getUp().to(Scenes.Lockscreen));
                }
                listCreateListBuilder.add(Swipe.Companion.getEnd().to(Scenes.Lockscreen));
                List list = listCreateListBuilder;
                if (Intrinsics.areEqual(shadeMode, ShadeMode.Single.INSTANCE)) {
                    pairArrDualShadeActions = ShadeUserActionsKt.singleShadeActions((2 & 1) != 0, (2 & 2) == 0);
                } else if (Intrinsics.areEqual(shadeMode, ShadeMode.Split.INSTANCE)) {
                    pairArrDualShadeActions = ShadeUserActionsKt.splitShadeActions();
                } else {
                    if (!Intrinsics.areEqual(shadeMode, ShadeMode.Dual.INSTANCE)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    pairArrDualShadeActions = ShadeUserActionsKt.dualShadeActions(z2);
                }
                CollectionsKt__MutableCollectionsKt.addAll(list, pairArrDualShadeActions);
                List<Pair> listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
                int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listBuild, 10));
                if (iMapCapacity < 16) {
                    iMapCapacity = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
                for (Pair pair : listBuild) {
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                return linkedHashMap;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$twoFingerSwipeEnabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = CommunalUserActionsViewModel.this.new AnonymousClass2(this.$twoFingerSwipeEnabled, continuation);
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
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (!z) {
                return FlowKt.flowOf(MapsKt__MapsKt.emptyMap());
            }
            StateFlow deviceUnlockStatus = CommunalUserActionsViewModel.this.deviceUnlockedInteractor.getDeviceUnlockStatus();
            CommunalUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1 communalUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1 = new CommunalUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1();
            communalUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = deviceUnlockStatus;
            VarHandle.storeStoreFence();
            return FlowKt.combine(communalUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1, CommunalUserActionsViewModel.this.shadeModeInteractor.getShadeMode(), new C01632(this.$twoFingerSwipeEnabled, null));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.viewmodel.CommunalUserActionsViewModel$hydrateActions$3, reason: invalid class name */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ Function1 $setActions;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$setActions.invoke((Map) obj);
            return Unit.INSTANCE;
        }
    }

    public CommunalUserActionsViewModel(DeviceUnlockedInteractor deviceUnlockedInteractor, ShadeInteractor shadeInteractor, ShadeModeInteractor shadeModeInteractor, Resources resources) {
        this.deviceUnlockedInteractor = deviceUnlockedInteractor;
        this.shadeInteractor = shadeInteractor;
        this.shadeModeInteractor = shadeModeInteractor;
        this.resources = resources;
    }

    @Override // com.android.systemui.scene.ui.viewmodel.UserActionsViewModel
    public Object hydrateActions(Function1 function1, Continuation continuation) {
        Flow flowFlatMapLatestConflated = LatestConflatedKt.flatMapLatestConflated(this.shadeInteractor.isShadeTouchable(), new AnonymousClass2(this.resources.getBoolean(R.bool.config_enableTwoFingerSwipeDownShade), null));
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$setActions = function1;
        VarHandle.storeStoreFence();
        Object objCollect = flowFlatMapLatestConflated.collect(anonymousClass3, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
