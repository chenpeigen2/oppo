package com.oplus.systemui.separate;

import android.view.View;
import com.android.systemui.statusbar.notification.emptyshade.ui.view.EmptyShadeView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.SectionHeaderView;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusPanelViewPagerController$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        float fFloatValue = ((Float) obj2).floatValue();
        if ((view instanceof ExpandableNotificationRow) || (view instanceof OplusCustomRow) || (view instanceof EmptyShadeView) || (view instanceof SectionHeaderView)) {
            ((ExpandableView) view).getViewState().setXTranslation(fFloatValue);
        }
        return Unit.INSTANCE;
    }
}
