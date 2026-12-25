package com.android.systemui.keyguard.ui.view.layout.blueprints;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.keyguard.shared.model.KeyguardBlueprint;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.view.layout.sections.AccessibilityActionsSection;
import com.android.systemui.keyguard.ui.view.layout.sections.AodBurnInSection;
import com.android.systemui.keyguard.ui.view.layout.sections.AodNotificationIconsSection;
import com.android.systemui.keyguard.ui.view.layout.sections.AodPromotedNotificationSection;
import com.android.systemui.keyguard.ui.view.layout.sections.ClockSection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultDeviceEntrySection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultIndicationAreaSection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultSettingsPopupMenuSection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultShortcutsSection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultStatusBarSection;
import com.android.systemui.keyguard.ui.view.layout.sections.KeyguardSliceViewSection;
import com.android.systemui.keyguard.ui.view.layout.sections.SmartspaceSection;
import com.android.systemui.keyguard.ui.view.layout.sections.SplitShadeGuidelines;
import com.android.systemui.keyguard.ui.view.layout.sections.SplitShadeMediaSection;
import com.android.systemui.keyguard.ui.view.layout.sections.SplitShadeNotificationStackScrollLayoutSection;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Optional;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SplitShadeKeyguardBlueprint implements KeyguardBlueprint {
    public static final Companion Companion = new Companion();
    public static final String ID = "split-shade";
    private final String id = ID;
    private final Lazy sections$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SplitShadeKeyguardBlueprint(AccessibilityActionsSection accessibilityActionsSection, DefaultIndicationAreaSection defaultIndicationAreaSection, DefaultDeviceEntrySection defaultDeviceEntrySection, DefaultShortcutsSection defaultShortcutsSection, Optional<KeyguardSection> optional, DefaultSettingsPopupMenuSection defaultSettingsPopupMenuSection, Optional<KeyguardSection> optional2, DefaultStatusBarSection defaultStatusBarSection, SplitShadeNotificationStackScrollLayoutSection splitShadeNotificationStackScrollLayoutSection, SplitShadeGuidelines splitShadeGuidelines, AodPromotedNotificationSection aodPromotedNotificationSection, AodNotificationIconsSection aodNotificationIconsSection, AodBurnInSection aodBurnInSection, ClockSection clockSection, KeyguardSliceViewSection keyguardSliceViewSection, SmartspaceSection smartspaceSection, SplitShadeMediaSection splitShadeMediaSection) {
        SplitShadeKeyguardBlueprint$$ExternalSyntheticLambda0 splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0 = new SplitShadeKeyguardBlueprint$$ExternalSyntheticLambda0();
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$0 = accessibilityActionsSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$1 = optional;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$2 = defaultSettingsPopupMenuSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$3 = optional2;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$4 = defaultStatusBarSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$5 = splitShadeNotificationStackScrollLayoutSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$6 = splitShadeGuidelines;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$7 = smartspaceSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$8 = aodBurnInSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$9 = keyguardSliceViewSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$10 = splitShadeMediaSection;
        splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0.f$11 = defaultDeviceEntrySection;
        VarHandle.storeStoreFence();
        this.sections$delegate = LazyKt__LazyJVMKt.lazy(splitShadeKeyguardBlueprint$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardBlueprint
    public /* bridge */ /* synthetic */ void applyConstraints(ConstraintSet constraintSet) {
        super.applyConstraints(constraintSet);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardBlueprint
    public String getId() {
        return this.id;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardBlueprint
    public List<KeyguardSection> getSections() {
        return (List) this.sections$delegate.getValue();
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardBlueprint
    public /* bridge */ /* synthetic */ void rebuildViews(ConstraintLayout constraintLayout, List list, boolean z) {
        super.rebuildViews(constraintLayout, list, z);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardBlueprint
    public /* bridge */ /* synthetic */ void replaceViews(ConstraintLayout constraintLayout, KeyguardBlueprint keyguardBlueprint, List list, boolean z) {
        super.replaceViews(constraintLayout, keyguardBlueprint, list, z);
    }
}
