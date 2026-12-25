package com.android.systemui.people.data.repository;

import com.android.systemui.people.widget.PeopleSpaceWidgetManager;
import com.android.systemui.people.widget.PeopleTileKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PeopleWidgetRepositoryImpl implements PeopleWidgetRepository {
    private final PeopleSpaceWidgetManager peopleSpaceWidgetManager;

    public PeopleWidgetRepositoryImpl(PeopleSpaceWidgetManager peopleSpaceWidgetManager) {
        this.peopleSpaceWidgetManager = peopleSpaceWidgetManager;
    }

    @Override // com.android.systemui.people.data.repository.PeopleWidgetRepository
    public void setWidgetTile(int i, PeopleTileKey peopleTileKey) {
        this.peopleSpaceWidgetManager.addNewWidget(i, peopleTileKey);
    }
}
