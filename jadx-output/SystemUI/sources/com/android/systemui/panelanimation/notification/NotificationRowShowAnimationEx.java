package com.android.systemui.panelanimation.notification;

import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.notification.NotificationEx;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.StackScrollAlgorithm;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.oplus.systemui.notification.row.OplusShelfEx;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationRowShowAnimationEx implements NotificationEx {
    public Pair<Integer, Integer> calculateStackHeightAndTranslationY(float f) {
        return new Pair<>(0, 0);
    }

    public boolean canSkipAlphaScaleUpdateDuringScroll(AmbientState ambientState, View view) {
        return false;
    }

    public void clearShowAnimationState(ExpandableView expandableView) {
    }

    public void expandedNoAnimation() {
    }

    public float getNotificationAlpha(float f, float f2) {
        return f;
    }

    public boolean getUseLayeredAnimation() {
        return false;
    }

    public float getViewNegativeExpandOffset(View view) {
        return 0.0f;
    }

    public boolean isSpacingAnimationRunning(View view) {
        return false;
    }

    public void onResetViewStates(AmbientState ambientState, ViewGroup viewGroup) {
    }

    public void onStatusBarStateChanged(NotificationStackScrollLayout notificationStackScrollLayout, int i) {
    }

    public void updateShelfPosition(OplusShelfEx oplusShelfEx, NotificationStackScrollLayout notificationStackScrollLayout, AmbientState ambientState, ViewState viewState, ExpandableViewState expandableViewState, int i) {
    }

    public void updateViewAlphaAndScale(ExpandableView expandableView, ViewState viewState, AmbientState ambientState, StackScrollAlgorithm.StackScrollAlgorithmState stackScrollAlgorithmState, ViewGroup viewGroup) {
    }
}
