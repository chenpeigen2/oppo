package com.android.systemui.shade;

import com.android.systemui.shade.QuickSettingsControllerImpl;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsControllerImpl$$ExternalSyntheticLambda9 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ QuickSettingsControllerImpl$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((QuickSettingsControllerImpl) obj2).setExpansionEnabledPolicy(((Boolean) obj).booleanValue());
                break;
            case 1:
                ((QuickSettingsControllerImpl) obj2).setShouldUpdateSquishinessOnMedia(((Boolean) obj).booleanValue());
                break;
            case 2:
                QuickSettingsControllerImpl quickSettingsControllerImpl = (QuickSettingsControllerImpl) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (quickSettingsControllerImpl.isQsFragmentCreated()) {
                    if (zBooleanValue) {
                        quickSettingsControllerImpl.mAnimateNextNotificationBounds = true;
                        quickSettingsControllerImpl.mNotificationBoundsAnimationDuration = 360L;
                    }
                    quickSettingsControllerImpl.setClippingBounds();
                    break;
                }
                break;
            case 3:
                ((Integer) obj).intValue();
                ((QuickSettingsControllerImpl) obj2).updateExpansionEnabledAmbient();
                break;
            default:
                QuickSettingsControllerImpl.QsFragmentListener qsFragmentListener = (QuickSettingsControllerImpl.QsFragmentListener) obj2;
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue2 = bool.booleanValue();
                QuickSettingsControllerImpl quickSettingsControllerImpl2 = qsFragmentListener.this$0;
                boolean z = false;
                if (zBooleanValue2 != quickSettingsControllerImpl2.mLastMediaVisibility) {
                    quickSettingsControllerImpl2.mLastMediaVisibility = bool.booleanValue();
                    ((NotificationPanelViewController) quickSettingsControllerImpl2.mPanelViewControllerLazy.get()).positionClockAndNotifications(false);
                }
                if (qsFragmentListener.mLastDisplayIdWithMediaVisibilityChange != quickSettingsControllerImpl2.getDisplayId()) {
                    qsFragmentListener.mLastDisplayIdWithMediaVisibilityChange = quickSettingsControllerImpl2.getDisplayId();
                    z = true;
                }
                if (quickSettingsControllerImpl2.mQs.isHeaderShown() && !z) {
                    quickSettingsControllerImpl2.mAnimateNextNotificationBounds = true;
                    quickSettingsControllerImpl2.mNotificationBoundsAnimationDuration = 360L;
                    quickSettingsControllerImpl2.mNotificationStackScrollLayoutController.mView.mAnimateNextTopPaddingChange = true;
                    break;
                }
                break;
        }
    }
}
