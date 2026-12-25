package com.android.systemui.accessibility.floatingmenu;

import android.content.ComponentName;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.android.internal.accessibility.AccessibilityShortcutController;
import com.android.internal.accessibility.dialog.AccessibilityTarget;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuViewModel$$ExternalSyntheticLambda0 implements Observer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MenuViewModel f$0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.$r8$classId;
        int i2 = 0;
        z = false;
        boolean z = false;
        MenuViewModel menuViewModel = this.f$0;
        switch (i) {
            case 0:
                List list = (List) obj;
                MediatorLiveData mediatorLiveData = menuViewModel.mHearingDeviceTargetIndex;
                int size = list.size();
                while (true) {
                    if (i2 < size) {
                        if (!AccessibilityShortcutController.ACCESSIBILITY_HEARING_AIDS_COMPONENT_NAME.equals(ComponentName.unflattenFromString(((AccessibilityTarget) list.get(i2)).getId()))) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                mediatorLiveData.setValue(Integer.valueOf(i2));
                break;
            default:
                KeyguardState keyguardState = (KeyguardState) obj;
                MediatorLiveData mediatorLiveData2 = menuViewModel.mIsGuardedScene;
                if (keyguardState != KeyguardState.GONE && keyguardState != KeyguardState.UNDEFINED) {
                    z = true;
                }
                mediatorLiveData2.setValue(Boolean.valueOf(z));
                break;
        }
    }
}
