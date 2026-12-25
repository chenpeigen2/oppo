package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import androidx.collection.ArrayMap;
import com.android.systemui.statusbar.StatusBarIconView;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationIconContainerViewBinder$bindIcons$5$2$replacingIcons$1 implements Function1 {
    public /* synthetic */ ArrayMap $boundViewsByNotifKey;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        StatusBarIconView statusBarIconView;
        Pair pair = (Pair) this.$boundViewsByNotifKey.get((String) ((Map.Entry) obj).getValue());
        if (pair == null || (statusBarIconView = (StatusBarIconView) pair.getFirst()) == null) {
            return null;
        }
        return statusBarIconView.getStatusBarIcon();
    }
}
