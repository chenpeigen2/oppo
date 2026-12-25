package com.oplus.systemui.notification.headsup.windowframe;

import android.content.res.Configuration;
import android.view.View;
import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface HeadsUpContainerControl {
    float getBaseTranslationY();

    float getTranslationY();

    View getView();

    boolean isHeadsUpView(View view);

    void notifySizeOrLocationChanged(Float f);

    void onConfigChanged(Configuration configuration);

    void reuseSwipeHelper(NotificationSwipeHelper notificationSwipeHelper);

    void setBaseTranslationY(float f);

    void setHeadsUpHelper(OplusHeadsUpTouchHelper oplusHeadsUpTouchHelper);

    void setTranslationY(float f);

    void setView(View view);
}
