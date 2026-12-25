package com.android.systemui.bouncer.ui.composable;

import android.app.Dialog;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.MutableState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PinInputDisplayKt$SimArea$lambda$45$lambda$44$$inlined$onDispose$1 implements DisposableEffectResult {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MutableState $unlockDialog$delegate$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        switch (this.$r8$classId) {
            case 0:
                MutableState mutableState = this.$unlockDialog$delegate$inlined;
                Dialog dialog = (Dialog) mutableState.getValue();
                if (dialog != null) {
                    dialog.hide();
                }
                mutableState.setValue(null);
                break;
            default:
                MutableState mutableState2 = this.$unlockDialog$delegate$inlined;
                Dialog dialog2 = (Dialog) mutableState2.getValue();
                if (dialog2 != null) {
                    dialog2.hide();
                }
                mutableState2.setValue(null);
                break;
        }
    }
}
