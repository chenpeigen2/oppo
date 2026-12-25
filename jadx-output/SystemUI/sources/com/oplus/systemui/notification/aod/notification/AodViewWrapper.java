package com.oplus.systemui.notification.aod.notification;

import android.view.View;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface AodViewWrapper {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final AodColor getAodColor(View view) {
            Object tag = view.getTag(R.id.aod_notification_icon_container);
            if (tag instanceof AodColor) {
                return (AodColor) tag;
            }
            return null;
        }

        public final void setAodColor(View view, AodColor aodColor) {
            view.setTag(R.id.aod_notification_icon_container, aodColor);
        }
    }

    AodColor createAodColor(int i);

    default AodColor getAodColor() {
        AodColor aodColor = Companion.getAodColor(getView());
        if (aodColor != null) {
            return aodColor;
        }
        return null;
    }

    View getView();

    boolean isSame(AodColor aodColor);

    void restoreColor(AodColor aodColor);

    default void setAodColor(AodColor aodColor) {
        Companion.setAodColor(getView(), aodColor);
    }

    void setView(View view);

    void updateColor(AodColor aodColor, float f);
}
