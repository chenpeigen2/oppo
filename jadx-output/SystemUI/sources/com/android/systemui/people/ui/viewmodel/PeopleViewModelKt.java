package com.android.systemui.people.ui.viewmodel;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.android.systemui.R;
import com.android.systemui.people.PeopleTileViewHelper;
import com.android.systemui.people.data.model.PeopleTileModel;
import com.android.systemui.people.data.repository.PeopleTileRepository;
import com.android.systemui.people.widget.PeopleTileKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PeopleViewModelKt {
    private static final String TAG = "PeopleViewModel";

    public static final List PeopleViewModel$priorityTiles(PeopleTileRepository peopleTileRepository, Context context) {
        try {
            List<PeopleTileModel> listPriorityTiles = peopleTileRepository.priorityTiles();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listPriorityTiles, 10));
            Iterator<T> it = listPriorityTiles.iterator();
            while (it.hasNext()) {
                arrayList.add(toViewModel((PeopleTileModel) it.next(), context));
            }
            return arrayList;
        } catch (Exception e) {
            Log.e(TAG, "Couldn't retrieve priority conversations", e);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    public static final List PeopleViewModel$recentTiles(PeopleTileRepository peopleTileRepository, Context context) {
        try {
            List<PeopleTileModel> listRecentTiles = peopleTileRepository.recentTiles();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listRecentTiles, 10));
            Iterator<T> it = listRecentTiles.iterator();
            while (it.hasNext()) {
                arrayList.add(toViewModel((PeopleTileModel) it.next(), context));
            }
            return arrayList;
        } catch (Exception e) {
            Log.e(TAG, "Couldn't retrieve recent conversations", e);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    public static final PeopleTileViewModel toViewModel(PeopleTileModel peopleTileModel, Context context) {
        float f = context.getResources().getDisplayMetrics().density;
        Pattern pattern = PeopleTileViewHelper.DOUBLE_EXCLAMATION_PATTERN;
        Bitmap personIconBitmap = PeopleTileViewHelper.getPersonIconBitmap(context, (int) (context.getResources().getDimension(R.dimen.avatar_size_for_medium) / f), peopleTileModel.getHasNewStory(), peopleTileModel.getUserIcon(), peopleTileModel.getKey().getPackageName(), peopleTileModel.getKey().getUserId(), peopleTileModel.isImportant, peopleTileModel.isDndBlocking);
        PeopleTileKey key = peopleTileModel.getKey();
        personIconBitmap.getClass();
        return new PeopleTileViewModel(key, personIconBitmap, peopleTileModel.getUsername());
    }
}
