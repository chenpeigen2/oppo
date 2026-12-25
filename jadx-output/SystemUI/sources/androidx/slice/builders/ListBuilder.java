package androidx.slice.builders;

import android.app.PendingIntent;
import android.app.slice.SliceManager;
import android.app.slice.SliceSpec;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.collection.ArraySet;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.util.Pair;
import androidx.remotecallback.RemoteCallback;
import androidx.slice.Slice;
import androidx.slice.SliceProvider;
import androidx.slice.SliceSpecs;
import androidx.slice.builders.impl.ListBuilderBasicImpl;
import androidx.slice.builders.impl.ListBuilderImpl;
import androidx.slice.builders.impl.TemplateBuilderImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ListBuilder extends TemplateSliceBuilder {
    public boolean mHasSeeMore;
    public androidx.slice.builders.impl.ListBuilder mImpl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HeaderBuilder {
        public CharSequence mContentDescription;
        public int mLayoutDirection;
        public SliceAction mPrimaryAction;
        public CharSequence mSubtitle;
        public CharSequence mSummary;
        public CharSequence mTitle;
        public Uri mUri;

        public CharSequence getContentDescription() {
            return this.mContentDescription;
        }

        public int getLayoutDirection() {
            return this.mLayoutDirection;
        }

        public SliceAction getPrimaryAction() {
            return this.mPrimaryAction;
        }

        public CharSequence getSubtitle() {
            return this.mSubtitle;
        }

        public CharSequence getSummary() {
            return this.mSummary;
        }

        public CharSequence getTitle() {
            return this.mTitle;
        }

        public Uri getUri() {
            return this.mUri;
        }

        public HeaderBuilder setContentDescription(CharSequence charSequence) {
            this.mContentDescription = charSequence;
            return this;
        }

        public HeaderBuilder setLayoutDirection(int i) {
            this.mLayoutDirection = i;
            return this;
        }

        public HeaderBuilder setPrimaryAction(SliceAction sliceAction) {
            this.mPrimaryAction = sliceAction;
            return this;
        }

        public HeaderBuilder setSubtitle(CharSequence charSequence) {
            this.mSubtitle = charSequence;
            return this;
        }

        public HeaderBuilder setSummary(CharSequence charSequence) {
            this.mSummary = charSequence;
            return this;
        }

        public HeaderBuilder setTitle(CharSequence charSequence) {
            this.mTitle = charSequence;
            return this;
        }
    }

    public ListBuilder(Context context, Uri uri) {
        ArrayList arrayList;
        TemplateBuilderImpl listBuilderBasicImpl;
        this.mBuilder = new Slice.Builder(uri);
        if (SliceProvider.getCurrentSpecs() != null) {
            arrayList = new ArrayList(SliceProvider.getCurrentSpecs());
        } else {
            Set<SliceSpec> pinnedSpecs = ((SliceManager) context.getSystemService(SliceManager.class)).getPinnedSpecs(uri);
            ArraySet arraySet = new ArraySet(0);
            if (pinnedSpecs != null) {
                Iterator<SliceSpec> it = pinnedSpecs.iterator();
                while (it.hasNext()) {
                    SliceSpec next = it.next();
                    arraySet.add(next == null ? null : new androidx.slice.SliceSpec(next.getType(), next.getRevision()));
                }
            }
            arrayList = new ArrayList(arraySet);
        }
        this.mSpecs = arrayList;
        androidx.slice.SliceSpec sliceSpec = SliceSpecs.LIST_V2;
        if (checkCompatible(sliceSpec)) {
            listBuilderBasicImpl = new ListBuilderImpl(getBuilder(), sliceSpec, getClock());
        } else {
            androidx.slice.SliceSpec sliceSpec2 = SliceSpecs.LIST;
            if (checkCompatible(sliceSpec2)) {
                listBuilderBasicImpl = new ListBuilderImpl(getBuilder(), sliceSpec2, getClock());
            } else {
                androidx.slice.SliceSpec sliceSpec3 = SliceSpecs.BASIC;
                listBuilderBasicImpl = checkCompatible(sliceSpec3) ? new ListBuilderBasicImpl(getBuilder(), sliceSpec3) : null;
            }
        }
        if (listBuilderBasicImpl == null) {
            Path$$ExternalSyntheticBUOutline0.m("No valid specs found");
            throw null;
        }
        setImpl(listBuilderBasicImpl);
        this.mImpl.setTtl(-1L);
    }

    public androidx.slice.builders.impl.ListBuilder getImpl() {
        return this.mImpl;
    }

    public ListBuilder setAccentColor(int i) {
        this.mImpl.setColor(i);
        return this;
    }

    public ListBuilder setHeader(HeaderBuilder headerBuilder) {
        this.mImpl.setHeader(headerBuilder);
        return this;
    }

    public ListBuilder setHostExtras(PersistableBundle persistableBundle) {
        this.mImpl.setHostExtras(persistableBundle);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.slice.builders.TemplateSliceBuilder
    public void setImpl(TemplateBuilderImpl templateBuilderImpl) {
        this.mImpl = (androidx.slice.builders.impl.ListBuilder) templateBuilderImpl;
    }

    public ListBuilder setIsError(boolean z) {
        this.mImpl.setIsError(z);
        return this;
    }

    public ListBuilder setKeywords(Set<String> set) {
        this.mImpl.setKeywords(set);
        return this;
    }

    public ListBuilder setLayoutDirection(int i) {
        this.mImpl.setLayoutDirection(i);
        return this;
    }

    public ListBuilder setSeeMoreAction(RemoteCallback remoteCallback) {
        Uri uriBuild;
        if (this.mHasSeeMore) {
            Path$$ExternalSyntheticBUOutline0.m("Trying to add see more action when one has already been added");
            return null;
        }
        androidx.slice.builders.impl.ListBuilder listBuilder = this.mImpl;
        Intent intent = remoteCallback.mIntent;
        if (intent.getData() != null) {
            uriBuild = intent.getData();
        } else {
            Uri.Builder builderAuthority = new Uri.Builder().scheme("remotecallback").authority("");
            Bundle extras = intent.getExtras();
            for (String str : extras.keySet()) {
                builderAuthority.appendQueryParameter(str, String.valueOf(extras.get(str)));
            }
            uriBuild = builderAuthority.build();
        }
        intent.setData(uriBuild);
        remoteCallback.mIntent.addFlags(268435456);
        listBuilder.setSeeMoreAction(PendingIntent.getBroadcast(remoteCallback.mContext, 0, remoteCallback.mIntent, 167772160));
        this.mHasSeeMore = true;
        return this;
    }

    public ListBuilder setSeeMoreRow(RowBuilder rowBuilder) {
        if (this.mHasSeeMore) {
            Path$$ExternalSyntheticBUOutline0.m("Trying to add see more row when one has already been added");
            return null;
        }
        this.mImpl.setSeeMoreRow(rowBuilder);
        this.mHasSeeMore = true;
        return this;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RowBuilder {
        public CharSequence mContentDescription;
        public boolean mHasTimestamp;
        public boolean mIsEndOfSection;
        public SliceAction mPrimaryAction;
        public CharSequence mSubtitle;
        public CharSequence mTitle;
        public SliceAction mTitleAction;
        public final Uri mUri;
        public long mTimeStamp = -1;
        public int mLayoutDirection = -1;
        public final List mEndItems = new ArrayList();
        public final List mEndTypes = new ArrayList();
        public final List mEndLoads = new ArrayList();

        public RowBuilder(Uri uri) {
            this.mUri = uri;
        }

        public final void addEndItem(IconCompat iconCompat) {
            this.mEndItems.add(new Pair(iconCompat, 0));
            this.mEndTypes.add(1);
            this.mEndLoads.add(Boolean.FALSE);
        }

        public CharSequence getContentDescription() {
            return this.mContentDescription;
        }

        public List<Object> getEndItems() {
            return this.mEndItems;
        }

        public List<Boolean> getEndLoads() {
            return this.mEndLoads;
        }

        public List<Integer> getEndTypes() {
            return this.mEndTypes;
        }

        public int getLayoutDirection() {
            return this.mLayoutDirection;
        }

        public SliceAction getPrimaryAction() {
            return this.mPrimaryAction;
        }

        public CharSequence getSubtitle() {
            return this.mSubtitle;
        }

        public long getTimeStamp() {
            return this.mTimeStamp;
        }

        public CharSequence getTitle() {
            return this.mTitle;
        }

        public SliceAction getTitleAction() {
            return this.mTitleAction;
        }

        public IconCompat getTitleIcon() {
            return null;
        }

        public int getTitleImageMode() {
            return 0;
        }

        public Uri getUri() {
            return this.mUri;
        }

        public RowBuilder setContentDescription(CharSequence charSequence) {
            this.mContentDescription = charSequence;
            return this;
        }

        public RowBuilder setEndOfSection(boolean z) {
            this.mIsEndOfSection = z;
            return this;
        }

        public RowBuilder setLayoutDirection(int i) {
            this.mLayoutDirection = i;
            return this;
        }

        public RowBuilder setPrimaryAction(SliceAction sliceAction) {
            this.mPrimaryAction = sliceAction;
            return this;
        }

        public RowBuilder setSubtitle(CharSequence charSequence) {
            this.mSubtitle = charSequence;
            return this;
        }

        public RowBuilder setTitle(CharSequence charSequence) {
            this.mTitle = charSequence;
            return this;
        }

        public RowBuilder setTitleItem(long j) {
            if (this.mHasTimestamp) {
                Path$$ExternalSyntheticBUOutline0.m("Trying to add a timestamp when one has already been added");
                return null;
            }
            this.mTimeStamp = j;
            this.mHasTimestamp = true;
            return this;
        }

        public RowBuilder setTitleItem(SliceAction sliceAction) {
            this.mTitleAction = sliceAction;
            return this;
        }
    }

    public ListBuilder setSeeMoreAction(PendingIntent pendingIntent) {
        if (!this.mHasSeeMore) {
            this.mImpl.setSeeMoreAction(pendingIntent);
            this.mHasSeeMore = true;
            return this;
        }
        Path$$ExternalSyntheticBUOutline0.m("Trying to add see more action when one has already been added");
        return null;
    }
}
