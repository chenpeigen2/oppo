package com.android.wm.shell.desktopmode.data;

import android.graphics.Rect;
import android.util.ArraySet;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class Desk {
    private final ArraySet<Integer> activeTasks;
    private Map<Integer, Rect> boundsBeforeSnapOrMaximizeByTaskId;
    private Map<Integer, Rect> boundsByTaskId;
    private final ArraySet<Integer> closingTasks;
    private final int deskId;
    private int displayId;
    private final ArrayList<Integer> freeformTasksInZOrder;
    private Integer fullImmersiveTaskId;
    private Integer leftTiledTaskId;
    private final ArraySet<Integer> minimizedTasks;
    private Integer rightTiledTaskId;
    private TopTransparentFullscreenTaskData topTransparentFullscreenTaskData;
    private boolean transientDesk;
    private String uniqueDisplayId;
    private final ArraySet<Integer> visibleTasks;

    public /* synthetic */ Desk(int i, int i2, ArraySet arraySet, ArraySet arraySet2, ArraySet arraySet3, ArraySet arraySet4, ArrayList arrayList, Integer num, TopTransparentFullscreenTaskData topTransparentFullscreenTaskData, Integer num2, Integer num3, String str, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i3 & 4) != 0 ? new ArraySet() : arraySet, (i3 & 8) != 0 ? new ArraySet() : arraySet2, (i3 & 16) != 0 ? new ArraySet() : arraySet3, (i3 & 32) != 0 ? new ArraySet() : arraySet4, (i3 & 64) != 0 ? new ArrayList() : arrayList, (i3 & 128) != 0 ? null : num, (i3 & 256) != 0 ? null : topTransparentFullscreenTaskData, (i3 & 512) != 0 ? null : num2, (i3 & 1024) != 0 ? null : num3, (i3 & 2048) != 0 ? null : str, (i3 & 4096) != 0 ? false : z);
    }

    public static /* synthetic */ Desk copy$default(Desk desk, int i, int i2, ArraySet arraySet, ArraySet arraySet2, ArraySet arraySet3, ArraySet arraySet4, ArrayList arrayList, Integer num, TopTransparentFullscreenTaskData topTransparentFullscreenTaskData, Integer num2, Integer num3, String str, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = desk.deskId;
        }
        return desk.copy(i, (i3 & 2) != 0 ? desk.displayId : i2, (i3 & 4) != 0 ? desk.activeTasks : arraySet, (i3 & 8) != 0 ? desk.visibleTasks : arraySet2, (i3 & 16) != 0 ? desk.minimizedTasks : arraySet3, (i3 & 32) != 0 ? desk.closingTasks : arraySet4, (i3 & 64) != 0 ? desk.freeformTasksInZOrder : arrayList, (i3 & 128) != 0 ? desk.fullImmersiveTaskId : num, (i3 & 256) != 0 ? desk.topTransparentFullscreenTaskData : topTransparentFullscreenTaskData, (i3 & 512) != 0 ? desk.leftTiledTaskId : num2, (i3 & 1024) != 0 ? desk.rightTiledTaskId : num3, (i3 & 2048) != 0 ? desk.uniqueDisplayId : str, (i3 & 4096) != 0 ? desk.transientDesk : z);
    }

    public final void clear() {
        this.activeTasks.clear();
        this.visibleTasks.clear();
        this.minimizedTasks.clear();
        this.closingTasks.clear();
        this.freeformTasksInZOrder.clear();
        this.fullImmersiveTaskId = null;
        this.topTransparentFullscreenTaskData = null;
        this.leftTiledTaskId = null;
        this.rightTiledTaskId = null;
        this.boundsByTaskId.clear();
        this.boundsBeforeSnapOrMaximizeByTaskId.clear();
    }

    public final int component1() {
        return this.deskId;
    }

    public final Integer component10() {
        return this.leftTiledTaskId;
    }

    public final Integer component11() {
        return this.rightTiledTaskId;
    }

    public final String component12() {
        return this.uniqueDisplayId;
    }

    public final boolean component13() {
        return this.transientDesk;
    }

    public final int component2() {
        return this.displayId;
    }

    public final ArraySet<Integer> component3() {
        return this.activeTasks;
    }

    public final ArraySet<Integer> component4() {
        return this.visibleTasks;
    }

    public final ArraySet<Integer> component5() {
        return this.minimizedTasks;
    }

    public final ArraySet<Integer> component6() {
        return this.closingTasks;
    }

    public final ArrayList<Integer> component7() {
        return this.freeformTasksInZOrder;
    }

    public final Integer component8() {
        return this.fullImmersiveTaskId;
    }

    public final TopTransparentFullscreenTaskData component9() {
        return this.topTransparentFullscreenTaskData;
    }

    public final Desk copy(int i, int i2, ArraySet<Integer> arraySet, ArraySet<Integer> arraySet2, ArraySet<Integer> arraySet3, ArraySet<Integer> arraySet4, ArrayList<Integer> arrayList, Integer num, TopTransparentFullscreenTaskData topTransparentFullscreenTaskData, Integer num2, Integer num3, String str, boolean z) {
        return new Desk(i, i2, arraySet, arraySet2, arraySet3, arraySet4, arrayList, num, topTransparentFullscreenTaskData, num2, num3, str, z);
    }

    public final Desk deepCopy() {
        Desk desk = new Desk(this.deskId, this.displayId, new ArraySet((ArraySet) this.activeTasks), new ArraySet((ArraySet) this.visibleTasks), new ArraySet((ArraySet) this.minimizedTasks), new ArraySet((ArraySet) this.closingTasks), new ArrayList(this.freeformTasksInZOrder), this.fullImmersiveTaskId, this.topTransparentFullscreenTaskData, this.leftTiledTaskId, this.rightTiledTaskId, null, false, 6144, null);
        desk.uniqueDisplayId = this.uniqueDisplayId;
        desk.boundsByTaskId = MapsKt__MapsKt.toMutableMap(this.boundsByTaskId);
        desk.boundsBeforeSnapOrMaximizeByTaskId = MapsKt__MapsKt.toMutableMap(this.boundsBeforeSnapOrMaximizeByTaskId);
        return desk;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Desk)) {
            return false;
        }
        Desk desk = (Desk) obj;
        return this.deskId == desk.deskId && this.displayId == desk.displayId && Intrinsics.areEqual(this.activeTasks, desk.activeTasks) && Intrinsics.areEqual(this.visibleTasks, desk.visibleTasks) && Intrinsics.areEqual(this.minimizedTasks, desk.minimizedTasks) && Intrinsics.areEqual(this.closingTasks, desk.closingTasks) && Intrinsics.areEqual(this.freeformTasksInZOrder, desk.freeformTasksInZOrder) && Intrinsics.areEqual(this.fullImmersiveTaskId, desk.fullImmersiveTaskId) && Intrinsics.areEqual(this.topTransparentFullscreenTaskData, desk.topTransparentFullscreenTaskData) && Intrinsics.areEqual(this.leftTiledTaskId, desk.leftTiledTaskId) && Intrinsics.areEqual(this.rightTiledTaskId, desk.rightTiledTaskId) && Intrinsics.areEqual(this.uniqueDisplayId, desk.uniqueDisplayId) && this.transientDesk == desk.transientDesk;
    }

    public final ArraySet<Integer> getActiveTasks() {
        return this.activeTasks;
    }

    public final Map<Integer, Rect> getBoundsBeforeSnapOrMaximizeByTaskId() {
        return this.boundsBeforeSnapOrMaximizeByTaskId;
    }

    public final Map<Integer, Rect> getBoundsByTaskId() {
        return this.boundsByTaskId;
    }

    public final ArraySet<Integer> getClosingTasks() {
        return this.closingTasks;
    }

    public final int getDeskId() {
        return this.deskId;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final ArrayList<Integer> getFreeformTasksInZOrder() {
        return this.freeformTasksInZOrder;
    }

    public final Integer getFullImmersiveTaskId() {
        return this.fullImmersiveTaskId;
    }

    public final Integer getLeftTiledTaskId() {
        return this.leftTiledTaskId;
    }

    public final ArraySet<Integer> getMinimizedTasks() {
        return this.minimizedTasks;
    }

    public final Integer getRightTiledTaskId() {
        return this.rightTiledTaskId;
    }

    public final TopTransparentFullscreenTaskData getTopTransparentFullscreenTaskData() {
        return this.topTransparentFullscreenTaskData;
    }

    public final boolean getTransientDesk() {
        return this.transientDesk;
    }

    public final String getUniqueDisplayId() {
        return this.uniqueDisplayId;
    }

    public final ArraySet<Integer> getVisibleTasks() {
        return this.visibleTasks;
    }

    public int hashCode() {
        int iHashCode = (this.freeformTasksInZOrder.hashCode() + ((this.closingTasks.hashCode() + ((this.minimizedTasks.hashCode() + ((this.visibleTasks.hashCode() + ((this.activeTasks.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, Integer.hashCode(this.deskId) * 31, 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        Integer num = this.fullImmersiveTaskId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        TopTransparentFullscreenTaskData topTransparentFullscreenTaskData = this.topTransparentFullscreenTaskData;
        int iHashCode3 = (iHashCode2 + (topTransparentFullscreenTaskData == null ? 0 : topTransparentFullscreenTaskData.hashCode())) * 31;
        Integer num2 = this.leftTiledTaskId;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.rightTiledTaskId;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.uniqueDisplayId;
        return Boolean.hashCode(this.transientDesk) + ((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final void setBoundsBeforeSnapOrMaximizeByTaskId(Map<Integer, Rect> map) {
        this.boundsBeforeSnapOrMaximizeByTaskId = map;
    }

    public final void setBoundsByTaskId(Map<Integer, Rect> map) {
        this.boundsByTaskId = map;
    }

    public final void setDisplayId(int i) {
        this.displayId = i;
    }

    public final void setFullImmersiveTaskId(Integer num) {
        this.fullImmersiveTaskId = num;
    }

    public final void setLeftTiledTaskId(Integer num) {
        this.leftTiledTaskId = num;
    }

    public final void setRightTiledTaskId(Integer num) {
        this.rightTiledTaskId = num;
    }

    public final void setTopTransparentFullscreenTaskData(TopTransparentFullscreenTaskData topTransparentFullscreenTaskData) {
        this.topTransparentFullscreenTaskData = topTransparentFullscreenTaskData;
    }

    public final void setTransientDesk(boolean z) {
        this.transientDesk = z;
    }

    public final void setUniqueDisplayId(String str) {
        this.uniqueDisplayId = str;
    }

    public String toString() {
        int i = this.deskId;
        int i2 = this.displayId;
        ArraySet<Integer> arraySet = this.activeTasks;
        ArraySet<Integer> arraySet2 = this.visibleTasks;
        ArraySet<Integer> arraySet3 = this.minimizedTasks;
        ArraySet<Integer> arraySet4 = this.closingTasks;
        ArrayList<Integer> arrayList = this.freeformTasksInZOrder;
        Integer num = this.fullImmersiveTaskId;
        TopTransparentFullscreenTaskData topTransparentFullscreenTaskData = this.topTransparentFullscreenTaskData;
        Integer num2 = this.leftTiledTaskId;
        Integer num3 = this.rightTiledTaskId;
        String str = this.uniqueDisplayId;
        boolean z = this.transientDesk;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("Desk(deskId=", i, i2, ", displayId=", ", activeTasks=");
        sbM.append(arraySet);
        sbM.append(", visibleTasks=");
        sbM.append(arraySet2);
        sbM.append(", minimizedTasks=");
        sbM.append(arraySet3);
        sbM.append(", closingTasks=");
        sbM.append(arraySet4);
        sbM.append(", freeformTasksInZOrder=");
        sbM.append(arrayList);
        sbM.append(", fullImmersiveTaskId=");
        sbM.append(num);
        sbM.append(", topTransparentFullscreenTaskData=");
        sbM.append(topTransparentFullscreenTaskData);
        sbM.append(", leftTiledTaskId=");
        sbM.append(num2);
        sbM.append(", rightTiledTaskId=");
        sbM.append(num3);
        sbM.append(", uniqueDisplayId=");
        sbM.append(str);
        sbM.append(", transientDesk=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, z);
    }

    public Desk(int i, int i2, ArraySet<Integer> arraySet, ArraySet<Integer> arraySet2, ArraySet<Integer> arraySet3, ArraySet<Integer> arraySet4, ArrayList<Integer> arrayList, Integer num, TopTransparentFullscreenTaskData topTransparentFullscreenTaskData, Integer num2, Integer num3, String str, boolean z) {
        this.deskId = i;
        this.displayId = i2;
        this.activeTasks = arraySet;
        this.visibleTasks = arraySet2;
        this.minimizedTasks = arraySet3;
        this.closingTasks = arraySet4;
        this.freeformTasksInZOrder = arrayList;
        this.fullImmersiveTaskId = num;
        this.topTransparentFullscreenTaskData = topTransparentFullscreenTaskData;
        this.leftTiledTaskId = num2;
        this.rightTiledTaskId = num3;
        this.uniqueDisplayId = str;
        this.transientDesk = z;
        this.boundsByTaskId = new LinkedHashMap();
        this.boundsBeforeSnapOrMaximizeByTaskId = new LinkedHashMap();
    }
}
