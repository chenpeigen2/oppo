package com.android.systemui.communal.ui.compose.section;

import com.android.systemui.communal.ui.viewmodel.HubOnboardingViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HubOnboardingSection {
    public static final Companion Companion = new Companion();
    public static final long SHOW_BOTTOMSHEET_DELAY_MS;
    private final SystemUIDialogFactory dialogFactory;
    private final HubOnboardingViewModel.Factory viewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getSHOW_BOTTOMSHEET_DELAY_MS-UwyO8pc, reason: not valid java name */
        public final long m5670getSHOW_BOTTOMSHEET_DELAY_MSUwyO8pc() {
            return HubOnboardingSection.SHOW_BOTTOMSHEET_DELAY_MS;
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        SHOW_BOTTOMSHEET_DELAY_MS = DurationKt.toDuration(1000, DurationUnit.MILLISECONDS);
    }

    public HubOnboardingSection(HubOnboardingViewModel.Factory factory, SystemUIDialogFactory systemUIDialogFactory) {
        this.viewModelFactory = factory;
        this.dialogFactory = systemUIDialogFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void BottomSheet(androidx.compose.runtime.Composer r12, int r13) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.section.HubOnboardingSection.BottomSheet(androidx.compose.runtime.Composer, int):void");
    }
}
