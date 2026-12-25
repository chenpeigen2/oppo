package com.android.systemui.statusbar.notification;

import com.android.internal.widget.ConversationLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ConversationNotificationManager$updateNotificationRanking$4$1 implements Runnable {
    public /* synthetic */ boolean $important;
    public /* synthetic */ ConversationLayout $layout;

    @Override // java.lang.Runnable
    public final void run() {
        this.$layout.setIsImportantConversation(this.$important, true);
    }
}
