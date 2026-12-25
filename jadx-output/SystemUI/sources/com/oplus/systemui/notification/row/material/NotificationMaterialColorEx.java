package com.oplus.systemui.notification.row.material;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import java.util.List;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class NotificationMaterialColorEx {
    private final StateFlow blurMode;
    private final StateFlow currentMaterialColor;
    private final StateFlow isKeyguardReverseColor;
    private final StateFlow isMaterialColor;

    public NotificationMaterialColorEx() {
        Boolean bool = Boolean.FALSE;
        this.isMaterialColor = StateFlowKt.MutableStateFlow(bool);
        this.currentMaterialColor = StateFlowKt.MutableStateFlow(MaterialColorMode.UNINITIATED);
        this.isKeyguardReverseColor = StateFlowKt.MutableStateFlow(bool);
        this.blurMode = StateFlowKt.MutableStateFlow(NotificationBlurMode.UNINITIATED);
    }

    public void applyColorModeForHeadsUp(ExpandableNotificationRow expandableNotificationRow, boolean z, boolean z2) {
    }

    public void applyColorModeForRow(ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode) {
    }

    public void applyColorTransition(ExpandableNotificationRow expandableNotificationRow, float f, float f2) {
    }

    public StateFlow getBlurMode() {
        return this.blurMode;
    }

    public NotificationBlurMode getBlurModeForRow(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        return NotificationBlurMode.UNINITIATED;
    }

    public MaterialColorMode getColorModeForRow(ExpandableNotificationRow expandableNotificationRow) {
        return MaterialColorMode.UNINITIATED;
    }

    public StateFlow getCurrentMaterialColor() {
        return this.currentMaterialColor;
    }

    public StateFlow isKeyguardReverseColor() {
        return this.isKeyguardReverseColor;
    }

    public StateFlow isMaterialColor() {
        return this.isMaterialColor;
    }

    public void updateColorOnModeChanged(ExpandableNotificationRow expandableNotificationRow) {
    }

    public void updateNotificationColorMode(ExpandableNotificationRow expandableNotificationRow) {
    }

    public void updateNotificationColorMode(List<? extends ExpandableView> list, AmbientState ambientState) {
    }
}
