package com.oplus.systemui.qs.pipeline.dagger;

import android.content.res.Resources;
import com.android.systemui.qs.pipeline.domain.model.AutoAddable;
import com.oplus.systemui.qs.pipeline.domain.autoaddable.StaticPromoteTileAutoAddable;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface QSAutoAddModuleEx {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final Set<AutoAddable> providesPromotionTileAutoAddable(Resources resources, StaticPromoteTileAutoAddable.Factory factory) {
            return StaticPromoteTileAutoAddable.Companion.parsePromoteTileResource(resources, factory);
        }
    }
}
