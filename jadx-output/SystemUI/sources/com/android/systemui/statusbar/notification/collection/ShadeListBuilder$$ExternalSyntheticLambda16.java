package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeTransformGroupsListener;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ShadeListBuilder$$ExternalSyntheticLambda16 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ List f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((OnBeforeTransformGroupsListener) obj).onBeforeTransformGroups(this.f$0);
                return;
            case 1:
                obj.getClass();
                throw new ClassCastException();
            case 2:
                ((OnBeforeRenderListListener) obj).onBeforeRenderList(this.f$0);
                return;
            default:
                ((OnBeforeFinalizeFilterListener) obj).onBeforeFinalizeFilter(this.f$0);
                return;
        }
    }
}
