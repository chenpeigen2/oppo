package com.android.systemui.keyguard.ui.composable;

import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenTouchHandlingKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ KeyguardTouchHandlingViewModel f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyguardTouchHandlingViewModel keyguardTouchHandlingViewModel = this.f$0;
        String str = this.f$1;
        String str2 = this.f$2;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        ArrayList arrayList = new ArrayList();
        if (keyguardTouchHandlingViewModel.isLongPressHandlingEnabled()) {
            LockscreenTouchHandlingKt$$ExternalSyntheticLambda3 lockscreenTouchHandlingKt$$ExternalSyntheticLambda3 = new LockscreenTouchHandlingKt$$ExternalSyntheticLambda3(0);
            lockscreenTouchHandlingKt$$ExternalSyntheticLambda3.f$0 = keyguardTouchHandlingViewModel;
            VarHandle.storeStoreFence();
            arrayList.add(new CustomAccessibilityAction(str, lockscreenTouchHandlingKt$$ExternalSyntheticLambda3));
        }
        if (keyguardTouchHandlingViewModel.isCommunalAvailable()) {
            LockscreenTouchHandlingKt$$ExternalSyntheticLambda3 lockscreenTouchHandlingKt$$ExternalSyntheticLambda32 = new LockscreenTouchHandlingKt$$ExternalSyntheticLambda3(1);
            lockscreenTouchHandlingKt$$ExternalSyntheticLambda32.f$0 = keyguardTouchHandlingViewModel;
            VarHandle.storeStoreFence();
            arrayList.add(new CustomAccessibilityAction(str2, lockscreenTouchHandlingKt$$ExternalSyntheticLambda32));
        }
        SemanticsPropertiesKt.setCustomActions(semanticsPropertyReceiver, arrayList);
        return Unit.INSTANCE;
    }
}
