package com.android.systemui.keyguard.ui.viewmodel;

import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.UserAction;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.systemui.shade.ui.viewmodel.ShadeUserActionsKt;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class LockscreenUserActionsViewModel$hydrateActions$2$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        LockscreenUserActionsViewModel$hydrateActions$2$1 lockscreenUserActionsViewModel$hydrateActions$2$1 = new LockscreenUserActionsViewModel$hydrateActions$2$1(4, (Continuation) obj4);
        lockscreenUserActionsViewModel$hydrateActions$2$1.Z$0 = zBooleanValue;
        lockscreenUserActionsViewModel$hydrateActions$2$1.Z$1 = zBooleanValue2;
        lockscreenUserActionsViewModel$hydrateActions$2$1.L$0 = (ShadeMode) obj3;
        return lockscreenUserActionsViewModel$hydrateActions$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair<UserAction, UserActionResult>[] pairArrDualShadeActions;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        ShadeMode shadeMode = (ShadeMode) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        if (z2) {
            listCreateListBuilder.add(Swipe.Companion.getStart().to(Scenes.Communal));
        }
        if (z) {
            listCreateListBuilder.add(Swipe.Companion.getUp().to(Scenes.Gone));
        } else {
            listCreateListBuilder.add(Swipe.Companion.getUp().to(Overlays.Bouncer));
        }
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
            pairArrDualShadeActions = ShadeUserActionsKt.dualShadeActions(true);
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
