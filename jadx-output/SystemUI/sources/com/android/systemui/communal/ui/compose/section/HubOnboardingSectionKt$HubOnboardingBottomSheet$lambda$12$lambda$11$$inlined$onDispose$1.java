package com.android.systemui.communal.ui.compose.section;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.MutableState;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HubOnboardingSectionKt$HubOnboardingBottomSheet$lambda$12$lambda$11$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ MutableState $dialog$delegate$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        MutableState mutableState = this.$dialog$delegate$inlined;
        ComponentSystemUIDialog componentSystemUIDialog = (ComponentSystemUIDialog) mutableState.getValue();
        if (componentSystemUIDialog != null) {
            componentSystemUIDialog.cancel();
        }
        mutableState.setValue(null);
    }
}
