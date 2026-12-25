package com.oplus.systemui.notification.lockscreen.stack;

import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.oplus.systemui.notification.lockscreen.stack.StackCardControl;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IStackViewUpdater {
    static /* synthetic */ void getToExtState$annotations() {
    }

    boolean getHasNotificationStacked();

    StackCardControl.StackType getStackType();

    int getToExtState();

    void setStackType(StackCardControl.StackType stackType);

    void updateToExt(List<? extends ExpandableView> list);
}
