package com.android.systemui.statusbar.phone;

import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.animation.back.BackAnimationSpecForSysUiKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface DialogDelegate {
    default void beforeCreate(Dialog dialog, Bundle bundle) {
    }

    default void beforeDismiss(Dialog dialog) {
    }

    default boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return false;
    }

    default BackAnimationSpec getBackAnimationSpec(Function0 function0) {
        return BackAnimationSpecForSysUiKt.floatingSystemSurfacesForSysUi(BackAnimationSpec.Companion, function0);
    }

    default int getHeight(Dialog dialog) {
        return SystemUIDialog.getDefaultDialogHeight();
    }

    default int getWidth(Dialog dialog) {
        return SystemUIDialog.getDefaultDialogWidth(dialog);
    }

    default void onConfigurationChanged(Dialog dialog, Configuration configuration) {
    }

    default void onCreate(Dialog dialog, Bundle bundle) {
    }

    default void onStart(Dialog dialog) {
    }

    default void onStop(Dialog dialog) {
    }

    default boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return false;
    }

    default void onWindowFocusChanged(Dialog dialog, boolean z) {
    }
}
