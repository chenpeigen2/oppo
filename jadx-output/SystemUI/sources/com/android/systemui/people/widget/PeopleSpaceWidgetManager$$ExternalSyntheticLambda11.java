package com.android.systemui.people.widget;

import android.app.people.PeopleSpaceTile;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PeopleSpaceWidgetManager$$ExternalSyntheticLambda11 implements Runnable {
    public /* synthetic */ PeopleSpaceWidgetManager f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ PeopleSpaceTile f$2;

    @Override // java.lang.Runnable
    public final void run() {
        PeopleSpaceWidgetManager peopleSpaceWidgetManager = this.f$0;
        int i = this.f$1;
        PeopleSpaceTile peopleSpaceTile = this.f$2;
        Map map = PeopleSpaceWidgetManager.mListeners;
        peopleSpaceWidgetManager.updateAppWidgetOptionsAndView(i, peopleSpaceTile);
    }
}
