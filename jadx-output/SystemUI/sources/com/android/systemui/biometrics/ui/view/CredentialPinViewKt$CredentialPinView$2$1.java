package com.android.systemui.biometrics.ui.view;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.MutableState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CredentialPinViewKt$CredentialPinView$2$1 implements Function1 {
    public /* synthetic */ AccessibilityManager $accessibilityManager;
    public /* synthetic */ Function1 $onSuccess;
    public /* synthetic */ Function2 $onVerify;
    public /* synthetic */ MutableState $pinText$delegate;
    public /* synthetic */ CoroutineScope $scope;
    public /* synthetic */ View $view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.view.CredentialPinViewKt$CredentialPinView$2$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $onSuccess;
        final /* synthetic */ Function2 $onVerify;
        final /* synthetic */ MutableState $pinText$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function2 function2, Function1 function1, MutableState mutableState, Continuation continuation) {
            super(2, continuation);
            this.$onVerify = function2;
            this.$onSuccess = function1;
            this.$pinText$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$onVerify, this.$onSuccess, this.$pinText$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2 function2 = this.$onVerify;
                String str = (String) this.$pinText$delegate.getValue();
                this.label = 1;
                obj = function2.invoke(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            byte[] bArr = (byte[]) obj;
            if (bArr != null) {
                this.$onSuccess.invoke(bArr);
            } else {
                this.$pinText$delegate.setValue("");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r10) {
        /*
            r9 = this;
            androidx.compose.ui.input.key.KeyEvent r10 = (androidx.compose.ui.input.key.KeyEvent) r10
            android.view.KeyEvent r10 = r10.m3704unboximpl()
            androidx.compose.runtime.MutableState r0 = r9.$pinText$delegate
            int r1 = androidx.compose.ui.input.key.KeyEvent_androidKt.m3710getTypeZmokQxo(r10)
            androidx.compose.ui.input.key.KeyEventType$Companion r2 = androidx.compose.ui.input.key.KeyEventType.Companion
            int r3 = r2.m3706getKeyDownCS__XNY()
            r4 = 0
            if (r1 != r3) goto L25
            int r1 = androidx.compose.ui.input.key.KeyEvent_androidKt.m3711getUtf16CodePointZmokQxo(r10)
            char r1 = (char) r1
            boolean r3 = java.lang.Character.isDigit(r1)
            if (r3 == 0) goto L25
            java.lang.String r1 = java.lang.String.valueOf(r1)
            goto L26
        L25:
            r1 = r4
        L26:
            if (r1 == 0) goto L65
            java.lang.Object r10 = r0.getValue()
            java.lang.String r10 = (java.lang.String) r10
            int r10 = r10.length()
            r2 = 16
            if (r10 >= r2) goto L62
            android.view.View r10 = r9.$view
            android.view.accessibility.AccessibilityManager r9 = r9.$accessibilityManager
            r9.getClass()
            java.lang.Object r2 = r0.getValue()
            java.lang.String r2 = (java.lang.String) r2
            int r2 = r2.length()
            com.android.systemui.biometrics.ui.view.CredentialPinViewKt.notifyPinTextChanged(r10, r9, r2, r1)
            java.lang.Object r9 = r0.getValue()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r9)
            r10.append(r1)
            java.lang.String r9 = r10.toString()
            r0.setValue(r9)
        L62:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        L65:
            int r1 = androidx.compose.ui.input.key.KeyEvent_androidKt.m3710getTypeZmokQxo(r10)
            int r3 = r2.m3706getKeyDownCS__XNY()
            if (r1 != r3) goto Lbe
            long r5 = androidx.compose.ui.input.key.KeyEvent_androidKt.m3709getKeyZmokQxo(r10)
            androidx.compose.ui.input.key.Key$Companion r1 = androidx.compose.ui.input.key.Key.Companion
            long r7 = r1.m3418getBackspaceEK5gGoQ()
            boolean r3 = androidx.compose.ui.input.key.Key.m3402equalsimpl0(r5, r7)
            if (r3 != 0) goto L8d
            long r5 = androidx.compose.ui.input.key.KeyEvent_androidKt.m3709getKeyZmokQxo(r10)
            long r7 = r1.m3472getDeleteEK5gGoQ()
            boolean r1 = androidx.compose.ui.input.key.Key.m3402equalsimpl0(r5, r7)
            if (r1 == 0) goto Lbe
        L8d:
            java.lang.Object r10 = r0.getValue()
            java.lang.String r10 = (java.lang.String) r10
            int r10 = r10.length()
            if (r10 <= 0) goto Lbb
            android.view.View r10 = r9.$view
            android.view.accessibility.AccessibilityManager r9 = r9.$accessibilityManager
            r9.getClass()
            java.lang.Object r1 = r0.getValue()
            java.lang.String r1 = (java.lang.String) r1
            int r1 = r1.length()
            com.android.systemui.biometrics.ui.view.CredentialPinViewKt.notifyPinTextChanged(r10, r9, r1, r4)
            java.lang.Object r9 = r0.getValue()
            java.lang.String r9 = (java.lang.String) r9
            r10 = 1
            java.lang.String r9 = kotlin.text.StringsKt___StringsKt.dropLast(r9, r10)
            r0.setValue(r9)
        Lbb:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        Lbe:
            int r1 = androidx.compose.ui.input.key.KeyEvent_androidKt.m3710getTypeZmokQxo(r10)
            int r2 = r2.m3706getKeyDownCS__XNY()
            if (r1 != r2) goto L104
            long r1 = androidx.compose.ui.input.key.KeyEvent_androidKt.m3709getKeyZmokQxo(r10)
            androidx.compose.ui.input.key.Key$Companion r3 = androidx.compose.ui.input.key.Key.Companion
            long r5 = r3.m3487getEnterEK5gGoQ()
            boolean r1 = androidx.compose.ui.input.key.Key.m3402equalsimpl0(r1, r5)
            if (r1 != 0) goto Le6
            long r1 = androidx.compose.ui.input.key.KeyEvent_androidKt.m3709getKeyZmokQxo(r10)
            long r5 = r3.m3584getNumPadEnterEK5gGoQ()
            boolean r10 = androidx.compose.ui.input.key.Key.m3402equalsimpl0(r1, r5)
            if (r10 == 0) goto L104
        Le6:
            java.lang.Object r10 = r0.getValue()
            java.lang.String r10 = (java.lang.String) r10
            int r10 = r10.length()
            if (r10 <= 0) goto L101
            kotlinx.coroutines.CoroutineScope r10 = r9.$scope
            com.android.systemui.biometrics.ui.view.CredentialPinViewKt$CredentialPinView$2$1$1 r1 = new com.android.systemui.biometrics.ui.view.CredentialPinViewKt$CredentialPinView$2$1$1
            kotlin.jvm.functions.Function2 r2 = r9.$onVerify
            kotlin.jvm.functions.Function1 r9 = r9.$onSuccess
            r1.<init>(r2, r9, r0, r4)
            r9 = 3
            kotlinx.coroutines.BuildersKt.launch$default(r10, r4, r4, r1, r9)
        L101:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        L104:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.view.CredentialPinViewKt$CredentialPinView$2$1.invoke(java.lang.Object):java.lang.Object");
    }
}
