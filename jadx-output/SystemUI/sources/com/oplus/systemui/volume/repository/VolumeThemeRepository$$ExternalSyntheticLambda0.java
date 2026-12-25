package com.oplus.systemui.volume.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class VolumeThemeRepository$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VolumeThemeRepository f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        VolumeThemeRepository volumeThemeRepository = this.f$0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (i) {
            case 0:
                volumeThemeRepository.isOS17AccessoryButtonBgReplaced = zBooleanValue;
                break;
            case 1:
                volumeThemeRepository.isLegacyAccessoryButtonBgReplaced = zBooleanValue;
                break;
            default:
                volumeThemeRepository.isSettingButtonBgReplaced = zBooleanValue;
                break;
        }
        return Unit.INSTANCE;
    }
}
