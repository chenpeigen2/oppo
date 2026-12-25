package com.oplus.systemui.statusbar.shared.lifecycle;

import android.graphics.Rect;
import android.util.Log;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.util.ArrayList;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusStatusBarViewLifecycleListenerImpl$onStatusBarViewInitialized$hiddenReceiver$1 implements HiddenIconDispatcher.HiddenReceiver {
    public /* synthetic */ NotificationIconContainer $notificationIconContainer;
    public /* synthetic */ Ref$BooleanRef $shouldScale;
    public ArrayList hiddenAreas;

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println();
        printWriter.println(OplusStatusBarViewLifecycleListenerImpl$onStatusBarViewInitialized$hiddenReceiver$1.class.getSimpleName().concat("state: "));
        printWriter.println("\thiddenArea=" + this.hiddenAreas);
    }

    public final ArrayList<Rect> getHiddenAreas() {
        return this.hiddenAreas;
    }

    @Override // com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher.HiddenReceiver
    public final void onHiddenChanged(ArrayList arrayList, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "OplusStatusBarViewLifecycleListenerImpl-->".concat("onHiddenChanged: hiddenAreas:" + this.hiddenAreas + " areas:" + arrayList));
        }
        this.hiddenAreas.clear();
        this.hiddenAreas.addAll(arrayList);
        this.$shouldScale.element = z;
        this.$notificationIconContainer.updateState();
    }

    @Override // com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher.HiddenReceiver
    public /* bridge */ /* synthetic */ void setHiddenIconListChanged(boolean z, ArrayList arrayList) {
        super.setHiddenIconListChanged(z, arrayList);
    }
}
