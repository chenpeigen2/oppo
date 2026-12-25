package com.android.systemui.ambient.statusbar.ui;

import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.dreams.DreamLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AmbientStatusBarViewController$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ AmbientStatusBarViewController f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ String f$3;

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        AmbientStatusBarViewController ambientStatusBarViewController = this.f$0;
        boolean z = this.f$1;
        int i = this.f$2;
        String str2 = this.f$3;
        if (ambientStatusBarViewController.mIsAttached) {
            DreamLogger dreamLogger = ambientStatusBarViewController.mLogger;
            int i2 = AmbientStatusBarView.$r8$clinit;
            switch (i) {
                case 0:
                    str = "notifications";
                    break;
                case 1:
                    str = "wifi_unavailable";
                    break;
                case 2:
                    str = "alarm_set";
                    break;
                case 3:
                    str = "camera_disabled";
                    break;
                case 4:
                    str = "mic_disabled";
                    break;
                case 5:
                    str = "priority_mode_on";
                    break;
                case 6:
                    str = "assistant_attention_active";
                    break;
                case 7:
                    str = "location_active";
                    break;
                case 8:
                    str = "mic_privacy_on";
                    break;
                case 9:
                    str = "camera_privacy_on";
                    break;
                default:
                    str = i + "(unknown)";
                    break;
            }
            dreamLogger.logShowOrHideStatusBarItem(z, str);
            AmbientStatusBarView ambientStatusBarView = (AmbientStatusBarView) ambientStatusBarViewController.mView;
            View view = (View) ambientStatusBarView.mStatusIcons.get(Integer.valueOf(i));
            if (view == null) {
                return;
            }
            if (z && str2 != null) {
                view.setContentDescription(str2);
                view.setFocusable(true);
                view.setImportantForAccessibility(1);
            }
            int i3 = 8;
            view.setVisibility(z ? 0 : 8);
            ViewGroup viewGroup = ambientStatusBarView.mSystemStatusViewGroup;
            int i4 = 0;
            while (true) {
                if (i4 < ambientStatusBarView.mSystemStatusViewGroup.getChildCount()) {
                    if (ambientStatusBarView.mSystemStatusViewGroup.getChildAt(i4).getVisibility() == 0) {
                        i3 = 0;
                    } else {
                        i4++;
                    }
                }
            }
            viewGroup.setVisibility(i3);
        }
    }
}
