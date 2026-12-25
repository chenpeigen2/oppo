package com.android.systemui.notifications.intelligence.rules.ui.composable;

import android.content.Context;
import android.net.Uri;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class NotificationRuleEditKt$NotificationRuleEdit$inlineTextContent$1$1$1$1 extends FunctionReferenceImpl implements Function4 {
    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return ((NotificationRuleEditViewModel) this.receiver).loadContactBitmapFromUri((Uri) obj, (Context) obj2, ((Number) obj3).intValue(), (Continuation) obj4);
    }
}
