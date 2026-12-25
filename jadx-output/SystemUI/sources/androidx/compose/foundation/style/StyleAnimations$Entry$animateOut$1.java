package androidx.compose.foundation.style;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.style.StyleAnimations;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class StyleAnimations$Entry$animateOut$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ StyleAnimations.Entry this$0;
    final /* synthetic */ StyleAnimations this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyleAnimations$Entry$animateOut$1(StyleAnimations.Entry entry, StyleAnimations styleAnimations, Continuation continuation) {
        super(2, continuation);
        this.this$0 = entry;
        this.this$1 = styleAnimations;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new StyleAnimations$Entry$animateOut$1(this.this$0, this.this$1, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StyleAnimations$Entry$animateOut$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        StyleAnimations$Entry$animateOut$1 styleAnimations$Entry$animateOut$1;
        Throwable th;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                Animatable anim = this.this$0.getAnim();
                Float fBoxFloat = Boxing.boxFloat(0.0f);
                AnimationSpec fromSpec = this.this$0.getFromSpec();
                this.label = 1;
                styleAnimations$Entry$animateOut$1 = this;
                try {
                    obj = Animatable.animateTo$default(anim, fBoxFloat, fromSpec, null, null, styleAnimations$Entry$animateOut$1, 12);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    StyleAnimations.access$cleanupAnimations(styleAnimations$Entry$animateOut$1.this$1);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                styleAnimations$Entry$animateOut$1 = this;
                th = th;
                StyleAnimations.access$cleanupAnimations(styleAnimations$Entry$animateOut$1.this$1);
                throw th;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            try {
                ResultKt.throwOnFailure(obj);
                styleAnimations$Entry$animateOut$1 = this;
            } catch (Throwable th4) {
                th = th4;
                styleAnimations$Entry$animateOut$1 = this;
                StyleAnimations.access$cleanupAnimations(styleAnimations$Entry$animateOut$1.this$1);
                throw th;
            }
        }
        StyleAnimations.access$cleanupAnimations(styleAnimations$Entry$animateOut$1.this$1);
        return Unit.INSTANCE;
    }
}
