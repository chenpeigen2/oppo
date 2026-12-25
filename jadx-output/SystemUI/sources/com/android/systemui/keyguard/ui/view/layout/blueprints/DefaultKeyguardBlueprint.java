package com.android.systemui.keyguard.ui.view.layout.blueprints;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.shared.model.KeyguardBlueprint;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.view.layout.sections.AccessibilityActionsSection;
import com.android.systemui.keyguard.ui.view.layout.sections.AodBurnInSection;
import com.android.systemui.keyguard.ui.view.layout.sections.AodNotificationIconsSection;
import com.android.systemui.keyguard.ui.view.layout.sections.AodPromotedNotificationSection;
import com.android.systemui.keyguard.ui.view.layout.sections.ClockSection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultDeviceEntrySection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultIndicationAreaSection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultNotificationStackScrollLayoutSection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultSettingsPopupMenuSection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultShortcutsSection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultStatusBarSection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultUdfpsAccessibilityOverlaySection;
import com.android.systemui.keyguard.ui.view.layout.sections.KeyguardSliceViewSection;
import com.android.systemui.keyguard.ui.view.layout.sections.SmartspaceSection;
import java.util.List;
import java.util.Optional;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.optionals.OptionalsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DefaultKeyguardBlueprint implements KeyguardBlueprint {
    public static final Companion Companion = new Companion();
    public static final String DEFAULT = "default";
    private final String id = "default";
    private final List<KeyguardSection> sections;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultKeyguardBlueprint(AccessibilityActionsSection accessibilityActionsSection, DefaultIndicationAreaSection defaultIndicationAreaSection, DefaultDeviceEntrySection defaultDeviceEntrySection, DefaultShortcutsSection defaultShortcutsSection, Optional<KeyguardSection> optional, DefaultSettingsPopupMenuSection defaultSettingsPopupMenuSection, Optional<KeyguardSection> optional2, DefaultStatusBarSection defaultStatusBarSection, DefaultNotificationStackScrollLayoutSection defaultNotificationStackScrollLayoutSection, AodPromotedNotificationSection aodPromotedNotificationSection, AodNotificationIconsSection aodNotificationIconsSection, AodBurnInSection aodBurnInSection, ClockSection clockSection, SmartspaceSection smartspaceSection, KeyguardSliceViewSection keyguardSliceViewSection, DefaultUdfpsAccessibilityOverlaySection defaultUdfpsAccessibilityOverlaySection) {
        this.sections = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new KeyguardSection[]{((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardSection().getKgdMaskSection(), ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardSection().getClockSection(), accessibilityActionsSection, ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardSection().getKeyguardBottomAreaSection(), OptionalsKt.getOrNull(optional), defaultSettingsPopupMenuSection, OptionalsKt.getOrNull(optional2), defaultStatusBarSection, defaultNotificationStackScrollLayoutSection, aodPromotedNotificationSection, smartspaceSection, aodBurnInSection, keyguardSliceViewSection, defaultDeviceEntrySection, defaultUdfpsAccessibilityOverlaySection});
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
        return this.sections;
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
