package com.airbnb.lottie.manager;

import android.content.res.AssetManager;
import com.airbnb.lottie.FontAssetDelegate;
import com.airbnb.lottie.model.MutablePair;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FontAssetManager {
    public AssetManager assetManager;
    public String defaultFontFileExtension;
    public Map fontFamilies;
    public Map fontMap;
    public MutablePair tempPair;

    public void setDefaultFontFileExtension(String str) {
        this.defaultFontFileExtension = str;
    }

    public void setDelegate(FontAssetDelegate fontAssetDelegate) {
    }
}
