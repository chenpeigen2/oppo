package com.oplus.systemui.qs.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityNodeInfo;
import com.android.settingslib.RestrictedLockUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.plugins.ActivityStarter;
import com.coui.appcompat.seekbar.COUISeekBar;
import java.util.Collections;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusToggleSeekBar extends COUISeekBar {
    private String mAccessibilityLabel;
    private RestrictedLockUtils.EnforcedAdmin mEnforcedAdmin;

    public OplusToggleSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0, 12, null);
        setThumb(null);
        setSystemGestureExclusionRects(Collections.EMPTY_LIST);
    }

    public final boolean extracted() {
        RestrictedLockUtils.EnforcedAdmin enforcedAdmin = this.mEnforcedAdmin;
        if (enforcedAdmin == null) {
            return false;
        }
        ((ActivityStarter) DependencyEx.sDependency.getDependency(ActivityStarter.class)).postStartActivityDismissingKeyguard(RestrictedLockUtils.getShowAdminSupportDetailsIntent$1(enforcedAdmin), 0);
        return true;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String str = this.mAccessibilityLabel;
        if (str != null) {
            accessibilityNodeInfo.setText(str);
        }
    }

    public final void setAccessibilityLabel(String str) {
        this.mAccessibilityLabel = str;
    }

    public final void setEnforcedAdmin(RestrictedLockUtils.EnforcedAdmin enforcedAdmin) {
        this.mEnforcedAdmin = enforcedAdmin;
    }

    public OplusToggleSeekBar(Context context) {
        super(context, null, 0, 0, 14, null);
    }

    public OplusToggleSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0, 8, null);
    }
}
