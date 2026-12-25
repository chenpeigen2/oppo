package com.android.systemui.people.widget;

import android.app.people.PeopleSpaceTile;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PeopleSpaceWidgetManager$$ExternalSyntheticLambda15 implements BiConsumer {
    public /* synthetic */ PeopleSpaceWidgetManager f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        PeopleSpaceWidgetManager peopleSpaceWidgetManager = this.f$0;
        Optional optional = (Optional) obj2;
        Map map = PeopleSpaceWidgetManager.mListeners;
        peopleSpaceWidgetManager.getClass();
        int iIntValue = ((Integer) obj).intValue();
        if (optional.isPresent()) {
            peopleSpaceWidgetManager.updateAppWidgetOptionsAndView(iIntValue, (PeopleSpaceTile) optional.get());
        }
    }
}
