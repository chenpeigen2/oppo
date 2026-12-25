package com.android.systemui.keyguard.ui.view.layout.blueprints;

import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.view.layout.sections.AccessibilityActionsSection;
import com.android.systemui.keyguard.ui.view.layout.sections.AodBurnInSection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultDeviceEntrySection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultSettingsPopupMenuSection;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultStatusBarSection;
import com.android.systemui.keyguard.ui.view.layout.sections.KeyguardSliceViewSection;
import com.android.systemui.keyguard.ui.view.layout.sections.SmartspaceSection;
import com.android.systemui.keyguard.ui.view.layout.sections.SplitShadeGuidelines;
import com.android.systemui.keyguard.ui.view.layout.sections.SplitShadeMediaSection;
import com.android.systemui.keyguard.ui.view.layout.sections.SplitShadeNotificationStackScrollLayoutSection;
import java.util.Optional;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SplitShadeKeyguardBlueprint$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ AccessibilityActionsSection f$0;
    public /* synthetic */ Optional f$1;
    public /* synthetic */ SplitShadeMediaSection f$10;
    public /* synthetic */ DefaultDeviceEntrySection f$11;
    public /* synthetic */ DefaultSettingsPopupMenuSection f$2;
    public /* synthetic */ Optional f$3;
    public /* synthetic */ DefaultStatusBarSection f$4;
    public /* synthetic */ SplitShadeNotificationStackScrollLayoutSection f$5;
    public /* synthetic */ SplitShadeGuidelines f$6;
    public /* synthetic */ SmartspaceSection f$7;
    public /* synthetic */ AodBurnInSection f$8;
    public /* synthetic */ KeyguardSliceViewSection f$9;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AccessibilityActionsSection accessibilityActionsSection = this.f$0;
        Optional optional = this.f$1;
        return CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new KeyguardSection[]{((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardSection().getClockSection(), ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardSection().getKgdMaskSection(), accessibilityActionsSection, ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardSection().getKeyguardBottomAreaSection(), optional.orElse(null), this.f$2, this.f$3.orElse(null), this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, this.f$11});
    }
}
