package com.android.systemui.dreams;

import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamOverlayService$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DreamOverlayService f$0;

    public /* synthetic */ DreamOverlayService$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        DreamOverlayService dreamOverlayService = this.f$0;
        switch (i) {
            case 0:
                boolean z = DreamOverlayService.DEBUG;
                dreamOverlayService.mCommunalAvailable = ((Boolean) obj).booleanValue();
                if (dreamOverlayService.mStarted && !dreamOverlayService.mCommunalSettingsInteractor.isV2FlagEnabled()) {
                    dreamOverlayService.redirectWake(dreamOverlayService.mCommunalAvailable);
                    break;
                }
                break;
            case 1:
                boolean z2 = DreamOverlayService.DEBUG;
                DreamOverlayService$$ExternalSyntheticLambda8 dreamOverlayService$$ExternalSyntheticLambda8 = new DreamOverlayService$$ExternalSyntheticLambda8(2);
                dreamOverlayService$$ExternalSyntheticLambda8.f$0 = dreamOverlayService;
                dreamOverlayService$$ExternalSyntheticLambda8.f$1 = (Boolean) obj;
                VarHandle.storeStoreFence();
                dreamOverlayService.dreamScopedExecute("bouncer showing changed", dreamOverlayService$$ExternalSyntheticLambda8);
                break;
            case 2:
                boolean z3 = DreamOverlayService.DEBUG;
                DreamOverlayService$$ExternalSyntheticLambda7 dreamOverlayService$$ExternalSyntheticLambda7 = new DreamOverlayService$$ExternalSyntheticLambda7(0);
                dreamOverlayService$$ExternalSyntheticLambda7.f$0 = dreamOverlayService;
                dreamOverlayService$$ExternalSyntheticLambda7.f$1 = (Set) obj;
                VarHandle.storeStoreFence();
                dreamOverlayService.dreamScopedExecute("overlays changed", dreamOverlayService$$ExternalSyntheticLambda7);
                break;
            case 3:
                boolean z4 = DreamOverlayService.DEBUG;
                DreamOverlayService$$ExternalSyntheticLambda8 dreamOverlayService$$ExternalSyntheticLambda82 = new DreamOverlayService$$ExternalSyntheticLambda8(1);
                dreamOverlayService$$ExternalSyntheticLambda82.f$0 = dreamOverlayService;
                dreamOverlayService$$ExternalSyntheticLambda82.f$1 = (Boolean) obj;
                VarHandle.storeStoreFence();
                dreamOverlayService.dreamScopedExecute("update biometric prompt showing", dreamOverlayService$$ExternalSyntheticLambda82);
                break;
            default:
                boolean z5 = DreamOverlayService.DEBUG;
                DreamOverlayService$$ExternalSyntheticLambda8 dreamOverlayService$$ExternalSyntheticLambda83 = new DreamOverlayService$$ExternalSyntheticLambda8(0);
                dreamOverlayService$$ExternalSyntheticLambda83.f$0 = dreamOverlayService;
                dreamOverlayService$$ExternalSyntheticLambda83.f$1 = (Boolean) obj;
                VarHandle.storeStoreFence();
                dreamOverlayService.dreamScopedExecute("update dream switcher dialog showing", dreamOverlayService$$ExternalSyntheticLambda83);
                break;
        }
    }
}
