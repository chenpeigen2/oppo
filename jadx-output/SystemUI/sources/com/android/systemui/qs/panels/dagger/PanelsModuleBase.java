package com.android.systemui.qs.panels.dagger;

import android.content.Context;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferFactory;
import com.android.systemui.qs.panels.shared.model.GridLayoutType;
import com.android.systemui.qs.panels.shared.model.InfiniteGridLayoutType;
import com.android.systemui.qs.panels.shared.model.PaginatedGridLayoutType;
import com.android.systemui.qs.panels.ui.compose.GridLayout;
import com.android.systemui.qs.panels.ui.compose.PaginatedGridLayout;
import com.android.systemui.qs.panels.ui.compose.infinitegrid.InfiniteGridLayout;
import com.android.systemui.shade.shared.flag.DualShadeFlag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.inject.Provider;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PanelsModuleBase {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final GridLayout provideDefaultGridLayout(Context context, Provider provider, Provider provider2) {
            DualShadeFlag.INSTANCE.getClass();
            Object obj = provider2.get();
            obj.getClass();
            return (GridLayout) obj;
        }

        public final Pair<GridLayoutType, GridLayout> provideGridLayout(InfiniteGridLayout infiniteGridLayout) {
            return new Pair<>(InfiniteGridLayoutType.INSTANCE, infiniteGridLayout);
        }

        public final Map<GridLayoutType, GridLayout> provideGridLayoutMap(Set<Pair<GridLayoutType, GridLayout>> set) {
            return MapsKt__MapsKt.toMap(set);
        }

        public final Set<GridLayoutType> provideGridLayoutTypes(Set<Pair<GridLayoutType, GridLayout>> set) {
            Set<Pair<GridLayoutType, GridLayout>> set2 = set;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
            Iterator<T> it = set2.iterator();
            while (it.hasNext()) {
                arrayList.add((GridLayoutType) ((Pair) it.next()).getFirst());
            }
            return CollectionsKt___CollectionsKt.toSet(arrayList);
        }

        public final Pair<GridLayoutType, GridLayout> providePaginatedGridLayout(PaginatedGridLayout paginatedGridLayout) {
            return new Pair<>(PaginatedGridLayoutType.INSTANCE, paginatedGridLayout);
        }

        public final LogBuffer providesPanelsLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "PanelsLog", 50, false, null, 28);
        }

        public final TableLogBuffer providesQSFragmentComposeClippingLog(TableLogBufferFactory tableLogBufferFactory) {
            return tableLogBufferFactory.create("QSFragmentComposeClippingTableLog", 100);
        }
    }
}
