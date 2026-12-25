package androidx.slice.builders.impl;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.core.graphics.drawable.IconCompat;
import androidx.slice.Slice;
import androidx.slice.SliceItem;
import androidx.slice.builders.ListBuilder;
import androidx.slice.builders.SliceAction;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ListBuilderBasicImpl extends TemplateBuilderImpl implements ListBuilder {
    public Bundle mHostExtras;
    public IconCompat mIconCompat;
    public boolean mIsError;
    public Set mKeywords;
    public SliceAction mSliceAction;
    public CharSequence mSubtitle;
    public CharSequence mTitle;

    @Override // androidx.slice.builders.impl.ListBuilder
    public final void addRow(ListBuilder.RowBuilder rowBuilder) {
        if (this.mTitle == null && rowBuilder.getTitle() != null) {
            this.mTitle = rowBuilder.getTitle();
        }
        if (this.mSubtitle == null && rowBuilder.getSubtitle() != null) {
            this.mSubtitle = rowBuilder.getSubtitle();
        }
        if (this.mSliceAction == null && rowBuilder.getPrimaryAction() != null) {
            this.mSliceAction = rowBuilder.getPrimaryAction();
        }
        if (this.mSliceAction == null && rowBuilder.getTitleAction() != null) {
            this.mSliceAction = rowBuilder.getTitleAction();
        }
        if (this.mIconCompat != null || rowBuilder.getTitleIcon() == null) {
            return;
        }
        this.mIconCompat = rowBuilder.getTitleIcon();
    }

    @Override // androidx.slice.builders.impl.TemplateBuilderImpl
    public final void apply(Slice.Builder builder) {
        if (this.mIsError) {
            builder.addHints(LockScreenStatisticUtil.REPORT_ERROR);
        }
        if (this.mKeywords != null) {
            Slice.Builder builder2 = new Slice.Builder(getBuilder());
            Iterator it = this.mKeywords.iterator();
            while (it.hasNext()) {
                builder2.addText((String) it.next(), null, new String[0]);
            }
            builder2.addHints("keywords");
            Slice sliceBuild = builder2.build();
            builder.getClass();
            builder.addSubSlice(sliceBuild, null);
        }
        Slice.Builder builder3 = new Slice.Builder(getBuilder());
        SliceAction sliceAction = this.mSliceAction;
        if (sliceAction != null) {
            if (this.mTitle == null && sliceAction.getTitle() != null) {
                this.mTitle = this.mSliceAction.getTitle();
            }
            if (this.mIconCompat == null && this.mSliceAction.getIcon() != null) {
                this.mIconCompat = this.mSliceAction.getIcon();
            }
            this.mSliceAction.setPrimaryAction(builder3);
        }
        CharSequence charSequence = this.mTitle;
        if (charSequence != null) {
            builder3.addItem(new SliceItem(charSequence, "text", (String) null, new String[]{ItemInfo.KEY_TITLE}));
        }
        CharSequence charSequence2 = this.mSubtitle;
        if (charSequence2 != null) {
            builder3.addItem(new SliceItem(charSequence2, "text", (String) null, new String[0]));
        }
        IconCompat iconCompat = this.mIconCompat;
        if (iconCompat != null) {
            builder.addIcon(iconCompat, (String) null, ItemInfo.KEY_TITLE);
        }
        Bundle bundle = this.mHostExtras;
        if (bundle != null) {
            builder3.addItem(new SliceItem(bundle, "bundle", "host_extras", new String[0]));
        }
        Slice sliceBuild2 = builder3.build();
        builder.getClass();
        builder.addSubSlice(sliceBuild2, null);
    }

    @Override // androidx.slice.builders.impl.ListBuilder
    public void setColor(int i) {
        getBuilder().addInt(LauncherMessenger.KEY_COLOR, i, new String[0]);
    }

    @Override // androidx.slice.builders.impl.ListBuilder
    public void setHeader(ListBuilder.HeaderBuilder headerBuilder) {
        if (headerBuilder.getTitle() != null) {
            this.mTitle = headerBuilder.getTitle();
        }
        if (headerBuilder.getSubtitle() != null) {
            this.mSubtitle = headerBuilder.getSubtitle();
        }
        if (headerBuilder.getPrimaryAction() != null) {
            this.mSliceAction = headerBuilder.getPrimaryAction();
        }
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
    }

    @Override // androidx.slice.builders.impl.ListBuilder
    public void setSeeMoreRow(ListBuilder.RowBuilder rowBuilder) {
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
