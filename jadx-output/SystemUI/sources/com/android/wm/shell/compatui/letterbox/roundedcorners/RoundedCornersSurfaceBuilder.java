package com.android.wm.shell.compatui.letterbox.roundedcorners;

import android.content.Context;
import android.content.res.Configuration;
import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.suppliers.SurfaceBuilderSupplier;
import com.android.wm.shell.compatui.letterbox.LetterboxConfiguration;
import com.android.wm.shell.dagger.WMSingleton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes4.dex */
public final class RoundedCornersSurfaceBuilder {
    private final Context ctx;
    private final LetterboxConfiguration letterboxConfiguration;
    private final LetterboxRoundedCornersDrawableFactory roundedCornersFactory;
    private final SurfaceBuilderSupplier surfaceBuilderSupplier;
    private final SyncTransactionQueue syncQueue;

    public RoundedCornersSurfaceBuilder(Context context, SyncTransactionQueue syncTransactionQueue, SurfaceBuilderSupplier surfaceBuilderSupplier, LetterboxRoundedCornersDrawableFactory letterboxRoundedCornersDrawableFactory, LetterboxConfiguration letterboxConfiguration) {
        this.ctx = context;
        this.syncQueue = syncTransactionQueue;
        this.surfaceBuilderSupplier = surfaceBuilderSupplier;
        this.roundedCornersFactory = letterboxRoundedCornersDrawableFactory;
        this.letterboxConfiguration = letterboxConfiguration;
    }

    public final RoundedCornersSurface create(Configuration configuration, SurfaceControl surfaceControl) {
        return new RoundedCornersSurface(this.ctx, configuration, this.syncQueue, surfaceControl, this.roundedCornersFactory, this.letterboxConfiguration, this.surfaceBuilderSupplier);
    }
}
