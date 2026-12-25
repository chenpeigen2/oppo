package com.oplus.systemui.statusbar.seeding.livealert;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.oplusos.systemui.common.observer.AbstractObserver;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SeedlingServiceObserver extends AbstractObserver {
    private static final String PATH_RESULT_SYSTEMUI = "systemui/services";
    private static final String SERVICE_DECISION_AUTHORITY = "com.oplus.pantanal.ums.decision";
    public static final Companion Companion = new Companion();
    private static final Uri RESULT_SYSTEMUI_URI = Uri.parse("content://com.oplus.pantanal.ums.decision/systemui/services");
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(new SeedlingServiceObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getInstance$annotations() {
        }

        public final SeedlingServiceObserver getInstance() {
            return (SeedlingServiceObserver) SeedlingServiceObserver.instance$delegate.getValue();
        }
    }

    public static final SeedlingServiceObserver getInstance() {
        return Companion.getInstance();
    }

    public final boolean existSeedlingService(Context context) {
        boolean z = false;
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getContentResolver().query(RESULT_SYSTEMUI_URI, null, null, null, null);
            if (cursorQuery != null) {
                if (cursorQuery.getCount() > 0) {
                    z = true;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return z;
        } catch (Exception unused) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return false;
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return "";
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Uri getUri(Context context) {
        return RESULT_SYSTEMUI_URI;
    }
}
