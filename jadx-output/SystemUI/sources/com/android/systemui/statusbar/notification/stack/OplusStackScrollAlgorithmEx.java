package com.android.systemui.statusbar.notification.stack;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.notification.NotificationEx;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.StackScrollAlgorithm;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusStackScrollAlgorithmEx implements NotificationEx {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public void afterResetViewStates(ViewGroup viewGroup, StackScrollAlgorithm.StackScrollAlgorithmState stackScrollAlgorithmState, AmbientState ambientState) {
    }

    public float calculateNotificationStackDrawStart(ViewGroup viewGroup, AmbientState ambientState) {
        if (ambientState == null || ambientState.isOnKeyguard()) {
            return 0.0f;
        }
        return ambientState.getStackY() - ambientState.getScrollY();
    }

    public int getClipBottomAmount(boolean z, ExpandableView expandableView) {
        return 0;
    }

    public float getNotificationMarginWithScrim() {
        return 0.0f;
    }

    public float getNotificationScrimPadding(Context context) {
        return 0.0f;
    }

    public float getQuickQsOffsetHeight() {
        return 0.0f;
    }

    public float getShelfStart(float f, float f2, int i) {
        return (f - i) - f2;
    }

    public boolean getTiltShiftBlurEnabled() {
        return false;
    }

    public boolean hasPinnedHeadsUp() {
        return false;
    }

    public void hidingSeedlingContainerIfNeeded(View view, ViewGroup viewGroup) {
    }

    public void initAlgorithmStateStart() {
    }

    public void initView(Context context) {
    }

    public boolean isSeedlingContainer(View view) {
        return false;
    }

    public void setYTranslation(ExpandableViewState expandableViewState, float f, ExpandableNotificationRow expandableNotificationRow, ViewGroup viewGroup) {
        float yTranslation = expandableViewState.getYTranslation();
        if (yTranslation >= f) {
            f = yTranslation;
        }
        expandableViewState.setYTranslation(f, "NotificationStackScrollAlgorithm.setYTranslation");
    }

    public void updateLifecycle() {
    }

    public void updateNotGoneCount() {
    }

    public void updateNotGoneIndex(StackScrollAlgorithm.StackScrollAlgorithmState stackScrollAlgorithmState, ExpandableView expandableView) {
    }
}
