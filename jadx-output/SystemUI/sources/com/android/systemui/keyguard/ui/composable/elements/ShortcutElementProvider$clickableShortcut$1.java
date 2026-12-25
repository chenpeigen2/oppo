package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceHapticViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutElementProvider$clickableShortcut$1 implements PointerInputEventHandler {
    public /* synthetic */ Expandable $expandable;
    public /* synthetic */ KeyguardQuickAffordanceHapticViewModel $hapticsViewModel;
    public /* synthetic */ Ref$BooleanRef $isTouchInput;
    public /* synthetic */ KeyguardQuickAffordanceViewModel $quickAffordanceViewModel;
    public /* synthetic */ Function1 $setPressed;
    public /* synthetic */ ShortcutElementProvider this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider$clickableShortcut$1$1, reason: invalid class name */
    final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ Expandable $expandable;
        final /* synthetic */ KeyguardQuickAffordanceHapticViewModel $hapticsViewModel;
        final /* synthetic */ Ref$BooleanRef $isTouchInput;
        final /* synthetic */ KeyguardQuickAffordanceViewModel $quickAffordanceViewModel;
        final /* synthetic */ Function1 $setPressed;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ShortcutElementProvider this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ShortcutElementProvider shortcutElementProvider, Ref$BooleanRef ref$BooleanRef, Function1 function1, KeyguardQuickAffordanceHapticViewModel keyguardQuickAffordanceHapticViewModel, KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel, Expandable expandable, Continuation continuation) {
            super(2, continuation);
            this.this$0 = shortcutElementProvider;
            this.$isTouchInput = ref$BooleanRef;
            this.$setPressed = function1;
            this.$hapticsViewModel = keyguardQuickAffordanceHapticViewModel;
            this.$quickAffordanceViewModel = keyguardQuickAffordanceViewModel;
            this.$expandable = expandable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$isTouchInput, this.$setPressed, this.$hapticsViewModel, this.$quickAffordanceViewModel, this.$expandable, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0029 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:12:0x002a). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = r10.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r0 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r10.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L1a
                if (r2 != r4) goto L14
                kotlin.ResultKt.throwOnFailure(r11)
                goto L2a
            L14:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
                return r3
            L1a:
                kotlin.ResultKt.throwOnFailure(r11)
            L1d:
                r10.L$0 = r0
                r10.label = r4
                androidx.compose.ui.input.pointer.PointerEventPass r11 = androidx.compose.ui.input.pointer.PointerEventPass.Main
                java.lang.Object r11 = r0.awaitPointerEvent(r11, r10)
                if (r11 != r1) goto L2a
                return r1
            L2a:
                androidx.compose.ui.input.pointer.PointerEvent r11 = (androidx.compose.ui.input.pointer.PointerEvent) r11
                com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider r2 = r10.this$0
                com.android.systemui.plugins.FalsingManager r2 = com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider.access$getFalsingManager$p(r2)
                boolean r2 = r2.isFalseTap(r4)
                if (r2 != 0) goto L1d
                java.util.List r2 = r11.getChanges()
                java.lang.Object r2 = kotlin.collections.CollectionsKt___CollectionsKt.firstOrNull(r2)
                androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
                kotlin.jvm.internal.Ref$BooleanRef r5 = r10.$isTouchInput
                if (r2 == 0) goto L4f
                int r6 = r2.m3779getTypeT8wyACA()
                androidx.compose.ui.input.pointer.PointerType r6 = androidx.compose.ui.input.pointer.PointerType.m3796boximpl(r6)
                goto L50
            L4f:
                r6 = r3
            L50:
                androidx.compose.ui.input.pointer.PointerType$Companion r7 = androidx.compose.ui.input.pointer.PointerType.Companion
                int r8 = r7.m3801getTouchT8wyACA()
                r9 = 0
                if (r6 != 0) goto L5b
            L59:
                r6 = r9
                goto L60
            L5b:
                int r6 = r6.value
                if (r6 != r8) goto L59
                r6 = r4
            L60:
                r5.element = r6
                int r11 = r11.m3745getType7fucELk()
                androidx.compose.ui.input.pointer.PointerEventType$Companion r5 = androidx.compose.ui.input.pointer.PointerEventType.Companion
                int r6 = r5.m3756getPress7fucELk()
                if (r11 != r6) goto L78
                kotlin.jvm.functions.Function1 r11 = r10.$setPressed
                java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
                r11.invoke(r2)
                goto L1d
            L78:
                int r6 = r5.m3757getRelease7fucELk()
                if (r11 != r6) goto Lb3
                if (r2 == 0) goto L89
                int r11 = r2.m3779getTypeT8wyACA()
                androidx.compose.ui.input.pointer.PointerType r11 = androidx.compose.ui.input.pointer.PointerType.m3796boximpl(r11)
                goto L8a
            L89:
                r11 = r3
            L8a:
                int r2 = r7.m3801getTouchT8wyACA()
                if (r11 != 0) goto L91
                goto L96
            L91:
                int r11 = r11.value
                if (r11 != r2) goto L96
                goto La8
            L96:
                com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceHapticViewModel r11 = r10.$hapticsViewModel
                com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel r2 = r10.$quickAffordanceViewModel
                boolean r5 = r2.isActivated
                r11.longPressed = r4
                com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider r11 = r10.this$0
                com.android.systemui.animation.Expandable r5 = r10.$expandable
                r11.getClass()
                com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider.triggerQuickAffordance(r2, r5)
            La8:
                kotlin.jvm.functions.Function1 r11 = r10.$setPressed
                java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
                r11.invoke(r2)
                goto L1d
            Lb3:
                int r2 = r5.m3751getExit7fucELk()
                if (r11 != r2) goto Lba
                goto Lc0
            Lba:
                int r2 = r5.m3761getScroll7fucELk()
                if (r11 != r2) goto L1d
            Lc0:
                kotlin.jvm.functions.Function1 r11 = r10.$setPressed
                java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
                r11.invoke(r2)
                goto L1d
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider$clickableShortcut$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        Object objAwaitPointerEventScope = pointerInputScope.awaitPointerEventScope(new AnonymousClass1(this.this$0, this.$isTouchInput, this.$setPressed, this.$hapticsViewModel, this.$quickAffordanceViewModel, this.$expandable, null), continuation);
        return objAwaitPointerEventScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
    }
}
