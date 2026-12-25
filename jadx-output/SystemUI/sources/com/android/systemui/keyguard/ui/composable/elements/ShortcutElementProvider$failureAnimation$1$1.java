package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.animation.core.Animatable;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceHapticViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ShortcutElementProvider$failureAnimation$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ KeyguardQuickAffordanceHapticViewModel $hapticsViewModel;
    final /* synthetic */ Function1 $setTriggerFailed;
    final /* synthetic */ float $shakeAmplitude;
    final /* synthetic */ boolean $triggerFailed;
    final /* synthetic */ Animatable $xAnimation;
    float F$0;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutElementProvider$failureAnimation$1$1(boolean z, KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel, Animatable animatable, Function1 function1, float f, Continuation continuation) {
        super(2, continuation);
        this.$triggerFailed = z;
        this.$hapticsViewModel = keyguardQuickAffordanceHapticViewModel;
        this.$xAnimation = animatable;
        this.$setTriggerFailed = function1;
        this.$shakeAmplitude = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShortcutElementProvider$failureAnimation$1$1(this.$triggerFailed, this.$hapticsViewModel, this.$xAnimation, this.$setTriggerFailed, this.$shakeAmplitude, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShortcutElementProvider$failureAnimation$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0144 -> B:24:0x014a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider$failureAnimation$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
