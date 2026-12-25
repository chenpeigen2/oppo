package com.oplus.systemui.keyguard.wallpaper.pictorial;

import android.text.TextUtils;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class PictorialGuideEntity {
    public static final AnonymousClass1 NULL = new AnonymousClass1();
    public String mContent;
    public int mTextSize;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialGuideEntity$1, reason: invalid class name */
    public final class AnonymousClass1 extends PictorialGuideEntity {
        @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialGuideEntity
        public final boolean shouldShow() {
            return false;
        }
    }

    public String getContent() {
        return this.mContent;
    }

    public int getTextSize() {
        return this.mTextSize;
    }

    public void setContent(String str) {
        this.mContent = str;
    }

    public void setTextSize(int i) {
        this.mTextSize = i;
    }

    public boolean shouldShow() {
        return !TextUtils.isEmpty(this.mContent);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PictorialGuideEntity{mContent='");
        sb.append(this.mContent);
        sb.append(", mTextSize=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.mTextSize, '}');
    }
}
