package com.android.systemui.bouncer.ui.composable;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PinBouncerKt$pinPadButtonInput$1$1 implements Function1 {
    public /* synthetic */ Function0 $onClicked;
    public /* synthetic */ String $onLongClickLabel;
    public /* synthetic */ Function0 $onLongPressed;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.composable.PinBouncerKt$pinPadButtonInput$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function0 {
        public /* synthetic */ Function0 $onClicked;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            switch (this.$r8$classId) {
                case 0:
                    this.$onClicked.invoke();
                    break;
                default:
                    this.$onClicked.invoke();
                    break;
            }
            return Boolean.TRUE;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        String str = this.$onLongClickLabel;
        Function0 function0 = this.$onClicked;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$onClicked = function0;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onClick(semanticsPropertyReceiver, str, anonymousClass1);
        Function0 function02 = this.$onLongPressed;
        if (function02 != null) {
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
            anonymousClass12.$onClicked = function02;
            VarHandle.storeStoreFence();
            SemanticsPropertiesKt.onLongClick(semanticsPropertyReceiver, str, anonymousClass12);
        }
        return Unit.INSTANCE;
    }
}
