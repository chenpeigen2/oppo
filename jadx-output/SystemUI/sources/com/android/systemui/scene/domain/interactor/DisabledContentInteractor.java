package com.android.systemui.scene.domain.interactor;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeStatusBarComponentsInteractor;
import com.android.systemui.statusbar.disableflags.shared.model.DisableFlagsModel;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisabledContentInteractor {
    private final ShadeStatusBarComponentsInteractor shadeStatusBarComponentsInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.domain.interactor.DisabledContentInteractor$filteredUserActions$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = DisabledContentInteractor.this.new AnonymousClass1((Continuation) obj3);
            anonymousClass1.L$0 = (DisableFlagsModel) obj;
            anonymousClass1.L$1 = (Map) obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DisableFlagsModel disableFlagsModel = (DisableFlagsModel) this.L$0;
            Map map = (Map) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            DisabledContentInteractor disabledContentInteractor = DisabledContentInteractor.this;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                UserActionResult userActionResult = (UserActionResult) entry.getValue();
                ContentKey toScene = userActionResult instanceof UserActionResult.ChangeScene ? ((UserActionResult.ChangeScene) userActionResult).getToScene() : userActionResult instanceof UserActionResult.ShowOverlay ? ((UserActionResult.ShowOverlay) userActionResult).getOverlay() : userActionResult instanceof UserActionResult.ReplaceByOverlay ? ((UserActionResult.ReplaceByOverlay) userActionResult).getOverlay() : null;
                if (toScene == null || !disabledContentInteractor.isDisabled(toScene, disableFlagsModel)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return linkedHashMap;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.domain.interactor.DisabledContentInteractor$repeatWhenDisabled$3, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        final /* synthetic */ ContentKey $key;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ContentKey contentKey, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$block = function2;
            this.$key = contentKey;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$key, this.$block, continuation);
            anonymousClass3.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass3) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (z) {
                    Function2 function2 = this.$block;
                    ContentKey contentKey = this.$key;
                    this.Z$0 = z;
                    this.label = 1;
                    if (function2.invoke(contentKey, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    public DisabledContentInteractor(ShadeStatusBarComponentsInteractor shadeStatusBarComponentsInteractor) {
        this.shadeStatusBarComponentsInteractor = shadeStatusBarComponentsInteractor;
    }

    public final Flow filteredUserActions(Flow flow) {
        return FlowKt.combine(this.shadeStatusBarComponentsInteractor.getDisableFlags(), flow, new AnonymousClass1(null));
    }

    public final boolean isDisabled(ContentKey contentKey, DisableFlagsModel disableFlagsModel) {
        return (Intrinsics.areEqual(contentKey, Scenes.Shade) || Intrinsics.areEqual(contentKey, Overlays.NotificationsShade)) ? (disableFlagsModel.disable2 & 4) != 0 : (Intrinsics.areEqual(contentKey, Scenes.QuickSettings) || Intrinsics.areEqual(contentKey, Overlays.QuickSettingsShade)) && !disableFlagsModel.isQuickSettingsEnabled();
    }

    public final Object repeatWhenDisabled(ContentKey contentKey, Function2 function2, Continuation continuation) {
        StateFlow disableFlags = this.shadeStatusBarComponentsInteractor.getDisableFlags();
        DisabledContentInteractor$repeatWhenDisabled$$inlined$map$1 disabledContentInteractor$repeatWhenDisabled$$inlined$map$1 = new DisabledContentInteractor$repeatWhenDisabled$$inlined$map$1();
        disabledContentInteractor$repeatWhenDisabled$$inlined$map$1.$this_unsafeTransform$inlined = disableFlags;
        disabledContentInteractor$repeatWhenDisabled$$inlined$map$1.this$0 = this;
        disabledContentInteractor$repeatWhenDisabled$$inlined$map$1.$key$inlined = contentKey;
        VarHandle.storeStoreFence();
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.distinctUntilChanged(disabledContentInteractor$repeatWhenDisabled$$inlined$map$1), new AnonymousClass3(contentKey, function2, null), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }
}
