package androidx.core.provider;

import android.net.Uri;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FontsContractCompat$FontInfo {
    public boolean mItalic;
    public int mResultCode;
    public int mTtcIndex;
    public Uri mUri;
    public String mVariationSettings;
    public int mWeight;

    public int getResultCode() {
        return this.mResultCode;
    }

    public String getSystemFont() {
        if (Objects.equals(this.mUri.getScheme(), "systemfont")) {
            return this.mUri.getAuthority();
        }
        return null;
    }

    public int getTtcIndex() {
        return this.mTtcIndex;
    }

    public Uri getUri() {
        return this.mUri;
    }

    public String getVariationSettings() {
        return this.mVariationSettings;
    }

    public int getWeight() {
        return this.mWeight;
    }
}
