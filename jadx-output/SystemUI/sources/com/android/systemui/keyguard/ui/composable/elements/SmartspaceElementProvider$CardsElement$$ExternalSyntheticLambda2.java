package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.MutableState;
import com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmartspaceElementProvider$CardsElement$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SmartspaceElementProvider f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ SmartspaceElementProvider$CardsElement$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                SmartspaceElementProvider smartspaceElementProvider = this.f$0;
                MutableState mutableState = (MutableState) this.f$1;
                SmartspaceElementProvider$CardsElement$LockscreenElement$2$1$listener$1 smartspaceElementProvider$CardsElement$LockscreenElement$2$1$listener$1 = new SmartspaceElementProvider$CardsElement$LockscreenElement$2$1$listener$1();
                smartspaceElementProvider$CardsElement$LockscreenElement$2$1$listener$1.$hasTargets$delegate = mutableState;
                VarHandle.storeStoreFence();
                smartspaceElementProvider.smartspaceController.addListener(smartspaceElementProvider$CardsElement$LockscreenElement$2$1$listener$1);
                SmartspaceElementProvider$CardsElement$LockscreenElement$lambda$8$lambda$7$$inlined$onDispose$1 smartspaceElementProvider$CardsElement$LockscreenElement$lambda$8$lambda$7$$inlined$onDispose$1 = new SmartspaceElementProvider$CardsElement$LockscreenElement$lambda$8$lambda$7$$inlined$onDispose$1();
                smartspaceElementProvider$CardsElement$LockscreenElement$lambda$8$lambda$7$$inlined$onDispose$1.this$0 = smartspaceElementProvider;
                smartspaceElementProvider$CardsElement$LockscreenElement$lambda$8$lambda$7$$inlined$onDispose$1.$listener$inlined = smartspaceElementProvider$CardsElement$LockscreenElement$2$1$listener$1;
                VarHandle.storeStoreFence();
                return smartspaceElementProvider$CardsElement$LockscreenElement$lambda$8$lambda$7$$inlined$onDispose$1;
            default:
                return SmartspaceElementProvider.CardsElement.$r8$lambda$ZkNrUqNYRYtRMq3cRspnf_Kgp5o(this.f$0, (SmartspaceElementProvider.CardsElement) this.f$1);
        }
    }
}
