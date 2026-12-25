package com.android.systemui.people.data.repository;

import android.app.people.PeopleSpaceTile;
import android.graphics.drawable.Icon;
import com.android.systemui.people.PeopleTileViewHelper;
import com.android.systemui.people.PeopleTileViewHelper$$ExternalSyntheticLambda1;
import com.android.systemui.people.data.model.PeopleTileModel;
import com.android.systemui.people.widget.PeopleSpaceWidgetManager;
import com.android.systemui.people.widget.PeopleTileKey;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt__IterablesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PeopleTileRepositoryImpl implements PeopleTileRepository {
    private final PeopleSpaceWidgetManager peopleSpaceWidgetManager;

    public PeopleTileRepositoryImpl(PeopleSpaceWidgetManager peopleSpaceWidgetManager) {
        this.peopleSpaceWidgetManager = peopleSpaceWidgetManager;
    }

    public static PeopleTileModel toModel(PeopleSpaceTile peopleSpaceTile) {
        PeopleTileKey peopleTileKey = new PeopleTileKey(peopleSpaceTile);
        String string = peopleSpaceTile.getUserName().toString();
        Icon userIcon = peopleSpaceTile.getUserIcon();
        Pattern pattern = PeopleTileViewHelper.DOUBLE_EXCLAMATION_PATTERN;
        boolean z = false;
        if (peopleSpaceTile.getStatuses() != null && peopleSpaceTile.getStatuses().stream().anyMatch(new PeopleTileViewHelper$$ExternalSyntheticLambda1(0))) {
            z = true;
        }
        return new PeopleTileModel(peopleTileKey, string, userIcon, z, peopleSpaceTile.isImportantConversation(), PeopleTileViewHelper.isDndBlockingTileData(peopleSpaceTile));
    }

    @Override // com.android.systemui.people.data.repository.PeopleTileRepository
    public List<PeopleTileModel> priorityTiles() {
        List<PeopleSpaceTile> priorityTiles = this.peopleSpaceWidgetManager.getPriorityTiles();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(priorityTiles, 10));
        for (PeopleSpaceTile peopleSpaceTile : priorityTiles) {
            peopleSpaceTile.getClass();
            arrayList.add(toModel(peopleSpaceTile));
        }
        return arrayList;
    }

    @Override // com.android.systemui.people.data.repository.PeopleTileRepository
    public List<PeopleTileModel> recentTiles() {
        List<PeopleSpaceTile> recentTiles = this.peopleSpaceWidgetManager.getRecentTiles();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(recentTiles, 10));
        for (PeopleSpaceTile peopleSpaceTile : recentTiles) {
            peopleSpaceTile.getClass();
            arrayList.add(toModel(peopleSpaceTile));
        }
        return arrayList;
    }
}
