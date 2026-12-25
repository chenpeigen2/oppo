package com.android.systemui.scene.domain.interactor;

import android.util.Log;
import com.android.compose.animation.scene.OverlayKey;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DualShadeEducationInteractor$repeatWhenOverlayShown$4 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $cancellable;
    final /* synthetic */ OverlayKey $overlay;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DualShadeEducationInteractor$repeatWhenOverlayShown$4(Function1 function1, OverlayKey overlayKey, Continuation continuation) {
        super(2, continuation);
        this.$cancellable = function1;
        this.$overlay = overlayKey;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DualShadeEducationInteractor$repeatWhenOverlayShown$4 dualShadeEducationInteractor$repeatWhenOverlayShown$4 = new DualShadeEducationInteractor$repeatWhenOverlayShown$4(this.$cancellable, this.$overlay, continuation);
        dualShadeEducationInteractor$repeatWhenOverlayShown$4.Z$0 = ((Boolean) obj).booleanValue();
        return dualShadeEducationInteractor$repeatWhenOverlayShown$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((DualShadeEducationInteractor$repeatWhenOverlayShown$4) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (z) {
                OverlayKey overlayKey = this.$overlay;
                if (Log.isLoggable("DualShadeEducation", 3)) {
                    MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(overlayKey.getDebugName(), " shown, reacting", "DualShadeEducation");
                }
                Function1 function1 = this.$cancellable;
                this.Z$0 = z;
                this.label = 1;
                if (function1.invoke(this) == coroutine_suspended) {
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
