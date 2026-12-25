package com.oplus.systemui.panelanimation;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusPanelAnimationExImpl$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusPanelAnimationExImpl f$0;

    public /* synthetic */ OplusPanelAnimationExImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OplusPanelAnimationExImpl oplusPanelAnimationExImpl = this.f$0;
        switch (i) {
            case 0:
                return OplusPanelAnimationExImpl.$r8$lambda$Cg5vUqszVL1AxP797y47CSh3SDw(oplusPanelAnimationExImpl);
            case 1:
                return OplusPanelAnimationExImpl.m10355$r8$lambda$7cyol_fO3bzc9vR7xbZw7O1SI(oplusPanelAnimationExImpl);
            default:
                return Float.valueOf(oplusPanelAnimationExImpl.getThresholdForTranslationY());
        }
    }
}
