package com.android.systemui.scene.ui.viewmodel;

import android.content.res.Resources;
import com.android.compose.animation.scene.UserAction;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.systemui.shade.ui.viewmodel.ShadeUserActionsKt;
import java.util.LinkedHashMap;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OccludedUserActionsViewModel extends UserActionsViewModel {
    private final Resources resources;
    private final ShadeModeInteractor shadeModeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        OccludedUserActionsViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel$hydrateActions$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OccludedUserActionsViewModel.this.hydrateActions(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel$hydrateActions$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ Function1 $setActions;
        public /* synthetic */ boolean $twoFingerSwipeEnabled;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Pair<UserAction, UserActionResult>[] pairArrDualShadeActions;
            ShadeMode shadeMode = (ShadeMode) obj;
            Function1 function1 = this.$setActions;
            if (Intrinsics.areEqual(shadeMode, ShadeMode.Single.INSTANCE)) {
                pairArrDualShadeActions = ShadeUserActionsKt.singleShadeActions((2 & 1) != 0, (2 & 2) == 0);
            } else if (Intrinsics.areEqual(shadeMode, ShadeMode.Split.INSTANCE)) {
                pairArrDualShadeActions = ShadeUserActionsKt.splitShadeActions();
            } else {
                if (!Intrinsics.areEqual(shadeMode, ShadeMode.Dual.INSTANCE)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                pairArrDualShadeActions = ShadeUserActionsKt.dualShadeActions(this.$twoFingerSwipeEnabled);
            }
            int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(pairArrDualShadeActions.length);
            if (iMapCapacity < 16) {
                iMapCapacity = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
            for (Pair<UserAction, UserActionResult> pair : pairArrDualShadeActions) {
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            function1.invoke(linkedHashMap);
            return Unit.INSTANCE;
        }
    }

    public OccludedUserActionsViewModel(ShadeModeInteractor shadeModeInteractor, Resources resources) {
        this.shadeModeInteractor = shadeModeInteractor;
        this.resources = resources;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.scene.ui.viewmodel.UserActionsViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object hydrateActions(kotlin.jvm.functions.Function1 r6, kotlin.coroutines.Continuation r7) throws android.content.res.Resources.NotFoundException {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel$hydrateActions$1 r0 = (com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel$hydrateActions$1 r0 = new com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel$hydrateActions$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            java.lang.Object r5 = r0.L$0
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L63
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            android.content.res.Resources r7 = r5.resources
            r2 = 2131034166(0x7f050036, float:1.7678842E38)
            boolean r7 = r7.getBoolean(r2)
            com.android.systemui.shade.domain.interactor.ShadeModeInteractor r5 = r5.shadeModeInteractor
            kotlinx.coroutines.flow.StateFlow r5 = r5.getShadeMode()
            com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel$hydrateActions$2 r2 = new com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel$hydrateActions$2
            r2.<init>()
            r2.$setActions = r6
            r2.$twoFingerSwipeEnabled = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r6
            r0.Z$0 = r7
            r0.label = r4
            java.lang.Object r5 = r5.collect(r2, r0)
            if (r5 != r1) goto L63
            return r1
        L63:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.ui.viewmodel.OccludedUserActionsViewModel.hydrateActions(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
