package com.android.settingslib.drawer;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class EntryController {
    public String mAuthority;

    public Bundle getBundle() {
        MetaData metaData = getMetaData();
        if (metaData == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("Should not return null in getMetaData()");
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("com.android.settings.category", metaData.mCategory);
        int i = metaData.mOrder;
        if (i != 0) {
            bundle.putInt("com.android.settings.order", i);
        }
        int i2 = metaData.mIcon;
        if (i2 != 0) {
            bundle.putInt("com.android.settings.icon", i2);
        }
        int i3 = metaData.mIconBackgroundHint;
        if (i3 != 0) {
            bundle.putInt("com.android.settings.bg.hint", i3);
        }
        int i4 = metaData.mIconBackgroundArgb;
        if (i4 != 0) {
            bundle.putInt("com.android.settings.bg.argb", i4);
        }
        Boolean bool = metaData.mIconTintable;
        if (bool != null) {
            bundle.putBoolean("com.android.settings.icon_tintable", bool.booleanValue());
        }
        int i5 = metaData.mTitleId;
        if (i5 != 0) {
            bundle.putInt("com.android.settings.title", i5);
        } else {
            String str = metaData.mTitle;
            if (str != null) {
                bundle.putString("com.android.settings.title", str);
            }
        }
        int i6 = metaData.mSummaryId;
        if (i6 != 0) {
            bundle.putInt("com.android.settings.summary", i6);
        } else {
            String str2 = metaData.mSummary;
            if (str2 != null) {
                bundle.putString("com.android.settings.summary", str2);
            }
        }
        PendingIntent pendingIntent = metaData.mPendingIntent;
        if (pendingIntent != null) {
            bundle.putParcelable("com.android.settings.pending_intent", pendingIntent);
        }
        String string = new Uri.Builder().scheme("content").authority(this.mAuthority).build().toString();
        bundle.putString("com.android.settings.keyhint", getKey());
        if (this instanceof ProviderSwitch) {
            bundle.putString("com.android.settings.switch_uri", string);
        }
        return bundle;
    }

    public abstract String getKey();

    public abstract MetaData getMetaData();

    public void setAuthority(String str) {
        this.mAuthority = str;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class MetaData {
        public String mCategory;
        public int mIcon;
        public int mIconBackgroundArgb;
        public int mIconBackgroundHint;
        public Boolean mIconTintable;
        public int mOrder;
        public PendingIntent mPendingIntent;
        public String mSummary;
        public int mSummaryId;
        public String mTitle;
        public int mTitleId;

        public MetaData setIcon(int i) {
            this.mIcon = i;
            return this;
        }

        public MetaData setIconBackgoundArgb(int i) {
            this.mIconBackgroundArgb = i;
            return this;
        }

        public MetaData setIconBackgoundHint(int i) {
            this.mIconBackgroundHint = i;
            return this;
        }

        public MetaData setIconTintable(boolean z) {
            this.mIconTintable = Boolean.valueOf(z);
            return this;
        }

        public MetaData setOrder(int i) {
            this.mOrder = i;
            return this;
        }

        public MetaData setPendingIntent(PendingIntent pendingIntent) {
            this.mPendingIntent = pendingIntent;
            return this;
        }

        public MetaData setSummary(int i) {
            this.mSummaryId = i;
            return this;
        }

        public MetaData setTitle(int i) {
            this.mTitleId = i;
            return this;
        }

        public MetaData setSummary(String str) {
            this.mSummary = str;
            return this;
        }

        public MetaData setTitle(String str) {
            this.mTitle = str;
            return this;
        }
    }
}
