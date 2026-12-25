package androidx.autofill.inline.v1;

import android.app.PendingIntent;
import android.app.slice.Slice;
import android.graphics.drawable.Icon;
import androidx.autofill.inline.common.SlicedContent;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InlineSuggestionUi$Content extends SlicedContent {
    public PendingIntent mAttributionIntent;
    public CharSequence mContentDescription;
    public Icon mEndIcon;
    public Icon mStartIcon;
    public CharSequence mSubtitle;
    public CharSequence mTitle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public PendingIntent mAttributionIntent;
        public CharSequence mContentDescription;
        public Icon mEndIcon;
        public List mHints;
        public Slice.Builder mSliceBuilder;
        public Icon mStartIcon;
        public CharSequence mSubtitle;
        public CharSequence mTitle;

        public Builder setContentDescription(CharSequence charSequence) {
            this.mContentDescription = charSequence;
            return this;
        }

        public Builder setEndIcon(Icon icon) {
            this.mEndIcon = icon;
            return this;
        }

        public Builder setHints(List<String> list) {
            this.mHints = list;
            return this;
        }

        public Builder setStartIcon(Icon icon) {
            this.mStartIcon = icon;
            return this;
        }

        public Builder setSubtitle(CharSequence charSequence) {
            this.mSubtitle = charSequence;
            return this;
        }

        public Builder setTitle(CharSequence charSequence) {
            this.mTitle = charSequence;
            return this;
        }
    }

    @Override // androidx.autofill.inline.common.SlicedContent
    public PendingIntent getAttributionIntent() {
        return this.mAttributionIntent;
    }

    public CharSequence getContentDescription() {
        return this.mContentDescription;
    }

    public Icon getEndIcon() {
        return this.mEndIcon;
    }

    public Icon getStartIcon() {
        return this.mStartIcon;
    }

    public CharSequence getSubtitle() {
        return this.mSubtitle;
    }

    public CharSequence getTitle() {
        return this.mTitle;
    }
}
