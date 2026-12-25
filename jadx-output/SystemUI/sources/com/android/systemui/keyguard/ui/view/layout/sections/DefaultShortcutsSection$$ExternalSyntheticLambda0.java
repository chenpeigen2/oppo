package com.android.systemui.keyguard.ui.view.layout.sections;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DefaultShortcutsSection$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DefaultShortcutsSection f$0;

    public /* synthetic */ DefaultShortcutsSection$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        DefaultShortcutsSection defaultShortcutsSection = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        switch (i) {
            case 0:
                return DefaultShortcutsSection.$r8$lambda$uObhCViFyLfvoWMmcuLn6t1lgXY(defaultShortcutsSection, iIntValue);
            default:
                return DefaultShortcutsSection.m6038$r8$lambda$pL8pUAmlZ4O8VtT1e44gleyRRs(defaultShortcutsSection, iIntValue);
        }
    }
}
