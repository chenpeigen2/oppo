package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.android.internal.widget.BigPictureNotificationImageView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BigPictureLayoutInflaterFactory implements NotifRemoteViewsFactory {
    @Override // com.android.systemui.statusbar.notification.row.NotifRemoteViewsFactory
    public View instantiate(ExpandableNotificationRow expandableNotificationRow, int i, View view, String str, Context context, AttributeSet attributeSet) {
        if (i != 2 || !Intrinsics.areEqual(str, BigPictureNotificationImageView.class.getName())) {
            return null;
        }
        BigPictureNotificationImageView bigPictureNotificationImageView = new BigPictureNotificationImageView(context, attributeSet);
        bigPictureNotificationImageView.setIconManager(expandableNotificationRow.getBigPictureIconManager());
        return bigPictureNotificationImageView;
    }
}
