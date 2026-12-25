package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.scene.data.model.SceneStack;
import com.android.systemui.scene.data.model.SceneStackKt;
import com.android.systemui.scene.shared.model.Scenes;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class WindowManagerLockscreenVisibilityInteractor$getDreamLockscreenVisibility$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ String $context;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowManagerLockscreenVisibilityInteractor$getDreamLockscreenVisibility$1(String str, Continuation continuation) {
        super(3, continuation);
        this.$context = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        WindowManagerLockscreenVisibilityInteractor$getDreamLockscreenVisibility$1 windowManagerLockscreenVisibilityInteractor$getDreamLockscreenVisibility$1 = new WindowManagerLockscreenVisibilityInteractor$getDreamLockscreenVisibility$1(this.$context, (Continuation) obj3);
        windowManagerLockscreenVisibilityInteractor$getDreamLockscreenVisibility$1.Z$0 = zBooleanValue;
        windowManagerLockscreenVisibilityInteractor$getDreamLockscreenVisibility$1.L$0 = (SceneStack) obj2;
        return windowManagerLockscreenVisibilityInteractor$getDreamLockscreenVisibility$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        SceneStack sceneStack = (SceneStack) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean zAreEqual = Intrinsics.areEqual(CollectionsKt___CollectionsKt.lastOrNull(SceneStackKt.asIterable(sceneStack)), Scenes.Lockscreen);
        return TuplesKt.to(Boxing.boxBoolean(!z || zAreEqual), this.$context + " on Dream, isUnlocked=" + z + ", lockscreenOnBackStack=" + zAreEqual);
    }
}
