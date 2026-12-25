package com.android.systemui.bluetooth.qsdialog;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BluetoothDetailsContentManager$bind$4$2 extends View.AccessibilityDelegate {
    public final /* synthetic */ Object $contentView;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BluetoothDetailsContentManager$bind$4$2(Object obj, int i) {
        this.$r8$classId = i;
        this.$contentView = obj;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.$r8$classId) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), ((View) this.$contentView).getContext().getString(R.string.quick_settings_bluetooth_audio_sharing_button_accessibility)));
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), ((DeviceItem) this.$contentView).getActionAccessibilityLabel()));
                break;
        }
    }
}
