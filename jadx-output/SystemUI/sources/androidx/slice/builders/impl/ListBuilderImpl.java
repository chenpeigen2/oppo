package androidx.slice.builders.impl;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.util.Pair;
import androidx.slice.Slice;
import androidx.slice.SliceItem;
import androidx.slice.builders.ListBuilder;
import androidx.slice.builders.SliceAction;
import androidx.slice.core.SliceQuery;
import androidx.slice.core.SliceQuery$$ExternalSyntheticLambda0;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ListBuilderImpl extends TemplateBuilderImpl implements ListBuilder {
    public boolean mFirstRowChecked;
    public boolean mFirstRowHasText;
    public Bundle mHostExtras;
    public boolean mIsError;
    public boolean mIsFirstRowTypeValid;
    public Set mKeywords;
    public Slice mSliceHeader;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HeaderBuilderImpl extends TemplateBuilderImpl {
        public CharSequence mContentDescr;
        public SliceAction mPrimaryAction;
        public SliceItem mSubtitleItem;
        public SliceItem mSummaryItem;
        public SliceItem mTitleItem;

        private void setContentDescription(CharSequence charSequence) {
            this.mContentDescr = charSequence;
        }

        private void setLayoutDirection(int i) {
            getBuilder().addInt("layout_direction", i, new String[0]);
        }

        private void setPrimaryAction(SliceAction sliceAction) {
            this.mPrimaryAction = sliceAction;
        }

        @Override // androidx.slice.builders.impl.TemplateBuilderImpl
        public final void apply(Slice.Builder builder) {
            SliceItem sliceItem = this.mTitleItem;
            if (sliceItem != null) {
                builder.addItem(sliceItem);
            }
            SliceItem sliceItem2 = this.mSubtitleItem;
            if (sliceItem2 != null) {
                builder.addItem(sliceItem2);
            }
            SliceItem sliceItem3 = this.mSummaryItem;
            if (sliceItem3 != null) {
                builder.addItem(sliceItem3);
            }
            CharSequence charSequence = this.mContentDescr;
            if (charSequence != null) {
                builder.addText(charSequence, "content_description", new String[0]);
            }
            SliceAction sliceAction = this.mPrimaryAction;
            if (sliceAction != null) {
                sliceAction.setPrimaryAction(builder);
            }
            if (this.mSubtitleItem == null && this.mTitleItem == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Header requires a title or subtitle to be set.");
            }
        }

        public final void fillFrom(ListBuilder.HeaderBuilder headerBuilder) {
            if (headerBuilder.getUri() != null) {
                setBuilder(new Slice.Builder(headerBuilder.getUri()));
            }
            setPrimaryAction(headerBuilder.getPrimaryAction());
            if (headerBuilder.getLayoutDirection() != -1) {
                setLayoutDirection(headerBuilder.getLayoutDirection());
            }
            if (headerBuilder.getTitle() != null) {
                this.mTitleItem = new SliceItem(headerBuilder.getTitle(), "text", (String) null, new String[]{ItemInfo.KEY_TITLE});
            }
            if (headerBuilder.getSubtitle() != null) {
                this.mSubtitleItem = new SliceItem(headerBuilder.getSubtitle(), "text", (String) null, new String[0]);
            }
            if (headerBuilder.getSummary() != null) {
                this.mSummaryItem = new SliceItem(headerBuilder.getSummary(), "text", (String) null, new String[]{"summary"});
            }
            if (headerBuilder.getContentDescription() != null) {
                setContentDescription(headerBuilder.getContentDescription());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RowBuilderImpl extends TemplateBuilderImpl {
        public CharSequence mContentDescr;
        public final ArrayList mEndItems;
        public boolean mIsEndOfSection;
        public SliceAction mPrimaryAction;
        public Slice mStartItem;
        public SliceItem mSubtitleItem;
        public SliceItem mTitleItem;

        public RowBuilderImpl(Slice.Builder builder) {
            super(builder, null);
            this.mEndItems = new ArrayList();
        }

        private void setContentDescription(CharSequence charSequence) {
            this.mContentDescr = charSequence;
        }

        private void setLayoutDirection(int i) {
            getBuilder().addInt("layout_direction", i, new String[0]);
        }

        private void setPrimaryAction(SliceAction sliceAction) {
            this.mPrimaryAction = sliceAction;
        }

        private void setTitleItem(long j) {
            Slice.Builder builder = new Slice.Builder(getBuilder());
            builder.addTimestamp(j, null, new String[0]);
            builder.addHints(ItemInfo.KEY_TITLE);
            this.mStartItem = builder.build();
        }

        @Override // androidx.slice.builders.impl.TemplateBuilderImpl
        public final void apply(Slice.Builder builder) {
            Slice slice = this.mStartItem;
            if (slice != null) {
                builder.getClass();
                builder.addSubSlice(slice, null);
            }
            SliceItem sliceItem = this.mTitleItem;
            if (sliceItem != null) {
                builder.addItem(sliceItem);
            }
            SliceItem sliceItem2 = this.mSubtitleItem;
            if (sliceItem2 != null) {
                builder.addItem(sliceItem2);
            }
            for (int i = 0; i < this.mEndItems.size(); i++) {
                Slice slice2 = (Slice) this.mEndItems.get(i);
                builder.getClass();
                slice2.getClass();
                builder.addSubSlice(slice2, null);
            }
            CharSequence charSequence = this.mContentDescr;
            if (charSequence != null) {
                builder.addText(charSequence, "content_description", new String[0]);
            }
            SliceAction sliceAction = this.mPrimaryAction;
            if (sliceAction != null) {
                sliceAction.setPrimaryAction(builder);
            }
        }

        public final void fillFrom(ListBuilder.RowBuilder rowBuilder) {
            if (rowBuilder.getUri() != null) {
                setBuilder(new Slice.Builder(rowBuilder.getUri()));
            }
            setPrimaryAction(rowBuilder.getPrimaryAction());
            this.mIsEndOfSection = rowBuilder.mIsEndOfSection;
            if (rowBuilder.getLayoutDirection() != -1) {
                setLayoutDirection(rowBuilder.getLayoutDirection());
            }
            if (rowBuilder.getTitleAction() != null) {
                SliceAction titleAction = rowBuilder.getTitleAction();
                Slice.Builder builder = new Slice.Builder(getBuilder());
                builder.addHints(ItemInfo.KEY_TITLE);
                this.mStartItem = titleAction.buildSlice(builder);
            } else if (rowBuilder.getTitleIcon() != null) {
                IconCompat titleIcon = rowBuilder.getTitleIcon();
                int titleImageMode = rowBuilder.getTitleImageMode();
                Slice.Builder builder2 = new Slice.Builder(getBuilder());
                builder2.addIcon(titleIcon, (String) null, TemplateBuilderImpl.parseImageMode(titleImageMode, false));
                builder2.addHints(ItemInfo.KEY_TITLE);
                this.mStartItem = builder2.build();
            } else if (rowBuilder.getTimeStamp() != -1) {
                setTitleItem(rowBuilder.getTimeStamp());
            }
            if (rowBuilder.getTitle() != null) {
                this.mTitleItem = new SliceItem(rowBuilder.getTitle(), "text", (String) null, new String[]{ItemInfo.KEY_TITLE});
            }
            if (rowBuilder.getSubtitle() != null) {
                this.mSubtitleItem = new SliceItem(rowBuilder.getSubtitle(), "text", (String) null, new String[0]);
            }
            if (rowBuilder.getContentDescription() != null) {
                setContentDescription(rowBuilder.getContentDescription());
            }
            List<Object> endItems = rowBuilder.getEndItems();
            List<Integer> endTypes = rowBuilder.getEndTypes();
            List<Boolean> endLoads = rowBuilder.getEndLoads();
            for (int i = 0; i < endItems.size(); i++) {
                int iIntValue = endTypes.get(i).intValue();
                if (iIntValue == 0) {
                    long jLongValue = ((Long) endItems.get(i)).longValue();
                    ArrayList arrayList = this.mEndItems;
                    Slice.Builder builder3 = new Slice.Builder(getBuilder());
                    builder3.addTimestamp(jLongValue, null, new String[0]);
                    arrayList.add(builder3.build());
                } else if (iIntValue == 1) {
                    Pair pair = (Pair) endItems.get(i);
                    IconCompat iconCompat = (IconCompat) pair.first;
                    int iIntValue2 = ((Integer) pair.second).intValue();
                    boolean zBooleanValue = endLoads.get(i).booleanValue();
                    Slice.Builder builder4 = new Slice.Builder(getBuilder());
                    builder4.addIcon(iconCompat, (String) null, TemplateBuilderImpl.parseImageMode(iIntValue2, zBooleanValue));
                    if (zBooleanValue) {
                        builder4.addHints("partial");
                    }
                    this.mEndItems.add(builder4.build());
                } else if (iIntValue == 2) {
                    SliceAction sliceAction = (SliceAction) endItems.get(i);
                    boolean zBooleanValue2 = endLoads.get(i).booleanValue();
                    Slice.Builder builder5 = new Slice.Builder(getBuilder());
                    if (zBooleanValue2) {
                        builder5.addHints("partial");
                    }
                    this.mEndItems.add(sliceAction.buildSlice(builder5));
                }
            }
        }

        public void setSubtitle(CharSequence charSequence) {
            this.mSubtitleItem = new SliceItem(charSequence, "text", (String) null, new String[0]);
        }
    }

    @Override // androidx.slice.builders.impl.ListBuilder
    public final void addRow(ListBuilder.RowBuilder rowBuilder) {
        RowBuilderImpl rowBuilderImpl = new RowBuilderImpl(new Slice.Builder(this.mSliceBuilder));
        rowBuilderImpl.fillFrom(rowBuilder);
        SliceItem sliceItem = rowBuilderImpl.mTitleItem;
        boolean z = (sliceItem == null && rowBuilderImpl.mSubtitleItem == null) ? false : true;
        if (!this.mFirstRowChecked) {
            this.mFirstRowChecked = true;
            this.mIsFirstRowTypeValid = true;
            this.mFirstRowHasText = z;
        }
        boolean z2 = (sliceItem == null && rowBuilderImpl.mSubtitleItem == null) ? false : true;
        if (!this.mFirstRowChecked) {
            this.mFirstRowChecked = true;
            this.mIsFirstRowTypeValid = true;
            this.mFirstRowHasText = z2;
        }
        rowBuilderImpl.getBuilder().addHints("list_item");
        if (rowBuilderImpl.mIsEndOfSection) {
            rowBuilderImpl.getBuilder().addHints("end_of_section");
        }
        Slice.Builder builder = getBuilder();
        Slice sliceBuild = rowBuilderImpl.build();
        builder.getClass();
        builder.addSubSlice(sliceBuild, null);
    }

    @Override // androidx.slice.builders.impl.TemplateBuilderImpl
    public final void apply(Slice.Builder builder) {
        long jCurrentTimeMillis = getClock().currentTimeMillis();
        builder.mItems.add(new SliceItem(Long.valueOf(jCurrentTimeMillis), "long", "millis", new String[]{"last_updated"}));
        Slice slice = this.mSliceHeader;
        if (slice != null) {
            builder.addSubSlice(slice, null);
        }
        if (this.mIsError) {
            builder.addHints(LockScreenStatisticUtil.REPORT_ERROR);
        }
        if (this.mKeywords != null) {
            Slice.Builder builder2 = new Slice.Builder(getBuilder());
            Iterator it = this.mKeywords.iterator();
            while (it.hasNext()) {
                builder2.addText((String) it.next(), null, new String[0]);
            }
            Slice.Builder builder3 = getBuilder();
            builder2.addHints("keywords");
            Slice sliceBuild = builder2.build();
            builder3.getClass();
            builder3.addSubSlice(sliceBuild, null);
        }
        Bundle bundle = this.mHostExtras;
        if (bundle != null) {
            builder.addItem(new SliceItem(bundle, "bundle", "host_extras", new String[0]));
        }
    }

    @Override // androidx.slice.builders.impl.TemplateBuilderImpl
    public final Slice build() {
        Slice sliceBuild = super.build();
        boolean z = SliceQuery.find(sliceBuild, (String) null, "partial") != null;
        boolean z2 = SliceQuery.find(sliceBuild, "slice", "list_item") == null;
        String[] strArr = {"shortcut", ItemInfo.KEY_TITLE};
        SliceItem sliceItemFind = SliceQuery.find(sliceBuild, "action", strArr, (String[]) null);
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        Collections.addAll(arrayDeque, sliceBuild.getItemArray());
        SliceQuery$$ExternalSyntheticLambda0 sliceQuery$$ExternalSyntheticLambda0 = new SliceQuery$$ExternalSyntheticLambda0();
        sliceQuery$$ExternalSyntheticLambda0.f$1 = strArr;
        VarHandle.storeStoreFence();
        SliceQuery.findAll(arrayDeque, sliceQuery$$ExternalSyntheticLambda0, arrayList);
        if (!z && !z2 && sliceItemFind == null && arrayList.isEmpty()) {
            Path$$ExternalSyntheticBUOutline0.m$1("A slice requires a primary action; ensure one of your builders has called #setPrimaryAction with a valid SliceAction.");
            return null;
        }
        boolean z3 = this.mFirstRowChecked;
        if (z3 && !this.mIsFirstRowTypeValid) {
            Path$$ExternalSyntheticBUOutline0.m$1("A slice cannot have the first row be constructed from a GridRowBuilder, consider using #setHeader.");
            return null;
        }
        if (!z3 || this.mFirstRowHasText) {
            return sliceBuild;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("A slice requires the first row to have some text.");
        return null;
    }

    @Override // androidx.slice.builders.impl.ListBuilder
    public void setColor(int i) {
        getBuilder().addInt(LauncherMessenger.KEY_COLOR, i, new String[0]);
    }

    @Override // androidx.slice.builders.impl.ListBuilder
    public void setHeader(ListBuilder.HeaderBuilder headerBuilder) {
        this.mIsFirstRowTypeValid = true;
        this.mFirstRowHasText = true;
        this.mFirstRowChecked = true;
        HeaderBuilderImpl headerBuilderImpl = new HeaderBuilderImpl(new Slice.Builder(this.mSliceBuilder), null);
        headerBuilderImpl.fillFrom(headerBuilder);
        this.mSliceHeader = headerBuilderImpl.build();
    }

    @Override // androidx.slice.builders.impl.ListBuilder
    public void setHostExtras(PersistableBundle persistableBundle) {
        this.mHostExtras = new Bundle(persistableBundle);
    }

    @Override // androidx.slice.builders.impl.ListBuilder
    public void setIsError(boolean z) {
        this.mIsError = z;
    }

    @Override // androidx.slice.builders.impl.ListBuilder
    public void setKeywords(Set<String> set) {
        this.mKeywords = set;
    }

    @Override // androidx.slice.builders.impl.ListBuilder
    public void setLayoutDirection(int i) {
        getBuilder().addInt("layout_direction", i, new String[0]);
    }

    @Override // androidx.slice.builders.impl.ListBuilder
    public void setSeeMoreAction(PendingIntent pendingIntent) {
        Slice.Builder builder = getBuilder();
        Slice.Builder builder2 = new Slice.Builder(getBuilder());
        builder2.addHints("see_more");
        Slice.Builder builder3 = new Slice.Builder(getBuilder());
        builder3.addHints("see_more");
        builder2.addAction(pendingIntent, builder3.build(), null);
        Slice sliceBuild = builder2.build();
        builder.getClass();
        builder.addSubSlice(sliceBuild, null);
    }

    @Override // androidx.slice.builders.impl.ListBuilder
    public void setSeeMoreRow(ListBuilder.RowBuilder rowBuilder) {
        RowBuilderImpl rowBuilderImpl = new RowBuilderImpl(new Slice.Builder(this.mSliceBuilder));
        rowBuilderImpl.fillFrom(rowBuilder);
        rowBuilderImpl.getBuilder().addHints("see_more");
        Slice.Builder builder = getBuilder();
        Slice sliceBuild = rowBuilderImpl.build();
        builder.getClass();
        builder.addSubSlice(sliceBuild, null);
    }

    @Override // androidx.slice.builders.impl.ListBuilder
    public void setTtl(long j) {
        getBuilder().addTimestamp(j != -1 ? getClock().currentTimeMillis() + j : -1L, "millis", "ttl");
    }

    @Override // androidx.slice.builders.impl.ListBuilder
    public void setTtl(Duration duration) {
        setTtl(duration == null ? -1L : duration.toMillis());
    }
}
