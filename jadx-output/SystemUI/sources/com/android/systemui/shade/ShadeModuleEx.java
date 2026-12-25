package com.android.systemui.shade;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShadeModuleEx {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final NotificationPanelViewControllerEx bindNotificationPanelViewControllerExt(Context context) {
            return new NotificationPanelViewControllerEx(context);
        }

        public final NotificationShadeWindowViewControllerEx bindNotificationShadeWindowViewControllerEx() {
            return new NotificationShadeWindowViewControllerEx();
        }

        public final QuickSettingsControllerEx bindQuickSettingsControllerExt() {
            return new QuickSettingsControllerEx();
        }

        public final OplusSeparateNotificationAndQSEx bindSeparateNotificationAndQSEx(Context context) {
            return new OplusSeparateNotificationAndQSEx(context);
        }
    }
}
