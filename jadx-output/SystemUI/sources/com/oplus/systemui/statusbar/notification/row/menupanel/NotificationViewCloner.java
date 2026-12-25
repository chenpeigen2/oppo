package com.oplus.systemui.statusbar.notification.row.menupanel;

import android.content.Context;
import android.content.res.Configuration;
import android.view.WindowManager;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotificationViewCloner {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final NotificationViewCloner newInstance(Context context, WindowManager windowManager, ViewBlurManager viewBlurManager) {
            return new NotificationRowCloner(context, windowManager, viewBlurManager);
        }
    }

    Object clone(Object obj, ViewBlurProxy viewBlurProxy, Continuation continuation);

    void onConfigChanged(Configuration configuration);
}
