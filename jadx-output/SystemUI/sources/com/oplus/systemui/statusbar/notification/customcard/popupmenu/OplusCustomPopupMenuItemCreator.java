package com.oplus.systemui.statusbar.notification.customcard.popupmenu;

import android.content.Context;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.coui.appcompat.poplist.PopupListItem;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface OplusCustomPopupMenuItemCreator {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(new OplusCustomPopupMenuItemCreator$Companion$$ExternalSyntheticLambda0());

        public final OplusCustomPopupMenuItemCreator getInstance() {
            return (OplusCustomPopupMenuItemCreator) instance$delegate.getValue();
        }
    }

    List<PopupListItem> createMenuList(Context context, CustomRowEntry customRowEntry);
}
