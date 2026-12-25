package com.oplus.systemui.separate;

import com.android.systemui.panelanimation.PanelAnimationEx;
import com.oplus.systemui.separate.OplusQSSimpleHeader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQSSimpleHeader$elementShowingChangeListener$1 implements PanelAnimationEx.ElementShowingChangeListener {
    public /* synthetic */ OplusQSSimpleHeader this$0;

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ElementShowingChangeListener
    public final void onElementShowingChanged() {
        OplusQSSimpleHeader oplusQSSimpleHeader = this.this$0;
        OplusQSSimpleHeader.Companion companion = OplusQSSimpleHeader.Companion;
        oplusQSSimpleHeader.updateClickAbilities();
    }
}
