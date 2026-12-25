package com.oplus.systemui.keyguard;

import com.android.systemui.keyguard.OplusKeyguardSectionEx;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.view.layout.sections.OplusClockSection;
import com.oplus.systemui.keyguard.ui.view.section.OplusKgdMaskSection;
import com.oplus.systemui.keyguard.ui.view.sections.OplusDefaultBottomAreaSection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardSectionExImpl extends OplusKeyguardSectionEx {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusKeyguardSectionExImpl";
    private final OplusClockSection clockSectionSection;
    private final OplusDefaultBottomAreaSection defaultBottomAreaSection;
    private final OplusKgdMaskSection kgdMaskSection;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusKeyguardSectionExImpl(OplusDefaultBottomAreaSection oplusDefaultBottomAreaSection, OplusClockSection oplusClockSection, OplusKgdMaskSection oplusKgdMaskSection) {
        this.defaultBottomAreaSection = oplusDefaultBottomAreaSection;
        this.clockSectionSection = oplusClockSection;
        this.kgdMaskSection = oplusKgdMaskSection;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardSectionEx
    public KeyguardSection getClockSection() {
        return this.clockSectionSection;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardSectionEx
    public KeyguardSection getKeyguardBottomAreaSection() {
        return this.defaultBottomAreaSection;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardSectionEx
    public KeyguardSection getKgdMaskSection() {
        return this.kgdMaskSection;
    }
}
