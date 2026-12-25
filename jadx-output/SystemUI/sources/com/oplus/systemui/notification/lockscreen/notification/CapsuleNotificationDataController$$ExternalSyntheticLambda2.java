package com.oplus.systemui.notification.lockscreen.notification;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.statusbar.notification.shared.Metric;
import com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class CapsuleNotificationDataController$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ CapsuleNotificationDataController f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Metric metric = (Metric) obj;
        CapsuleNotificationDataController.Companion companion = CapsuleNotificationDataController.Companion;
        String string = metric.getLabel().toString();
        if (metric instanceof Metric.Text) {
            CharSequence charSequence = (CharSequence) CollectionsKt___CollectionsKt.firstOrNull((List) ((Metric.Text) metric).getTextVariants());
            String string2 = charSequence != null ? charSequence.toString() : null;
            if (string2 == null) {
                string2 = "";
            }
            if (StringsKt__StringsKt.isBlank(string)) {
                string = string2;
            } else if (!StringsKt__StringsKt.isBlank(string2)) {
                string = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(string, UserA11yQsShortcutsRepository.SETTING_SEPARATOR, string2);
            }
        } else if (!(metric instanceof Metric.TimeDifference)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        if (StringsKt__StringsKt.isBlank(string)) {
            return null;
        }
        return string;
    }
}
