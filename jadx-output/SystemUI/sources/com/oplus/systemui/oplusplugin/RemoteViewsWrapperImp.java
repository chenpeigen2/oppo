package com.oplus.systemui.oplusplugin;

import android.app.PendingIntent;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import com.android.systemui.plugins.remoteViews.RemoteViewsWrapper;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RemoteViewsWrapperImp implements RemoteViewsWrapper {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.oplusplugin.RemoteViewsWrapperImp$apply$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements RemoteViews.InteractionHandler {
        public /* synthetic */ RemoteViewsWrapper.InteractionHandler $interactionHandlerWrapper;

        public final boolean onInteraction(View view, PendingIntent pendingIntent, RemoteViews.RemoteResponse remoteResponse) {
            return this.$interactionHandlerWrapper.onInteraction(view, pendingIntent, remoteResponse);
        }
    }

    @Override // com.android.systemui.plugins.remoteViews.RemoteViewsWrapper
    public View apply(RemoteViews remoteViews, Context context, ViewGroup viewGroup, RemoteViewsWrapper.InteractionHandler interactionHandler) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$interactionHandlerWrapper = interactionHandler;
        VarHandle.storeStoreFence();
        return remoteViews.apply(context, viewGroup, anonymousClass1);
    }
}
