package com.android.systemui.accessibility.floatingmenu;

import com.android.systemui.accessibility.floatingmenu.AccessibilityTargetAdapter;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AccessibilityTargetAdapter$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ AccessibilityTargetAdapter f$0;
    public /* synthetic */ AccessibilityTargetAdapter.ViewHolder f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        AccessibilityTargetAdapter accessibilityTargetAdapter = this.f$0;
        AccessibilityTargetAdapter.ViewHolder viewHolder = this.f$1;
        if ((obj instanceof Integer) && ((Integer) obj).intValue() == 1) {
            accessibilityTargetAdapter.updateHearingDeviceStatusDrawable(viewHolder, accessibilityTargetAdapter.mHearingDeviceStatus);
        }
    }
}
