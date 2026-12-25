package com.android.systemui.bouncer.ui.viewmodel;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerOverlayContentViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BouncerOverlayContentViewModel f$0;

    public /* synthetic */ BouncerOverlayContentViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.f$0;
        switch (i) {
            case 0:
                bouncerOverlayContentViewModel.faceAuthInteractor.onAccessibilityAction();
                break;
            case 5:
                KProperty[] kPropertyArr = BouncerOverlayContentViewModel.$$delegatedProperties;
                break;
        }
        return bouncerOverlayContentViewModel.getAuthMethodViewModel();
    }
}
