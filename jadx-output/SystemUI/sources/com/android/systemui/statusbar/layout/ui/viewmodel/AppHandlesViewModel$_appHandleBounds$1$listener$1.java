package com.android.systemui.statusbar.layout.ui.viewmodel;

import com.android.wm.shell.windowdecor.viewholder.AppHandleIdentifier;
import com.android.wm.shell.windowdecor.viewholder.AppHandlePositionCallback;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AppHandlesViewModel$_appHandleBounds$1$listener$1 implements AppHandlePositionCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ int $thisDisplayId;

    @Override // com.android.wm.shell.windowdecor.viewholder.AppHandlePositionCallback
    public final void onAppHandlesUpdated(Map map) {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        Collection collectionValues = map.values();
        int i = this.$thisDisplayId;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((AppHandleIdentifier) obj).getDisplayId() == i) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(((AppHandleIdentifier) obj2).getRect());
        }
        producerScope.mo11133trySendJP2dKIU(arrayList2);
    }
}
