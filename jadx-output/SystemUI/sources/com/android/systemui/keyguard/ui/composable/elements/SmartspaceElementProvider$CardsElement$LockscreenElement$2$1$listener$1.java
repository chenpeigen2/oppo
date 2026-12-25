package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.MutableState;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SmartspaceElementProvider$CardsElement$LockscreenElement$2$1$listener$1 implements BcSmartspaceDataPlugin.SmartspaceTargetListener {
    public /* synthetic */ MutableState $hasTargets$delegate;

    @Override // com.android.systemui.plugins.BcSmartspaceDataPlugin.SmartspaceTargetListener
    public final void onSmartspaceTargetsUpdated(List list) {
        MutableState mutableState = this.$hasTargets$delegate;
        list.getClass();
        mutableState.setValue(Boolean.valueOf(list.size() > 0));
    }
}
