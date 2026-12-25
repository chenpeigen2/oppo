package com.android.systemui.communal.data.db;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CommunalDatabaseModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final CommunalDatabase provideCommunalDatabase(Context context, DefaultWidgetPopulation defaultWidgetPopulation) {
            return CommunalDatabase.Companion.getInstance(context, defaultWidgetPopulation);
        }

        public final CommunalWidgetDao provideCommunalWidgetDao(CommunalDatabase communalDatabase) {
            return communalDatabase.communalWidgetDao();
        }
    }
}
