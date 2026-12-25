package com.oplus.systemui.common.manager;

import android.util.Log;
import com.oplus.systemui.common.manager.OplusKeyguardOrientationManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusKeyguardOrientationManager$executeFadeAnimation$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $rotation;
    int label;
    final /* synthetic */ OplusKeyguardOrientationManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusKeyguardOrientationManager$executeFadeAnimation$1(OplusKeyguardOrientationManager oplusKeyguardOrientationManager, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusKeyguardOrientationManager;
        this.$rotation = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusKeyguardOrientationManager$executeFadeAnimation$1(this.this$0, this.$rotation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusKeyguardOrientationManager$executeFadeAnimation$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusKeyguardOrientationManager.access$notifyFadeOut(this.this$0, this.$rotation);
                this.label = 1;
                if (DelayKt.delay(650L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            OplusKeyguardOrientationManager.access$notifyFadeIn(this.this$0);
        } catch (CancellationException unused) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "OplusKeyguardOrientationManager-->executeFadeAnimation: anim canceled");
            }
            Iterator it = this.this$0.callbacks.iterator();
            while (it.hasNext()) {
                ((OplusKeyguardOrientationManager.OrientationAnimationListener) it.next()).onAppearAnimationCancel();
            }
        }
        return Unit.INSTANCE;
    }
}
