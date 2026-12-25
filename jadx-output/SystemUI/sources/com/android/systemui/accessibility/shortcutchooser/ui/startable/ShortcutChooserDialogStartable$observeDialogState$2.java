package com.android.systemui.accessibility.shortcutchooser.ui.startable;

import com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel;
import com.android.systemui.accessibility.shortcutchooser.ui.viewmodel.ShortcutChooserDialogViewModel;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShortcutChooserDialogStartable$observeDialogState$2 implements FlowCollector {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShortcutChooserDialogStartable this$0;

    public /* synthetic */ ShortcutChooserDialogStartable$observeDialogState$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                ShortcutChooserDialogViewModel.DialogType dialogType = (ShortcutChooserDialogViewModel.DialogType) obj;
                ShortcutChooserDialogViewModel.DialogType dialogType2 = ShortcutChooserDialogViewModel.DialogType.NONE;
                ShortcutChooserDialogStartable shortcutChooserDialogStartable = this.this$0;
                if (dialogType == dialogType2) {
                    ComponentSystemUIDialog componentSystemUIDialog = shortcutChooserDialogStartable.dialogInstance;
                    if (componentSystemUIDialog != null) {
                        componentSystemUIDialog.dismiss();
                    }
                    shortcutChooserDialogStartable.dialogInstance = null;
                } else if (shortcutChooserDialogStartable.dialogInstance == null) {
                    ShortcutChooserDialogStartable.access$createDialog(shortcutChooserDialogStartable);
                }
                break;
            default:
                AccessibilityTargetModel accessibilityTargetModel = (AccessibilityTargetModel) obj;
                ShortcutChooserDialogStartable shortcutChooserDialogStartable2 = this.this$0;
                if (accessibilityTargetModel == null) {
                    ComponentSystemUIDialog componentSystemUIDialog2 = shortcutChooserDialogStartable2.warningDialogInstance;
                    if (componentSystemUIDialog2 != null) {
                        componentSystemUIDialog2.dismiss();
                    }
                    shortcutChooserDialogStartable2.warningDialogInstance = null;
                } else if (shortcutChooserDialogStartable2.warningDialogInstance == null) {
                    ShortcutChooserDialogStartable.access$showWarningDialog(shortcutChooserDialogStartable2, accessibilityTargetModel);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
