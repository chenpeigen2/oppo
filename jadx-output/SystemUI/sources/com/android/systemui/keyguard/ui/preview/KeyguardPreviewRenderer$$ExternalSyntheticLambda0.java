package com.android.systemui.keyguard.ui.preview;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class KeyguardPreviewRenderer$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardPreviewRenderer f$0;

    public /* synthetic */ KeyguardPreviewRenderer$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        KeyguardPreviewRenderer keyguardPreviewRenderer = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        switch (i) {
            case 0:
                return KeyguardPreviewRenderer.$r8$lambda$HWjWu4mHN_UXxlIFxsH8HoSFaJY(keyguardPreviewRenderer, iIntValue);
            default:
                return KeyguardPreviewRenderer.$r8$lambda$8qaTDmP5_Lv0r08n3BnsCiT4EoM(keyguardPreviewRenderer, iIntValue);
        }
    }
}
