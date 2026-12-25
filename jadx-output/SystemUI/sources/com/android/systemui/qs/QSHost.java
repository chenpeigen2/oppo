package com.android.systemui.qs;

import android.content.ComponentName;
import android.content.Context;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.tile.QSTileEx;
import java.util.Collection;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface QSHost {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        void onTilesChanged();
    }

    void addCallback(Callback callback);

    void addTile(ComponentName componentName, boolean z);

    void changeTilesByUser(List list, List list2);

    void clickTile(ComponentName componentName);

    QSTile createTile(String str);

    Context getContext();

    QSTileEx getQSTileEx(String str);

    List<String> getSpecs();

    Collection<QSTile> getTiles();

    Context getUserContext();

    int getUserId();

    int indexOf(String str);

    void removeCallback(Callback callback);

    void removeTile(String str);

    void removeTileByUser(ComponentName componentName);
}
