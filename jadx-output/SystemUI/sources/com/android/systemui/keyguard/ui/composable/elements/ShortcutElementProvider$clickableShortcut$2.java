package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceHapticViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutElementProvider$clickableShortcut$2 implements PointerInputEventHandler {
    public /* synthetic */ Expandable $expandable;
    public /* synthetic */ KeyguardQuickAffordanceHapticViewModel $hapticsViewModel;
    public /* synthetic */ Ref$BooleanRef $isTouchInput;
    public /* synthetic */ Function1 $messageDisplayer;
    public /* synthetic */ KeyguardQuickAffordanceViewModel $quickAffordanceViewModel;
    public /* synthetic */ Function1 $setPressed;
    public /* synthetic */ Function1 $setTriggerFailed;
    public /* synthetic */ ShortcutElementProvider this$0;

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel = this.$quickAffordanceViewModel;
        if (!keyguardQuickAffordanceViewModel.isClickable) {
            return Unit.INSTANCE;
        }
        ShortcutElementProvider shortcutElementProvider = this.this$0;
        Ref$BooleanRef ref$BooleanRef = this.$isTouchInput;
        KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel = this.$hapticsViewModel;
        Expandable expandable = this.$expandable;
        Function1 function1 = this.$setPressed;
        ShortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda0 shortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda0 = new ShortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda0();
        shortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda0.f$0 = shortcutElementProvider;
        shortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda0.f$1 = ref$BooleanRef;
        shortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda0.f$2 = keyguardQuickAffordanceHapticViewModel;
        shortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda0.f$3 = keyguardQuickAffordanceViewModel;
        shortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda0.f$4 = expandable;
        shortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda0.f$5 = function1;
        VarHandle.storeStoreFence();
        Function1 function12 = this.$messageDisplayer;
        Function1 function13 = this.$setTriggerFailed;
        ShortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda1 shortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda1 = new ShortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda1();
        shortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda1.f$0 = function12;
        shortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda1.f$1 = function13;
        shortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda1.f$2 = shortcutElementProvider;
        shortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda1.f$3 = keyguardQuickAffordanceViewModel;
        VarHandle.storeStoreFence();
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, shortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda0, null, shortcutElementProvider$clickableShortcut$2$$ExternalSyntheticLambda1, continuation, 5);
        return objDetectTapGestures$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }
}
