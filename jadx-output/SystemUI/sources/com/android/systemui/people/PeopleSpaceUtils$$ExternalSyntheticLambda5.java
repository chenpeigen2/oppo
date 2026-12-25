package com.android.systemui.people;

import android.app.people.IPeopleManager;
import android.app.people.PeopleSpaceTile;
import android.content.pm.LauncherApps;
import android.content.pm.ShortcutInfo;
import android.util.Log;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PeopleSpaceUtils$$ExternalSyntheticLambda5 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Long lValueOf;
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return new PeopleSpaceTile.Builder((ShortcutInfo) obj, (LauncherApps) obj2).build();
            default:
                IPeopleManager iPeopleManager = (IPeopleManager) obj2;
                PeopleSpaceTile peopleSpaceTile = (PeopleSpaceTile) obj;
                PeopleSpaceTile.Builder builder = peopleSpaceTile.toBuilder();
                try {
                    lValueOf = Long.valueOf(iPeopleManager.getLastInteraction(peopleSpaceTile.getPackageName(), peopleSpaceTile.getUserHandle().getIdentifier(), peopleSpaceTile.getId()));
                } catch (Exception e) {
                    Log.e("PeopleSpaceUtils", "Couldn't retrieve last interaction time", e);
                    lValueOf = 0L;
                }
                return builder.setLastInteractionTimestamp(lValueOf.longValue()).build();
        }
    }
}
