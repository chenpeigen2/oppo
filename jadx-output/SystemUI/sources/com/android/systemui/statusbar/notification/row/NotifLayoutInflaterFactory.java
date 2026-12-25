package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotifLayoutInflaterFactory implements LayoutInflater.Factory2 {
    private static final Companion Companion = new Companion();
    private static final String TAG = "NotifLayoutInflaterFac";
    public final int layoutType;
    private final NotifRemoteViewsFactoryContainer notifRemoteViewsFactoryContainer;
    private final ExpandableNotificationRow row;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Provider {
        NotifLayoutInflaterFactory provide(ExpandableNotificationRow expandableNotificationRow, int i);
    }

    public NotifLayoutInflaterFactory(ExpandableNotificationRow expandableNotificationRow, int i, NotifRemoteViewsFactoryContainer notifRemoteViewsFactoryContainer) {
        this.row = expandableNotificationRow;
        this.layoutType = i;
        this.notifRemoteViewsFactoryContainer = notifRemoteViewsFactoryContainer;
    }

    public final int getLayoutType() {
        return this.layoutType;
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View view2 = null;
        NotifRemoteViewsFactory notifRemoteViewsFactory = null;
        for (NotifRemoteViewsFactory notifRemoteViewsFactory2 : this.notifRemoteViewsFactoryContainer.getFactories()) {
            View view3 = view;
            String str2 = str;
            Context context2 = context;
            AttributeSet attributeSet2 = attributeSet;
            View viewInstantiate = notifRemoteViewsFactory2.instantiate(this.row, this.layoutType, view3, str2, context2, attributeSet2);
            if (viewInstantiate != null) {
                if (notifRemoteViewsFactory != null) {
                    throw new IllegalStateException((notifRemoteViewsFactory2 + " tries to produce name:" + str2 + " with type:" + this.layoutType + ". However, " + notifRemoteViewsFactory + " produced view for " + str2 + " before.").toString());
                }
                view2 = viewInstantiate;
                notifRemoteViewsFactory = notifRemoteViewsFactory2;
            }
            view = view3;
            str = str2;
            context = context2;
            attributeSet = attributeSet2;
        }
        return view2;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
