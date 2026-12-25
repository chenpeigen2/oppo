package com.coui.appcompat.toolbar;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIMaterialEffectType {
    public static final COUIMaterialEffectType INSTANCE = new COUIMaterialEffectType();
    public static final int TYPE_DEFAULT = 0;
    public static final int TYPE_DEFAULT_BLUR = 2;
    public static final int TYPE_IMMERSIVE = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface TYPE {
    }

    private COUIMaterialEffectType() {
    }
}
