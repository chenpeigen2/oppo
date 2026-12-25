package com.android.systemui.people;

import android.content.Context;
import com.android.systemui.people.widget.PeopleSpaceWidgetManager;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PeopleSpaceUtils$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ Context f$0;
    public /* synthetic */ PeopleSpaceWidgetManager f$1;
    public /* synthetic */ Map f$2;
    public /* synthetic */ int[] f$3;

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        PeopleSpaceUtils.getDataFromContacts(this.f$0, this.f$1, this.f$2, this.f$3);
    }
}
