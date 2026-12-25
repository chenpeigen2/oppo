package com.android.systemui.statusbar.notification.collection;

import android.annotation.NonNull;
import android.annotation.Nullable;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.statusbar.notification.collection.OplusListEntryExImpl;
import com.oplusos.systemui.common.BaseBinder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class GroupEntry extends ListEntry {
    public static final GroupEntry ROOT_ENTRY = new GroupEntry("<root>", 0);
    public final List mChildren;
    public OplusGroupEntryEx mGroupEntryEx;
    public NotificationEntry mSummary;
    public final List mUnmodifiableChildren;
    public int mUntruncatedChildCount;

    public GroupEntry(String str, long j) {
        super(str, j);
        ArrayList arrayList = new ArrayList();
        this.mChildren = arrayList;
        this.mUnmodifiableChildren = Collections.unmodifiableList(arrayList);
        this.mGroupEntryEx = (OplusGroupEntryEx) makeEx();
    }

    @NonNull
    public List<NotificationEntry> getChildren() {
        return this.mUnmodifiableChildren;
    }

    public List<NotificationEntry> getRawChildren() {
        return this.mChildren;
    }

    @Override // com.android.systemui.statusbar.notification.collection.ListEntry
    public NotificationEntry getRepresentativeEntry() {
        return this.mSummary;
    }

    @Nullable
    public NotificationEntry getSummary() {
        return this.mSummary;
    }

    public int getUntruncatedChildCount() {
        return this.mUntruncatedChildCount;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.statusbar.notification.collection.PipelineEntry
    public final BaseBinder makeEx() {
        if (this.mGroupEntryEx == null) {
            OplusGroupEntryEx oplusGroupEntryEx = (OplusGroupEntryEx) DependencyEx.sDependency.createNewInstance(OplusGroupEntryEx.class);
            this.mGroupEntryEx = oplusGroupEntryEx;
            OplusListEntryExImpl oplusListEntryExImpl = (OplusListEntryExImpl) oplusGroupEntryEx;
            oplusListEntryExImpl.getClass();
            oplusListEntryExImpl.bind$1(this);
        }
        return this.mGroupEntryEx;
    }

    public void setSummary(@Nullable NotificationEntry notificationEntry) {
        this.mSummary = notificationEntry;
    }

    public void setUntruncatedChildCount(int i) {
        this.mUntruncatedChildCount = i;
    }
}
