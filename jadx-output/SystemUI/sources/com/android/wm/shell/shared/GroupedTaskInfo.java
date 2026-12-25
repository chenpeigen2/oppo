package com.android.wm.shell.shared;

import android.app.TaskInfo;
import android.app.WindowConfiguration;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.split.SplitBounds;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import kotlin.collections.CollectionsKt___CollectionsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class GroupedTaskInfo implements Parcelable {
    public static final Parcelable.Creator<GroupedTaskInfo> CREATOR = new Parcelable.Creator() { // from class: com.android.wm.shell.shared.GroupedTaskInfo.1
        @Override // android.os.Parcelable.Creator
        public GroupedTaskInfo createFromParcel(Parcel parcel) {
            return new GroupedTaskInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public GroupedTaskInfo[] newArray(int i) {
            return new GroupedTaskInfo[i];
        }
    };
    public static final int TYPE_DESK = 3;
    public static final int TYPE_FULLSCREEN = 1;
    public static final int TYPE_MIXED = 4;
    public static final int TYPE_SPLIT = 2;
    private final int mDeskDisplayId;
    private final int mDeskId;
    protected final List<GroupedTaskInfo> mGroupedTasks;
    protected final int[] mMinimizedTaskIds;
    protected final SplitBounds mSplitBounds;
    protected final List<TaskInfo> mTasks;

    @GroupType
    protected final int mType;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public @interface GroupType {
    }

    public GroupedTaskInfo(Parcel parcel) {
        this.mDeskId = parcel.readInt();
        this.mDeskDisplayId = parcel.readInt();
        this.mTasks = new ArrayList();
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            this.mTasks.add(new TaskInfo(parcel));
        }
        this.mGroupedTasks = parcel.createTypedArrayList(CREATOR);
        this.mSplitBounds = (SplitBounds) parcel.readTypedObject(SplitBounds.CREATOR);
        this.mType = parcel.readInt();
        this.mMinimizedTaskIds = parcel.createIntArray();
    }

    private void ensureAllMinimizedIdsPresent(List<TaskInfo> list, int[] iArr) {
        if (iArr == null) {
            return;
        }
        IntStream intStreamStream = Arrays.stream(iArr);
        GroupedTaskInfo$$ExternalSyntheticLambda0 groupedTaskInfo$$ExternalSyntheticLambda0 = new GroupedTaskInfo$$ExternalSyntheticLambda0();
        groupedTaskInfo$$ExternalSyntheticLambda0.f$0 = list;
        VarHandle.storeStoreFence();
        if (intStreamStream.allMatch(groupedTaskInfo$$ExternalSyntheticLambda0)) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m("Minimized task IDs contain non-existent Task ID.");
    }

    public static GroupedTaskInfo forDeskTasks(int i, int i2, List<TaskInfo> list, Set<Integer> set) {
        return new GroupedTaskInfo(i, i2, list, null, 3, set.stream().mapToInt(new GroupedTaskInfo$$ExternalSyntheticLambda5()).toArray());
    }

    public static GroupedTaskInfo forFullscreenTasks(TaskInfo taskInfo) {
        return new GroupedTaskInfo(-1, -1, List.of(taskInfo), null, 1, null);
    }

    public static GroupedTaskInfo forMixed(List<GroupedTaskInfo> list) {
        if (list.isEmpty()) {
            Path$$ExternalSyntheticBUOutline0.m("Expected non-empty grouped task list");
            return null;
        }
        if (!list.stream().anyMatch(new GroupedTaskInfo$$ExternalSyntheticLambda3())) {
            return new GroupedTaskInfo(list);
        }
        Path$$ExternalSyntheticBUOutline0.m("Unexpected grouped task list");
        return null;
    }

    public static GroupedTaskInfo forSplitTasks(TaskInfo taskInfo, TaskInfo taskInfo2, SplitBounds splitBounds) {
        return new GroupedTaskInfo(-1, -1, List.of(taskInfo, taskInfo2), splitBounds, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getTaskInfoDumpString, reason: merged with bridge method [inline-methods] */
    public String lambda$toString$6(TaskInfo taskInfo) {
        if (taskInfo == null) {
            return null;
        }
        boolean z = (taskInfo.baseIntent.getFlags() & 8388608) != 0;
        StringBuilder sb = new StringBuilder("id=");
        sb.append(taskInfo.taskId);
        sb.append(" winMode=");
        sb.append(WindowConfiguration.windowingModeToString(taskInfo.getWindowingMode()));
        sb.append(" visReq=");
        sb.append(taskInfo.isVisibleRequested);
        sb.append(" vis=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(" excluded=", " baseIntent=", sb, taskInfo.isVisible, z);
        Intent intent = taskInfo.baseIntent;
        sb.append((intent == null || intent.getComponent() == null) ? "null" : taskInfo.baseIntent.getComponent().flattenToShortString());
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$ensureAllMinimizedIdsPresent$2(int i, TaskInfo taskInfo) {
        return taskInfo.taskId == i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$ensureAllMinimizedIdsPresent$3(List list, int i) {
        Stream stream = list.stream();
        GroupedTaskInfo$$ExternalSyntheticLambda7 groupedTaskInfo$$ExternalSyntheticLambda7 = new GroupedTaskInfo$$ExternalSyntheticLambda7();
        groupedTaskInfo$$ExternalSyntheticLambda7.f$0 = i;
        VarHandle.storeStoreFence();
        return stream.anyMatch(groupedTaskInfo$$ExternalSyntheticLambda7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$forMixed$1(GroupedTaskInfo groupedTaskInfo) {
        return groupedTaskInfo.mType == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$getTaskById$4(int i, TaskInfo taskInfo) {
        return Boolean.valueOf(taskInfo.taskId == i);
    }

    private String typeToString(@GroupType int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "UNKNOWN" : "MIXED" : "DESK" : "SPLIT" : "FULLSCREEN";
    }

    public boolean containsTask(int i) {
        return getTaskById(i) != null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GroupedTaskInfo)) {
            return false;
        }
        GroupedTaskInfo groupedTaskInfo = (GroupedTaskInfo) obj;
        return this.mDeskId == groupedTaskInfo.mDeskId && this.mDeskDisplayId == groupedTaskInfo.mDeskDisplayId && this.mType == groupedTaskInfo.mType && Objects.equals(this.mTasks, groupedTaskInfo.mTasks) && Objects.equals(this.mGroupedTasks, groupedTaskInfo.mGroupedTasks) && Objects.equals(this.mSplitBounds, groupedTaskInfo.mSplitBounds) && Arrays.equals(this.mMinimizedTaskIds, groupedTaskInfo.mMinimizedTaskIds);
    }

    public GroupedTaskInfo getBaseGroupedTask() {
        return this.mType == 4 ? (GroupedTaskInfo) this.mGroupedTasks.getFirst() : this;
    }

    public int getDeskDisplayId() {
        if (this.mType == 3) {
            return this.mDeskDisplayId;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("No display ID for non desktop task");
        return 0;
    }

    public int getDeskId() {
        if (this.mType != 4) {
            return this.mDeskId;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("No desk ID for a mixed task");
        return 0;
    }

    public int[] getMinimizedTaskIds() {
        if (this.mType != 4) {
            return this.mMinimizedTaskIds;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("No minimized task ids for a mixed task");
        return null;
    }

    public SplitBounds getSplitBounds() {
        if (this.mType != 4) {
            return this.mSplitBounds;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("No split bounds for a mixed task");
        return null;
    }

    public TaskInfo getTaskById(int i) {
        List<TaskInfo> taskInfoList = getTaskInfoList();
        GroupedTaskInfo$$ExternalSyntheticLambda6 groupedTaskInfo$$ExternalSyntheticLambda6 = new GroupedTaskInfo$$ExternalSyntheticLambda6();
        groupedTaskInfo$$ExternalSyntheticLambda6.f$0 = i;
        VarHandle.storeStoreFence();
        return (TaskInfo) CollectionsKt___CollectionsKt.firstOrNull(taskInfoList, groupedTaskInfo$$ExternalSyntheticLambda6);
    }

    public TaskInfo getTaskInfo1() {
        if (this.mType != 4) {
            return (TaskInfo) CollectionsKt___CollectionsKt.firstOrNull((List) this.mTasks);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("No indexed tasks for a mixed task");
        return null;
    }

    public TaskInfo getTaskInfo2() {
        if (this.mType == 4) {
            Path$$ExternalSyntheticBUOutline0.m$1("No indexed tasks for a mixed task");
            return null;
        }
        if (this.mTasks.size() > 1) {
            return this.mTasks.get(1);
        }
        return null;
    }

    public List<TaskInfo> getTaskInfoList() {
        return this.mType == 4 ? CollectionsKt___CollectionsKt.flatMap(this.mGroupedTasks, new GroupedTaskInfo$$ExternalSyntheticLambda4()) : this.mTasks;
    }

    @GroupType
    @Deprecated
    public int getType() {
        return this.mType;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mDeskId), Integer.valueOf(this.mDeskDisplayId), Integer.valueOf(this.mType), this.mTasks, this.mGroupedTasks, this.mSplitBounds, Integer.valueOf(Arrays.hashCode(this.mMinimizedTaskIds)));
    }

    public boolean isBaseType(@GroupType int i) {
        return getBaseGroupedTask().mType == i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.mType == 4) {
            sb.append("GroupedTasks=" + ((String) this.mGroupedTasks.stream().map(new GroupedTaskInfo$$ExternalSyntheticLambda1()).collect(Collectors.joining(",\n\t", "[\n\t", "\n]"))));
        } else {
            sb.append("Desk ID= ");
            sb.append(this.mDeskId);
            sb.append(", Desk Display ID=");
            sb.append(this.mDeskDisplayId);
            sb.append(", ");
            StringBuilder sb2 = new StringBuilder("Tasks=");
            Stream<TaskInfo> stream = this.mTasks.stream();
            GroupedTaskInfo$$ExternalSyntheticLambda2 groupedTaskInfo$$ExternalSyntheticLambda2 = new GroupedTaskInfo$$ExternalSyntheticLambda2();
            groupedTaskInfo$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            sb2.append((String) stream.map(groupedTaskInfo$$ExternalSyntheticLambda2).collect(Collectors.joining(", ", "[", "]")));
            sb.append(sb2.toString());
            if (this.mSplitBounds != null) {
                sb.append(", SplitBounds=");
                sb.append(this.mSplitBounds);
            }
            sb.append(", Type=" + typeToString(this.mType));
            sb.append(", Minimized Task IDs=" + Arrays.toString(this.mMinimizedTaskIds));
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mDeskId);
        parcel.writeInt(this.mDeskDisplayId);
        List<TaskInfo> list = this.mTasks;
        int size = list != null ? list.size() : 0;
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.mTasks.get(i2).writeTaskToParcel(parcel, i);
        }
        parcel.writeTypedList(this.mGroupedTasks);
        parcel.writeTypedObject(this.mSplitBounds, i);
        parcel.writeInt(this.mType);
        parcel.writeIntArray(this.mMinimizedTaskIds);
    }

    private GroupedTaskInfo(List<GroupedTaskInfo> list) {
        this.mDeskId = -1;
        this.mDeskDisplayId = -1;
        this.mTasks = null;
        this.mGroupedTasks = list;
        this.mSplitBounds = null;
        this.mType = 4;
        this.mMinimizedTaskIds = null;
    }

    private GroupedTaskInfo(int i, int i2, List<TaskInfo> list, SplitBounds splitBounds, @GroupType int i3, int[] iArr) {
        this.mDeskId = i;
        this.mDeskDisplayId = i2;
        this.mTasks = list;
        this.mGroupedTasks = null;
        this.mSplitBounds = splitBounds;
        this.mType = i3;
        this.mMinimizedTaskIds = iArr;
        ensureAllMinimizedIdsPresent(list, iArr);
    }
}
