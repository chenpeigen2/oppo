package com.android.systemui.ambient.touch.scrim;

import com.android.systemui.dreams.DreamOverlayContainerViewController;
import com.android.systemui.shade.ShadeExpansionChangeEvent;
import java.lang.invoke.VarHandle;
import java.util.HashSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerlessScrimController$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BouncerlessScrimController f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BouncerlessScrimController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BouncerlessScrimController bouncerlessScrimController = this.f$0;
                bouncerlessScrimController.mCallbacks.remove((DreamOverlayContainerViewController.AnonymousClass1) this.f$1);
                break;
            case 1:
                BouncerlessScrimController bouncerlessScrimController2 = this.f$0;
                bouncerlessScrimController2.mCallbacks.add((DreamOverlayContainerViewController.AnonymousClass1) this.f$1);
                break;
            default:
                BouncerlessScrimController bouncerlessScrimController3 = this.f$0;
                ShadeExpansionChangeEvent shadeExpansionChangeEvent = (ShadeExpansionChangeEvent) this.f$1;
                HashSet hashSet = bouncerlessScrimController3.mCallbacks;
                BouncerlessScrimController$$ExternalSyntheticLambda4 bouncerlessScrimController$$ExternalSyntheticLambda4 = new BouncerlessScrimController$$ExternalSyntheticLambda4();
                bouncerlessScrimController$$ExternalSyntheticLambda4.f$0 = shadeExpansionChangeEvent;
                VarHandle.storeStoreFence();
                hashSet.forEach(bouncerlessScrimController$$ExternalSyntheticLambda4);
                break;
        }
    }
}
