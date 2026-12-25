package com.android.systemui.plugins.remoteViews;

import android.app.PendingIntent;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface RemoteViewsWrapper {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @Deprecated
        public static View apply(RemoteViewsWrapper remoteViewsWrapper, RemoteViews remoteViews, Context context, ViewGroup viewGroup, InteractionHandler interactionHandler) {
            return RemoteViewsWrapper.super.apply(remoteViews, context, viewGroup, interactionHandler);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface InteractionHandler {
        boolean onInteraction(View view, PendingIntent pendingIntent, RemoteViews.RemoteResponse remoteResponse);
    }

    default View apply(RemoteViews remoteViews, Context context, ViewGroup viewGroup, InteractionHandler interactionHandler) {
        return remoteViews.apply(context, viewGroup);
    }
}
