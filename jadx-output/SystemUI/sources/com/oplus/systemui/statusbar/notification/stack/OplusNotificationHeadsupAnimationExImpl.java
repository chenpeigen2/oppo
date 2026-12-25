package com.oplus.systemui.statusbar.notification.stack;

import android.animation.ObjectAnimator;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.PhysicsPropertyAnimator;
import com.android.systemui.statusbar.notification.stack.NotificationHeadsUpAnimationEx;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.oplus.systemui.notification.extend.OplusNotificationEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusNotificationHeadsupAnimationExImpl extends NotificationHeadsUpAnimationEx implements OplusNotificationEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusNotificationHeadsupAnimationExImpl";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationHeadsUpAnimationEx
    public void beforeCancelTranslationYAnimation(ObjectAnimator objectAnimator, View view) {
        if (objectAnimator == null || view == null) {
            return;
        }
        PhysicsPropertyAnimator.Companion companion = PhysicsPropertyAnimator.Companion;
        view.setTag(R.id.translation_y_animator_tag, null);
        view.setTag(ViewState.TAG_START_TRANSLATION_Y, null);
        view.setTag(ViewState.TAG_END_TRANSLATION_Y, null);
    }
}
