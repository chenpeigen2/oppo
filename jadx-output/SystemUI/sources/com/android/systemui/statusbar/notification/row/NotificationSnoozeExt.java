package com.android.systemui.statusbar.notification.row;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class NotificationSnoozeExt {
    private final Context context;
    public NotificationSnooze snooze;
    public int snoozeViewCollapsedPadding;
    public int snoozeViewExpandedPadding;

    public NotificationSnoozeExt(Context context) {
        this.context = context;
    }

    public final void bind(NotificationSnooze notificationSnooze) {
        setSnooze(notificationSnooze);
    }

    public void expandAnimationEnd(ViewGroup viewGroup, boolean z, boolean z2) {
        if (z || z2) {
            return;
        }
        viewGroup.setVisibility(4);
        viewGroup.setAlpha(0.0f);
    }

    public final Context getContext() {
        return this.context;
    }

    public final NotificationSnooze getSnooze() {
        NotificationSnooze notificationSnooze = this.snooze;
        if (notificationSnooze != null) {
            return notificationSnooze;
        }
        return null;
    }

    public final int getSnoozeViewCollapsedPadding() {
        return this.snoozeViewCollapsedPadding;
    }

    public final int getSnoozeViewExpandedPadding() {
        return this.snoozeViewExpandedPadding;
    }

    public boolean initRes() {
        return false;
    }

    public void onExpandAnimationStart(boolean z, boolean z2) {
    }

    public void playTogether(AnimatorSet animatorSet, ObjectAnimator objectAnimator, ObjectAnimator objectAnimator2) {
        if (objectAnimator != null) {
            animatorSet.playTogether(objectAnimator, objectAnimator2);
        }
    }

    public ObjectAnimator setDividerAnimIfNeed(View view, boolean z) {
        if (view == null) {
            return null;
        }
        return ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), z ? 1.0f : 0.0f);
    }

    public final void setSnooze(NotificationSnooze notificationSnooze) {
        this.snooze = notificationSnooze;
    }

    public final void setSnoozeViewCollapsedPadding(int i) {
        this.snoozeViewCollapsedPadding = i;
    }

    public final void setSnoozeViewExpandedPadding(int i) {
        this.snoozeViewExpandedPadding = i;
    }

    public boolean showSnoozeOptions(boolean z) {
        return false;
    }
}
