package com.android.systemui.qs.composefragment.dagger;

import android.content.Context;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferFactory;
import com.android.systemui.util.Utils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface QSFragmentComposeModule {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String QS_USING_MEDIA_PLAYER = "compose_fragment_using_media_player";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String QS_USING_MEDIA_PLAYER = "compose_fragment_using_media_player";

        public final TableLogBuffer providesQSFragmentComposeViewModelTableLog(TableLogBufferFactory tableLogBufferFactory) {
            return tableLogBufferFactory.create("QSFragmentComposeViewModel", 200);
        }

        public final boolean providesUsingMedia(Context context) {
            return Utils.useQsMediaPlayer(context);
        }
    }
}
