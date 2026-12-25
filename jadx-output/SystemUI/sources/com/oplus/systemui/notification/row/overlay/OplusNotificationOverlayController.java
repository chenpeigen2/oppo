package com.oplus.systemui.notification.row.overlay;

import android.content.Context;
import android.view.View;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleCardControl;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface OplusNotificationOverlayController {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final OplusNotificationOverlayController newInstance(Context context, CapsuleCardControl capsuleCardControl) {
            return new OplusNotificationOverlayControllerImpl(context, capsuleCardControl);
        }
    }

    void bindAuthorView(ExpandableView expandableView);

    ExpandableView getAuthorView();

    View getOplusNotificationOverlay();

    void setNotificationOverlayInfo(CharSequence charSequence, long j, boolean z);

    void unbindAuthorView(long j, boolean z, Function0 function0);
}
