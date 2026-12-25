package com.android.systemui.plugins.qs;

import com.android.systemui.plugins.annotations.ProvidesInterface;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
/* loaded from: classes3.dex */
public abstract class QSGuide {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface QsGuideCallback {
        void handleGuideEvent(GuideEvent guideEvent, GuideEventInfo guideEventInfo);
    }

    public void addCallBack(QsGuideCallback qsGuideCallback) {
    }

    public boolean isHeadsUpNotificationShow() {
        return false;
    }

    public boolean isKeyguardShowing() {
        return false;
    }

    public boolean isLaunchAppAtTop() {
        return true;
    }

    public boolean isMainUser() {
        return true;
    }

    public boolean isNotificationVisible() {
        return false;
    }

    public boolean isProvisionComplete() {
        return true;
    }

    public boolean isQsVisible() {
        return false;
    }

    public boolean isSelectDialogNeedShow() {
        return false;
    }

    public void removeCallback(QsGuideCallback qsGuideCallback) {
    }

    public void updateStatusBarVisible(boolean z, int i, boolean z2) {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
